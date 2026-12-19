package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.applovin.impl.v2;
import com.applovin.impl.z4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class a extends View implements SubtitleView.a {
    private final List a;
    private List b;
    private int c;
    private float d;
    private v2 f;
    private float g;

    public a(Context r2) {
        this(r2, null);
    }

    public a(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = new ArrayList();
        this.b = Collections.emptyList();
        this.c = 0;
        this.d = 0.0533f;
        this.f = v2.g;
        this.g = 0.08f;
    }

    private static z4 a(z4 r4) {
        z4.b r0 = r4.a().b(-3.4028235E38f).b(Integer.MIN_VALUE).b(null);
        if (r4.g != 0) goto L5;
        r0.a(1.0f - r4.f, 0);
    L6:
        int r5 = r4.h;
        if (r5 == 0) goto L11;
        if (r5 != 2) goto L13;
        r0.a(0);
    L13:
        return r0.a();
    L11:
        r0.a(2);
        goto L13
    L5:
        r0.a((-r4.f) - 1.0f, 1);
        goto L6
    }

    @Override // com.applovin.exoplayer2.ui.SubtitleView.a
    public void a(List r1, v2 r2, float r3, int r4, float r5) {
        this.b = r1;
        this.f = r2;
        this.d = r3;
        this.c = r4;
        this.g = r5;
    L4:
        if (this.a.size() >= r1.size()) goto L6;
        this.a.add(new g(getContext()));
        goto L4
    L6:
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas r23) {
        List r1 = this.b;
        if (r1.isEmpty() == false) goto L5;
        return;
    L5:
        int r2 = getHeight();
        int r14 = getPaddingLeft();
        int r15 = getPaddingTop();
        int r13 = getWidth() - getPaddingRight();
        int r12 = r2 - getPaddingBottom();
        if (r12 <= r15) goto L18;
        if (r13 <= r14) goto L22;
        int r11 = r12 - r15;
        float r16 = h.a(this.c, this.d, r2, r11);
        if (r16 > 0.0f) goto L12;
        return;
    L12:
        int r10 = r1.size();
        int r9 = 0;
    L13:
        if (r9 >= r10) goto L23;
        z4 r3 = (z4) r1.get(r9);
        if (r3.q == Integer.MIN_VALUE) goto L17;
        r3 = a(r3);
    L17:
        z4 r4 = r3;
        float r7 = h.a(r4.o, r4.p, r2, r11);
        int r20 = r12;
        ((g) this.a.get(r9)).a(r4, this.f, r16, r7, this.g, r23, r14, r15, r13, r20);
        r9 = r9 + 1;
        r10 = r10;
        r11 = r11;
        r12 = r20;
        r13 = r13;
        goto L13
    L23:
        return;
    L22:
        return;
    }
}
