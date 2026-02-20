/**
 * Modelo de dominio - Funcionario
 */
export interface Funcionario {
  id?: number;
  cedula: string;
  nombres: string;
  apellidos: string;
  cargo: string;
  estado: boolean;
  nombreCompleto?: string;
}

/**
 * DTO para crear y actualizar funcionarios
 */
export interface CreateFuncionarioDTO {
  cedula: string;
  nombres: string;
  apellidos: string;
  cargo: string;
  estado: boolean;
}
