package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
class ViewBoundsCheck {
    final b a;
    a b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewBounds {
    }

    static class a {
        int a;
        int b;
        int c;
        int d;
        int e;

        a() {
        }

        void a(int r2) {
            this.a = r2 | this.a;
        }

        boolean b() {
            int r0 = this.a;
            if ((r0 & 7) != 0) goto L5;
        L7:
            int r1 = this.a;
            if ((r1 & 112) != 0) goto L10;
        L12:
            int r2 = this.a;
            if ((r2 & 1792) != 0) goto L15;
        L17:
            int r3 = this.a;
            if ((r3 & 28672) != 0) goto L20;
            return true;
        L20:
            if ((r3 & (c(this.e, this.c) << 12)) != 0) goto L24;
            return false;
        L24:
            return true;
        L15:
            if ((r2 & (c(this.e, this.b) << 8)) != 0) goto L17;
            return false;
        L10:
            if ((r1 & (c(this.d, this.c) << 4)) != 0) goto L12;
            return false;
        L5:
            if ((r0 & (c(this.d, this.b) << 0)) != 0) goto L7;
            return false;
        }

        int c(int r1, int r2) {
            if (r1 <= r2) goto L5;
            return 1;
        L5:
            if (r1 != r2) goto L8;
            return 2;
        L8:
            return 4;
        }

        void d() {
            this.a = 0;
        }

        void e(int r1, int r2, int r3, int r4) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
        }
    }

    interface b {
        View a(int r1);

        int b();

        int c();

        int d(View r1);

        int e(View r1);
    }

    ViewBoundsCheck(b r1) {
        this.a = r1;
        this.b = new a();
    }

    View a(int r9, int r10, int r11, int r12) {
        int r0 = this.a.b();
        int r1 = this.a.c();
        if (r10 <= r9) goto L5;
        int r2 = 1;
    L6:
        View r3 = null;
    L7:
        if (r9 == r10) goto L18;
        View r4 = this.a.a(r9);
        int r5 = this.a.d(r4);
        int r6 = this.a.e(r4);
        this.b.e(r0, r1, r5, r6);
        if (r11 == 0) goto L13;
        this.b.d();
        this.b.a(r11);
        if (this.b.b() == false) goto L13;
        return r4;
    L13:
        if (r12 == 0) goto L17;
        this.b.d();
        this.b.a(r12);
        if (this.b.b() == false) goto L17;
        r3 = r4;
    L17:
        r9 = r9 + r2;
        goto L7
    L18:
        return r3;
    L5:
        r2 = -1;
        goto L6
    }

    boolean b(View r6, int r7) {
        this.b.e(this.a.b(), this.a.c(), this.a.d(r6), this.a.e(r6));
        if (r7 == 0) goto L6;
        this.b.d();
        this.b.a(r7);
        return this.b.b();
    L6:
        return false;
    }
}
