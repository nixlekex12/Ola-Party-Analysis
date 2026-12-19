package com.hago.android.discover.modules.olddiscover;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hago.android.discover.databinding.r;
import com.hago.android.discover.o;
import com.hago.android.discover.p;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.framework.extension.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class OldDiscoverWindow extends DefaultWindow {

    @NotNull
    private final g0 a;

    @NotNull
    private final r b;

    public OldDiscoverWindow(@NotNull Context r5, @NotNull g0 r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callBacks");
        super(r5, r6, "OldDiscoverWindow");
        this.a = r6;
        ViewGroup r7 = getBaseLayer();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        r r9 = r.c(r2, r7, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(baseLayer…erWindowBinding::inflate)");
        this.b = r9;
        r9.b.T();
        r9.c.setOnClickListener(new b(this));
        return;
    L5:
        e = move-exception;
        c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = r.c(r10, r7, true);
        goto L7
    }

    public static /* synthetic */ void uc(OldDiscoverWindow r0, View r1) {
        wc(r0, r1);
    }

    private static final void wc(OldDiscoverWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
        o.a.p();
    }

    private final void xc() {
        if (com.yy.hiyo.login.base.utils.a.a(21) == false) goto L5;
        return;
    L5:
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(p.a.e(), "");
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public /* bridge */ /* synthetic */ View getNeedOffsetView() {
        return getNeedOffsetView();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public ConstraintLayout getNeedOffsetView() {
        ConstraintLayout r0 = this.b.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.b.b.onPageHide();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.b.b.onPageShow();
        z.i().l(y.a(com.yy.appbase.notify.a.d1));
    }
}
