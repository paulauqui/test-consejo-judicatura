import { Injectable, inject } from "@angular/core";
import { HttpClient, HttpParams } from "@angular/common/http";
import { Observable } from "rxjs";
import {
  Funcionario,
  CreateFuncionarioDTO,
} from "../../core/models/funcionario.model";

/**
 * Servicio de aplicación - Casos de uso
 * Usa inject() en lugar de constructor tradicional
 */
@Injectable({
  providedIn: "root",
})
export class FuncionarioService {
  private http = inject(HttpClient);
  private readonly API_URL = "http://localhost:8080/api/funcionarios";

  /**
   * Obtener todos los funcionarios
   */
  getAll(): Observable<Funcionario[]> {
    return this.http.get<Funcionario[]>(this.API_URL);
  }

  /**
   * Obtener funcionario por ID
   */
  getById(id: number): Observable<Funcionario> {
    return this.http.get<Funcionario>(`${this.API_URL}/${id}`);
  }

  /**
   * Obtener funcionario por cédula
   */
  getByCedula(cedula: string): Observable<Funcionario> {
    return this.http.get<Funcionario>(`${this.API_URL}/cedula/${cedula}`);
  }

  /**
   * Buscar funcionarios por nombre o apellido
   */
  search(searchTerm: string): Observable<Funcionario[]> {
    const params = new HttpParams().set("q", searchTerm);
    return this.http.get<Funcionario[]>(`${this.API_URL}/search`, { params });
  }

  /**
   * Obtener funcionarios por estado
   */
  getByEstado(estado: boolean): Observable<Funcionario[]> {
    return this.http.get<Funcionario[]>(`${this.API_URL}/estado/${estado}`);
  }

  /**
   * Crear nuevo funcionario
   */
  create(funcionario: CreateFuncionarioDTO): Observable<Funcionario> {
    return this.http.post<Funcionario>(this.API_URL, funcionario);
  }

  /**
   * Actualizar funcionario existente
   */
  update(
    id: number,
    funcionario: CreateFuncionarioDTO,
  ): Observable<Funcionario> {
    return this.http.put<Funcionario>(`${this.API_URL}/${id}`, funcionario);
  }

  /**
   * Cambiar estado del funcionario
   */
  cambiarEstado(id: number, estado: boolean): Observable<Funcionario> {
    const params = new HttpParams().set("estado", estado.toString());
    return this.http.patch<Funcionario>(`${this.API_URL}/${id}/estado`, null, {
      params,
    });
  }

  /**
   * Eliminar funcionario
   */
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.API_URL}/${id}`);
  }
}
