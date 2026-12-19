package com.yy.hiyo.record.common.mtv.lyric.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;

/* JADX INFO: loaded from: classes9.dex */
public class EdgeTransparentView extends YYFrameLayout {
    private Paint a;
    private int b;
    private float c;
    private int d;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int[] k;
    private float[] l;

    public EdgeTransparentView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public EdgeTransparentView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.d = 1;
        this.f = 1 << 1;
        this.g = 1 << 2;
        this.h = 1 << 3;
        this.k = new int[]{-1, 0};
        this.l = new float[]{0.0f, 1.0f};
        gc(r3, r4);
    }

    private void gc(Context r5, AttributeSet r6) {
        Paint r0 = new Paint(1);
        this.a = r0;
        r0.setStyle(Paint.Style.FILL);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.edge_position, R.attr.edge_width});
        this.b = r7.getInt(0, 0);
        this.c = r7.getDimension(1, a1.f().b(20));
        r7.recycle();
    }

    private void hc() {
        this.a.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.c, this.k, this.l, Shader.TileMode.CLAMP));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r1) {
        super.dispatchDraw(r1);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r15, View r16, long r17) {
        int r7 = r15.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        boolean r9 = super.drawChild(r15, r16, r17);
        int r1 = this.b;
        if (r1 != 0) goto L5;
    L6:
        r15.drawRect(0.0f, 0.0f, this.i, this.c, this.a);
    L7:
        int r2 = this.b;
        if (r2 != 0) goto L10;
    L11:
        int r11 = r15.save();
        r15.rotate(180.0f, this.i / 2.0f, this.j / 2.0f);
        r15.drawRect(0.0f, 0.0f, this.i, this.c, this.a);
        r15.restoreToCount(r11);
    L12:
        float r12 = (this.j - this.i) / 2.0f;
        int r3 = this.b;
        if (r3 != 0) goto L15;
    L16:
        int r13 = r15.save();
        r15.rotate(270.0f, this.i / 2.0f, this.j / 2.0f);
        r15.translate(0.0f, r12);
        r15.drawRect(0.0f - r12, 0.0f, this.i + r12, this.c, this.a);
        r15.restoreToCount(r13);
    L17:
        int r4 = this.b;
        if (r4 != 0) goto L20;
    L21:
        int r14 = r15.save();
        r15.rotate(90.0f, this.i / 2.0f, this.j / 2.0f);
        r15.translate(0.0f, r12);
        r15.drawRect(0.0f - r12, 0.0f, this.i + r12, this.c, this.a);
        r15.restoreToCount(r14);
    L22:
        r15.restoreToCount(r7);
        return r9;
    L20:
        if ((r4 & this.h) == 0) goto L22;
    L15:
        if ((r3 & this.g) == 0) goto L17;
    L10:
        if ((r2 & this.f) == 0) goto L12;
    L5:
        if ((r1 & this.d) == 0) goto L7;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r1) {
        super.onDraw(r1);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        hc();
        this.i = getWidth();
        this.j = getHeight();
    }
}
