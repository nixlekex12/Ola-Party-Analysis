package com.yy.appbase.ui.widget;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import androidx.annotation.IdRes;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.utils.e0;
import com.yy.hiyo.dyres.api.DyResLoader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class l<T> {

    @IdRes
    private int a;
    private SVGAImageView b;
    private View c;
    private com.yy.hiyo.dyres.inner.d d;
    private int e;
    private boolean f;
    private SVGAImageView.FillMode g;
    private int h;
    private boolean i;

    class a implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r2) {
            l.a(this.a, r2);
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r1) {
        }
    }

    public l(View r2, @IdRes int r3, com.yy.hiyo.dyres.inner.d r4) {
        this.e = 3;
        this.f = true;
        this.i = true;
        this.c = r2;
        this.a = r3;
        this.d = r4;
    }

    static /* synthetic */ void a(l r0, String r1) {
        r0.d(r1);
    }

    private void d(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        SVGAImageView r0 = this.b;
        if (r0 != null) goto L12;
        SVGAImageView r1 = b();
        this.b = r1;
        if (r1 == null) goto L17;
        r1.setLoops(this.e);
        this.b.setClearsAfterStop(this.f);
        SVGAImageView.FillMode r2 = this.g;
        if (r2 != null) goto L14;
    L15:
        com.yy.framework.core.ui.svga.i.m(this.b, r4, true);
        return;
    L14:
        this.b.setFillMode(r2);
        goto L15
    L17:
        return;
    L12:
        r0.setClearsAfterStop(this.f);
        this.b.setLoops(this.e);
        r2 = this.g;
        if (r2 == null) goto L15;
        goto L14
    }

    protected SVGAImageView b() {
        if (this.b != null) goto L13;
        SVGAImageView r0 = (SVGAImageView) ((ViewStub) this.c.findViewById(this.a)).inflate();
        this.b = r0;
        if (r0 == null) goto L13;
        if (e0.i() == false) goto L13;
        SVGAImageView r1 = this.b;
        if (this.i == false) goto L11;
        float r2 = 180.0f;
    L12:
        r1.setRotationY(r2);
        goto L13
    L11:
        r2 = 0.0f;
    L13:
        c(this.h);
        return this.b;
    }

    public void c(int r2) {
        SVGAImageView r0 = this.b;
        if (r0 == null) goto L5;
        r0.setVisibility(r2);
    L5:
        this.h = r2;
    }

    public void e(boolean r3) {
        com.yy.hiyo.dyres.inner.d r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 == false) goto L7;
        DyResLoader.a.c(r0, new a(this));
        return;
    L7:
        SVGAImageView r4 = this.b;
        if (r4 == null) goto L12;
        r4.I();
        return;
    }
}
