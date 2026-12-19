package com.yy.framework.core.ui.svga;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.l;
import com.yy.base.memoryrecycle.views.p;
import com.yy.base.utils.SystemUtils;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class OldSvgaImageView extends SVGAImageView implements com.yy.base.memoryrecycle.views.g {
    private static volatile boolean v;
    private com.opensource.svgaplayer.h s;
    private boolean t;
    private p u;

    static {
    }

    public OldSvgaImageView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.u = new p("OldSvgaImageView");
    }

    public OldSvgaImageView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.u = new p("OldSvgaImageView");
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void A() {
        if (isAttachToWindow() == false) goto L6;
        super.A();
        return;
    }

    public void K() {
        if (v == false) goto L5;
        Object r1 = getTag(-1313134);
        if ((r1 instanceof Boolean) == true) goto L11;
        return;
    L11:
        if (((Boolean) r1).booleanValue() == false) goto L26;
        setTag(-1313134, Boolean.FALSE);
        if (getDrawable() != null) goto L27;
        Object r2 = getTag(-1313131);
        if ((r2 instanceof z) == false) goto L28;
        Object r3 = getTag(-1313132);
        z r4 = (z) r2;
        if ((r3 instanceof SVGADynamicEntity) == false) goto L19;
        x(r4, (SVGADynamicEntity) r3);
    L20:
        setTag(-1313131, null);
        setTag(-1313132, null);
        if (isAttachToWindow() == false) goto L29;
        A();
        return;
    L29:
        return;
    L19:
        setVideoItem(r4);
        goto L20
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L5:
        if (SystemUtils.w() == false) goto L24;
        m.l("OldSvgaImageView", "recoveryViewDrawable cancel switch is off", new Object[0]);
        return;
    }

    public int L() {
        if (v == true) goto L9;
        if (SystemUtils.w() == false) goto L7;
        m.l("OldSvgaImageView", "recycleViewDrawableInner cancel switch is off", new Object[0]);
    L7:
        return 0;
    L9:
        if (closeAutoRecycleDrawables() == false) goto L11;
        return 0;
    L11:
        Drawable r0 = getDrawable();
        if ((r0 instanceof com.opensource.svgaplayer.h) == false) goto L14;
        com.opensource.svgaplayer.h r1 = (com.opensource.svgaplayer.h) r0;
        z r2 = r1.f();
        SVGADynamicEntity r3 = r1.e();
        setTag(-1313131, r2);
        setTag(-1313132, r3);
        I();
        setImageDrawable(null);
        boolean r4 = true;
    L15:
        if (r4 == false) goto L17;
        setTag(-1313134, Boolean.valueOf(r4));
    L17:
        return 0;
    L14:
        r4 = false;
        goto L15
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void addListener(com.yy.base.memoryrecycle.views.g.a r2) {
        this.u.a(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean canRecycleRes() {
        return com.yy.base.memoryrecycle.views.e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public Drawable getBackgroundInner() {
        return super.getBackground();
    }

    @Override // android.view.View
    public Object getTag(int r2) {
        return super.getTag(r2);
    L4:
        e = move-exception;
        m.e("YYImageView", e);
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public View getTheRealView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isAttachToWindow() {
        return this.t;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isWindowInVisible() {
        return this.u.k();
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        this.t = true;
        super.onAttachedToWindow();
        com.opensource.svgaplayer.h r0 = this.s;
        if (r0 == null) goto L5;
        setImageDrawable(r0);
        A();
    L5:
        this.u.l(this);
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.t = false;
        super.onDetachedFromWindow();
        I();
        this.u.m(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        if (isAttachToWindow() == false) goto L5;
        L();
    L5:
        this.u.p(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        K();
        this.u.q(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean recycleRes() {
        return com.yy.base.memoryrecycle.views.e.d(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void removeListener(com.yy.base.memoryrecycle.views.g.a r2) {
        this.u.s(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void setBackgroundToNull() {
        super.setBackgroundDrawable(null);
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(@androidx.annotation.Nullable Drawable r1) {
        super.setImageDrawable(r1);
        if ((r1 instanceof com.opensource.svgaplayer.h) == true) goto L6;
        this.s = null;
        return;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int r1) {
        super.setImageResource(r1);
        this.s = null;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(@androidx.annotation.Nullable Uri r1) {
        super.setImageURI(r1);
        this.s = null;
    }

    public void setSVGADrawable(com.opensource.svgaplayer.h r1) {
        this.s = r1;
    }

    @Override // android.view.View
    public void setTag(int r3, Object r4) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        super.setTag(r3, r4);
        return;
    L5:
        post(new l(this, r3, r4));
    }
}
