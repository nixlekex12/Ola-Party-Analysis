package com.applovin.impl;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class nd {
    public static void a(MediaFormat r2, p3 r3) {
        if (r3 == null) goto L5;
        a(r2, "color-transfer", r3.c);
        a(r2, "color-standard", r3.a);
        a(r2, "color-range", r3.b);
        a(r2, "hdr-static-info", r3.d);
        return;
    }

    public static void a(MediaFormat r1, String r2, float r3) {
        if (r3 == (-1.0f)) goto L6;
        r1.setFloat(r2, r3);
        return;
    }

    public static void a(MediaFormat r1, String r2, int r3) {
        if (r3 == (-1)) goto L6;
        r1.setInteger(r2, r3);
        return;
    }

    public static void a(MediaFormat r0, String r1, byte[] r2) {
        if (r2 == null) goto L5;
        r0.setByteBuffer(r1, ByteBuffer.wrap(r2));
        return;
    }

    public static void a(MediaFormat r3, List r4) {
        int r0 = 0;
    L4:
        if (r0 >= r4.size()) goto L6;
        r3.setByteBuffer("csd-" + r0, ByteBuffer.wrap((byte[]) r4.get(r0)));
        r0 = r0 + 1;
        goto L4
    }
}
