import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';

export interface ClaimDto {
  id: string;
  policyNumber: string;
  holderName: string;
  category: string;
  amountMad: number;
  status: 'SUBMITTED' | 'UNDER_REVIEW' | 'APPROVED' | 'REJECTED' | 'PAID';
  createdAt: string;
}

@Component({
  selector: 'app-claims-dashboard',
  standalone: true,
  imports: [CommonModule],
  template: `
    <section class="dashboard">
      <h1>Atlas Claims Engine — Suivi Temps Réel</h1>
      <div class="filters">
        <button *ngFor="let st of statuses" (click)="load(st)">{{ st }}</button>
      </div>
      <table>
        <thead>
          <tr><th>Police</th><th>Assuré</th><th>Catégorie</th><th>Montant (MAD)</th><th>Statut</th></tr>
        </thead>
        <tbody>
          <tr *ngFor="let c of claims()">
            <td>{{ c.policyNumber }}</td>
            <td>{{ c.holderName }}</td>
            <td>{{ c.category }}</td>
            <td>{{ c.amountMad | number:'1.2-2' }}</td>
            <td><strong>{{ c.status }}</strong></td>
          </tr>
        </tbody>
      </table>
    </section>
  `
})
export class ClaimsDashboardComponent implements OnInit {
  private readonly apiUrl = 'http://localhost:8080/api/claims';
  readonly statuses: Array<ClaimDto['status'] | 'ALL'> = ['ALL', 'SUBMITTED', 'UNDER_REVIEW', 'APPROVED', 'PAID'];
  readonly claims = signal<ClaimDto[]>([]);

  constructor(private readonly http: HttpClient) {}

  ngOnInit(): void {
    this.load('ALL');
  }

  load(status: ClaimDto['status'] | 'ALL'): void {
    const url = status === 'ALL' ? this.apiUrl : `${this.apiUrl}?status=${status}`;
    this.http.get<ClaimDto[]>(url).subscribe((data) => this.claims.set(data));
  }
}
