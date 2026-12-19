package com.yy.hiyo.camera.camera.utils.cropper.util;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static float a() {
        return 5.0f;
    }

    public static float b() {
        return 3.0f;
    }

    public static Paint c(Context r1) {
        Paint r2 = new Paint();
        r2.setColor(Color.parseColor("#B0000000"));
        return r2;
    }

    public static Paint d(Context r2) {
        float r3 = TypedValue.applyDimension(1, 3.0f, r2.getResources().getDisplayMetrics());
        Paint r0 = new Paint();
        r0.setColor(Color.parseColor("#AAFFFFFF"));
        r0.setStrokeWidth(r3);
        r0.setStyle(Paint.Style.STROKE);
        return r0;
    }

    public static Paint e(Context r2) {
        float r3 = TypedValue.applyDimension(1, 5.0f, r2.getResources().getDisplayMetrics());
        Paint r0 = new Paint();
        r0.setColor(-1);
        r0.setStrokeWidth(r3);
        r0.setStyle(Paint.Style.STROKE);
        return r0;
    }

    public static Paint f() {
        Paint r0 = new Paint();
        r0.setColor(Color.parseColor("#AAFFFFFF"));
        r0.setStrokeWidth(1.0f);
        return r0;
    }
}
