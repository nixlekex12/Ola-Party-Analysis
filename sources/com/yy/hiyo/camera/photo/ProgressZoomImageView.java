package com.yy.hiyo.camera.photo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;

/* JADX INFO: loaded from: classes6.dex */
public class ProgressZoomImageView extends YYFrameLayout {
    private ZoomImageView a;
    private String b;
    private boolean c;
    private SVGAImageView d;
    private String f;
    private boolean g;

    class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ Object a;
        final /* synthetic */ ProgressZoomImageView b;

        a(ProgressZoomImageView r1, Object r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            ProgressZoomImageView.jc(this.b, false);
            ProgressZoomImageView.lc(this.b, true);
            ProgressZoomImageView.mc(this.b);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r5) {
            m.d("ProgressZoomImageView", "load fail url: %s, thumbnail: %s, exception: %s", new Object[]{ProgressZoomImageView.gc(this.b), this.a, r5});
            ProgressZoomImageView.jc(this.b, false);
            ProgressZoomImageView.lc(this.b, false);
            ProgressZoomImageView.mc(this.b);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ProgressZoomImageView a;

        b(ProgressZoomImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (ProgressZoomImageView.pc(this.a) != null) goto L5;
            return;
        L5:
            if (ProgressZoomImageView.hc(this.a) == false) goto L9;
            ProgressZoomImageView.pc(this.a).A();
            return;
        }
    }

    public ProgressZoomImageView(@NonNull Context r2) {
        super(r2, null);
        qc(r2);
    }

    public ProgressZoomImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
        qc(r2);
    }

    public ProgressZoomImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        qc(r1);
    }

    static /* synthetic */ String gc(ProgressZoomImageView r0) {
        return r0.b;
    }

    static /* synthetic */ boolean hc(ProgressZoomImageView r0) {
        return r0.g;
    }

    private void hideLoading() {
        SVGAImageView r0 = this.d;
        if (r0 == null) goto L6;
        r0.I();
        return;
    }

    static /* synthetic */ boolean jc(ProgressZoomImageView r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ boolean lc(ProgressZoomImageView r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void mc(ProgressZoomImageView r0) {
        r0.hideLoading();
    }

    static /* synthetic */ SVGAImageView pc(ProgressZoomImageView r0) {
        return r0.d;
    }

    private void qc(Context r4) {
        ZoomImageView r0 = new ZoomImageView(r4);
        this.a = r0;
        r0.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.a.l(false);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, -1);
        addView(this.a, r1);
        YYSvgaImageView r2 = new YYSvgaImageView(r4);
        this.d = r2;
        r2.setLoops(0);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(w0.d(60.0f), w0.d(60.0f));
        r5.gravity = 17;
        addView(this.d, r5);
    }

    private void showLoading() {
        SVGAImageView r0 = this.d;
        if (r0 == null) goto L6;
        i.l(r0, "loading.svga", new b(this));
        return;
    }

    public ZoomImageView getImageView() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void uc(String r4, String r5) {
        if (p1.m(this.b, r4) == true) goto L6;
        this.c = false;
        this.g = false;
        this.b = r4;
        this.f = r5;
    L6:
        if (this.g == false) goto L9;
        return;
    L9:
        if (this.c == true) goto L16;
        this.g = true;
        Drawable r6 = com.yy.hiyo.camera.base.b.a.b();
        if (r6 != null) goto L13;
        String r7 = this.f;
        showLoading();
    L14:
        int r0 = w0.d(75.0f);
        com.yy.base.imageloader.g.s0(this.a, this.b).H(r7).B(r0, r0).q(r6).v(new a(this, r7)).m();
        return;
    L13:
        r7 = null;
        goto L14
    }
}
