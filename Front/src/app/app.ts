import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { ProduitItemDiv } from './pages/produit-item-div/produit-item-div';
import { ProduitList } from './pages/produit-list/produit-list';
import { HeaderComponent } from './pages/header/header.component';
import { FooterComponent } from './pages/footer/footer';
import { BarreLateraleComponent } from './pages/barre-laterale/barre-laterale';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, HeaderComponent,FooterComponent,BarreLateraleComponent],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected title = 'LAB_NG_IPSL';
}
