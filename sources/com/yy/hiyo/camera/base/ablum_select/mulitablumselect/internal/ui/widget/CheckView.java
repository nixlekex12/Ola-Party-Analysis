package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.res.g;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes6.dex */
public class CheckView extends YYView {
    private boolean f;
    private boolean g;
    private int h;
    private Paint i;
    private Paint j;
    private TextPaint k;
    private Paint l;
    private Drawable m;
    private float n;
    private Rect o;
    private boolean p;

    public CheckView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.f = true;
        this.p = true;
        b(r1);
    }

    public CheckView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = true;
        this.p = true;
        b(r1);
    }

    private void b(Context r4) {
        this.n = r4.getResources().getDisplayMetrics().density;
        Paint r0 = new Paint();
        this.i = r0;
        r0.setAntiAlias(true);
        this.i.setStyle(Paint.Style.STROKE);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.i.setStrokeWidth(this.n * 1.5f);
        int r1 = g.c(getResources(), R.color.item_checkCircle_borderColor, getContext().getTheme());
        this.i.setColor(r1);
        this.m = g.e(r4.getResources(), R.drawable.ic_preview_radio_off, r4.getTheme());
    }

    private void c() {
        if (this.j != null) goto L6;
        Paint r0 = new Paint();
        this.j = r0;
        r0.setAntiAlias(true);
        this.j.setStyle(Paint.Style.FILL);
        int r1 = g.c(getResources(), R.color.item_checkCircle_backgroundColor, getContext().getTheme());
        this.j.setColor(r1);
        return;
    }

    private void d() {
        if (this.l != null) goto L6;
        Paint r1 = new Paint();
        this.l = r1;
        r1.setAntiAlias(true);
        Paint r7 = this.l;
        float r8 = this.n;
        r7.setShader(new RadialGradient((r8 * 20.0f) / 2.0f, (20.0f * r8) / 2.0f, 10.75f * r8, new int[]{Color.parseColor("#00000000"), Color.parseColor("#0D000000"), Color.parseColor("#0D000000"), Color.parseColor("#00000000")}, new float[]{0.5813953f, 0.7209302f, 0.8604651f, 1.0f}, Shader.TileMode.CLAMP));
        return;
    }

    private void e() {
        if (this.k != null) goto L6;
        TextPaint r0 = new TextPaint();
        this.k = r0;
        r0.setAntiAlias(true);
        this.k.setColor(-1);
        this.k.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        this.k.setTextSize(this.n * 12.0f);
        return;
    }

    private Rect getCheckRect() {
        if (this.o != null) goto L6;
        float r0 = this.n;
        int r1 = (int) (((r0 * 20.0f) / 2.0f) - ((r0 * 16.0f) / 2.0f));
        float r3 = this.n;
        float r5 = r1;
        this.o = new Rect(r1, r1, (int) ((r3 * 20.0f) - r5), (int) ((r3 * 20.0f) - r5));
    L6:
        return this.o;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        super.onDraw(r7);
        d();
        float r0 = this.n;
        r7.drawCircle((r0 * 20.0f) / 2.0f, (r0 * 20.0f) / 2.0f, r0 * 10.75f, this.l);
        float r1 = this.n;
        r7.drawCircle((r1 * 20.0f) / 2.0f, (r1 * 20.0f) / 2.0f, r1 * 8.5f, this.i);
        if (this.f == false) goto L8;
        if (this.h == Integer.MIN_VALUE) goto L11;
        c();
        float r2 = this.n;
        r7.drawCircle((r2 * 20.0f) / 2.0f, (20.0f * r2) / 2.0f, r2 * 10.0f, this.j);
        e();
        String r3 = String.valueOf(this.h);
        r7.drawText(r3, ((int) (r7.getWidth() - this.k.measureText(r3))) / 2, ((int) ((r7.getHeight() - this.k.descent()) - this.k.ascent())) / 2, this.k);
    L11:
        if (this.p == false) goto L13;
        float r8 = 1.0f;
    L14:
        setAlpha(r8);
        return;
    L13:
        r8 = 0.5f;
        goto L14
    L8:
        if (this.g == false) goto L11;
        c();
        float r4 = this.n;
        r7.drawCircle((r4 * 20.0f) / 2.0f, (20.0f * r4) / 2.0f, r4 * 10.0f, this.j);
        this.m.setBounds(getCheckRect());
        this.m.draw(r7);
        goto L11
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        int r3 = View.MeasureSpec.makeMeasureSpec((int) (this.n * 20.0f), 1073741824);
        super.onMeasure(r3, r3);
    }

    public void setChecked(boolean r2) {
        if (this.f == false) goto L5;
        return;
    L5:
        this.g = r2;
        invalidate();
    }

    public void setCheckedNum(int r2) {
        if (this.f == true) goto L6;
        return;
    L6:
        if (r2 == Integer.MIN_VALUE) goto L9;
        if (r2 > 0) goto L9;
        return;
    L9:
        this.h = r2;
        invalidate();
    }

    public void setCountable(boolean r1) {
        this.f = r1;
    }

    @Override // android.view.View
    public void setEnabled(boolean r2) {
        if (this.p == r2) goto L6;
        this.p = r2;
        invalidate();
        return;
    }
}
