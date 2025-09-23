import { Component, signal, computed, effect, linkedSignal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Modal } from "./modal/modal";
import { Busqueda } from "./busqueda/busqueda";
import { ConsumoApi } from "./consumo-api/consumo-api";

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, ConsumoApi],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('senales');
  nombre  = "jhonatan"
  nombre2= signal ("jhonatam")
  precio = signal(125)
  cantidad = signal(25)

  total2 = computed (()=>this.cantidad()*this.precio())

  incrementar (){
   this.cantidad.update((val)=>val+1)
  }
  decrementar(){
    this.cantidad.update((val)=>{
     if(val===0){
      alert("el numero ya llego a 0");
      console.log(val)
     }else{
      return val -1
     }
     return 0
    })
  }

  count = signal (0)
  signalEffect = effect(()=>{
    console.log('el count incremento, su valor es ${{this.count()}}')
  })
  incrementarEffect(){
    this.count.update((val)=>val+1)
  }
  decrementarEffect(){
    this.count.update((val)=>val-1)
  }

  //linked signal
  limite = signal(5)
  valorBuscado=signal('')

  resultadoPagina= linkedSignal({
    source : this.valorBuscado,
    computation:()=>{
      return 0;
    }
  });
  paginaSiguiente(){
    this.resultadoPagina.update(page=>page+1)
  }
  paginaAnterior(){
    this.resultadoPagina.update(page=>page-1)
  }
  
  //tipos que pueden almacenar las señales
  signalBoolean = signal (true)
  arraySignal = signal (["hola", "como", "estas"])
  array2Signal = signal (["hola", "como", 25])
  nullSignal = signal (null)
  undefinedSignal = signal (undefined)
  obejectSignal = signal <Persona> ({
    nombre: "Pedre",
    edad: 2,
    apellido: "sdcsdvsdnm"
  })
    signal = signal("hola mundo")
    verSignal(){

    return console.log(this.obejectSignal().edad)}

    //creando una señal llamada contador
    //asignandole un valor inicial 5
    contador = signal (5)
    //cuando utilizo el set reemplzo el valor 
    //inicial con un uno nuevo
    actualizarContador (){
      this.contador.set(25)
      //imprimiendo valor del contador
      console.log(this.contador())
    }
    //update me permite cambiar el valor por uno nuevo pero
    //sin necesidad de olvidarse del anterior
    actualizarUpdate(){
      this.contador.update((val)=>val+1)
      console.log(this.contador());
    }

    firstName = signal("luis")
    lastName = signal("fernadez")

    fullName = computed(()=>`${this.firstName()} ${this.lastName()}`
)

    imprimirFullName (){
      console.log(this.fullName());
      this.firstName.set("juan")
      console.log(this.fullName())
    }

    private _count = signal(0);
    count2 = this._count.asReadonly()//constante

    leer (){
      console.log(this.count2())
    }

    actualizar(val:number){
      this._count.set(val)
    }



  }
  interface Persona{
    nombre: String,
    edad: number,
    apellido: String,
    correo? : String
  };


