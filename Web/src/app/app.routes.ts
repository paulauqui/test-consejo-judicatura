import { Routes } from "@angular/router";
import { FuncionarioListComponent } from "./features/funcionario/funcionario-list.component";

export const routes: Routes = [
  { path: "", redirectTo: "/funcionarios", pathMatch: "full" },
  { path: "funcionarios", component: FuncionarioListComponent },
];
