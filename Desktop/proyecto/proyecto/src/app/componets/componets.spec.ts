import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Componets } from './componets';

describe('Componets', () => {
  let component: Componets;
  let fixture: ComponentFixture<Componets>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Componets]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Componets);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
