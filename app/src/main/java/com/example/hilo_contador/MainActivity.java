package com.example.hilo_contador;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btnHilo;
    Button btn_hilo2;
    TextView tvTextoEjemplo, tvHiloAuxiliar;
    ImageView imageterraneitor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //Llamar Pantalla
        setContentView(R.layout.activity_main);
        //Llamar XML con Java
        btnHilo = findViewById(R.id.buttonHilo);
        btn_hilo2 = findViewById(R.id.btn_hilo2);
        imageterraneitor = findViewById(R.id.imageTerranitro);
        tvTextoEjemplo = findViewById(R.id.tvTextoEjemplo);
        tvHiloAuxiliar = findViewById(R.id.tvHiloAuxiliar);

        btnHilo.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                     for(int i = 10; i>=0; i--){
                         int dec = i;
                         runOnUiThread(new Runnable() {
                             @Override
                             public void run() {
                                 tvTextoEjemplo.setText("Contador:" + dec);
                             }
                         });
                         try {
                             Thread.sleep(1000);
                         } catch (InterruptedException e) {
                             e.printStackTrace();
                         }
                     }
                     runOnUiThread(new Runnable() {
                         @Override
                         public void run() {
                             tvTextoEjemplo.setText("Finalizado");
                         }
                     });
                    }
                });
                thread.start();
            }

        });
        btn_hilo2.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {

                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        //imagen principal
                        final int imagenOriginal = R.drawable.terraneitor;

                        for (int i = 5; i >= 0; i--) {
                            int dec = i;
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    tvTextoEjemplo.setText("Cambiando imagen:" + dec);
                                }
                            });
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                tvTextoEjemplo.setText("Imagen cambiada");
                                imageterraneitor.setImageResource(R.drawable.goku);
                            }
                        });
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }

                        runOnUiThread(new Runnable(){
                            @Override
                            public void run(){
                                tvHiloAuxiliar.setText("Finalizado");
                                imageterraneitor.setImageResource(imagenOriginal);
                            }
                        });
                    }
                });
                thread.start();
            }
        });
    }
}