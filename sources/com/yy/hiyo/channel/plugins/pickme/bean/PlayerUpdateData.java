package com.yy.hiyo.channel.plugins.pickme.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
public class PlayerUpdateData {
    private int a;
    private long b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface TypeInt {
    }

    public PlayerUpdateData(int r1, long r2) {
        this.a = r1;
        this.b = r2;
    }

    public int a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    public String toString() {
        return "PlayerUpdateData{type=" + this.a + ", uid=" + this.b + '}';
    }
}
