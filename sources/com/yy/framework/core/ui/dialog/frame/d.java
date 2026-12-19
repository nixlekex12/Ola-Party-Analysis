package com.yy.framework.core.ui.dialog.frame;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.StyleRes;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class d implements f {
    private final int a;
    protected View b;
    private boolean c;

    @Nullable
    private DialogInterface.OnDismissListener d;
    private int f;
    private int g;
    private int h;
    private float i;
    private boolean j;

    @Nullable
    private Dialog k;

    @StyleRes
    private int l;

    @StyleRes
    private int m;

    public static abstract class a<T> {

        @NotNull
        private Context a;

        @Nullable
        private DialogInterface.OnDismissListener b;
        private int c;
        private int d;
        private int e;
        private float f;
        private int g;
        private int h;
        private boolean i;

        @StyleRes
        private int j;

        @StyleRes
        private int k;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            this.a = r2;
            this.c = 17;
            this.d = -2;
            this.e = -2;
            this.f = 0.5f;
            this.h = -1;
            this.i = true;
            this.j = -1;
            this.k = -1;
        }

        public abstract T a();

        protected final int b(int r2) {
            int r0 = this.g;
            if (r0 > 0) goto L5;
            return r2;
        L5:
            return r0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected void c(T r4, int r5) {
            if ((r4 instanceof d) == false) goto L5;
            d r6 = (d) r4;
        L6:
            if (r6 == null) goto L12;
            d.d(r6, this.j);
            View r7 = View.inflate(this.a, r5, null);
            Intrinsics.checkNotNullExpressionValue(r7, "inflate(mContext, defaultLayout, null)");
            d.c(r6, r7, this.h);
            r6.p(this.c, this.d, this.e, this.f);
            d.e(r6, this.k);
            DialogInterface.OnDismissListener r8 = this.b;
            if (r8 == null) goto L10;
            Intrinsics.e(r8);
            r6.l(r8);
        L10:
            d.b(r6, this.i);
            return;
        L12:
            return;
        L5:
            r6 = null;
            goto L6
        }

        @NotNull
        public final a<T> d(int r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final a<T> e(int r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final a<T> f(int r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final a<T> g(@StyleRes int r1) {
            this.j = r1;
            return this;
        }

        @NotNull
        public final a<T> h(@StyleRes int r1) {
            this.k = r1;
            return this;
        }
    }

    public d(int r1) {
        this.a = r1;
        this.c = true;
        this.f = 17;
        this.i = 0.5f;
        this.l = -1;
        this.m = -1;
    }

    public static /* synthetic */ void a(d r0, DialogInterface r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ void b(d r0, boolean r1) {
        r0.j(r1);
    }

    public static final /* synthetic */ void c(d r0, View r1, int r2) {
        r0.m(r1, r2);
    }

    public static final /* synthetic */ void d(d r0, int r1) {
        r0.n(r1);
    }

    public static final /* synthetic */ void e(d r0, int r1) {
        r0.o(r1);
    }

    private static final void h(d r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        DialogInterface.OnDismissListener r0 = r1.d;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.onDismiss(r2);
    L5:
        r1.i();
    }

    @SuppressLint({"ResourceType"})
    private final void j(boolean r3) {
        this.j = r3;
        if (r3 == false) goto L5;
        return;
    L5:
        if (this.k == null) goto L7;
        return;
    L7:
        if (this.l <= 0) goto L9;
        com.yy.framework.core.ui.dialog.frame.YYDialog.b r4 = new com.yy.framework.core.ui.dialog.frame.YYDialog.b(f().getContext(), this.l);
    L10:
        init(r4);
        return;
    L9:
        r4 = new com.yy.framework.core.ui.dialog.frame.YYDialog.b(f().getContext());
        goto L10
    }

    private final void m(View r1, int r2) {
        k(r1);
        if (r2 <= 0) goto L6;
        f().setBackgroundResource(r2);
        return;
    }

    private final void n(@StyleRes int r1) {
        this.l = r1;
    }

    private final void o(@StyleRes int r1) {
        this.m = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @NotNull
    protected final View f() {
        View r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mRootView");
        return null;
    }

    @NotNull
    protected final View g() {
        return f();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return this.a;
    }

    public abstract void i();

    @Override // com.yy.framework.core.ui.dialog.frame.f
    @SuppressLint({"ResourceType"})
    public void init(@Nullable Dialog r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Window r0 = r4.getWindow();
        if (r0 != null) goto L7;
        return;
    L7:
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = this.f;
        r1.width = this.g;
        r1.height = this.h;
        r0.setAttributes(r1);
        r4.setCancelable(this.c);
        r4.setCanceledOnTouchOutside(this.c);
        r0.setDimAmount(this.i);
        r0.setContentView(f());
        int r2 = this.m;
        if (r2 <= 0) goto L10;
        r0.setWindowAnimations(r2);
    L10:
        this.k = r4;
        r4.setOnDismissListener(new c(this));
    }

    protected final void k(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void l(@NotNull DialogInterface.OnDismissListener r2) {
        Intrinsics.checkNotNullParameter(r2, "onDismissListener");
        this.d = r2;
    }

    protected final void p(int r1, int r2, int r3, float r4) {
        this.f = r1;
        this.g = r2;
        this.h = r3;
        this.i = r4;
    }
}
