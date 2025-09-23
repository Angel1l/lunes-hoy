import { Component, signal } from '@angular/core';

@Component({
  selector: 'app-modal',
  imports: [],
  templateUrl: './modal.html',
  styleUrl: './modal.scss'
})
export class Modal {

  modalVisible = signal(false)

  toggleModal(){
    this.modalVisible.update((val)=>!val)
  }
}
