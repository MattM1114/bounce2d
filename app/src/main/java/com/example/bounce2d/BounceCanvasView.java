package com.example.bounce2d;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;

public class BounceCanvasView extends View {

    public static class Platform{
        public float x, y, width, height;
        public boolean hasSpike,hasRing;

        // this will create platfoms for the ball to move on.
        public Platform(float x, float y, float width, float height, boolean hasSpike, boolean hasRing){
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.hasSpike = hasSpike;
            this.hasRing = hasRing;
        }
    }

    private Paint ballPaint,platfromPaint,spikePaint,ringPaint;
    private Path spikePath;

    //Ball physics Properties
    private float ballX = 80f, ballY = 100f, ballRadius = 22f,velY=0f;
    private final float gravity = 1.6f;
    private boolean isGrounded = false;

    private ArrayList<Platform> platforms = new ArrayList<>();



}
