package com.yy.hiyo.channel.creator.carouse;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class a implements CarouselLayoutManager.f {
    public a() {
    }

    @Override // com.yy.hiyo.channel.creator.carouse.CarouselLayoutManager.f
    public b a(@NonNull View r9, float r10, int r11) {
        float r0 = (float) (((((-StrictMath.atan(((double) Math.abs(r10)) + 1.0d)) * 2.0d) / 3.141592653589793d) + 1.0d) * 2.0d);
        float r1 = 0.0f;
        if (1 != r11) goto L5;
        float r12 = (r9.getMeasuredHeight() * r10) / 3.0f;
    L7:
        return new b(r0, r0, r1, r12);
    L5:
        r1 = (r9.getMeasuredWidth() * r10) / 3.0f;
        r12 = 0.0f;
        goto L7
    }
}
