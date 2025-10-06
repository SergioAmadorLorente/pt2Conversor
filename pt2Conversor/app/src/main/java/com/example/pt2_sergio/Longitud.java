package com.example.pt2_sergio;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.view.View;

public class Longitud extends AppCompatActivity {


    private EditText ingreseNumero;
    private Button btnConvertir;

    private Button btnAtras;

    private TextView textViewRespuesta, labelResultado, textViewLabelCantidad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_longitud);


        ingreseNumero = findViewById(R.id.ingreseNumero);
        btnConvertir = findViewById(R.id.btnConvertir);
        btnAtras = findViewById(R.id.buttonAtras);




        textViewRespuesta = findViewById(R.id.textViewRespuesta);
        labelResultado = findViewById(R.id.LabelResultado);
        textViewLabelCantidad = findViewById(R.id.textViewLabelCantidad);








        btnConvertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                RadioGroup radioGroup = findViewById(R.id.radioGroupUnidades);
                int selectedId = radioGroup.getCheckedRadioButtonId();
                RadioButton selectedRadio = findViewById(selectedId);
                String valorSeleccionadoRadioGrupo1 = selectedRadio.getText().toString();

                RadioGroup radioGroup2 = findViewById(R.id.radioGroupUnidades2);
                int selectedId2 = radioGroup2.getCheckedRadioButtonId();
                RadioButton selectedRadio2 = findViewById(selectedId2);
                String valorSeleccionadoRadioGrupo2 = selectedRadio2.getText().toString();




                if( valorSeleccionadoRadioGrupo1.equals(valorSeleccionadoRadioGrupo2))
                {
                    return;


                }else{
                    //soy tonto antes de clicar ya sacaba el numero
                    double numeroIngresado = Double.parseDouble(ingreseNumero.getText().toString());



                    if(numeroIngresado <= 0)
                    {
                        return;
                    }else {

                        double resultado = convertir(numeroIngresado, valorSeleccionadoRadioGrupo1, valorSeleccionadoRadioGrupo2);
                        //String resul no necesario aabjo directamente
                        labelResultado.setText(String.valueOf(resultado));
                    }

                }
            }
        });

        btnAtras.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick (View view){
                Intent intent = new Intent(Longitud.this, MainActivity.class);
                startActivity(intent);
            }
        });


    }


    private double getKmPerUnit(String unidad) {
        switch (unidad) {
            case "Grados":
                return 1.0;
            case "Kelvin":
                return 1.60934;
            case "Fharenheit":
                return 0.0009144;
            case "Rankine":
                return 0.0000254;
            default:

                return 1.0;
        }
    }


    private double getCelsiusFromUnit(double valor, String unidad) {
        switch (unidad) {
            case "Grados Celsius (°C)":
                return valor;
            case "Fahrenheit (°F)":
                return (valor - 32.0) * 5.0 / 9.0;
            case "Kelvin (K)":
                return valor - 273.15;
            case "Rankine (°R)":
                return (valor - 491.67) * 5.0 / 9.0;
            default:

                return valor;
        }
    }


    public double convertir(double valor, String unidadOrigen, String unidadDestino) {

        double celsius = getCelsiusFromUnit(valor, unidadOrigen);


        switch (unidadDestino) {
            case "Grados Celsius (°C)":
                return celsius;
            case "Fahrenheit (°F)":
                return (celsius * 9.0 / 5.0) + 32.0;  // °C a °F
            case "Kelvin (K)":
                return celsius + 273.15;  // °C a K
            case "Rankine (°R)":
                return (celsius * 9.0 / 5.0) + 491.67;  // °C a °R
            default:

                return celsius;
        }
    }







}


