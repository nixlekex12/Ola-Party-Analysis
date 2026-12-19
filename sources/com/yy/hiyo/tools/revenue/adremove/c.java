package com.yy.hiyo.tools.revenue.adremove;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.hgrouter.HgRouter;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.y4;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.tools.revenue.databinding.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout {

    @NotNull
    private final o d;
    private boolean f;

    public c(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        LayoutInflater r2 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        o r6 = o.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …ontainerBinding::inflate)");
        this.d = r6;
        r6.c.setOnClickListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = o.c(r7, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(c r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(c r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.f = true;
        if (y4.b.b() == true) goto L5;
        r2.d.d.setText(x0.k(R.string.btn_remove_ad_wait));
    L5:
        com.yy.hiyo.wallet.base.g r4 = (com.yy.hiyo.wallet.base.g) HgRouter.g(com.yy.hiyo.wallet.base.g.class);
        if (r4 == null) goto L9;
        YYFrameLayout r0 = r2.d.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.webContainer");
        r4.Eo(r2, r0);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f == true) goto L5;
    L9:
        this.d.d.setText(x0.k(R.string.btn_remove_ad));
        this.f = false;
        return;
    L5:
        if (y4.b.b() == true) goto L9;
        com.yy.hiyo.wallet.base.g r0 = (com.yy.hiyo.wallet.base.g) HgRouter.g(com.yy.hiyo.wallet.base.g.class);
        if (r0 == null) goto L9;
        r0.P8(1);
        goto L9
    }

    public final void t3() {
        int r0 = this.d.f.getChildCount();
        if (r0 <= 0) goto L8;
        View r1 = this.d.f.getChildAt(r0 - 1);
        if ((r1 instanceof i) == false) goto L9;
        r1.requestFocus();
        return;
    L9:
        return;
    }
}
