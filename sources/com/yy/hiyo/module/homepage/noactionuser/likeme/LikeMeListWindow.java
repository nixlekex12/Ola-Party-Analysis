package com.yy.hiyo.module.homepage.noactionuser.likeme;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.api.rrec.GetGoodChannels4IncreaseReq;
import net.ihago.room.api.rrec.GetGoodChannels4IncreaseRes;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LikeMeListWindow extends DefaultWindow {

    @NotNull
    public static final a m = null;

    @NotNull
    private Context a;
    private final int b;

    @Nullable
    private g0 c;

    @NotNull
    private List<Object> d;
    private me.drakeet.multitype.f f;

    @NotNull
    private final com.yy.hiyo.home.databinding.b g;
    private View h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<RoomTabItem, LikeMeListViewHolder> {
        b() {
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
        protected LikeMeListViewHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            com.yy.hiyo.home.databinding.a r5 = com.yy.hiyo.home.databinding.a.c(r3, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
            return new LikeMeListViewHolder(r5);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<GetGoodChannels4IncreaseRes> {
        final /* synthetic */ LikeMeListWindow d;

        c(LikeMeListWindow r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.d("LikeMeListWindow", "switchKtv error code:" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("LikeMeListWindow", "switchKtv timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetGoodChannels4IncreaseRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetGoodChannels4IncreaseRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            m.l("LikeMeListWindow", "get like me list onResponse,code:" + r4 + ", msg:" + r6 + ", result:" + r3, new Object[0]);
            if (r.u(r4) == false) goto L6;
            LikeMeListWindow r5 = this.d;
            List<RoomTabItem> r7 = r3.channels;
            Intrinsics.checkNotNullExpressionValue(r7, "message.channels");
            r5.Fc(r7);
            return;
        }
    }

    static {
        m = new a(null);
    }

    public LikeMeListWindow(@NotNull Context r3, int r4, @Nullable g0 r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        super(r3, r5, r6);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = new ArrayList();
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.home.databinding.b r9 = com.yy.hiyo.home.databinding.b.c(r8, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(null, Lay…ListPageBinding::inflate)");
        this.g = r9;
        this.i = k.b(new LikeMeListWindow$mStatusLayout$2(this));
        this.j = k.b(new LikeMeListWindow$mLikeMeRv$2(this));
        this.k = k.b(new LikeMeListWindow$noDataLayout$2(this));
        this.l = k.b(new LikeMeListWindow$noDataBtn$2(this));
        Ac();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.home.databinding.b.c(r10, null, false);
        goto L7
    }

    private final void Ac() {
        YYLinearLayout r0 = this.g.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.h = r0;
        Cc();
        getMStatusLayout().showLoading();
        getDataList();
        getMLikeMeRv().setLayoutManager(new LinearLayoutManager(getContext()));
        getMLikeMeRv().setHasFixedSize(true);
        getMLikeMeRv().addItemDecoration(new h(x0.b(R.color.color_eeeeee)));
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.f = r1;
        r1.w(RoomTabItem.class, new b());
        me.drakeet.multitype.f r2 = this.f;
        View r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("mAdapter");
        r2 = null;
    L5:
        r2.y(this.d);
        YYRecyclerView r4 = getMLikeMeRv();
        me.drakeet.multitype.f r5 = this.f;
        if (r5 != null) goto L8;
        Intrinsics.x("mAdapter");
        r5 = null;
    L8:
        r4.setAdapter(r5);
        getNoDataBtn().setOnClickListener(new f());
        ViewGroup r6 = getBaseLayer();
        View r7 = this.h;
        if (r7 != null) goto L11;
        Intrinsics.x("mRootView");
    L12:
        r6.addView(r3);
        return;
    L11:
        r3 = r7;
        goto L12
    }

    private static final void Bc(View r1) {
        v.r().a(com.yy.hiyo.mixmodule.base.b.p);
        com.yy.hiyo.module.homepage.noactionuser.likeme.b.a.d();
    }

    private final void Cc() {
        this.g.g.setLeftTitle(x0.k(R.string.someone_secretly_like_you_window_title));
        this.g.g.C3(R.drawable.icon_nav_back, new g());
    }

    private static final void Ec(View r2) {
        com.yy.hiyo.newhome.v5.d.a.c((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
    }

    private final void getDataList() {
        r.o().H(new GetGoodChannels4IncreaseReq.Builder().limit(Integer.valueOf(this.b)).build(), new c(this));
    }

    private final YYRecyclerView getMLikeMeRv() {
        return (YYRecyclerView) this.j.getValue();
    }

    private final CommonStatusLayout getMStatusLayout() {
        return (CommonStatusLayout) this.i.getValue();
    }

    private final YYTextView getNoDataBtn() {
        return (YYTextView) this.l.getValue();
    }

    private final YYLinearLayout getNoDataLayout() {
        return (YYLinearLayout) this.k.getValue();
    }

    public static /* synthetic */ void uc(View r0) {
        Bc(r0);
    }

    public static /* synthetic */ void wc(View r0) {
        Ec(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.home.databinding.b xc(LikeMeListWindow r0) {
        return r0.g;
    }

    public final void Fc(@NotNull List<RoomTabItem> r3) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        getMStatusLayout().hideAllStatus();
        if (r3.isEmpty() == false) goto L5;
        getNoDataLayout().setVisibility(getVisibility());
    L6:
        com.yy.hiyo.module.homepage.noactionuser.likeme.b.a.e(r3);
        return;
    L5:
        setData(r3);
        goto L6
    }

    @Nullable
    public final g0 getMCallback() {
        return this.c;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    public final void setData(@NotNull List<RoomTabItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        this.d.clear();
        this.d.addAll(r2);
        me.drakeet.multitype.f r3 = this.f;
        if (r3 != null) goto L5;
        Intrinsics.x("mAdapter");
        r3 = null;
    L5:
        r3.notifyDataSetChanged();
    }

    public final void setMCallback(@Nullable g0 r1) {
        this.c = r1;
    }

    public final void setMContext(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
