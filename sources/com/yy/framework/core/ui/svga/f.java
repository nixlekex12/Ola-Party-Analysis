package com.yy.framework.core.ui.svga;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.hiyo.hgimage.api.ImageData;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.yy.base.logger.m;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public String a;
    public Context b;
    public Drawable c;
    public Drawable d;
    public SVGAParser.b e;
    public WeakReference<SVGAImageView> f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public Function1<ImageData.Builder<Drawable>, Unit> q;

    public static class a {
        protected f a;

        a(String r2, Context r3) {
            f r0 = new f();
            this.a = r0;
            r0.a = r2;
            r0.b = r3;
        }

        public a a(int r2) {
            this.a.h = r2;
            return this;
        }

        public a b(Drawable r2) {
            this.a.d = r2;
            return this;
        }

        public void c(SVGAImageView r3) {
            f r0 = this.a;
            r0.f = new WeakReference(r3);
            SvgaLoaderInner.a.u(this.a);
        }

        public void d() {
            SvgaLoaderInner.a.u(this.a);
        }

        public a e(b r3) {
            f r0 = this.a;
            r0.j = r3.a;
            r0.k = r3.b;
            r0.i = true;
            return this;
        }

        public a f(int r2) {
            this.a.g = r2;
            return this;
        }

        public a g(Drawable r2) {
            this.a.c = r2;
            return this;
        }

        public a h(boolean r2) {
            this.a.o = r2;
            return this;
        }

        public a i(SVGAParser.b r2) {
            this.a.e = r2;
            return this;
        }

        public a j(boolean r2) {
            this.a.l = r2;
            return this;
        }

        public a k(boolean r2) {
            this.a.n = r2;
            return this;
        }
    }

    public static class b {
        int a;
        int b;

        public b() {
            this.a = -1;
            this.b = -1;
        }

        public static b a(View r2) {
            b r0 = new b();
            r0.b = r0.c(r2);
            r0.a = r0.d(r2);
            return r0;
        }

        private int b(View r6, int r7, int r8, int r9) {
            if (r6.isLayoutRequested() == false) goto L5;
        L12:
            int r10 = r8 - r9;
            if (r10 <= 0) goto L15;
            return r10;
        L15:
            int r11 = r7 - r9;
            if (r11 <= 0) goto L18;
            return r11;
        L18:
            return 0;
        L5:
            if (r8 != (-2)) goto L9;
            m.d("SVGATargetDimen", "View: " + r6 + " @id:" + r6.getId() + " layoutParams is WRAP_CONTENT", new Object[0]);
            return 0;
        L9:
            if (r8 != (-1)) goto L12;
            m.w("SVGATargetDimen", "View: " + r6 + " @id:" + r6.getId() + " layoutParams is MATCH_PARENT", new Object[0]);
            return 0;
        }

        private int c(View r4) {
            if (r4 != null) goto L5;
            return -1;
        L5:
            int r0 = r4.getPaddingTop() + r4.getPaddingBottom();
            ViewGroup.LayoutParams r1 = r4.getLayoutParams();
            if (r1 == null) goto L8;
            int r2 = r1.height;
        L10:
            return b(r4, r4.getHeight(), r2, r0);
        L8:
            r2 = 0;
            goto L10
        }

        private int d(View r4) {
            if (r4 != null) goto L5;
            return -1;
        L5:
            int r0 = r4.getPaddingLeft() + r4.getPaddingRight();
            ViewGroup.LayoutParams r1 = r4.getLayoutParams();
            if (r1 == null) goto L8;
            int r2 = r1.width;
        L10:
            return b(r4, r4.getWidth(), r2, r0);
        L8:
            r2 = 0;
            goto L10
        }
    }

    public f() {
        this.g = -1;
        this.h = -1;
        this.i = true;
        this.j = -1;
        this.k = -1;
        this.p = true;
    }

    public static a a(String r1, Context r2) {
        return new a(r1, r2);
    }
}
