export interface Funcionario {
  id?: number;
  cedula: string;
  nombres: string;
  apellidos: string;
  cargo: string;
  estado: boolean;
  nombreCompleto?: string;
}

export interface CreateFuncionarioDTO {
  cedula: string;
  nombres: string;
  apellidos: string;
  cargo: string;
  estado: boolean;
}
