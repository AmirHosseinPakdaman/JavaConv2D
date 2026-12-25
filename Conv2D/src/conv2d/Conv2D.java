package conv2d;

import javax.swing.JDialog;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import java.awt.image.BufferedImage;
import java.awt.Color;

public class Conv2D
{

    public static void main(String[] args)
    {
        //boxFilter("C:\\Users\\AmirHossein\\Desktop\\1p.png",25);
        //verticalSobelFilter("C:\\Users\\AmirHossein\\Desktop\\4p.png");
        //horizontalSobelFilter("C:\\Users\\AmirHossein\\Desktop\\4p.png");
        //horizontalSobelFilter1("C:\\Users\\AmirHossein\\Desktop\\4p.png");
        //deltaFilter("C:\\Users\\AmirHossein\\Desktop\\2p.png");
        //shiftDeltaFilter("C:\\Users\\AmirHossein\\Desktop\\2p.png");
        gaussianFilter("C:\\Users\\AmirHossein\\Desktop\\1p.png",25,5);
    }
    
    public static double[][] flipMatrix(double[][] f)
    {
        double[][] f2 = new double[f.length][f.length];
        for(int i = 0;i < f.length;i++)
        {
            for(int j = 0;j < f.length;j ++)
            {
                f2[j][i] = f[i][j];
            }
        }
        return f2;
    }
    
    public static int[][] grayConvolute(int[][] originalArray,double[][] filter)
    {
        double[][] flippedfilter = flipMatrix(filter);
        int extra_row_col = (flippedfilter.length / 2);
        
        
        
        int[][] beforeFilterArray = new int[getGrayMatrixWidth(originalArray) + (extra_row_col * 2)][getGrayMatrixHeight(originalArray) + (extra_row_col * 2)];
        for(int i = 0; i < getGrayMatrixWidth(beforeFilterArray);i++)
            for(int j = 0;j < getGrayMatrixHeight(beforeFilterArray);j++)
                beforeFilterArray[i][j] = 255;
        
        
        
        for(int i = 0; i < getGrayMatrixWidth(originalArray);i++)
            for(int j = 0;j < getGrayMatrixHeight(originalArray);j++)
                beforeFilterArray[i + extra_row_col][j + extra_row_col] = originalArray[i][j];
        
        
        
        int[][] afterFilterArray = new int[getGrayMatrixWidth(beforeFilterArray)][getGrayMatrixHeight(beforeFilterArray)];
        for(int m = extra_row_col;m < getGrayMatrixWidth(originalArray) + extra_row_col;m++)
        {
            for(int n = extra_row_col;n < getGrayMatrixHeight(originalArray) + extra_row_col;n++)
            {
                double pixel = 0;

                for(int k = -1 * extra_row_col;k < extra_row_col + 1;k++)
                {
                    for(int l = -1 * extra_row_col;l < extra_row_col + 1;l++)
                    {
                        pixel = pixel + (flippedfilter[k + extra_row_col][l + extra_row_col] * beforeFilterArray[m + k][n + l]);  
                    }
                }
                if(pixel < 0)
                    pixel = 0;
                if(pixel > 255)
                    pixel = 255;
                
                afterFilterArray[m][n] = (int)pixel;
            }
        }
        
        
        int[][] finalArray = new int[getGrayMatrixWidth(originalArray)][getGrayMatrixHeight(originalArray)];
        for(int i = 0; i < getGrayMatrixWidth(finalArray);i++)
            for(int j = 0;j < getGrayMatrixHeight(finalArray);j++)
                finalArray[i][j] = afterFilterArray[i + extra_row_col][j + extra_row_col];
        
                       
        return finalArray;
    }
    
    public static Color[][] colorConvolute(Color[][] originalArray,double[][] filter)
    {
        double[][] flippedfilter = flipMatrix(filter);
        int extra_row_col = (flippedfilter.length / 2);
        
        
        
        Color[][] beforeFilterArray = new Color[getColorMatrixWidth(originalArray) + (extra_row_col * 2)][getColorMatrixHeight(originalArray) + (extra_row_col * 2)];
        for(int i = 0; i < getColorMatrixWidth(beforeFilterArray);i++)
            for(int j = 0;j < getColorMatrixHeight(beforeFilterArray);j++)
                beforeFilterArray[i][j] = new Color(255,255,255);
        
        
        
        for(int i = 0; i < getColorMatrixWidth(originalArray);i++)
            for(int j = 0;j < getColorMatrixHeight(originalArray);j++)
                beforeFilterArray[i + extra_row_col][j + extra_row_col] = originalArray[i][j];
        
        
        
        Color[][] afterFilterArray = new Color[getColorMatrixWidth(beforeFilterArray)][getColorMatrixHeight(beforeFilterArray)];
        for(int m = extra_row_col;m < getColorMatrixWidth(originalArray) + extra_row_col;m++)
        {
            for(int n = extra_row_col;n < getColorMatrixHeight(originalArray) + extra_row_col;n++)
            {
                double red = 0;
                double green = 0;
                double blue = 0;
                for(int k = -1 * extra_row_col;k < extra_row_col + 1;k++)
                {
                    for(int l = -1 * extra_row_col;l < extra_row_col + 1;l++)
                    {
                        red = red + (flippedfilter[k + extra_row_col][l + extra_row_col] * beforeFilterArray[m + k][n + l].getRed());
                        green = green + (flippedfilter[k + extra_row_col][l + extra_row_col] * beforeFilterArray[m + k][n + l].getGreen());
                        blue = blue + (flippedfilter[k + extra_row_col][l + extra_row_col] * beforeFilterArray[m + k][n + l].getBlue());
                    }
                }
                if(red < 0)
                    red = 0;
                if(green < 0)
                    green = 0;
                if(blue < 0)
                    blue = 0;
                if(red > 255)
                    red = 255;
                if(green > 255)
                    green = 255;
                if(blue > 255)
                    blue = 255;
                afterFilterArray[m][n] = new Color((int)red,(int)green,(int)blue);
            }
        }
        
        
        Color[][] finalArray = new Color[getColorMatrixWidth(originalArray)][getColorMatrixHeight(originalArray)];
        for(int i = 0; i < getColorMatrixWidth(finalArray);i++)
            for(int j = 0;j < getColorMatrixHeight(finalArray);j++)
                finalArray[i][j] = afterFilterArray[i + extra_row_col][j + extra_row_col];
        
                       
        return finalArray;
    }
    
    public static int[][] loadGrayPictureData(String address)
    {
        BufferedImage image = null;
        
        try
        {
            image = ImageIO.read(new File(address));
        }
        catch(IOException e)
        {
            System.out.println("Error For Loading Picture!");
            return null;
        }
        
        int[][] imageColors = new int[image.getWidth()][image.getHeight()];
        for(int i = 0;i < image.getWidth();i++)
        {
            for(int j = 0;j < image.getHeight();j++)
            {
                int pixel = image.getRGB(i,j);
                imageColors[i][j] = new Color((byte)(pixel >>> 16) & 0xff,(byte)(pixel >>> 8) & 0xff,(byte)(pixel) & 0xff).getRed();
            }
        }

        return imageColors;
    }
    
    public static void displayGrayPicture(String title,int[][] data)
    {
        JDialog WINDOW = new JDialog();
        BufferedImage BEFORE_FILTER_IMAGE = new BufferedImage(getGrayMatrixWidth(data),getGrayMatrixHeight(data),BufferedImage.TYPE_INT_RGB);
        for(int i = 0;i < BEFORE_FILTER_IMAGE.getWidth();i++)
            for(int j = 0;j < BEFORE_FILTER_IMAGE.getHeight();j++)
            {
                Color c = new Color(data[i][j] & 0xff,data[i][j] & 0xff,data[i][j] & 0xff);
                BEFORE_FILTER_IMAGE.setRGB(i, j, c.getRGB());
            }
        WINDOW.add(new JLabel(new ImageIcon(BEFORE_FILTER_IMAGE)));
        
        WINDOW.setTitle(title);
        WINDOW.setSize(getGrayMatrixWidth(data) + 100,getGrayMatrixHeight(data) + 100);
        WINDOW.setLocationRelativeTo(null);
        WINDOW.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        WINDOW.setVisible(true);
    }
    
    public static int getGrayMatrixWidth(int[][] matrix)
    {
        return matrix.length;
    }
    
    public static int getGrayMatrixHeight(int[][] matrix)
    {
        return matrix[0].length;
    }
    
    public static Color[][] loadColorPictureData(String address)
    {
        BufferedImage image = null;
        
        try
        {
            image = ImageIO.read(new File(address));
        }
        catch(IOException e)
        {
            System.out.println("Error For Loading Picture!");
            return null;
        }
        
        Color[][] imageColors = new Color[image.getWidth()][image.getHeight()];
        for(int i = 0;i < image.getWidth();i++)
        {
            for(int j = 0;j < image.getHeight();j++)
            {
                int pixel = image.getRGB(i,j);
                imageColors[i][j] = new Color((byte)(pixel >>> 16) & 0xff,(byte)(pixel >>> 8) & 0xff,(byte)(pixel) & 0xff);
            }
        }

        return imageColors;
    }
    
    public static void displayColorPicture(String title,Color[][] data)
    {
        JDialog BEFORE_FILTER_WINDOW = new JDialog();
        
        BufferedImage BEFORE_FILTER_IMAGE = new BufferedImage(getColorMatrixWidth(data),getColorMatrixHeight(data),BufferedImage.TYPE_INT_RGB);
        for(int i = 0;i < BEFORE_FILTER_IMAGE.getWidth();i++)
            for(int j = 0;j < BEFORE_FILTER_IMAGE.getHeight();j++)
                BEFORE_FILTER_IMAGE.setRGB(i, j, data[i][j].getRGB());

        BEFORE_FILTER_WINDOW.add(new JLabel(new ImageIcon(BEFORE_FILTER_IMAGE)));
        
        BEFORE_FILTER_WINDOW.setTitle(title);
        BEFORE_FILTER_WINDOW.setSize(getColorMatrixWidth(data) + 100,getColorMatrixHeight(data) + 100);
        BEFORE_FILTER_WINDOW.setLocationRelativeTo(null);
        BEFORE_FILTER_WINDOW.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        BEFORE_FILTER_WINDOW.setVisible(true);
     
    }
    
    public static int getColorMatrixWidth(Color[][] matrix)
    {
        return matrix.length;
    }
    
    public static int getColorMatrixHeight(Color[][] matrix)
    {
        return matrix[0].length;
    }
    
    public static void boxFilter(String Address,int filtersize)
    {
        Color[][] originalArray = loadColorPictureData(Address);
        
        double[][] filter = new double[filtersize][filtersize];
        for(int i = 0;i < filtersize;i++)
            for(int j  = 0;j < filtersize;j++)
                filter[i][j] = 1/(double)(filtersize * filtersize);
        
        
        Color[][] finalArray = colorConvolute(originalArray,filter);
        
        displayColorPicture("Image Before Box Filter",originalArray);
        displayColorPicture("Image After Box Filter",finalArray);
    }
    
    public static void horizontalSobelFilter(String Address)
    {
        Color[][] originalArray = loadColorPictureData(Address);
        
        double[][] filter = {{1,2,1},
                          {0,0,0},
                          {-1,-2,-1}};
        
        
        Color[][] finalArray = colorConvolute(originalArray,filter);
                
        displayColorPicture("Image Before Horizontal Sobel Filter",originalArray);
        displayColorPicture("Image After Horizontal Sobel Filter",finalArray);
    }
   
    public static void verticalSobelFilter(String Address)
    {
        Color[][] originalArray = loadColorPictureData(Address);
        
        double[][] filter = {{1,0,-1},
                          {2,0,-2},
                          {1,-0,-1}};
        
        Color[][] finalArray = colorConvolute(originalArray,filter);
        
        displayColorPicture("Image Before Vertical Sober Filter",originalArray);
        displayColorPicture("Image After Vertical Sobel Filter",finalArray);
    } 
   
    public static void deltaFilter(String Address)
    {
        Color[][] originalArray = loadColorPictureData(Address);
        
        double[][] filter = {{0,0,0},
                          {0,1,0},
                          {0,0,0}};
        
        Color[][] finalArray = colorConvolute(originalArray,filter);
                
        displayColorPicture("Image Before Delta Filter",originalArray);
        displayColorPicture("Image After Delta Filter",finalArray);
    }
    
    public static void shiftDeltaFilter(String Address)
    {
        Color[][] originalArray = loadColorPictureData(Address);
        
        double[][] filter = {{0,0,0},
                          {0,0,1},
                          {0,0,0}};
        
        Color[][] finalArray = colorConvolute(originalArray,filter);
                
        displayColorPicture("Image Before Delta Filter",originalArray);
        displayColorPicture("Image After Delta Filter",finalArray);
    }
    
    public static void gaussianFilter(String Address,int filtersize,int sigma)
    {
        Color[][] originalArray = loadColorPictureData(Address);
        
        /*double[][] filter = {
            {0.003 ,  0.013 ,  0.022 ,  0.013 ,  0.003},
            {0.013 ,  0.059 ,  0.097 ,  0.059 ,  0.013},
            {0.022 ,  0.097 ,  0.159 ,  0.097 ,  0.022},
            {0.013 ,  0.059 ,  0.097 ,  0.059 ,  0.013},
            {0.003 ,  0.013 ,  0.022 ,  0.013 ,  0.003}
        };*/

        int p = filtersize / 2;
        double[][] filter = new double[filtersize][filtersize]; 
        
        for(int i = -1 * p;i < p + 1;i++)
        {
            for(int j = -1 * p;j < p + 1;j++)
            {
                //double g = ((double)1 / 2 * Math.PI * Math.pow(sigma,2)) * Math.pow(Math.E, -1 * ((Math.pow(i, 2) + Math.pow(j,2)) / (2 * Math.pow(sigma, 2))));
                double x_2 = Math.pow(i,2);
                double y_2 = Math.pow(j,2);
                double sigma_2 = Math.pow(sigma,2);
                double Const = 2 * Math.PI * sigma_2;
                double Exp =  Math.exp((x_2 + y_2) / (2 * sigma_2));
                double g = ((double)1 / (Const * Exp));
                filter[i + p][j + p] = g;
            }
        }
        
        Color[][] finalArray = colorConvolute(originalArray,filter);
                
        displayColorPicture("Image Before Delta Filter",originalArray);
        displayColorPicture("Image After Delta Filter",finalArray);
    }
}