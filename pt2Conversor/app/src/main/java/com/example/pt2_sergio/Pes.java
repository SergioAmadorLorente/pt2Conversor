package com.example.pt2_sergio;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Pes extends AppCompatActivity {


    private EditText ingreseNumero;
    private Button btnConvertir;

    private Button btnAtras;
    private RadioButton radioButtonKilogram, radioButtonLliura, radioButtonUnca, radioButtonStone;
    private TextView textViewRespuesta, labelResultado, textViewLabelCantidad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pes);


        ingreseNumero = findViewById(R.id.ingreseNumero);
        btnConvertir = findViewById(R.id.btnConvertir);
        btnAtras = findViewById(R.id.buttonAtras);

        radioButtonKilogram = findViewById(R.id.radioButtonKilogram);
        radioButtonLliura = findViewById(R.id.radioButtonLliura);
        radioButtonUnca = findViewById(R.id.radioButtonUnca);
        radioButtonStone = findViewById(R.id.radioButtonStone);


        textViewRespuesta = findViewById(R.id.textViewRespuesta);
        labelResultado = findViewById(R.id.LabelResultado);
        textViewLabelCantidad = findViewById(R.id.textViewLabelCantidad);

        //ahora que me doy cuenta no es necesario ninguna variable solo lo del dentro del metodo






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
                Intent intent = new Intent(Pes.this, MainActivity.class);
                startActivity(intent);
            }
        });


    }

    private double getKgPerUnit(String unidad) {
        switch (unidad) {
            case "Kilogram (Kg)":
                return 1.0;
            case "Lliura (lb)":
                return 0.453592;
            case "Unca (oz)":
                return 0.0283495;
            case "Stone (st)":
                return 6.35029;
            default:
                return 1.0;
        }
    }

    public double convertir(double valor, String unidadOrigen, String unidadDestino) {

        double kg = valor * getKgPerUnit(unidadOrigen);

        return kg / getKgPerUnit(unidadDestino);
    }
}
