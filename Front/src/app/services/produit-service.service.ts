import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Produit } from '../models/produit.model';

@Injectable({
  providedIn: 'root',
})
export class ProduitService {

  private baseUrl = 'http://localhost:8081/api/produits';

  constructor(private httpClient: HttpClient) {}

  // 🔹 Récupérer tous les produits
  getAll(): Observable<Produit[]> {
    return this.httpClient.get<Produit[]>(this.baseUrl);
  }

  // 🔹 Récupérer un produit par ID
  getById(id: number): Observable<Produit> {
    return this.httpClient.get<Produit>(`${this.baseUrl}/${id}`);
  }

  // 🔹 Ajouter un produit
  add(produit: Produit): Observable<Produit> {
    return this.httpClient.post<Produit>(this.baseUrl, produit);
  }

  // 🔹 Modifier un produit
  update(id: number, produit: Produit): Observable<Produit> {
    return this.httpClient.put<Produit>(`${this.baseUrl}/${id}`, produit);
  }

  // 🔹 Supprimer un produit
  delete(id: number): Observable<void> {
    return this.httpClient.delete<void>(`${this.baseUrl}/${id}`);
  }
}




































































// import { delay, Observable, of } from "rxjs";
// import { PRODUITS } from "../data/produit.data";
// import { Produit } from "../models/produit.model";
// import { Injectable } from "@angular/core";
// import {HttpClient} from '@angular/common/http';

// @Injectable({
//   providedIn: 'root',
// })
// export class ProduitService {
//   private produits: Produit[] = PRODUITS;

//   constructor( private  httpClient : HttpClient) {
//   }

//   private baseUrl = 'http://localhost:8081/api/produits';

//   getAll(): Observable<Produit[]> {
//     return this.httpClient.get<Produit[]>(this.baseUrl);
//   }

//   add(produit: Produit): Observable<Produit> {
//     return this.httpClient.post<Produit>(this.baseUrl, produit);
//   }


//   getById(id: number): Observable<Produit | undefined> {
//     return of(this.produits.find(p => p.id === id)).pipe(delay(500));
//   }

//   // add(produit: Produit): Observable<Produit> {
//   //   produit.id = Date.now();
//   //   this.produits.push(produit);
//   //   return of(produit).pipe(delay(500));
//   // }

//   update(id: number, produit: Produit): Observable<Produit> {
//     const index = this.produits.findIndex(p => p.id === produit.id);
//     this.produits[index] = produit;
//     return of(produit).pipe(delay(500));
//   }

//   delete(id: number): Observable<boolean> {
//     this.produits = this.produits.filter(p => p.id !== id);
//     return of(true).pipe(delay(500));
//   }
// }
