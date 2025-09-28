package com.example.tp3gonzalonoe.ui.cargar;

import android.app.Application;
import android.os.Bundle;
import android.widget.Toast;


import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tp3gonzalonoe.MainActivity;
import com.example.tp3gonzalonoe.ProductoModelo.ProductoModelo;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public class CargarViewModel extends AndroidViewModel {

private MutableLiveData<List<ProductoModelo>> mutable;
    public CargarViewModel(@NotNull Application application) {
        super(application);
    }

    public LiveData getMutable(){
        if (mutable == null){
            mutable = new MutableLiveData<List<ProductoModelo>>();
        }
        return mutable;
    }

    public void cargarProducto(String nombre, String codigo, String descripcion, String precioCad){

        if (nombre.isEmpty() || codigo.isEmpty() || descripcion.isEmpty() || precioCad.isEmpty()) {
            Toast.makeText(getApplication(), "Todos los campos son obligatorios", Toast.LENGTH_LONG).show();
            return;
        }
        double precio;
        try {
            precio = Double.parseDouble(precioCad);
        } catch (NumberFormatException e) {
            Toast.makeText(getApplication(), "El precio debe ser un número válido", Toast.LENGTH_LONG).show();
            return;
        }

        ProductoModelo p = new ProductoModelo(nombre, codigo, descripcion, precio);

        if (MainActivity.productos.contains(p)){
            Toast.makeText(getApplication(), "El codigo del producto esta duplicado", Toast.LENGTH_LONG).show();
            return;
        }
        MainActivity.productos.add(p);
        Toast.makeText(getApplication(), "El Producto se cargo correctamente", Toast.LENGTH_LONG).show();

    }
}