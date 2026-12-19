package com.yy.hiyo.camera.camera.utils.cropper;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.b;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.camera.camera.utils.cropper.cropwindow.CropOverlayView;
import com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge.Edge;
import com.yy.hiyo.camera.camera.utils.cropper.util.c;

/* JADX INFO: loaded from: classes6.dex */
public class CropImageView extends YYFrameLayout {
    private static final Rect m = null;
    private ImageView a;
    private CropOverlayView b;
    private Bitmap c;
    private int d;
    private int f;
    private int g;
    private int h;
    private boolean i;
    private int j;
    private int k;
    private int l;

    static {
        m = new Rect();
    }

    public CropImageView(Context r4, AttributeSet r5) {
        super(r4, r5);
        this.h = 1;
        this.j = 1;
        this.k = 1;
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.aspectRatioX, R.attr.aspectRatioY, R.attr.crop_type, R.attr.fixAspectRatio, R.attr.guidelines, R.attr.imageResource}, 0, 0);
        this.h = r6.getInteger(4, 1);     // Catch: Throwable -> L6
        this.i = r6.getBoolean(3, false);     // Catch: Throwable -> L6
        this.j = r6.getInteger(0, 1);     // Catch: Throwable -> L6
        this.k = r6.getInteger(1, 1);     // Catch: Throwable -> L6
        this.l = r6.getResourceId(5, 0);     // Catch: Throwable -> L6
        r6.recycle();
        hc(r4);
        return;
    L6:
        th = move-exception;
        r6.recycle();
        throw th;
    }

    private static int gc(int r1, int r2, int r3) {
        if (r1 != 1073741824) goto L6;
        return r2;
    L6:
        if (r1 != Integer.MIN_VALUE) goto L9;
        return Math.min(r3, r2);
    L9:
        return r3;
    }

    private void hc(Context r5) {
        View r6 = LayoutInflater.from(r5).inflate(R.layout.crop_image_view, this, true);
        this.a = (ImageView) r6.findViewById(R.id.ImageView_image);
        setImageResource(this.l);
        CropOverlayView r7 = (CropOverlayView) r6.findViewById(R.id.CropOverlayView);
        this.b = r7;
        r7.k(this.h, this.i, this.j, this.k);
    }

    public RectF getActualCropRect() {
        Rect r0 = c.b(this.c, this.a);
        float r1 = this.c.getWidth() / r0.width();
        float r2 = this.c.getHeight() / r0.height();
        float r3 = Edge.LEFT.getCoordinate() - r0.left;
        float r4 = Edge.TOP.getCoordinate() - r0.top;
        float r5 = r3 * r1;
        float r6 = r4 * r2;
        return new RectF(Math.max(0.0f, r5), Math.max(0.0f, r6), Math.min(this.c.getWidth(), (Edge.getWidth() * r1) + r5), Math.min(this.c.getHeight(), (Edge.getHeight() * r2) + r6));
    }

    public Bitmap getCroppedImage() {
        Rect r0 = c.b(this.c, this.a);
        float r1 = this.c.getWidth();
        float r2 = r0.width();
        float r3 = r1 / r2;
        float r4 = this.c.getHeight();
        float r5 = r0.height();
        float r6 = r4 / r5;
        float r7 = Edge.LEFT.getCoordinate() - r0.left;
        float r8 = Edge.TOP.getCoordinate() - r0.top;
        float r9 = Edge.getWidth();
        float r10 = Edge.getHeight();
        float r11 = r7 * r3;
        float r12 = r8 * r6;
        float r13 = r3 * r9;
        float r14 = r6 * r10;
        m.l("getCroppedImage", "actualImageWidth=" + r1 + "actualImageHeight=" + r4 + "displayedImageWidth=" + r2 + "displayedImageHeight=" + r5, new Object[0]);
        m.l("getCroppedImage", "cropWindowX=" + r7 + "cropWindowY=" + r8 + "cropWindowWidth=" + r9 + "cropWindowHeight=" + r10, new Object[0]);
        m.l("getCroppedImage", "actualCropX=" + r11 + "actualCropY=" + r12 + "actualCropWidth=" + r13 + "actualCropHeight=" + r14, new Object[0]);
        return b.c(this.c, (int) r11, (int) r12, (int) r13, (int) r14);
    }

    public int getImageResource() {
        return this.l;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void jc(int r9) {
        if (this.c == null) goto L6;
        Matrix r6 = new Matrix();
        r6.postRotate(r9);
        Bitmap r1 = this.c;
        Bitmap r0 = b.d(r1, 0, 0, r1.getWidth(), this.c.getHeight(), r6, true);
        this.c = r0;
        setImageBitmap(r0);
        int r2 = this.d + r9;
        this.d = r2;
        this.d = r2 % 360;
        return;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.f > 0) goto L5;
        return;
    L5:
        if (this.g <= 0) goto L9;
        ViewGroup.LayoutParams r6 = getLayoutParams();
        r6.width = this.f;
        r6.height = this.g;
        setLayoutParams(r6);
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r12, int r13) {
        int r0 = View.MeasureSpec.getMode(r12);
        int r1 = View.MeasureSpec.getSize(r12);
        int r2 = View.MeasureSpec.getMode(r13);
        int r3 = View.MeasureSpec.getSize(r13);
        if (this.c == null) goto L12;
        super.onMeasure(r12, r13);
        if (r3 != 0) goto L7;
        r3 = this.c.getHeight();
    L7:
        double r14 = r1;
        double r6 = r3;
        if ((r14 / ((double) this.c.getWidth())) <= (r6 / ((double) this.c.getHeight()))) goto L10;
        int r15 = (int) ((((double) this.c.getWidth()) / ((double) this.c.getHeight())) * r6);
        int r16 = r3;
    L11:
        int r17 = gc(r0, r1, r15);
        int r18 = gc(r2, r3, r16);
        this.f = r17;
        this.g = r18;
        this.b.setBitmapRect(c.a(this.c.getWidth(), this.c.getHeight(), this.f, this.g));
        setMeasuredDimension(this.f, this.g);
        return;
    L10:
        r16 = (int) ((((double) this.c.getHeight()) / ((double) this.c.getWidth())) * r14);
        r15 = r1;
        goto L11
    L12:
        this.b.setBitmapRect(m);
        setMeasuredDimension(r1, r3);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof Bundle) == false) goto L8;
        Bundle r3 = (Bundle) r2;
        if (this.c == null) goto L7;
        int r0 = r3.getInt("DEGREES_ROTATED");
        this.d = r0;
        jc(r0);
        this.d = r0;
    L7:
        r2 = r3.getParcelable("instanceState");
    L8:
        super.onRestoreInstanceState(r2);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle r0 = new Bundle();
        r0.putParcelable("instanceState", super.onSaveInstanceState());
        r0.putInt("DEGREES_ROTATED", this.d);
        return r0;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        Bitmap r5 = this.c;
        if (r5 == null) goto L5;
        Rect r6 = c.b(r5, this);
        this.b.setBitmapRect(r6);
        return;
    L5:
        this.b.setBitmapRect(m);
    }

    public void setFixedAspectRatio(boolean r2) {
        this.b.setFixedAspectRatio(r2);
    }

    public void setGuidelines(int r2) {
        this.b.setGuidelines(r2);
    }

    public void setImageBitmap(Bitmap r2) {
        this.c = r2;
        this.a.setImageBitmap(r2);
        CropOverlayView r3 = this.b;
        if (r3 == null) goto L6;
        r3.j();
        return;
    }

    public void setImageResource(int r2) {
        if (r2 == 0) goto L5;
        setImageBitmap(b.l(getResources(), r2));
        return;
    }
}
