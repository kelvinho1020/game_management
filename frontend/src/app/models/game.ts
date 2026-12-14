// Same fields as GameResponseDTO in game-service
export interface Game {
  id: string;
  title: string;
  played: boolean;
  score: number | null;
  comment: string;
  updatedDate: string;
}
