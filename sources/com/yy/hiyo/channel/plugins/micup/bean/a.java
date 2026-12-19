package com.yy.hiyo.channel.plugins.micup.bean;

import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public String a;
    public final f b;
    public byte[] c;
    public byte[] d;

    public a(f r3) {
        this.c = new byte[0];
        this.d = new byte[0];
        this.b = r3;
    }

    public void a(byte[] r5) {
        if (r5 != null) goto L5;
    L12:
        m.d("AudioInfo", "can not append empty data to cache audio!!!", new Object[0]);
        return;
    L5:
        if (r5.length == 0) goto L12;
        byte[] r1 = this.c;
        if (r1 != null) goto L10;
        byte[] r2 = new byte[r5.length];
        this.c = r2;
        System.arraycopy(r5, 0, r2, 0, r5.length);
        return;
    L10:
        byte[] r3 = new byte[r1.length + r5.length];
        System.arraycopy(r1, 0, r3, 0, r1.length);
        System.arraycopy(r5, 0, r3, this.c.length, r5.length);
        this.c = r3;
    }
}
