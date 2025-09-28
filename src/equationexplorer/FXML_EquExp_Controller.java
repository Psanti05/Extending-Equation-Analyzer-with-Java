/*
 * The MIT License
 *
 * Copyright 2020 Graeme.
 *
 * Permission is hereby granted, free of charge, to any person obtaining PE_a copy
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
 *
 * Icons made by https://info.streamlineicons.com/
 */
package equationexplorer;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Accordion;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.TitledPane;
import javafx.scene.web.WebView;

/**
 *
 * @author Graeme
 */
public class FXML_EquExp_Controller implements Initializable {
    
    @FXML private Accordion parent;
    @FXML private TitledPane Parabola;
    @FXML private WebView html_SE_Equation;
    @FXML private Canvas SE_canvas;
    @FXML private RadioButton rb_SE_HideLabels;
    @FXML private RadioButton rb_SE_ShowOriginal;
    @FXML private RadioButton rb_SE_ShowArea;
    @FXML private RadioButton rb_SE_colourArea;
    
    @FXML public void SE_home(){
        SE_a = 1;
        SE_b = 1;
        SE_c = 0;
        SE_d = 0;
        SE_redraw();
    }
    @FXML public void SE_moveUp(){
        SE_d += 1;
        SE_redraw();
    }
    @FXML public void SE_moveRight(){
        SE_c += Math.PI/8;
        SE_redraw();
    }
    @FXML public void SE_moveDown(){
        SE_d -= 1;
        SE_redraw();
    }
    @FXML public void SE_moveLeft(){
        SE_c -= Math.PI/8;
        SE_redraw();
    }
    @FXML public void SE_amplitude_expand(){
        SE_a += 0.5;
        SE_redraw();
    }
    @FXML public void SE_amplitude_shrink(){
        SE_a -= 0.5;
        SE_redraw();
    }
    @FXML public void SE_expand(){
        SE_b -= 1;
        SE_redraw();
    }
    @FXML public void SE_shrink(){
        SE_b += 1;
        SE_redraw();
    }
    @FXML public void SE_redraw(){
        se.drawGrid();
        drawSine();
    }
    
    @FXML public void SE_Area(){
        rb_SE_colourArea.setDisable(!show_SE_Area());
        SE_redraw();
    }
    
    @FXML public void SE_ColourArea(){
        SE_redraw();
    }
    
    public boolean show_SE_Labels(){
        return !rb_SE_HideLabels.isSelected();
    }
    
    public boolean show_SE_Area(){
        return rb_SE_ShowArea.isSelected();
    }
    
    public boolean colour_SE_Area(){
        return rb_SE_colourArea.isSelected();
    }

    public WebView getHTML_SE_Equation(){
        return html_SE_Equation;
    }

    @FXML private WebView html_PE_Equation;
    @FXML private Canvas PE_canvas;
    @FXML private RadioButton rb_PE_GeneralForm;
    @FXML private RadioButton rb_PE_HideLabels;
    @FXML private RadioButton rb_PE_ShowOriginal;
    @FXML private RadioButton rb_PE_ShowArea;
    @FXML private RadioButton rb_PE_ColourArea;
    @FXML private Slider sl_PE_Point;
    
    @FXML public void PE_home(){
        PE_h = 0;
        PE_k = 0;
        PE_a = 1;
        PE_redraw();
    }
    @FXML public void PE_moveUp(){
        PE_k++;
        PE_redraw();
    }
    @FXML public void PE_moveRight(){
        PE_h++;
        PE_redraw();
    }
    @FXML public void PE_moveDown(){
        PE_k--;
        PE_redraw();
    }
    @FXML public void PE_moveLeft(){
        PE_h--;
        PE_redraw();
    }
    @FXML public void PE_expand(){
        PE_a-= 0.25;
        PE_redraw();
    }
    @FXML public void PE_shrink(){
        PE_a+= 0.25;
        PE_redraw();
    }
    @FXML public void PE_Area(){
        rb_PE_ColourArea.setDisable(!show_PE_Area());
        PE_redraw();
    }
    @FXML public void PE_ColourArea(){
        PE_redraw();
    }
    @FXML public void PE_redraw(){
        pe.drawGrid();
        drawParabola();
    }
    
    double PE_a = 1;
    double PE_h = 0;
    double PE_k = 0;
    
    double SE_a = 1;
    double SE_b = 1;
    double SE_c = 0;
    double SE_d = 0;
    Parabola pe;
    Sine se;
    
    public boolean show_PE_Labels(){
        return !rb_PE_HideLabels.isSelected();
    }
    public boolean is_PE_generalForm(){
        return rb_PE_GeneralForm.isSelected();
    }
    public boolean show_PE_Area(){
        return rb_PE_ShowArea.isSelected();
    }
    public boolean colour_Area(){
        return rb_PE_ColourArea.isSelected();
    }

    public WebView getHTML_PE_Equation(){
        return html_PE_Equation;
    }
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        parent.setExpandedPane(Parabola);
        pe = new Parabola(this, PE_canvas);
        // add listeners to the slider
        sl_PE_Point.valueProperty().addListener(
                (observable, oldvalue, newvalue)
                -> {
            PE_redraw();
        });
        pe.drawGrid();
        pe.draw(PE_a, PE_h, PE_k, true);
        
        se = new Sine(this, SE_canvas);
            SE_redraw();
    }
    
    
    private void drawParabola(){
        if (rb_PE_ShowOriginal.isSelected()){
            pe.draw(1, 0, 0, false);
        }
        pe.draw(PE_a, PE_h, PE_k, true);
        pe.displayPoint(sl_PE_Point.getValue(), PE_a, PE_h, PE_k);
    }

    private void drawSine(){
        if (rb_SE_ShowOriginal.isSelected()){
            se.draw(1, 1, 0, 0, false);
        }
        se.draw(SE_a, SE_b, SE_c,SE_d, true);
        
    } 
     
} // end of class FXML_EquExp_Controller
