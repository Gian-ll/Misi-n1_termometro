package com.example.termometro_seguridad
import android.graphics.Color
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData

class TemperaturaViewModel : ViewModel() {
    private val _colVer = MutableLiveData("Ingrese temperatura")

    val tcolVer: LiveData<String> get() = _colVer

    private val _color = MutableLiveData(Color.BLACK)
    val color: LiveData<Int> get() = _color

    fun verificar(temperatura: Double){
        if (temperatura > 80) {
            _colVer.value = "Sobrecalentamiento"
            _color.value = Color.RED
        } else {
            _colVer.value = "Normal"
            _color.value = Color.BLUE
        }
    }
}