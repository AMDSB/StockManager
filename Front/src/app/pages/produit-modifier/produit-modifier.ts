import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { ProduitService } from '../../services/produit-service.service';
import { Produit } from '../../models/produit.model';


@Component({
  selector: 'app-produit-modifier',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './produit-modifier.html',
  styleUrls: ['./produit-modifier.scss']
})
export class ProduitModifier implements OnInit {

  produitForm!: FormGroup;
  id!: number;
  loading = false;

  constructor(
    private fb: FormBuilder,
    private route: ActivatedRoute,
    private router: Router,
    private produitService: ProduitService
  ) {}

  ngOnInit(): void {
    // 🔹 Récupération de l'id dans l'URL
    this.id = Number(this.route.snapshot.paramMap.get('id'));

    // 🔹 Initialisation du formulaire
    this.produitForm = this.fb.group({
      nom: ['', Validators.required],
      prix: [0, [Validators.required, Validators.min(1)]],
      quantite: [0, [Validators.required, Validators.min(0)]]
    });

    // 🔹 Chargement du produit
    this.loadProduit();
  }

  loadProduit() {
  this.produitService.getById(this.id).subscribe({
    next: (produit) => {

      if (!produit) {
        alert('Produit introuvable');
        this.router.navigate(['/produits']);
        return;
      }

      this.produitForm.patchValue({
        nom: produit.nom,
        prix: produit.prix,
        quantite: produit.quantite
      });
    },
    error: () => {
      alert('Erreur lors du chargement');
      this.router.navigate(['/produits']);
    }
  });
}

  onSubmit() {
    if (this.produitForm.invalid) return;

    this.loading = true;

    this.produitService.update(this.id, this.produitForm.value)
      .subscribe({
        next: () => {
          alert('Produit modifié avec succès ✅');
          this.router.navigate(['/produits']);
        },
        error: () => {
          alert('Erreur lors de la modification ❌');
          this.loading = false;
        }
      });
  }

  get f() {
    return this.produitForm.controls;
  }
}