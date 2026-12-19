package com.hago.android.discover.modules.revenue.v2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.hago.android.discover.data.i;
import com.hago.android.discover.databinding.a0;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverRevenueViewV2 extends YYConstraintLayout {

    @NotNull
    private final a0 d;
    private final int f;
    private final int g;

    @NotNull
    private final DiscoverRevenueViewV2 h;

    public DiscoverRevenueViewV2(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        a0 r6 = a0.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Vie…ueItemV2Binding::inflate)");
        this.d = r6;
        this.f = -1;
        this.g = -2;
        t3();
        this.h = this;
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = a0.b(r7, this);
        goto L7
    }

    public static final /* synthetic */ void r3(DiscoverRevenueViewV2 r0, String r1) {
        r0.s3(r1);
    }

    private final void s3(String r3) {
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(r3, "");
    }

    public /* bridge */ /* synthetic */ View getView() {
        return m29getView();
    }

    @NotNull
    /* JADX INFO: renamed from: getView, reason: collision with other method in class */
    public DiscoverRevenueViewV2 m29getView() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setData(@NotNull List<i> r8) {
        Intrinsics.checkNotNullParameter(r8, "revenueList");
        final i r9 = (i) r.h0(r8);
        ImageListView r1 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r1, "viewBinding.avatarListView");
        ImageListView.i(r1, r.X0(r.D0(r9.a())), null, 0, 6, null);
        k.k(this.d.getRoot(), 0, new AnonymousClass1(this, r9), 1, null);
    }

    public void t3() {
        setBackgroundResource(R.drawable.bg_discover_multiple_revenue);
        ViewGroup.MarginLayoutParams r0 = new ViewGroup.MarginLayoutParams(this.f, this.g);
        r0.topMargin = w0.d(10.0f);
        setLayoutParams(r0);
    }
}
