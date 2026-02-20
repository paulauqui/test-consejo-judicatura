import {
  Component,
  Input,
  Output,
  EventEmitter,
  signal,
  effect,
  inject,
} from "@angular/core";
import { CommonModule } from "@angular/common";
import {
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from "@angular/forms";
import { Funcionario } from "../../core/models/funcionario.model";

/**
 * Componente de formulario para Funcionarios
 * Usa Reactive Forms con validaciones y Signals
 */
@Component({
  selector: "app-funcionario-form",
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <form [formGroup]="funcionarioForm" (ngSubmit)="onSubmit()">
      <div class="form-grid">
        <!-- Cédula -->
        <div class="form-group">
          <label for="cedula">Cédula *</label>
          <input
            id="cedula"
            type="text"
            class="form-control"
            [class.error]="isFieldInvalid('cedula')"
            formControlName="cedula"
            placeholder="Ej: 1234567890"
            maxlength="10"
          />
          @if (isFieldInvalid("cedula")) {
            <div class="form-error">
              @if (funcionarioForm.get("cedula")?.errors?.["required"]) {
                La cédula es requerida
              }
              @if (
                funcionarioForm.get("cedula")?.errors?.["minlength"] ||
                funcionarioForm.get("cedula")?.errors?.["maxlength"]
              ) {
                La cédula debe tener exactamente 10 caracteres
              }
              @if (funcionarioForm.get("cedula")?.errors?.["pattern"]) {
                La cédula solo debe contener números
              }
            </div>
          }
        </div>

        <!-- Nombres -->
        <div class="form-group">
          <label for="nombres">Nombres *</label>
          <input
            id="nombres"
            type="text"
            class="form-control"
            [class.error]="isFieldInvalid('nombres')"
            formControlName="nombres"
            placeholder="Ej: Juan Carlos"
            maxlength="150"
          />
          @if (isFieldInvalid("nombres")) {
            <div class="form-error">
              @if (funcionarioForm.get("nombres")?.errors?.["required"]) {
                Los nombres son requeridos
              }
              @if (funcionarioForm.get("nombres")?.errors?.["maxlength"]) {
                Los nombres no deben exceder 150 caracteres
              }
            </div>
          }
        </div>

        <!-- Apellidos -->
        <div class="form-group">
          <label for="apellidos">Apellidos *</label>
          <input
            id="apellidos"
            type="text"
            class="form-control"
            [class.error]="isFieldInvalid('apellidos')"
            formControlName="apellidos"
            placeholder="Ej: Pérez García"
            maxlength="150"
          />
          @if (isFieldInvalid("apellidos")) {
            <div class="form-error">
              @if (funcionarioForm.get("apellidos")?.errors?.["required"]) {
                Los apellidos son requeridos
              }
              @if (funcionarioForm.get("apellidos")?.errors?.["maxlength"]) {
                Los apellidos no deben exceder 150 caracteres
              }
            </div>
          }
        </div>

        <!-- Cargo -->
        <div class="form-group">
          <label for="cargo">Cargo *</label>
          <input
            id="cargo"
            type="text"
            class="form-control"
            [class.error]="isFieldInvalid('cargo')"
            formControlName="cargo"
            placeholder="Ej: Juez de la Corte Suprema"
            maxlength="100"
          />
          @if (isFieldInvalid("cargo")) {
            <div class="form-error">
              @if (funcionarioForm.get("cargo")?.errors?.["required"]) {
                El cargo es requerido
              }
              @if (funcionarioForm.get("cargo")?.errors?.["maxlength"]) {
                El cargo no debe exceder 100 caracteres
              }
            </div>
          }
        </div>
      </div>

      <!-- Estado -->
      <div class="form-group">
        <div class="checkbox-group">
          <input id="estado" type="checkbox" formControlName="estado" />
          <label for="estado">Estado Activo</label>
        </div>
      </div>

      <!-- Botones -->
      <div style="display: flex; gap: 0.75rem; margin-top: 1.5rem;">
        <button
          type="submit"
          class="btn btn-primary"
          [disabled]="!funcionarioForm.valid || submitting()"
        >
          {{
            submitting() ? "Guardando..." : isEditing() ? "Actualizar" : "Crear"
          }}
          Funcionario
        </button>

        @if (isEditing()) {
          <button
            type="button"
            class="btn btn-secondary"
            (click)="resetForm()"
            [disabled]="submitting()"
          >
            Limpiar Formulario
          </button>
        }
      </div>
    </form>
  `,
})
export class FuncionarioFormComponent {
  // Inyección con inject()
  private fb = inject(FormBuilder);

  // Signals
  submitting = signal(false);
  isEditing = signal(false);

  // Input para recibir funcionario a editar
  @Input() set funcionario(value: Funcionario | null) {
    if (value) {
      this.isEditing.set(true);
      this.funcionarioForm.patchValue(value);
    } else {
      this.isEditing.set(false);
      this.resetForm();
    }
  }

  // Outputs
  @Output() onSave = new EventEmitter<Funcionario>();
  @Output() onCancel = new EventEmitter<void>();

  // Formulario reactivo
  funcionarioForm: FormGroup;

  constructor() {
    // Inicializar formulario con validaciones
    this.funcionarioForm = this.fb.group({
      id: [null],
      cedula: [
        "",
        [
          Validators.required,
          Validators.minLength(10),
          Validators.maxLength(10),
          Validators.pattern("^[0-9]*$"),
        ],
      ],
      nombres: ["", [Validators.required, Validators.maxLength(150)]],
      apellidos: ["", [Validators.required, Validators.maxLength(150)]],
      cargo: ["", [Validators.required, Validators.maxLength(100)]],
      estado: [true, Validators.required],
    });
  }

  /**
   * Verificar si un campo es inválido y ha sido tocado
   */
  isFieldInvalid(fieldName: string): boolean {
    const field = this.funcionarioForm.get(fieldName);
    return !!(field && field.invalid && (field.dirty || field.touched));
  }

  /**
   * Enviar formulario
   */
  onSubmit() {
    if (this.funcionarioForm.valid) {
      this.submitting.set(true);

      // Emitir el valor del formulario
      const funcionario: Funcionario = this.funcionarioForm.value;
      this.onSave.emit(funcionario);

      // Reset después de un breve delay
      setTimeout(() => {
        this.submitting.set(false);
        if (!this.isEditing()) {
          this.resetForm();
        }
      }, 500);
    } else {
      // Marcar todos los campos como tocados para mostrar errores
      Object.keys(this.funcionarioForm.controls).forEach((key) => {
        this.funcionarioForm.get(key)?.markAsTouched();
      });
    }
  }

  /**
   * Resetear formulario
   */
  resetForm() {
    this.funcionarioForm.reset({
      id: null,
      cedula: "",
      nombres: "",
      apellidos: "",
      cargo: "",
      estado: true,
    });
    this.isEditing.set(false);
  }
}
