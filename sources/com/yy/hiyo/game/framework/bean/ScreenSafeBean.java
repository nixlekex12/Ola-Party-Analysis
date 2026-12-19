package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class ScreenSafeBean {
    int bottom;
    int left;
    int right;
    int top;

    public ScreenSafeBean() {
    }

    public int getBottom() {
        return this.bottom;
    }

    public int getLeft() {
        return this.left;
    }

    public int getRight() {
        return this.right;
    }

    public int getTop() {
        return this.top;
    }

    public void setLeft(int r1) {
        this.left = r1;
    }

    public void setRight(int r1) {
        this.right = r1;
    }

    public void setTop(int r1) {
        this.top = r1;
    }
}
