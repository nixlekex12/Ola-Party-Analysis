package com.yy.weight.rclayout.helper;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    public float[] a;
    public Path b;
    public Paint c;
    public boolean d;
    public int e;
    public int f;
    public ColorStateList g;
    public int h;
    public boolean i;
    public Region j;
    public RectF k;
    public boolean l;
    public a m;

    public interface a {
        void a(View r1, boolean r2);
    }

    public b() {
        this.a = new float[8];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(View r5) {
        if ((r5 instanceof com.yy.weight.rclayout.helper.a) == false) goto L41;
        ArrayList r0 = new ArrayList();
        if ((r5 instanceof Checkable) == false) goto L10;
        r0.add(Integer.valueOf(R.attr.state_checkable));
        if (((Checkable) r5).isChecked() == false) goto L10;
        r0.add(Integer.valueOf(R.attr.state_checked));
    L10:
        if (r5.isEnabled() == false) goto L13;
        r0.add(Integer.valueOf(R.attr.state_enabled));
    L13:
        if (r5.isFocused() == false) goto L16;
        r0.add(Integer.valueOf(R.attr.state_focused));
    L16:
        if (r5.isPressed() == false) goto L19;
        r0.add(Integer.valueOf(R.attr.state_pressed));
    L19:
        if (r5.isHovered() == false) goto L22;
        r0.add(Integer.valueOf(R.attr.state_hovered));
    L22:
        if (r5.isSelected() == false) goto L25;
        r0.add(Integer.valueOf(R.attr.state_selected));
    L25:
        if (r5.isActivated() == false) goto L28;
        r0.add(Integer.valueOf(R.attr.state_activated));
    L28:
        if (r5.hasWindowFocus() == false) goto L30;
        r0.add(Integer.valueOf(R.attr.state_window_focused));
    L30:
        ColorStateList r1 = this.g;
        if (r1 != null) goto L33;
        return;
    L33:
        if (r1.isStateful() == false) goto L43;
        int[] r2 = new int[r0.size()];
        int r3 = 0;
    L36:
        if (r3 >= r0.size()) goto L38;
        r2[r3] = ((Integer) r0.get(r3)).intValue();
        r3 = r3 + 1;
        goto L36
    L38:
        com.yy.weight.rclayout.helper.a r6 = (com.yy.weight.rclayout.helper.a) r5;
        r6.setStrokeColor(this.g.getColorForState(r2, this.e));
        return;
    L43:
        return;
    }

    public void b(Context r13, AttributeSet r14) {
        TypedArray r15 = r13.obtainStyledAttributes(r14, new int[]{com.live.party.R.attr.clip_background, com.live.party.R.attr.round_as_circle, com.live.party.R.attr.round_corner, com.live.party.R.attr.round_corner_bottom_left, com.live.party.R.attr.round_corner_bottom_right, com.live.party.R.attr.round_corner_top_left, com.live.party.R.attr.round_corner_top_right, com.live.party.R.attr.stroke_color, com.live.party.R.attr.stroke_width});
        this.d = r15.getBoolean(1, false);
        ColorStateList r2 = r15.getColorStateList(7);
        this.g = r2;
        if (r2 == null) goto L5;
        this.f = r2.getDefaultColor();
        this.e = this.g.getDefaultColor();
    L6:
        this.h = r15.getDimensionPixelSize(8, 0);
        this.i = r15.getBoolean(0, false);
        int r4 = r15.getDimensionPixelSize(2, 0);
        int r6 = r15.getDimensionPixelSize(5, r4);
        int r8 = r15.getDimensionPixelSize(6, r4);
        int r10 = r15.getDimensionPixelSize(3, r4);
        int r5 = r15.getDimensionPixelSize(4, r4);
        r15.recycle();
        float[] r16 = this.a;
        float r7 = r6;
        r16[0] = r7;
        r16[1] = r7;
        float r0 = r8;
        r16[2] = r0;
        r16[3] = r0;
        float r1 = r5;
        r16[4] = r1;
        r16[5] = r1;
        float r3 = r10;
        r16[6] = r3;
        r16[7] = r3;
        this.k = new RectF();
        this.b = new Path();
        this.j = new Region();
        Paint r17 = new Paint();
        this.c = r17;
        r17.setColor(-1);
        this.c.setAntiAlias(true);
        return;
    L5:
        this.f = -1;
        this.e = -1;
        goto L6
    }

    public void c(Canvas r10) {
        if (this.h <= 0) goto L5;
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.c.setColor(-1);
        this.c.setStrokeWidth(this.h * 2);
        this.c.setStyle(Paint.Style.STROKE);
        r10.drawPath(this.b, this.c);
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.c.setColor(this.f);
        this.c.setStyle(Paint.Style.STROKE);
        r10.drawPath(this.b, this.c);
    L5:
        this.c.setColor(-1);
        this.c.setStyle(Paint.Style.FILL);
        if (Build.VERSION.SDK_INT > 27) goto L8;
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Path r0 = this.b;
    L9:
        r10.drawPath(r0, this.c);
        return;
    L8:
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        r0 = new Path();
        r0.addRect(0.0f, 0.0f, (int) this.k.width(), (int) this.k.height(), Path.Direction.CW);
        r0.op(this.b, Path.Op.DIFFERENCE);
        goto L9
    }

    public void d(View r3, int r4, int r5) {
        this.k.set(0.0f, 0.0f, r4, r5);
        e(r3);
    }

    public void e(View r8) {
        int r0 = (int) this.k.width();
        int r1 = (int) this.k.height();
        RectF r2 = new RectF();
        r2.left = r8.getPaddingLeft();
        r2.top = r8.getPaddingTop();
        r2.right = r0 - r8.getPaddingRight();
        r2.bottom = r1 - r8.getPaddingBottom();
        this.b.reset();
        if (this.d == true) goto L5;
        this.b.addRoundRect(r2, this.a, Path.Direction.CW);
    L13:
        this.j.setPath(this.b, new Region((int) r2.left, (int) r2.top, (int) r2.right, (int) r2.bottom));
        return;
    L5:
        if (r2.width() < r2.height()) goto L7;
        float r9 = r2.height();
    L8:
        float r10 = r9 / 2.0f;
        float r5 = r1 / 2;
        PointF r3 = new PointF(r0 / 2, r5);
        if (Build.VERSION.SDK_INT > 27) goto L11;
        this.b.addCircle(r3.x, r3.y, r10, Path.Direction.CW);
        this.b.moveTo(0.0f, 0.0f);
        this.b.moveTo(r0, r1);
        goto L13
    L11:
        float r6 = r5 - r10;
        this.b.moveTo(r2.left, r6);
        this.b.addCircle(r3.x, r6 + r10, r10, Path.Direction.CW);
        goto L13
    L7:
        r9 = r2.width();
        goto L8
    }
}
