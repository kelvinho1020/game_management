import { HttpErrorResponse } from '@angular/common/http';

// game-service returns errors as { field: message } or { message: "..." }
export function errorMessage(err: HttpErrorResponse): string {
  if (err.error && typeof err.error === 'object') {
    return Object.values(err.error).join(', ');
  }
  return `Request failed (${err.status})`;
}
