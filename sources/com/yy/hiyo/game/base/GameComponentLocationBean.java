package com.yy.hiyo.game.base;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameComponentLocationBean {
    String conpomentName;
    int height;
    int pointx;
    int pointy;
    int width;

    public GameComponentLocationBean() {
    }

    public String getConpomentName() {
        return this.conpomentName;
    }

    public int getHeight() {
        return this.height;
    }

    public int getPointx() {
        return this.pointx;
    }

    public int getPointy() {
        return this.pointy;
    }

    public int getWidth() {
        return this.width;
    }

    public String toString() {
        return "GameAvatorLocationBean{, pointx=" + this.pointx + ", pointy=" + this.pointy + ", width=" + this.width + ", height=" + this.height + '}';
    }
}
