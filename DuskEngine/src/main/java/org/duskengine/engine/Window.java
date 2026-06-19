package org.duskengine.engine;

import org.lwjgl.opengl.GL;

import static org.lwjgl.glfw.GLFW.glfwInit;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL.*;
import static org.lwjgl.opengl.GL11.*;

public class Window {
    private Long window_id;
    private int width;
    private int height;
    private String title;

    public Window (int width, int height, String title){
        this.height = height;
        this.width =  width;
        this.title = title;
    }

    public void run (){
        if (!glfwInit()){
            throw new RuntimeException("GLFW window is not working");
        }

        window_id = glfwCreateWindow(width, height, title, 0,0);

        if (window_id == 0 ){
            throw new RuntimeException("Failed to create window");
        }
        glfwMakeContextCurrent(window_id);
        createCapabilities();

        while (!glfwWindowShouldClose(window_id)){
            glfwPollEvents();
            glClearColor(0.1f, 0.1f,0.1f, 1.0f);
            glClear(GL_COLOR_BUFFER_BIT);

            glfwSwapBuffers(window_id);

        }
        glfwDestroyWindow(window_id);
        glfwTerminate();

    }



}