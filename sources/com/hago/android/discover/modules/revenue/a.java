package com.hago.android.discover.modules.revenue;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.hago.android.discover.data.DiscoverRevenueBlockData;
import com.hago.android.discover.databinding.n;
import com.hago.android.discover.modules.revenue.v1.DiscoverRevenueViewV1;
import com.hago.android.discover.modules.revenue.v2.DiscoverRevenueViewV2;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.framework.extension.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class a extends BaseItemBinder.ViewHolder<DiscoverRevenueBlockData> {

    @NotNull
    public static final C0404a g = null;

    @NotNull
    private final n b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @Nullable
    private DiscoverRevenueViewV1 d;

    @Nullable
    private DiscoverRevenueViewV2 f;

    /* JADX INFO: renamed from: com.hago.android.discover.modules.revenue.a$a, reason: collision with other inner class name */
    public static final class C0404a {

        /* JADX INFO: renamed from: com.hago.android.discover.modules.revenue.a$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0405a extends BaseItemBinder<DiscoverRevenueBlockData, a> {
            C0405a() {
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected a q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                n r8 = n.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inflate\n                )");
                return new a(r8);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = n.c(r9, r6, false);
                goto L7
            }
        }

        private C0404a() {
        }

        public /* synthetic */ C0404a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<DiscoverRevenueBlockData, a> a() {
            return new C0405a();
        }
    }

    static {
        g = new C0404a(null);
    }

    public a(@NotNull n r2) {
        Intrinsics.checkNotNullParameter(r2, "viewBinding");
        super(r2.b());
        this.b = r2;
        this.c = new com.yy.base.event.kvo.helper.a(this);
    }

    @KvoMethodAnnotation(name = "revenue_list", sourceClass = DiscoverRevenueBlockData.class)
    public final void onRevenueListChanged(@NotNull b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.base.event.kvo.list.a r7 = (com.yy.base.event.kvo.list.a) r6.o();
        if (r7 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        return;
    L12:
        if (r7.size() <= 1) goto L32;
        DiscoverRevenueViewV2 r0 = this.f;
        if (r0 == null) goto L27;
        if (r0.getParent() == null) goto L27;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L27;
        ViewParent r2 = r0.getParent();     // Catch: Exception -> L21
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L21
        ((ViewGroup) r2).removeView(r0);     // Catch: Exception -> L21
    L21:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L27;
        throw e;
    L27:
        if (this.d != null) goto L29;
        Context r3 = this.b.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.root.context");
        this.d = new DiscoverRevenueViewV1(r3);
        this.b.b().addView(this.d);
    L29:
        DiscoverRevenueViewV1 r4 = this.d;
        if (r4 == null) goto L56;
        r4.setData(r7);
        return;
    L56:
        return;
    L32:
        DiscoverRevenueViewV1 r5 = this.d;
        if (r5 == null) goto L46;
        if (r5.getParent() == null) goto L46;
        if ((r5.getParent() instanceof ViewGroup) == false) goto L46;
        ViewParent r8 = r5.getParent();     // Catch: Exception -> L40
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L40
        ((ViewGroup) r8).removeView(r5);     // Catch: Exception -> L40
    L40:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L46;
        throw e;
    L46:
        if (this.f != null) goto L48;
        Context r9 = this.b.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "viewBinding.root.context");
        this.f = new DiscoverRevenueViewV2(r9);
        this.b.b().addView(this.f);
    L48:
        DiscoverRevenueViewV2 r10 = this.f;
        if (r10 == null) goto L58;
        r10.setData(r7);
        return;
    L58:
        return;
    L5:
        if (r7.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        this.c.d(getData());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.c.a();
    }
}
