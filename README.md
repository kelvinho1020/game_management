# Game Management（Microservices）

用 Spring Boot microservices + Angular 做的遊戲紀錄系統。使用者登入後，可以新增、修改、刪除自己的遊戲（有沒有玩過、評分、評語），並查看遊玩時間。

## 架構圖

```mermaid
flowchart LR
    User([Browser]) --> FE["frontend<br/>Angular + nginx<br/>:4200"]
    FE -->|"/auth/**, /api/**"| GW["api-gateway<br/>Spring Cloud Gateway<br/>:4004"]

    GW -->|"/auth/** (login)"| AUTH["auth-service<br/>Spring Security + JWT"]
    GW -.->|"每個 /api 請求先呼叫 /validate"| AUTH
    GW -->|"/api/games/** + X-User-Id"| GAME["game-service<br/>REST CRUD"]

    AUTH --- AUTHDB[(auth-service-db<br/>PostgreSQL)]
    GAME --- GAMEDB[(game-service-db<br/>PostgreSQL)]

    GAME -->|"gRPC（同步）<br/>GetPlaytimeRecord"| PLAY["playtime-service<br/>gRPC server"]
    GAME -->|"Kafka（非同步）<br/>topic: game, Protobuf"| KAFKA{{Kafka}}
    KAFKA --> ANA["analytics-service<br/>Kafka consumer"]
```

## 每個 service 做甚麼

- **frontend**：Angular。interceptor 自動在 request 加上 `Authorization: Bearer <token>`，收到 401 就登出；route guard 擋住未登入的使用者。部署時由 nginx 提供靜態檔案，並把 `/auth`、`/api` 轉送到 gateway。
- **api-gateway**：唯一入口。依 path 轉送請求；`/api/**` 先呼叫 auth-service `/validate` 檢查 JWT，成功後把 `X-User-Id` header 傳給後面的 service（會蓋掉 client 自己送的，防止假冒）。
- **auth-service**：登入。密碼用 BCrypt 存在 PostgreSQL；登入成功回傳 JWT（含 `userId`、`role`，有效 10 小時）。
- **game-service**：遊戲 CRUD。用 `X-User-Id` 確保每個 user 只能存取自己的遊戲。查看詳情時用 gRPC 向 playtime-service 取得遊玩時間；新增遊戲時把事件送到 Kafka。
- **playtime-service**：gRPC server，提供遊玩時間（目前固定回傳 120 分鐘，未接資料庫）。
- **analytics-service**：從 Kafka 接收遊戲事件並記錄。

## 設計重點（面試用）

- **為甚麼用 gRPC**：查看詳情時要立即拿到遊玩時間才能回傳，屬於同步呼叫；gRPC 用 `.proto` 定義格式，比 REST JSON 快。
- **為甚麼用 Kafka**：analytics 不需要即時結果。game-service 送出事件就繼續工作，analytics 掛掉也不影響新增遊戲，事件會留在 Kafka 等它恢復。
- **每個 service 自己的資料庫**：service 之間不共用 table，所以 game 只存 `userId`，沒有 foreign key 連到 users table。
- **JWT 只在 gateway 檢查**：後面的 service 只相信 gateway 傳來的 `X-User-Id`，不用各自處理 JWT。
- **可以改進**：refresh token、HttpOnly cookie、playtime-service 接資料庫、unit test。

## 技術

Java 21、Spring Boot、Spring Security、Spring Cloud Gateway、Spring Data JPA、PostgreSQL、gRPC、Protobuf、Kafka、Angular 22、Docker Compose、nginx

## 啟動

1. 在專案根目錄建立 `.env`，放入一個 Base64 的 JWT secret（至少 32 bytes）：
   ```powershell
   "JWT_SECRET=" + [Convert]::ToBase64String((1..32 | ForEach-Object { Get-Random -Maximum 256 })) | Out-File -Encoding ascii .env
   ```
2. 啟動全部 service：
   ```bash
   docker compose up -d --build
   ```
3. 打開 http://localhost:4200 ，用 `testuser@test.com` / `password123` 登入。

停止：`docker compose down`（加 `-v` 會一併刪除資料庫資料）。

### 只開發前端

後端用 compose 啟動後，前端可以用 dev server（有 hot reload），`proxy.conf.json` 會把 `/auth`、`/api` 轉送到 `localhost:4004`：

```bash
cd frontend
npm install
npm start
```

## API（經過 gateway :4004）

| Method | Path | 說明 |
|---|---|---|
| POST | `/auth/login` | 登入，回傳 `{ token }` |
| GET | `/auth/validate` | 檢查 token（gateway 內部使用） |
| GET | `/api/games` | 自己的遊戲列表 |
| GET | `/api/games/{id}` | 遊戲詳情，含 `playtimeMinutes`（gRPC） |
| POST | `/api/games` | 新增遊戲（送出 Kafka 事件） |
| PUT | `/api/games/{id}` | 修改遊戲 |
| DELETE | `/api/games/{id}` | 刪除遊戲 |

`/api/**` 都需要 `Authorization: Bearer <token>`。
