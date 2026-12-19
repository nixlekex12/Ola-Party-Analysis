package com.opensource.svgaplayer.trace;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private float a;
    private int b;

    public b() {
    }

    public void a(float r3) {
        float r0 = this.a + r3;
        this.a = r0;
        int r4 = this.b + 1;
        this.b = r4;
        if (r4 != Integer.MAX_VALUE) goto L6;
        this.a = r0 / 2.0f;
        this.b = r4 / 2;
        return;
    }

    public float b() {
        int r0 = this.b;
        if (r0 != 0) goto L7;
        return 0.0f;
    L7:
        return this.a / r0;
    }
}
