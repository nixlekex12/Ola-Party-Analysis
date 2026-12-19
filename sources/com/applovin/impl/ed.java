package com.applovin.impl;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes.dex */
public class ed extends m5 {
    public final fd a;
    public final String b;

    public ed(Throwable r4, fd r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("Decoder failed: ");
        String r1 = null;
        if (r5 != null) goto L5;
        String r2 = null;
    L6:
        r0.append(r2);
        super(r0.toString(), r4);
        this.a = r5;
        if (yp.a < 21) goto L9;
        r1 = a(r4);
    L9:
        this.b = r1;
        return;
    L5:
        r2 = r5.a;
        goto L6
    }

    private static String a(Throwable r1) {
        if ((r1 instanceof MediaCodec.CodecException) == true) goto L5;
        return null;
    L5:
        return ((MediaCodec.CodecException) r1).getDiagnosticInfo();
    }
}
