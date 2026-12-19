package com.yy.framework.core.ui.dialog.frame;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.StyleRes;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b<Binding> implements f {
    private final int a;

    @Nullable
    private Binding b;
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

    public static abstract class a<D, ViewBinding> {

        @NotNull
        private Context a;

        @Nullable
        private DialogInterface.OnDismissListener b;
        private boolean c;
        private int d;
        private int e;
        private int f;
        private float g;
        private int h;
        private boolean i;

        @StyleRes
        private int j;

        @StyleRes
        private int k;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            this.a = r2;
            this.c = true;
            this.d = 17;
            this.e = -2;
            this.f = -2;
            this.g = 0.5f;
            this.h = -1;
            this.i = true;
            this.j = -1;
            this.k = -1;
        }

        public abstract D a();

        /* JADX WARN: Multi-variable type inference failed */
        protected void b(D r4, ViewBinding r5) {
            if ((r4 instanceof b) == false) goto L5;
            b r6 = (b) r4;
        L6:
            if (r6 == null) goto L12;
            b.b(r6, this.c);
            b.e(r6, this.j);
            b.d(r6, r5, this.h);
            r6.u(this.d, this.e, this.f, this.g);
            b.f(r6, this.k);
            DialogInterface.OnDismissListener r7 = this.b;
            if (r7 == null) goto L10;
            Intrinsics.e(r7);
            r6.p(r7);
        L10:
            b.c(r6, this.i);
            return;
        L12:
            return;
        L5:
            r6 = null;
            goto L6
        }

        @NotNull
        public final a<D, ViewBinding> c(boolean r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final a<D, ViewBinding> d(int r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final a<D, ViewBinding> e(int r1) {
            this.f = r1;
            return this;
        }

        @NotNull
        public final a<D, ViewBinding> f(int r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final a<D, ViewBinding> g(float r1) {
            this.g = r1;
            return this;
        }

        @NotNull
        public final a<D, ViewBinding> h(boolean r1) {
            this.i = r1;
            return this;
        }

        @NotNull
        public final a<D, ViewBinding> i(@NotNull DialogInterface.OnDismissListener r2) {
            Intrinsics.checkNotNullParameter(r2, "pOnDismissListener");
            this.b = r2;
            return this;
        }

        @NotNull
        public final a<D, ViewBinding> j(@StyleRes int r1) {
            this.j = r1;
            return this;
        }

        @NotNull
        public final a<D, ViewBinding> k(@StyleRes int r1) {
            this.k = r1;
            return this;
        }
    }

    public b(int r1) {
        this.a = r1;
        this.c = true;
        this.f = 17;
        this.i = 0.5f;
        this.l = -1;
        this.m = -1;
    }

    public static /* synthetic */ void a(b r0, DialogInterface r1) {
        k(r0, r1);
    }

    public static final /* synthetic */ void b(b r0, boolean r1) {
        r0.m(r1);
    }

    public static final /* synthetic */ void c(b r0, boolean r1) {
        r0.o(r1);
    }

    public static final /* synthetic */ void d(b r0, Object r1, int r2) {
        r0.q(r1, r2);
    }

    public static final /* synthetic */ void e(b r0, int r1) {
        r0.r(r1);
    }

    public static final /* synthetic */ void f(b r0, int r1) {
        r0.s(r1);
    }

    private final View j() {
        Binding r0 = this.b;
        if ((r0 instanceof androidx.viewbinding.a) == false) goto L5;
        androidx.viewbinding.a r1 = (androidx.viewbinding.a) r0;
    L6:
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1.getRoot();
    L5:
        r1 = null;
        goto L6
    }

    private static final void k(b r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        DialogInterface.OnDismissListener r0 = r1.d;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.onDismiss(r2);
    L5:
        r1.l();
    }

    private final void m(boolean r1) {
        this.c = r1;
    }

    @SuppressLint({"ResourceType"})
    private final void o(boolean r3) {
        this.j = r3;
        if (r3 == false) goto L5;
        return;
    L5:
        if (this.k != null) goto L16;
        View r4 = j();
        if (r4 != null) goto L10;
        return;
    L10:
        if (this.l <= 0) goto L12;
        com.yy.framework.core.ui.dialog.frame.YYDialog.b r0 = new com.yy.framework.core.ui.dialog.frame.YYDialog.b(r4.getContext(), this.l);
    L13:
        init(r0);
        return;
    L12:
        r0 = new com.yy.framework.core.ui.dialog.frame.YYDialog.b(r4.getContext());
        goto L13
    }

    private final void q(Binding r2, int r3) {
        this.b = r2;
        if (r3 > 0) goto L5;
        return;
    L5:
        if ((r2 instanceof androidx.viewbinding.a) == false) goto L9;
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.viewbinding.ViewBinding");
        ((androidx.viewbinding.a) r2).getRoot().setBackgroundResource(r3);
        return;
    }

    private final void r(@StyleRes int r1) {
        this.l = r1;
    }

    private final void s(@StyleRes int r1) {
        this.m = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    public final void g() {
        if (this.j == false) goto L5;
        return;
    L5:
        Dialog r0 = this.k;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.isShowing() == false) goto L12;
        r0.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return this.a;
    }

    @Nullable
    protected final Binding h() {
        return this.b;
    }

    @Nullable
    protected final Dialog i() {
        return this.k;
    }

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
        Intrinsics.checkNotNullExpressionValue(r1, "layoutParams");
        n(r1);
        r0.setAttributes(r1);
        float r2 = this.i;
        if (r2 != (-1.0f)) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == true) goto L13;
        r0.setDimAmount(r2);
    L13:
        int r5 = this.m;
        if (r5 <= 0) goto L16;
        r0.setWindowAnimations(r5);
    L16:
        View r6 = j();
        if (r6 == null) goto L19;
        r0.setContentView(r6);
    L19:
        t(r0);
        r4.setCancelable(this.c);
        r4.setCanceledOnTouchOutside(this.c);
        this.k = r4;
        r4.setOnDismissListener(new com.yy.framework.core.ui.dialog.frame.a(this));
        return;
    L10:
        r3 = false;
        goto L11
    }

    public abstract void l();

    public void n(@NotNull WindowManager.LayoutParams r2) {
        Intrinsics.checkNotNullParameter(r2, "layoutParams");
    }

    public final void p(@NotNull DialogInterface.OnDismissListener r2) {
        Intrinsics.checkNotNullParameter(r2, "onDismissListener");
        this.d = r2;
    }

    public void t(@NotNull Window r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
    }

    protected final void u(int r1, int r2, int r3, float r4) {
        this.f = r1;
        this.g = r2;
        this.h = r3;
        this.i = r4;
    }

    public final void v() {
        if (this.j == false) goto L5;
        return;
    L5:
        Dialog r0 = this.k;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.isShowing() == true) goto L12;
        r0.show();
        return;
    }
}
