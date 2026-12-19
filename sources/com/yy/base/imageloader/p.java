package com.yy.base.imageloader;

import android.graphics.Rect;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public class p {
    public int a;
    public final Rect b;
    public int[] c;
    public int[] d;
    public int[] e;

    public p() {
        this.b = new Rect();
    }

    private static void a(int r3) {
        if (r3 == 0) goto L7;
        if ((r3 & 1) != 0) goto L7;
        return;
    L7:
        throw new RuntimeException("invalid nine-patch: " + r3);
    }

    public static p b(byte[] r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ByteBuffer r1 = ByteBuffer.wrap(r3).order(ByteOrder.nativeOrder());
        int r4 = r3.length;
        if (r1.get() != 0) goto L8;
        return null;
    L8:
        p r0 = new p();
        r0.a = r4;
        r0.c = new int[r1.get()];
        r0.d = new int[r1.get()];
        r0.e = new int[r1.get()];
        a(r0.c.length);
        a(r0.d.length);
        r1.getInt();
        r1.getInt();
        Rect r5 = r0.b;
        r5.left = r1.getInt();
        Rect r6 = r0.b;
        r6.right = r1.getInt();
        Rect r7 = r0.b;
        r7.top = r1.getInt();
        Rect r8 = r0.b;
        r8.bottom = r1.getInt();
        r1.getInt();
        c(r0.c, r1);
        c(r0.d, r1);
        c(r0.e, r1);
        return r0;
    }

    private static void c(int[] r3, ByteBuffer r4) {
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r3[r1] = r4.getInt();
        r1 = r1 + 1;
        goto L3
    }
}
