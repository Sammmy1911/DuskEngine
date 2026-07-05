package org.duskengine.engine;

import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opencl.pocl_content_size;
import org.lwjgl.opengl.GL;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.NULL;

import javax.management.RuntimeErrorException;

public class Window {
    //Only One instance of the window
    private  static Window window = null;
    private Long window_id;
    private int width;
    private int height;
    private String title;
    private long glfwWindow;

    private Window() {
        this.width = 1920;
        this.height = 1080;
        this.title = "DUSK";
    }
    //The only Time the window get Create is when Window.get() gets called
    //So is calling the only window object
    public static Window get(){
        if(Window.window == null){
            Window.window = new Window();
        }
        return Window.window;
    }

    public void run(){
        
    }

    public void init(){
         // Setup error callback
        GLFWErrorCallback.createPrint(System.err).set();

        if(!glfwInit()){
            throw new IllegalStateException("Unable to open glfw");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        glfwWindowHint(GLFW_MAXIMIZED, GLFW_TRUE);
        //Crate Window
        window_id = glfwCreateWindow(this.width,this.height,this.title,NULL, NULL);
        if (glfwWindow == NULL) {
            throw new IllegalStateException("Failed to create GLFW");
        }

        glfwMakeContextCurrent(glfwWindow);
        glfwSwapInterval(1);
        glfwShowWindow(glfwWindow);
        GL.createCapabilities();

    }


    public void loop(){

    }






}




