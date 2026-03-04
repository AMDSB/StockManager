// import { Component } from '@angular/core';
// import { RouterModule } from '@angular/router';

// @Component({
//   selector: 'app-barre-laterale',
//   standalone: true,
//   imports: [RouterModule],
//   templateUrl: './barre-laterale.html',
//   styleUrls: ['./barre-laterale.scss']
// })
// export class BarreLateraleComponent {}






import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-barre-laterale',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './barre-laterale.html',
  styleUrls: ['./barre-laterale.scss']
})
export class BarreLateraleComponent {

  collapsed = false;

  toggleSidebar() {
    this.collapsed = !this.collapsed;
  }
}