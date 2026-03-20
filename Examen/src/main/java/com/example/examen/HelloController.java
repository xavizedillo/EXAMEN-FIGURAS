package com.example.examen;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Rectangle;

public class HelloController {


    @FXML
    private TextField onTextRadio;

    @FXML
    private TextField onTextAltura;

    @FXML
    private TextField onTextBase;

    @FXML
    private TextField onTextLado;

    @FXML
    private Label lblResultado;

    @FXML
    private Circle circulo1;

    @FXML
    protected void onMostrarCirculo(){



            circulo1.setVisible(true);


    }

    @FXML
    protected void onMostrarRectangulo(){

            Rectangle rectangulo = new Rectangle();

            rectangulo.setVisible(true);
    }

    @FXML
    protected void onMostrarCuadrado(){

        Rectangle rectangulo2 = new Rectangle();

        rectangulo2.setVisible(true);
    }

    @FXML
    protected void onAreaCirculo(){



        final double PI = 3.1416;
        Double radio = Double.parseDouble(onTextRadio.getText());

        Double resultado = PI * radio;



        lblResultado.setText("El resultado es: " + resultado);



    }

    @FXML
    protected void onAreaRectangulo(){

        Double base = Double.parseDouble(onTextBase.getText());
        Double altura = Double.parseDouble(onTextAltura.getText());

        Double resultado = base * altura;

        lblResultado.setText("El resultado es: " + resultado);

    }

    @FXML
    protected void onAreaCuadrado(){

        Double lado = Double.parseDouble(onTextLado.getText());

        Double resultado = lado * lado;

        lblResultado.setText("El resultado es: " + resultado);

    }



}
