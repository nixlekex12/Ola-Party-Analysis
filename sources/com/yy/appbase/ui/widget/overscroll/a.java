package com.yy.appbase.ui.widget.overscroll;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class a extends h {

    /* JADX INFO: renamed from: com.yy.appbase.ui.widget.overscroll.a$a, reason: collision with other inner class name */
    protected static class C0780a extends h.a {
        public C0780a() {
            this.a = View.TRANSLATION_X;
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.a
        protected void a(View r2) {
            this.b = r2.getTranslationX();
            this.c = r2.getWidth();
        }
    }

    protected static class b extends h.e {
        protected b() {
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.e
        public boolean a(View r4, MotionEvent r5) {
            boolean r1 = false;
            if (r5.getHistorySize() != 0) goto L5;
            return false;
        L5:
            float r0 = r5.getY(0) - r5.getHistoricalY(0, 0);
            float r2 = r5.getX(0) - r5.getHistoricalX(0, 0);
            if (Math.abs(r2) >= Math.abs(r0)) goto L8;
            return false;
        L8:
            this.a = r4.getTranslationX();
            this.b = r2;
            if (r2 <= 0.0f) goto L11;
            r1 = true;
        L11:
            this.c = r1;
            return true;
        }
    }

    public a(c r4) {
        this(r4, 1.5f, 1.0f, -2.0f);
    }

    public a(c r1, float r2, float r3, float r4) {
        super(r1, r4, r2, r3);
    }

    @Override // com.yy.appbase.ui.widget.overscroll.h
    protected h.a b() {
        return new C0780a();
    }

    @Override // com.yy.appbase.ui.widget.overscroll.h
    protected h.e c() {
        return new b();
    }

    @Override // com.yy.appbase.ui.widget.overscroll.h
    protected void f(View r1, float r2) {
        r1.setTranslationX(r2);
    }

    @Override // com.yy.appbase.ui.widget.overscroll.h
    protected void g(View r1, float r2, MotionEvent r3) {
        r1.setTranslationX(r2);
        r3.offsetLocation(r2 - r3.getX(0), 0.0f);
    }
}
