package com.hago.android.discover.modules.revenue.v1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hago.android.discover.data.DiscoverRevenueType;
import com.hago.android.discover.data.i;
import com.hago.android.discover.databinding.z;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverRevenueViewV1 extends YYLinearLayout {

    @NotNull
    private final z a;
    private final int b;
    private final int c;

    @NotNull
    private final DiscoverRevenueViewV1 d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DiscoverRevenueType.values().length];
            r0[DiscoverRevenueType.CONTRIBUTION_LIST.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[DiscoverRevenueType.CHARM_LIST.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public DiscoverRevenueViewV1(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        z r6 = z.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Vie…ueItemV1Binding::inflate)");
        this.a = r6;
        this.b = -1;
        this.c = -2;
        u();
        this.d = this;
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = z.b(r7, this);
        goto L7
    }

    public static final /* synthetic */ void r(DiscoverRevenueViewV1 r0, String r1) {
        r0.s(r1);
    }

    private final void s(String r3) {
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(r3, "");
    }

    private final void z(final i r8) {
        DiscoverRevenueType r0 = r8.c();
        int r1 = a.a[r0.ordinal()];
        if (r1 != 1) goto L5;
        this.a.c.c.setImageResource(R.drawable.bg_discover_contribution);
        this.a.c.d.setImageResource(R.drawable.icon_discover_contribution);
        this.a.c.f.setText(x0.k(R.string.title_discover_contribution_list));
        ImageListView r2 = this.a.c.b;
        Intrinsics.checkNotNullExpressionValue(r2, "viewBinding.contributionView.avatarListView");
        Object r6 = null;
        ImageListView.i(r2, r.X0(r.D0(r8.a())), null, 0, 6, null);
        ConstraintLayout r3 = this.a.c.b();
        long r4 = 0;
        Function1<ConstraintLayout, Unit> r5 = new DiscoverRevenueViewV1$updateItemView$1(this, r8);
    L9:
        k.k(r3, r4, r5, 1, r6);
        return;
    L5:
        if (r1 == 2) goto L7;
        m.d("DiscoverRevenueVH", "error type for this view holder.", new Object[0]);
        return;
    L7:
        this.a.b.c.setImageResource(R.drawable.bg_discover_charm);
        this.a.b.d.setImageResource(R.drawable.icon_discover_charm);
        this.a.b.f.setText(x0.k(R.string.title_discover_charm_list));
        ImageListView r7 = this.a.b.b;
        Intrinsics.checkNotNullExpressionValue(r7, "viewBinding.charmView.avatarListView");
        r6 = null;
        ImageListView.i(r7, r.X0(r.D0(r8.a())), null, 0, 6, null);
        r3 = this.a.b.b();
        r4 = 0;
        r5 = new DiscoverRevenueViewV1$updateItemView$2(this, r8);
        goto L9
    }

    public /* bridge */ /* synthetic */ View getView() {
        return m28getView();
    }

    @NotNull
    /* JADX INFO: renamed from: getView, reason: collision with other method in class */
    public DiscoverRevenueViewV1 m28getView() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setData(@NotNull List<i> r2) {
        Intrinsics.checkNotNullParameter(r2, "revenueList");
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        z((i) r3.next());
        goto L4
    }

    public void u() {
        setOrientation(0);
        ViewGroup.MarginLayoutParams r0 = new ViewGroup.MarginLayoutParams(this.b, this.c);
        r0.topMargin = w0.d(15.0f);
        setLayoutParams(r0);
    }
}
