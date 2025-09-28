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
import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;


/**
 *
 * @author gfoster
 */
public class Sine extends Equation{

    public Sine(FXML_EquExp_Controller thisController, Canvas thisCanvas){
        super(thisController, thisCanvas);
    }
    
    public void draw(double a, double b, double c, double d, boolean main){
        gc.setLineWidth(0.5);
        Color pointColour;
        final double lineWidth = 0.001;
        if (main){
            pointColour = Color.rgb(0,0,192);
        } else {
            pointColour = Color.rgb(192,192,192);
        }

        if (main && controller.show_SE_Area()){
            Color lineColourPositive;
            Color lineColourNegative;
            if (controller.colour_SE_Area()){
                lineColourPositive = Color.rgb(192, 192, 255, 0.25);
                lineColourNegative = Color.rgb(255, 192, 192, 0.25);
            } else {
                lineColourPositive = Color.rgb(192, 192, 192, 0.25);
                lineColourNegative = Color.rgb(192, 192, 192, 0.25);
            }
            for (double x = -5; x <= 5; x+= lineWidth){
                double y = a * Math.sin(b * (x - c)) + d;
                if (y >= 0){
                    gc.setStroke(lineColourPositive);
                } else {
                    gc.setStroke(lineColourNegative);
                }
                gc.strokeLine(transformX(x),transformY(y), transformX(x),250);
            }// end of loop through each point and draw a line to the axis
        }// end of if showArea
        gc.setStroke(pointColour);
        for (double x = -5; x <= 5; x+= lineWidth){
            double y = a * Math.sin(b * (x - c)) + d;
            gc.strokeOval(transformX(x),transformY(y),1,1);
        }
        if (main){
            drawTrigPoints(a, b, c, d);
            drawEquation(a, b, c, d);
        }
    } // end of method draw 

    private void drawTrigPoints(double a, double b, double c, double d){
        boolean showLabel = controller.show_SE_Labels();
        gc.setLineWidth(2);
        gc.setStroke(Color.rgb(192,0,0));
        // Plot the y-intercept
        double yCoord = a*Math.sin(-c*b)+d;
        drawPoint(0,yCoord, showLabel);
        // Plot all of the x-intercepts, max
        double x_arcsin = Math.asin(-d/a);
        if (b == 0)
        return;
        double maxCoord = c+Math.PI/(2*b);
        double minCoord = c-Math.PI/(2*b);
        double xCoord = c + x_arcsin/b;
        if (xCoord == -0) xCoord = 0; // needed because negative zero exists with doubles
        double xGap = maxCoord - xCoord;
        if (Math.abs(-d/a)<=1){
            drawPoint(xCoord,0, showLabel);
            drawPoint(xCoord+2*xGap,0, showLabel);
        }
        drawPoint(maxCoord,a+d, showLabel);
        drawPoint(minCoord,-a+d, showLabel);
        final double period = Math.abs(2*Math.PI/b);
        while (minCoord < 10){
            if (Math.abs(-d/a)<=1){
                xCoord += period;
                drawPoint(xCoord,0, showLabel);
                drawPoint(xCoord+2*xGap,0, showLabel);
            }
            maxCoord += period;
            drawPoint(maxCoord,a+d, showLabel);

            minCoord += period;
            drawPoint(minCoord,-a+d, showLabel);
        }
        xCoord = c + x_arcsin/b;
        maxCoord = c + Math.PI/(2*b);
        minCoord = c - Math.PI/(2*b);
        while (minCoord > -10){
            if (Math.abs(-d/a)<=1){
                xCoord -= period;
                drawPoint(xCoord,0, showLabel);
                drawPoint(xCoord+2*xGap,0, showLabel);
            }
            maxCoord -= period;
            drawPoint(maxCoord,a+d, showLabel);

            minCoord -= period;
            drawPoint(minCoord,-a+d, showLabel);
        }
    } // end of method drawTrigPoints

    
    private void drawEquation(double a, double b, double c, double d){
        String equation;
        equation = getGeneralForm(a, b, c, d);
        controller.getHTML_SE_Equation().getEngine().loadContent("<p style=\"color:blue;font-size:10px;\">"+equation+"</p>");
    }
    
    
    private String getGeneralForm(double a, double b, double c, double d){
        String equation  = "y = ";
        DecimalFormat df = new DecimalFormat("#.##");
        DecimalFormat dfs = new DecimalFormat("+ #.##; - #.##");
        if(a == 0 || b ==0){
            equation += df.format(d);
        }else{
            if(a == -1){
                equation += "-";
            }else if(a != 1){
                equation += df.format(a);
            }
            if(b == -1){
                equation += "sin(-";
                if(c == 0){
                    equation += "x)";
                }else if(c/Math.PI == 1){
                    equation += "( x-π))";
                }else if(c/Math.PI == -1){
                    equation += "(x+π))";
                }else{
                    equation += "(x " + dfs.format(-1*c/Math.PI) + "π))";
                } 
                if(d != 0){
                    equation += dfs.format(d);
                }
            }else if (b == 1){
                equation += "sin(" ;
                if(c == 0){
                    equation += "x)";
                }else if(c/Math.PI == 1){
                    equation += "x-π)";
                }else if(c/Math.PI == -1){
                    equation += "x+π)";
                }else{
                    equation += "(x " + dfs.format(-1*c/Math.PI) + "π))";
                } 
                if(d != 0){
                    equation += dfs.format(d);
                }
            }else{
                equation += "sin(" + df.format(b);
                if(c == 0){
                    equation += "x)";
                }else if(c/Math.PI == 1){
                    equation += "(x-π))";
                }else if(c/Math.PI == -1){
                    equation += "(x+π))";
                }else{
                    equation += "(x " + dfs.format(-1*c/Math.PI) + "π))";
                } 
                if(d != 0){
                    equation += dfs.format(d);
                }
            }

        }
        return equation;
    }

} // end of class Sine
