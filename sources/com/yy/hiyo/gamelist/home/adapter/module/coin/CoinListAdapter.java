package com.yy.hiyo.gamelist.home.adapter.module.coin;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.x2c.X2CUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class CoinListAdapter extends RecyclerView.Adapter<a> {

    @NotNull
    private static final b l = null;
    private static final int m = 0;
    private static final int n = 0;
    private int i;

    @NotNull
    private final List<CoinBannerItemData> j;

    @NotNull
    private final kotlin.j k;

    public final class a extends RecyclerView.a0 {

        @NotNull
        private RecycleImageView b;

        @NotNull
        private YYTextView c;

        @Nullable
        private CoinBannerItemData d;
        final /* synthetic */ CoinListAdapter f;

        public a(@NotNull final CoinListAdapter r3, View r4) {
            Intrinsics.checkNotNullParameter(r4, "rootView");
            this.f = r3;
            super(r4);
            View r0 = r4.findViewById(R.id.iv_cover);
            Intrinsics.checkNotNullExpressionValue(r0, "rootView.findViewById(R.id.iv_cover)");
            this.b = (RecycleImageView) r0;
            View r5 = r4.findViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(r5, "rootView.findViewById(R.id.tv_title)");
            this.c = (YYTextView) r5;
            this.b.setOnClickListener(new k(this, r3));
        }

        public static /* synthetic */ void s(a r0, CoinListAdapter r1, View r2) {
            t(r0, r1, r2);
        }

        private static final void t(a r0, CoinListAdapter r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "this$1");
            CoinBannerItemData r3 = r0.d;
            if (r3 == null) goto L6;
            CoinListAdapter.s(r1).d(r3);
            return;
        }

        public final void u(@NotNull CoinBannerItemData r8) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
            this.d = r8;
            RecycleImageView r0 = this.b;
            String r1 = r8.bannerUrl;
            if (r1 == null) goto L5;
            String r2 = CommonExtensionsKt.E(r1, CoinListAdapter.r(this.f) - CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(85).intValue(), false, 4, null);
        L6:
            com.yy.base.imageloader.g.Q(r0, r2);
            this.c.setText(r8.name);
            com.yy.hiyo.gamelist.home.adapter.module.coin.b r3 = com.yy.hiyo.gamelist.home.adapter.module.coin.b.a;
            String r9 = r8.itemId;
            Intrinsics.checkNotNullExpressionValue(r9, "data.itemId");
            r3.b(r9);
            return;
        L5:
            r2 = null;
            goto L6
        }
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new b(null);
        int r0 = com.yy.hiyo.gamelist.home.ui.k.d();
        m = r0;
        n = (int) ((r0 * 100.0f) / 360);
    }

    public CoinListAdapter() {
        this.i = n;
        this.j = new ArrayList();
        this.k = kotlin.k.b(CoinListAdapter$mClickRoute$2.INSTANCE);
    }

    public static final /* synthetic */ int r(CoinListAdapter r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.route.a s(CoinListAdapter r0) {
        return r0.t();
    }

    private final com.yy.hiyo.gamelist.home.route.a t() {
        return (com.yy.hiyo.gamelist.home.route.a) this.k.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        u((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return v(r1, r2);
    }

    public final void setData(@NotNull List<CoinBannerItemData> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        this.j.clear();
        this.j.addAll(r3);
        if (r3.size() <= 3) goto L5;
        int r4 = n;
    L9:
        this.i = r4;
        return;
    L5:
        if (r3.isEmpty() == false) goto L7;
        r4 = m - w0.d(20);
        goto L9
    L7:
        r4 = (m - w0.d(20)) / r3.size();
        goto L9
    }

    public void u(@NotNull a r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        ViewGroup.LayoutParams r0 = r3.itemView.getLayoutParams();
        r0.width = this.i;
        r3.itemView.setLayoutParams(r0);
        r3.u(this.j.get(r4));
    }

    @NotNull
    public a v(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = X2CUtils.inflate(r3.getContext(), R.layout.item_home_coin_header_activities, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "rootView");
        return new a(this, r5);
    }
}
