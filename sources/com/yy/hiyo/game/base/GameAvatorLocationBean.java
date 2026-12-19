package com.yy.hiyo.game.base;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameAvatorLocationBean {
    int height;
    int pointx;
    int pointy;
    boolean transform;
    long uid;
    int width;

    public GameAvatorLocationBean() {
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

    public long getUid() {
        return this.uid;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isTransform() {
        return this.transform;
    }

    public void setPointx(int r1) {
        this.pointx = r1;
    }

    public void setPointy(int r1) {
        this.pointy = r1;
    }

    public String toString() {
        return "GameAvatorLocationBean{uid=" + this.uid + ", pointx=" + this.pointx + ", pointy=" + this.pointy + ", width=" + this.width + ", height=" + this.height + '}';
    }
}
