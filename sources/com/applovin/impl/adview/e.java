package com.applovin.impl.adview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends View {
    protected float a;
    protected final Context b;

    public static final enum a extends Enum {
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a f = null;
        private static final /* synthetic */ a[] g = null;
        private final int a;

        static {
            b = new a("WHITE_ON_BLACK", 0, 0);
            c = new a("WHITE_ON_TRANSPARENT", 1, 1);
            d = new a("INVISIBLE", 2, 2);
            f = new a("TRANSPARENT_SKIP", 3, 3);
            g = a();
        }

        private a(String r1, int r2, int r3) {
            super(r1, r2);
            this.a = r3;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{b, c, d, f};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) g.clone();
        }

        public int b() {
            return this.a;
        }
    }

    protected e(Context r2) {
        super(r2);
        this.a = 1.0f;
        this.b = r2;
    }

    public static e a(a r1, Context r2) {
        if (r1.equals(a.d) == false) goto L6;
        return new h(r2);
    L6:
        if (r1.equals(a.c) == false) goto L9;
        return new i(r2);
    L9:
        if (r1.equals(a.f) == false) goto L12;
        return new j(r2);
    L12:
        return new n(r2);
    }

    public void a(int r2) {
        setViewScale(r2 / 30.0f);
        ViewGroup.LayoutParams r3 = getLayoutParams();
        if (r3 == null) goto L6;
        r3.width = (int) getSize();
        r3.height = (int) getSize();
        return;
    }

    public float getSize() {
        return this.a * 30.0f;
    }

    public abstract a getStyle();

    public void setViewScale(float r1) {
        this.a = r1;
    }
}
