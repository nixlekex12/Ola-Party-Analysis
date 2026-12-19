package com.yy.hiyo.relation.symbol.widget;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.im.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class d implements com.yy.framework.core.ui.dialog.frame.f {
    private final long a;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h b;
    private com.yy.hiyo.relation.databinding.a c;
    private Dialog d;

    public d(long r2, @NotNull com.yy.framework.core.ui.dialog.frame.h r4) {
        Intrinsics.checkNotNullParameter(r4, "dialogManager");
        this.a = r2;
        this.b = r4;
    }

    public static /* synthetic */ void a(d r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(d r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void c(d r0, View r1) {
        e(r0, r1);
    }

    private final void d() {
        com.yy.hiyo.relation.databinding.a r0 = this.c;
        com.yy.hiyo.relation.databinding.a r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.f.setOnClickListener(new a(this));
        com.yy.hiyo.relation.databinding.a r2 = this.c;
        if (r2 != null) goto L8;
        Intrinsics.x("binding");
        r2 = null;
    L8:
        r2.c.setOnClickListener(new b(this));
        com.yy.hiyo.relation.databinding.a r3 = this.c;
        if (r3 != null) goto L11;
        Intrinsics.x("binding");
    L12:
        r1.b.setOnClickListener(new c(this));
        return;
    L11:
        r1 = r3;
        goto L12
    }

    private static final void e(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.a();
    }

    private static final void f(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.a();
        if (com.yy.framework.core.ui.dialog.frame.h.n() == false) goto L5;
        com.yy.framework.core.ui.dialog.frame.YYDialog.b.hideAllDialog();
    L5:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.b0());
        com.yy.hiyo.relation.base.symbol.a.a.e(r2.a);
    }

    private static final void g(d r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.b.a();
        com.yy.appbase.im.b r5 = new com.yy.appbase.im.b(r3.a, 0);
        ((r) ServiceManagerProxy.getService(r.class)).cJ(r5);
        com.yy.hiyo.relation.base.symbol.a.a.f(r3.a);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ int getId() {
        return com.yy.framework.core.ui.dialog.frame.e.b(this);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        this.d = r5;
        LayoutInflater r0 = LayoutInflater.from(r5.getContext());
        Window r1 = r5.getWindow();
        com.yy.hiyo.relation.databinding.a r2 = null;
        if (r1 == null) goto L5;
        View r3 = r1.getDecorView();
    L7:
        if ((r3 instanceof ViewGroup) == false) goto L9;
        ViewGroup r4 = (ViewGroup) r3;
    L10:
        com.yy.hiyo.relation.databinding.a r6 = com.yy.hiyo.relation.databinding.a.c(r0, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(\n            Lay…iewGroup, false\n        )");
        this.c = r6;
        if (r6 != null) goto L13;
        Intrinsics.x("binding");
        r6 = null;
    L13:
        YYConstraintLayout r7 = r6.b();
        com.yy.hiyo.relation.databinding.a r8 = this.c;
        if (r8 != null) goto L16;
        Intrinsics.x("binding");
    L17:
        r5.setContentView(r7, r2.b().getLayoutParams());
        d();
        return;
    L16:
        r2 = r8;
        goto L17
    L9:
        r4 = null;
        goto L10
    L5:
        r3 = null;
        goto L7
    }
}
