package com.yy.hiyo.channel.component.base.util;

import android.graphics.Rect;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    public final Rect a;
    public int[] b;
    public int[] c;
    public int[] d;

    public c() {
        this.a = new Rect();
    }

    private static void a(int r3) {
        if (r3 == 0) goto L7;
        if ((r3 & 1) != 0) goto L7;
        return;
    L7:
        throw new RuntimeException("invalid nine-patch: " + r3);
    }

    public static c b(byte[] r3) {
        ByteBuffer r4 = ByteBuffer.wrap(r3).order(ByteOrder.nativeOrder());
        if (r4.get() != 0) goto L6;
        return null;
    L6:
        c r0 = new c();
        r0.b = new int[r4.get()];
        r0.c = new int[r4.get()];
        r0.d = new int[r4.get()];
        a(r0.b.length);
        a(r0.c.length);
        r4.getInt();
        r4.getInt();
        Rect r1 = r0.a;
        r1.left = r4.getInt();
        Rect r2 = r0.a;
        r2.right = r4.getInt();
        Rect r5 = r0.a;
        r5.top = r4.getInt();
        Rect r6 = r0.a;
        r6.bottom = r4.getInt();
        r4.getInt();
        c(r0.b, r4);
        c(r0.c, r4);
        c(r0.d, r4);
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
