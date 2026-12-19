package com.hago.android.discover.modules.match.matchtool.nearby;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class d implements f {
    private Dialog a;
    private com.hago.android.discover.databinding.a b;

    @Nullable
    private Function0<Unit> c;

    @Nullable
    private Function0<Unit> d;

    @Nullable
    private Function0<Unit> f;

    @Nullable
    private Function1<? super com.hago.android.discover.databinding.a, Unit> g;

    public static final class a implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            Function0<Unit> r3 = this.a.d();
            if (r3 == null) goto L6;
            r3.invoke();
            return;
        }
    }

    public d() {
    }

    public static /* synthetic */ void a(d r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(d r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void c(d r0, View r1) {
        f(r0, r1);
    }

    private final void e() {
        com.hago.android.discover.databinding.a r0 = this.b;
        com.hago.android.discover.databinding.a r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.c.setOnClickListener(new com.hago.android.discover.modules.match.matchtool.nearby.a(this));
        com.hago.android.discover.databinding.a r2 = this.b;
        if (r2 != null) goto L8;
        Intrinsics.x("binding");
        r2 = null;
    L8:
        r2.d.setOnClickListener(new b(this));
        com.hago.android.discover.databinding.a r3 = this.b;
        if (r3 != null) goto L11;
        Intrinsics.x("binding");
    L12:
        r1.b.setOnClickListener(new c(this));
        return;
    L11:
        r1 = r3;
        goto L12
    }

    private static final void f(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.a;
        if (r2 != null) goto L5;
        Intrinsics.x("mDialog");
        r2 = null;
    L5:
        r2.dismiss();
        Function0<Unit> r3 = r0.f;
        if (r3 == null) goto L9;
        r3.invoke();
        return;
    }

    private static final void g(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.a;
        if (r2 != null) goto L5;
        Intrinsics.x("mDialog");
        r2 = null;
    L5:
        r2.dismiss();
        Function0<Unit> r3 = r0.d;
        if (r3 == null) goto L9;
        r3.invoke();
        return;
    }

    private static final void h(d r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Dialog r3 = r1.a;
        if (r3 != null) goto L5;
        Intrinsics.x("mDialog");
        r3 = null;
    L5:
        r3.dismiss();
        e.G(((h) ServiceManagerProxy.getService(h.class)).mN().getActivity(), new a(r1), "");
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Nullable
    public final Function0<Unit> d() {
        return this.c;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.b2;
    }

    public final void i(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r6) {
        Intrinsics.checkNotNullParameter(r6, "dialog");
        this.a = r6;
        LayoutInflater r0 = LayoutInflater.from(r6.getContext());
        Window r1 = r6.getWindow();
        com.hago.android.discover.databinding.a r2 = null;
        if (r1 == null) goto L5;
        View r3 = r1.getDecorView();
    L7:
        if ((r3 instanceof ViewGroup) == false) goto L9;
        ViewGroup r4 = (ViewGroup) r3;
    L10:
        com.hago.android.discover.databinding.a r5 = com.hago.android.discover.databinding.a.c(r0, r4, false);
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(\n            Lay…iewGroup, false\n        )");
        this.b = r5;
        Function1<? super com.hago.android.discover.databinding.a, Unit> r7 = this.g;
        if (r7 == null) goto L15;
        if (r5 != null) goto L14;
        Intrinsics.x("binding");
        r5 = null;
    L14:
        r7.invoke(r5);
    L15:
        com.hago.android.discover.databinding.a r8 = this.b;
        if (r8 != null) goto L18;
        Intrinsics.x("binding");
    L19:
        r6.setContentView(r2.b());
        r6.setCancelable(false);
        e();
        return;
    L18:
        r2 = r8;
        goto L19
    L9:
        r4 = null;
        goto L10
    L5:
        r3 = null;
        goto L7
    }

    public final void j(@Nullable Function1<? super com.hago.android.discover.databinding.a, Unit> r1) {
        this.g = r1;
    }

    public final void k(@Nullable Function0<Unit> r1) {
        this.c = r1;
    }
}
