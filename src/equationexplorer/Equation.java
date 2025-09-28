/*
 * The MIT License
 *
 * Copyright 2020 gfoster.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */

package equationexplorer;


import java.text.DecimalFormat;
import javafx.scene.text.Text;
import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;
import javafx.scene.canvas.GraphicsContext;

/**
 *
 * @author gfoster
 */
public class Equation {
    FXML_EquExp_Controller controller;
    Canvas canvas;
    GraphicsContext gc;
    
    public Equation(FXML_EquExp_Controller thisController, Canvas thisCanvas){
        controller = thisController;
        canvas = thisCanvas;
        gc = canvas.getGraphicsContext2D();
    }

    protected void drawGrid(){
        gc.clearRect(0, 0,
                    canvas.getHeight(),
                    canvas.getWidth());
        // Draw the Axis
        gc.setLineWidth(1);
        gc.setStroke(Color.rgb(64,64,64));
        gc.strokeLine(250, 0, 250, 500);
        gc.strokeLine(0, 250, 500, 250);
        // Draw dots on the plane
        gc.setLineWidth(0.5);
        gc.setStroke(Color.rgb(192,192,192));
        for (int x = 10; x<500; x+=10){
            for (int y = 10; y<500; y+=10){
                gc.strokeOval(x, y, 0.5, 0.5);
            }
        }
        // Draw the minor axis
        gc.setStroke(Color.rgb(128,128,128));
        DecimalFormat df = new DecimalFormat("#");
        for (int x = 0; x<=500; x+=50){
            gc.setStroke(Color.rgb(128,128,128));
            gc.strokeLine(x, 0, x, 500);
            int xCoord = x;
            if (inverseTransformX(x) > 0){
                xCoord -= 10;
            }
            if (inverseTransformX(x) != 0){
                gc.setStroke(Color.rgb(147, 81, 22));
                gc.strokeLine(x, 250, x, 255);
                gc.setFill(Color.rgb(147, 81, 22));
                gc.fillText(df.format(inverseTransformX(x)), xCoord, 265);
            }
        }
        for (int y = 0; y<=500; y+=50){
            gc.setStroke(Color.rgb(128,128,128));
            gc.strokeLine(0, y, 500, y);
            int yCoord = y;
            if (inverseTransformY(y) > 0){
                yCoord += 10;
            }
            if (inverseTransformY(y) != 0){
                gc.setStroke(Color.rgb(147, 81, 22));
                gc.strokeLine(245, y, 250, y);
                gc.setFill(Color.rgb(147, 81, 22));
                gc.fillText(df.format(inverseTransformY(y)), 230, yCoord);
            }
        }
        // Draw the origin
        gc.setStroke(Color.rgb(128,128,128));
        gc.strokeOval(245,245,10,10);
    }

    protected void drawPoint(double x, double y, boolean showLabel){
        gc.strokeOval(transformX(x)-2,transformY(y)-2,4,4);
        if (showLabel){
            DecimalFormat df = new DecimalFormat("#.##");
            String coord = "(" + df.format(x)  + ", " + df.format(y) + ")";
            double yCoord = transformY(y)+12;
            // If the label is on the x-axis (and not on the origin) then 
            // draw the label above the axis, so it doesn't clash with the axis labels
            if (y == 0 && x != 0){
                yCoord = 246;
            }
            gc.setFill(Color.rgb(147, 81, 22));
            gc.fillText(coord, transformX(x)+8,yCoord);
        }
    }
    
    protected void drawTextWithBackground(String text
                                         ,double x
                                         ,double y
                                         ,Color background
                                         ,Color foreground
                                         ){
        // Find the height and width of the text
        final Text temptext = new Text(text);
        final double width = temptext.getLayoutBounds().getWidth();
        final double height = temptext.getLayoutBounds().getHeight();

        gc.setFill(background);
        gc.fillRect(x-2, y-height+3, width+4, height);
        gc.setFill(foreground);
        gc.fillText(text, x, y);

    }
    protected double transformX(double x){
        return 250 + 50*x;
    }
    protected double transformY(double y){
        return 250 - 50*y;
    }
    protected double inverseTransformX(double x){
        return (x - 250) / 50;
    }
    protected double inverseTransformY(double y){
        return (250 - y) / 50;
    }

} // end of class Equation
