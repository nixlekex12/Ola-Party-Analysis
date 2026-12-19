package com.yy.hiyo.channel.plugins.radio.bubble.util;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static PointF a(float r6, PointF r7, PointF r8, PointF r9, PointF r10, PointF r11) {
        PointF r0 = new PointF();
        float r1 = 1.0f - r6;
        r0.x = (((((((r7.x * r1) * r1) * r1) * r1) + (((((r8.x * 4.0f) * r6) * r1) * r1) * r1)) + (((((r9.x * 6.0f) * r6) * r6) * r1) * r1)) + (((((r10.x * 4.0f) * r6) * r6) * r6) * r1)) + ((((r11.x * r6) * r6) * r6) * r6);
        r0.y = (((((((r7.y * r1) * r1) * r1) * r1) + (((((r8.y * 4.0f) * r6) * r1) * r1) * r1)) + (((((r9.y * 6.0f) * r6) * r6) * r1) * r1)) + (((((r10.y * 4.0f) * r6) * r6) * r6) * r1)) + ((((r11.y * r6) * r6) * r6) * r6);
        return r0;
    }

    public static PointF b(float r9, PointF r10, PointF r11, PointF r12, PointF r13) {
        PointF r0 = new PointF();
        float r1 = 1.0f - r9;
        float r2 = r1 * r1;
        float r3 = r2 * r1;
        float r4 = r9 * r9;
        float r5 = r4 * r9;
        r0.x = (((r10.x * r3) + (((r11.x * 3.0f) * r9) * r2)) + (((r12.x * 3.0f) * r4) * r1)) + (r13.x * r5);
        r0.y = (((r10.y * r3) + (((r11.y * 3.0f) * r9) * r2)) + (((r12.y * 3.0f) * r4) * r1)) + (r13.y * r5);
        return r0;
    }
}
