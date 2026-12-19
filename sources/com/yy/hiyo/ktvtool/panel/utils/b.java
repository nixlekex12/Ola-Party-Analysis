package com.yy.hiyo.ktvtool.panel.utils;

import android.text.TextUtils;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.e;
import com.opensource.svgaplayer.z;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.hiyo.dyres.api.DyResLoader;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private boolean a;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ com.yy.hiyo.ktvtool.panel.b a;
        final /* synthetic */ SVGAImageView b;
        final /* synthetic */ b c;

        a(b r1, com.yy.hiyo.ktvtool.panel.b r2, SVGAImageView r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (b.a(this.c) == false) goto L6;
            this.a.b();
            return;
        L6:
            this.b.A();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.panel.utils.b$b, reason: collision with other inner class name */
    class C2007b implements e {
        final /* synthetic */ com.yy.hiyo.ktvtool.panel.b a;
        final /* synthetic */ b b;

        C2007b(b r1, com.yy.hiyo.ktvtool.panel.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            this.a.b();
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public b() {
    }

    static /* synthetic */ boolean a(b r0) {
        return r0.a;
    }

    public void b(SVGAImageView r4) {
        if (this.a == false) goto L5;
        return;
    L5:
        DyResLoader.a.m(r4, com.yy.hiyo.ktvtool.a.a, true);
    }

    public void c(SVGAImageView r10, String r11, com.yy.hiyo.ktvtool.panel.b r12) {
        if (this.a == true) goto L11;
        if (r10 == null) goto L12;
        if (r12 != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r11) == true) goto L14;
        r12.a();
        ResPersistUtils.l(r10, ResPersistUtils.Dir.GIFT_SVGA, new com.yy.appbase.resource.file.e(r11, "", null, -1, null), new a(this, r12, r10));
        r10.setCallback(new C2007b(this, r12));
        return;
    L14:
        return;
    L12:
        return;
    }
}
