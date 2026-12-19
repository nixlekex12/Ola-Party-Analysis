package com.yy.base.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes5.dex */
public class ToastUtils {
    private static volatile c a;

    private static class ToastView extends YYFrameLayout {
        private TextView a;

        public ToastView(@NonNull Context r2) {
            this(r2, null);
        }

        public ToastView(@NonNull Context r2, @Nullable AttributeSet r3) {
            super(r2, r3);
            addView(View.inflate(r2, R.layout.layout_custom_toast, null));
            this.a = (TextView) findViewById(R.id.toastText);
        }

        public void setText(@StringRes int r2) {
            this.a.setText(r2);
        }

        public void setText(CharSequence r2) {
            this.a.setText(r2);
        }
    }

    class a implements Runnable {
        final /* synthetic */ CharSequence a;
        final /* synthetic */ int b;
        final /* synthetic */ Context c;
        final /* synthetic */ int d;

        a(CharSequence r1, int r2, Context r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("ToastUtils", "%s", new Object[]{this.a});
            if (ToastUtils.g() == false) goto L6;
            ToastUtils.a().c(this.a, this.b);
            return;
        L6:
            if (ToastUtils.c() == true) goto L8;
        L13:
            Toast r0 = Toast.makeText(this.c, this.a, this.b);
            int r1 = this.d;
            if (r1 <= 0) goto L16;
            r0.setGravity(r1, 0, 0);
        L16:
            ToastUtils.d(r0);
            return;
        L8:
            if (b1.b() == true) goto L13;
            r0 = new Toast(this.c);
            ToastView r2 = ToastUtils.b(this.c);
            r2.setText(this.a);
            int r3 = this.d;
            if (r3 <= 0) goto L12;
            r0.setGravity(r3, 0, 0);
        L12:
            r0.setView(r2);
            r0.setMargin(0.0f, 0.05f);
            r0.setDuration(this.b);
            goto L16
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ Activity c;

        b(int r1, int r2, Activity r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("ToastUtils", "%s", new Object[]{Integer.valueOf(this.a)});
            if (ToastUtils.g() == false) goto L6;
            ToastUtils.a().c(x0.k(this.a), this.b);
            return;
        L6:
            if (ToastUtils.c() == true) goto L8;
        L10:
            Toast r0 = Toast.makeText(this.c, this.a, this.b);
        L11:
            ToastUtils.d(r0);
            return;
        L8:
            if (b1.b() == true) goto L10;
            r0 = new Toast(this.c);
            ToastView r1 = ToastUtils.b(this.c);
            r1.setText(this.a);
            r0.setView(r1);
            r0.setMargin(0.0f, 0.05f);
            r0.setDuration(this.b);
            goto L11
        }
    }

    public interface c {
        boolean a();

        boolean b();

        void c(CharSequence r1, int r2);
    }

    static /* bridge */ /* synthetic */ c a() {
        return a;
    }

    static /* bridge */ /* synthetic */ ToastView b(Context r0) {
        return e(r0);
    }

    static /* bridge */ /* synthetic */ boolean c() {
        return f();
    }

    static /* bridge */ /* synthetic */ void d(Toast r0) {
        i(r0);
    }

    private static ToastView e(Context r1) {
        return new ToastView(r1);
    }

    private static boolean f() {
        if (a != null) goto L5;
    L7:
        return false;
    L5:
        if (a.a() == false) goto L7;
        return true;
    }

    public static boolean g() {
        if (Build.VERSION.SDK_INT != 25) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L11;
        return false;
    L11:
        if (a != null) goto L13;
        return false;
    L13:
        if (a.b() == false) goto L18;
        return true;
    L18:
        return false;
    L5:
        if (p1.k(Build.BRAND, "Meizu") == true) goto L8;
        r0 = false;
        goto L9
    }

    public static void h(c r0) {
        a = r0;
    }

    private static void i(Toast r1) {
        r1.show();     // Catch: SecurityException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("ToastUtils", e);
    }

    public static void j(int r1) {
        n(com.yy.base.g.b, x0.k(r1));
    }

    @SuppressLint({"ToastUsage"})
    public static void k(Activity r1, @StringRes int r2, int r3) {
        if (r1 != null) goto L4;
        return;
    L4:
        b r0 = new b(r2, r3, r1);
        if (com.yy.base.taskexecutor.u.O() == true) goto L7;
        com.yy.base.taskexecutor.u.W(r0);
        return;
    L7:
        r0.run();
    }

    public static void l(Context r2, @StringRes int r3) {
        p(r2, x0.k(r3), 0, -1);
    }

    public static void m(Context r1, @StringRes int r2, int r3) {
        p(r1, x0.k(r2), r3, -1);
    }

    public static void n(Context r2, CharSequence r3) {
        p(r2, r3, 0, -1);
    }

    public static void o(Context r1, CharSequence r2, int r3) {
        p(r1, r2, r3, -1);
    }

    @SuppressLint({"ToastUsage"})
    public static void p(Context r1, CharSequence r2, int r3, int r4) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r.e(r2) == true) goto L13;
        a r0 = new a(r2, r3, r1, r4);
        if (com.yy.base.taskexecutor.u.O() == true) goto L9;
        com.yy.base.taskexecutor.u.W(r0);
        return;
    L9:
        r0.run();
        return;
    }

    public static void q(Context r1, String r2, int r3) {
        p(r1, r2, r3, -1);
    }

    public static void r(CharSequence r2) {
        o(com.yy.base.g.b, r2, 0);
    }
}
