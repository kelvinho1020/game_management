// Matches game-service GameResponseDTO
export interface Game {
  id: string;
  title: string;
  played: boolean;
  score: number | null;
  comment: string | null;
  updatedDate: string | null;
  // only filled by GET /api/games/{id}
  playtimeMinutes?: number | null;
}

// Matches game-service GameRequestDTO
export interface GameRequest {
  title: string;
  played: boolean;
  score: number | null;
  comment: string;
}
