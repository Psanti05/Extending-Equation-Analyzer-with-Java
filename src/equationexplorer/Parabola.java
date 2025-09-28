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
public class Parabola extends Equation{

    public Parabola(FXML_EquExp_Controller thisController, Canvas thisCanvas){
        super(thisController, thisCanvas);
    }
    
    public void displayPoint(double x, double a, double h, double k){
        gc.setLineWidth(3);
        gc.setStroke(Color.rgb(192,128,0));
        double y = a*(x-h)*(x-h)+k;
        drawPoint(x, y, true);
    }
    
    public void draw(double a, double h, double k, boolean main){
        gc.setLineWidth(0.5);
        Color pointColour;
        final double lineWidth = 0.001;
        if (main){
            pointColour = Color.rgb(0,0,192);
        } else {
            pointColour = Color.rgb(192,192,192);
        }
        if (main && controller.show_PE_Area()){
            Color lineColourPositive;
            Color lineColourNegative;
            if (controller.colour_Area()){
                lineColourPositive = Color.rgb(192,192, 255, 0.25);
                lineColourNegative = Color.rgb(255, 192,192, 0.25);            
            } else {
                lineColourPositive = Color.rgb(192, 192, 192, 0.25);
                lineColourNegative = Color.rgb(192, 192, 192, 0.25);
            }
            gc.setStroke(lineColourPositive);
            double [] area = {0.0, 0.0, 0.0};
            int aIndex = 0;
            double prevY = a*(-5-h)*(-5-h) + k;
            for (double x = -5; x <= 5; x+= lineWidth){
                double y = a*(x-h)*(x-h) + k;
                // If the sign has changed then move to the next index of area
                if (y * prevY < 0){
                    aIndex ++;
                }
                prevY = y;
                area[aIndex] += y;
                if (y >= 0){
                    gc.setStroke(lineColourPositive);
                } else {
                    gc.setStroke(lineColourNegative);
                }
                gc.strokeLine(transformX(x),transformY(y), transformX(x),250);
            } // end of loop through each point and draw a line to the axis
            DecimalFormat df = new DecimalFormat("#.##");
            double totalArea = 0;
            for (int cnt = 0; cnt <= aIndex; cnt++){
                totalArea += Math.abs(area[cnt]);
                String areatext = "Area = " + df.format(area[cnt]*lineWidth);
                int yCoord = 230;
                if (area[cnt] <= 0){
                    yCoord = 275;
                }
                switch (cnt) {
                    case 0:
                        drawTextWithBackground(areatext, 10, yCoord, Color.rgb(255, 255, 255, 0.25), Color.rgb(0, 0, 0));
                        break;
                    case 1:
                        drawTextWithBackground(areatext, transformX(h) - 35, yCoord, Color.rgb(255, 255, 255, 0.25), Color.rgb(0, 0, 0));
                        break;
                    default:
                        drawTextWithBackground(areatext, 420, yCoord, Color.rgb(255, 255, 255, 0.25), Color.rgb(0, 0, 0));
                        break;
                }
            } // end of loop through each area
            drawTextWithBackground("Total Area = " + df.format(totalArea*lineWidth)
                                  ,20
                                  ,20
                                  ,Color.rgb(255, 255, 255, 0.25)
                                  ,Color.rgb(0, 0, 0)
                                  );
        } // end of if showArea
        gc.setStroke(pointColour);
        for (double x = -5; x <= 5; x+= lineWidth){
            double y = a*(x-h)*(x-h) + k;
            gc.strokeOval(transformX(x),transformY(y),1,1);
        }
        if (main){
            drawParabolaPoints(a, h, k);
            drawEquation(a, (int)h, (int)k);
        }
    }
    
    private void drawParabolaPoints(double a, double h, double k){
        boolean showLabel = controller.show_PE_Labels();
        gc.setLineWidth(2);
        gc.setStroke(Color.rgb(192,0,0));
        // Plot the y-intercept
        double yCoord = k+a*h*h;
        drawPoint(0,yCoord, showLabel);
        if (a != 0){
            // Plot the vertex
            drawPoint(h,k, showLabel);
            double det = (k*-1)/a;
            if (det >= 0){
                // Plot the roots
                drawPoint(h-Math.sqrt(det),0, showLabel);
                drawPoint(h+Math.sqrt(det),0, showLabel);
            }
        }
    }

    
    private void drawEquation(double a, int h, int k){
        String equation;
        if (controller.is_PE_generalForm()){
            equation = getGeneralForm(a,h,k);
        } else {
            equation = getVertexForm(a,h,k);
        }
        controller.getHTML_PE_Equation().getEngine().loadContent("<p style=\"color:blue;font-size:10px;\">"+equation+"</p>");   
    }

       
    private String getVertexForm(double a, double h, double k){
        String equation  = "y = ";
        DecimalFormat df = new DecimalFormat("#.##");
        DecimalFormat dfs = new DecimalFormat("+ #.##; - #.##");
        if (a == 0){
            equation += dfs.format(k);
        } else {
            if (a == -1){
                equation += "-"; 
            } else if (a != 1){
                equation += df.format(a);
            }
            if (h == 0){
                equation += "x<sup>2</sup>";
            } else {
                equation += "(x " + dfs.format(-1*h) + ")<sup>2</sup>";
            }
            if (k != 0){
                equation += " " + dfs.format(k); 
            }
        }
        return equation;
    }
    
    private String getGeneralForm(double a, double h, double k){
        String equation  = "y = ";
        DecimalFormat df = new DecimalFormat("#.##");
        DecimalFormat dfs = new DecimalFormat("+ #.##; - #.##");
        double b = -2 * a * h;
        double c = a * h * h + k;
        if (a == 1){
            equation += "x<sup>2</sup>"; 
        } else if (a == -1){
            equation += "-x<sup>2</sup>"; 
        } else if (a != 0){
            equation += df.format(a) + "x<sup>2</sup>"; 
        }
        if (b == 1){
            equation += " + x";
        } else if (b == -1){
            equation += " - x";
        } else if (b != 0){
            equation += " " + dfs.format(b) + "x"; 
        }
        if (c != 0){
            equation += " " + dfs.format(c); 
        }
        return equation;
    }
} // end of class Parabola