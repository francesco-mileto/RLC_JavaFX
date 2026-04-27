package com.mycompany.circuitorlc2;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) { 
        Resistenza r = new Resistenza();
        Induttanza l = new Induttanza();
        Capacità c = new Capacità();
        Generatore v = new Generatore();
        
        Circuito cir = new Circuito();
               
        NumberAxis x = new NumberAxis();
        NumberAxis y = new NumberAxis();
        
        x.setLabel("Frequenza");
        y.setLabel("Corrente");
        LineChart grafico = new LineChart(x, y);
        
        Label lblR = new Label("Resistenza");
        Label lblL = new Label("Induttanza");
        Label lblC = new Label("Capacità");
        Label lblF = new Label("Frequenza");
        Label lblT = new Label("Tensione");
        Label lblI = new Label("Corrente");
        Label lblFr = new Label("Frequenza di risonanza");
        
        TextField txtR = new TextField("");
        TextField txtL = new TextField("");
        TextField txtC = new TextField("");
        TextField txtF = new TextField("");
        TextField txtT = new TextField("");
        TextField txtI = new TextField("");
        TextField txtFr = new TextField("");
        
        Button btnCalcola = new Button("Invio");
        Button btnCanc = new Button("Cancella");
        
        btnCalcola.setOnAction((ActionEvent event)->{
            if (txtR.getText().equals("")){
                r.valore = 0;
            } else{
                r.valore = Double.parseDouble(txtR.getText());
            }
            
            if (txtL.getText().equals("")){
                l.valore = 0;
            } else{
                l.valore = Double.parseDouble(txtL.getText());
            }
            
            if(txtC.getText().equals("")){
                c.valore = 0;
            } else{
                c.valore = Double.parseDouble(txtC.getText());
            }
            
            if(txtF.getText().equals("")){
                v.frequenza = 0;
            } else{
                v.frequenza = Double.parseDouble(txtF.getText());
            }
            
            if(txtT.getText().equals("")){
                v.valore = 0;
            }else{
                v.valore = Double.parseDouble(txtT.getText());
            }
            
            cir.r = r;
            cir.l = l;
            cir.c = c;
            cir.v = v;
            
            double i = cir.calcolaCorr(r, l, c,v);
            double f = cir.calcolaFris(l, c);
            
            txtI.setText(String.valueOf(i));
            txtFr.setText(String.valueOf(f));
            
            Grafico(grafico, cir);
        });
        
        btnCanc.setOnAction((ActionEvent event) ->{
            txtR.setText("");
            txtL.setText("");
            txtC.setText("");
            txtF.setText("");
            txtT.setText("");
            txtI.setText("");
            txtFr.setText("");
            grafico.getData().clear();
            
        });
        
        HBox root = new HBox();
        GridPane node1 = new GridPane();
        HBox node2 = new HBox();
        HBox node3 = new HBox();
        HBox node4 = new HBox();
        HBox node5 = new HBox();
        HBox node6 = new HBox();
        HBox node7 = new HBox();
        HBox node8 = new HBox();
        HBox node9 = new HBox();
        VBox node10 = new VBox();
        
        node2.getChildren().addAll(lblR, txtR);
        node3.getChildren().addAll(lblL, txtL);
        node4.getChildren().addAll(lblC, txtC);
        node5.getChildren().addAll(lblF, txtF);
        node6.getChildren().addAll(lblT, txtT);
        node7.getChildren().addAll(btnCalcola, btnCanc);
        node8.getChildren().addAll(lblFr, txtFr);
        node9.getChildren().addAll(lblI, txtI);
        
        node9.setSpacing(74);
        node4.setSpacing(11);
        node6.setSpacing(8);
        
        node1.add(node2, 0, 0, 1, 1);
        node1.add(node3, 0, 1, 1, 1);
        node1.add(node4, 0, 2, 1, 1);
        node1.add(node5, 0, 3, 1, 1);
        node1.add(node6, 0, 4, 1, 1);
        node1.add(node7, 0, 7, 1, 1);
        node1.add(node8, 0, 5, 1, 1);
        node1.add(node9, 0, 6, 1, 1);
        node1.setVgap(10);
        
        node10.getChildren().addAll(grafico);
        
        node7.setSpacing(7);
        node7.setAlignment(Pos.CENTER);
        
        root.getChildren().addAll(node1, node10);
        
        
        //Crea la scena
        Scene scene = new Scene(root, 900, 400);
        
        stage.setTitle("Circuito RLC");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    public void Grafico(LineChart grafico, Circuito cir){
                
        XYChart.Series serie1 = new XYChart.Series();
        serie1.setName("Curva di Risonanza");
        
        double F [] = new double[4000];
        double I [] = new double[4000];
         
        double xc, xl, pg;
        double a = 0.01;
        pg = Math.PI;
        
        for (int i=0; i<=3999; i++){
           F[i] = a;
           
           xl = (2 * pg * F[i] * cir.l.valore);
           xc = 1/ (2 * pg * F[i] * cir.c.valore);
           
           I[i] = cir.v.valore/ (Math.sqrt((cir.r.valore * cir.r.valore)+ ((xl-xc) * (xl-xc))));
           serie1.getData().add(new XYChart.Data(F[i], I[i]));
           a = a + 0.02;
       }
       
       grafico.getData().clear();
       grafico.getData().add(serie1);
    }
}