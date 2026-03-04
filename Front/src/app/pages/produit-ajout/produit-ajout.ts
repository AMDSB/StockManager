import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators,ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { ProduitService } from '../../services/produit-service.service';

@Component({

   selector: 'app-produit-ajout',
  standalone: true,   
  imports: [
    CommonModule,      //  nécessaire pour *ngIf
    ReactiveFormsModule //  nécessaire pour formGroup
  ],
  templateUrl: './produit-ajout.html',
  styleUrls: ['./produit-ajout.scss']



  // selector: 'app-produit-ajout',
  // templateUrl: './produit-ajout.html',
  // styleUrls: ['./produit-ajout.scss']
})
export class ProduitAjout {

  produitForm: FormGroup;
  loading = false;
  message = '';

  constructor(
    private fb: FormBuilder,
    private produitService: ProduitService,
    private router: Router
  ) {
    this.produitForm = this.fb.group({
      nom: ['', Validators.required],
      prix: [0, [Validators.required, Validators.min(1)]],
      quantite: [0, [Validators.required, Validators.min(0)]]
    });
  }

  onSubmit() {
    if (this.produitForm.invalid) {
      return;
    }

    this.loading = true;

    this.produitService.add(this.produitForm.value)
      .subscribe({
        next: () => {
          this.message = 'Produit ajouté avec succès ✅';
          setTimeout(() => {
            this.router.navigate(['/produits']);
          }, 1000);
        },
        error: (err) => {
          console.error(err);
          this.message = 'Erreur lors de l’ajout ❌';
          this.loading = false;
        }
      });
  }

  get f() {
    return this.produitForm.controls;
  }
}