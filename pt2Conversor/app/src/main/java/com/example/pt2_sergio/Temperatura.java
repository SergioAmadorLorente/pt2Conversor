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

public class Temperatura extends AppCompatActivity {


    private EditText ingreseNumero;
    private Button btnConvertir;

    private Button btnAtras;
    private RadioButton radioButtonKilometro, radioButtonMilla, radioButtonYarda, radioButtonPulgada;
    private TextView textViewRespuesta, labelResultado, textViewLabelCantidad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temperatura);

        // Enlazando los elementos usando findViewById
        ingreseNumero = findViewById(R.id.ingreseNumero);
        btnConvertir = findViewById(R.id.btnConvertir);
        btnAtras = findViewById(R.id.buttonAtras);


        radioButtonKilometro = findViewById(R.id.radioButtonKilometro);
        radioButtonMilla = findViewById(R.id.radioButtonMilla);
        radioButtonYarda = findViewById(R.id.radioButtonYarda);
        radioButtonPulgada = findViewById(R.id.radioButtonPulgada);


        textViewRespuesta = findViewById(R.id.textViewRespuesta);
        labelResultado = findViewById(R.id.LabelResultado);
        textViewLabelCantidad = findViewById(R.id.textViewLabelCantidad);

        //hacer el listener y el onclick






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



                //primero tengo que mirar quw o convierta km a km o dara creasheo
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
                Intent intent = new Intent(Temperatura.this, MainActivity.class);
                startActivity(intent);
            }
        });


    }


    private double getKmPerUnit(String unidad) {
        switch (unidad) {
            case "Kilómetro (km)":
                return 1.0;
            case "Milla (mi)":
                return 1.60934;
            case "Yarda (yd)":
                return 0.0009144;
            case "Pulgada (in)":
                return 0.0000254;
            default:

                return 1.0;
        }
    }

    // Usa km como base
    public double convertir(double valor, String unidadOrigen, String unidadDestino) {

        double km = valor * getKmPerUnit(unidadOrigen);

        return km / getKmPerUnit(unidadDestino);
    }


}
