// import { Component, Input } from '@angular/core';
// import { Produit } from '../../models/produit.model';
// import { PRODUITS } from '../../data/produit.data';
// import {RouterLink} from '@angular/router';

// @Component({
//   selector: 'app-produit-item-div',
//   imports: [
//     RouterLink
//   ],
//   standalone:true,
//   templateUrl: './produit-item-div.html',
//   styleUrl: './produit-item-div.scss',
// })
// export class ProduitItemDiv {

//   @Input()
//   produit: Produit | undefined;


//   // produit: Produit = PRODUITS[0];

// }


import { Component, Input } from '@angular/core';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { Produit } from '../../models/produit.model';
import { ProduitService } from '../../services/produit-service.service';

@Component({
  selector: 'app-produit-item-div',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './produit-item-div.html',
  styleUrls: ['./produit-item-div.scss']
})
export class ProduitItemDiv {

  @Input() produit!: Produit;

  menuOpen = false;

  constructor(private produitService: ProduitService) {}

  toggleMenu() {
    this.menuOpen = !this.menuOpen;
  }

  onDelete() {
    if (!this.produit?.id) return;

    const confirmDelete = confirm('Voulez-vous supprimer ce produit ?');

    if (confirmDelete) {
      this.produitService.delete(this.produit.id).subscribe(() => {
        window.location.reload(); // simple refresh
      });
    }
  }

  popupOpen = false;

openPopup() {
  this.popupOpen = true;
}

closePopup() {
  this.popupOpen = false;
}

confirmDelete() {
  if (!this.produit?.id) return;

  this.produitService.delete(this.produit.id).subscribe(() => {
    this.closePopup();
    window.location.reload(); // simple refresh
  });
}





}