import { Component, signal, computed, inject, OnInit } from "@angular/core";
import { CommonModule } from "@angular/common";
import { FormsModule } from "@angular/forms";
import { FuncionarioService } from "../../shared/services/funcionario.service";
import { Funcionario } from "../../core/models/funcionario.model";
import { FuncionarioFormComponent } from "./funcionario-form.component";

/**
 * Componente de lista de funcionarios
 * Usa Standalone Components y Signals para el manejo de estado
 */
@Component({
  selector: "app-funcionario-list",
  standalone: true,
  imports: [CommonModule, FormsModule, FuncionarioFormComponent],
  template: `
    <div class="container">
      <div class="header">
        <h1>Sistema de Gestión de Funcionarios</h1>
      </div>

      <!-- Mensajes -->
      @if (errorMessage()) {
        <div class="message message-error">
          {{ errorMessage() }}
        </div>
      }

      @if (successMessage()) {
        <div class="message message-success">
          {{ successMessage() }}
        </div>
      }

      <!-- Formulario de creación/edición -->
      <div class="card">
        <div class="card-header">
          <h2>
            {{ isEditing() ? "Editar Funcionario" : "Nuevo Funcionario" }}
          </h2>
          @if (isEditing()) {
            <button class="btn btn-secondary btn-sm" (click)="cancelEdit()">
              Cancelar Edición
            </button>
          }
        </div>
        <app-funcionario-form
          [funcionario]="selectedFuncionario()"
          (onSave)="handleSave($event)"
          (onCancel)="cancelEdit()"
        />
      </div>

      <!-- Lista de funcionarios -->
      <div class="card">
        <div class="card-header">
          <h2>Listado de Funcionarios</h2>
          <div style="display: flex; gap: 0.5rem;">
            <button
              class="btn btn-sm btn-secondary"
              (click)="filterByEstado('all')"
            >
              Todos ({{ funcionarios().length }})
            </button>
            <button
              class="btn btn-sm btn-success"
              (click)="filterByEstado(true)"
            >
              Activos ({{ activosCount() }})
            </button>
            <button
              class="btn btn-sm btn-danger"
              (click)="filterByEstado(false)"
            >
              Inactivos ({{ inactivosCount() }})
            </button>
          </div>
        </div>

        <!-- Buscador -->
        <div class="search-box">
          <span class="search-icon">🔍</span>
          <input
            type="text"
            placeholder="Buscar por nombres o apellidos..."
            [(ngModel)]="searchTerm"
            (input)="onSearch()"
          />
        </div>

        <!-- Tabla -->
        @if (loading()) {
          <div class="loading">
            <p>Cargando funcionarios...</p>
          </div>
        } @else if (filteredFuncionarios().length === 0) {
          <div class="empty-state">
            <div class="empty-state-icon">📋</div>
            <p>No se encontraron funcionarios</p>
          </div>
        } @else {
          <div class="table-container">
            <table>
              <thead>
                <tr>
                  <th>Cédula</th>
                  <th>Nombres</th>
                  <th>Apellidos</th>
                  <th>Cargo</th>
                  <th>Estado</th>
                  <th>Acciones</th>
                </tr>
              </thead>
              <tbody>
                @for (
                  funcionario of filteredFuncionarios();
                  track funcionario.id
                ) {
                  <tr>
                    <td>{{ funcionario.cedula }}</td>
                    <td>{{ funcionario.nombres }}</td>
                    <td>{{ funcionario.apellidos }}</td>
                    <td>{{ funcionario.cargo }}</td>
                    <td>
                      <span
                        [class]="
                          funcionario.estado
                            ? 'badge badge-success'
                            : 'badge badge-danger'
                        "
                      >
                        {{ funcionario.estado ? "Activo" : "Inactivo" }}
                      </span>
                    </td>
                    <td>
                      <div class="table-actions">
                        <button
                          class="btn btn-sm btn-primary"
                          (click)="editFuncionario(funcionario)"
                        >
                          ✏️ Editar
                        </button>
                        <button
                          class="btn btn-sm"
                          [class.btn-danger]="funcionario.estado"
                          [class.btn-success]="!funcionario.estado"
                          (click)="toggleEstado(funcionario)"
                        >
                          {{
                            funcionario.estado ? "❌ Desactivar" : "✅ Activar"
                          }}
                        </button>
                        <button
                          class="btn btn-sm btn-danger"
                          (click)="deleteFuncionario(funcionario)"
                        >
                          🗑️ Eliminar
                        </button>
                      </div>
                    </td>
                  </tr>
                }
              </tbody>
            </table>
          </div>
        }
      </div>
    </div>
  `,
})
export class FuncionarioListComponent implements OnInit {
  // Inyección de dependencias con inject()
  private funcionarioService = inject(FuncionarioService);

  // Signals para el manejo de estado reactivo
  funcionarios = signal<Funcionario[]>([]);
  searchTerm = "";
  estadoFilter = signal<"all" | boolean>("all");
  loading = signal(false);
  errorMessage = signal("");
  successMessage = signal("");
  selectedFuncionario = signal<Funcionario | null>(null);

  // Computed signals - valores derivados reactivos
  isEditing = computed(() => this.selectedFuncionario() !== null);

  activosCount = computed(
    () => this.funcionarios().filter((f) => f.estado).length,
  );

  inactivosCount = computed(
    () => this.funcionarios().filter((f) => !f.estado).length,
  );

  filteredFuncionarios = computed(() => {
    let filtered = this.funcionarios();

    // Filtrar por estado
    if (this.estadoFilter() !== "all") {
      filtered = filtered.filter((f) => f.estado === this.estadoFilter());
    }

    // Filtrar por búsqueda
    if (this.searchTerm.trim()) {
      const term = this.searchTerm.toLowerCase();
      filtered = filtered.filter(
        (f) =>
          f.nombres.toLowerCase().includes(term) ||
          f.apellidos.toLowerCase().includes(term) ||
          f.cedula.includes(term),
      );
    }

    return filtered;
  });

  ngOnInit() {
    this.loadFuncionarios();
  }

  /**
   * Cargar todos los funcionarios
   */
  loadFuncionarios() {
    this.loading.set(true);
    this.errorMessage.set("");

    this.funcionarioService.getAll().subscribe({
      next: (data) => {
        this.funcionarios.set(data);
        this.loading.set(false);
      },
      error: (error) => {
        this.errorMessage.set("Error al cargar funcionarios: " + error.message);
        this.loading.set(false);
      },
    });
  }

  /**
   * Buscar funcionarios
   */
  onSearch() {
    // El filtrado se hace automáticamente con el computed signal
    // No necesitamos hacer nada más aquí
  }

  /**
   * Filtrar por estado
   */
  filterByEstado(estado: "all" | boolean) {
    this.estadoFilter.set(estado);
  }

  /**
   * Manejar guardado de funcionario
   */
  handleSave(funcionario: Funcionario) {
    if (this.isEditing() && funcionario.id) {
      // Actualizar
      this.funcionarioService.update(funcionario.id, funcionario).subscribe({
        next: () => {
          this.showSuccess("Funcionario actualizado correctamente");
          this.loadFuncionarios();
          this.cancelEdit();
        },
        error: (error) => {
          this.showError(
            "Error al actualizar: " + (error.error?.message || error.message),
          );
        },
      });
    } else {
      // Crear
      this.funcionarioService.create(funcionario).subscribe({
        next: () => {
          this.showSuccess("Funcionario creado correctamente");
          this.loadFuncionarios();
          this.cancelEdit();
        },
        error: (error) => {
          this.showError(
            "Error al crear: " + (error.error?.message || error.message),
          );
        },
      });
    }
  }

  /**
   * Editar funcionario
   */
  editFuncionario(funcionario: Funcionario) {
    this.selectedFuncionario.set({ ...funcionario });
    window.scrollTo({ top: 0, behavior: "smooth" });
  }

  /**
   * Cancelar edición
   */
  cancelEdit() {
    this.selectedFuncionario.set(null);
  }

  /**
   * Cambiar estado del funcionario
   */
  toggleEstado(funcionario: Funcionario) {
    if (!funcionario.id) return;

    const nuevoEstado = !funcionario.estado;
    this.funcionarioService
      .cambiarEstado(funcionario.id, nuevoEstado)
      .subscribe({
        next: () => {
          this.showSuccess(
            `Funcionario ${nuevoEstado ? "activado" : "desactivado"} correctamente`,
          );
          this.loadFuncionarios();
        },
        error: (error) => {
          this.showError("Error al cambiar estado: " + error.message);
        },
      });
  }

  /**
   * Eliminar funcionario
   */
  deleteFuncionario(funcionario: Funcionario) {
    if (!funcionario.id) return;

    if (
      confirm(
        `¿Está seguro de eliminar a ${funcionario.nombres} ${funcionario.apellidos}?`,
      )
    ) {
      this.funcionarioService.delete(funcionario.id).subscribe({
        next: () => {
          this.showSuccess("Funcionario eliminado correctamente");
          this.loadFuncionarios();
        },
        error: (error) => {
          this.showError("Error al eliminar: " + error.message);
        },
      });
    }
  }

  /**
   * Mostrar mensaje de éxito
   */
  private showSuccess(message: string) {
    this.successMessage.set(message);
    this.errorMessage.set("");
    setTimeout(() => this.successMessage.set(""), 3000);
  }

  /**
   * Mostrar mensaje de error
   */
  private showError(message: string) {
    this.errorMessage.set(message);
    this.successMessage.set("");
  }
}
