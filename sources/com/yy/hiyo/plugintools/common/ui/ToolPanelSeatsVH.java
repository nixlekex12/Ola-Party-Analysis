package com.yy.hiyo.plugintools.common.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.plugintools.budredhead.ui.SeatItemVH;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ToolPanelSeatsVH extends BaseItemBinder.ViewHolder<com.yy.hiyo.plugintools.common.data.a> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.c c;

    @NotNull
    private final List<m1> d;

    @NotNull
    private final kotlin.j f;
    private final YYRecyclerView g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.common.ui.ToolPanelSeatsVH$a$a, reason: collision with other inner class name */
        public static final class C2235a extends BaseItemBinder<com.yy.hiyo.plugintools.common.data.a, ToolPanelSeatsVH> {
            final /* synthetic */ com.yy.hiyo.plugintools.common.callback.c b;

            C2235a(com.yy.hiyo.plugintools.common.callback.c r1) {
                this.b = r1;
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
            protected ToolPanelSeatsVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_tool_panel_seats, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new ToolPanelSeatsVH(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.plugintools.common.data.a, ToolPanelSeatsVH> a(@NotNull com.yy.hiyo.plugintools.common.callback.c r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2235a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public ToolPanelSeatsVH(@NotNull View r5, @NotNull com.yy.hiyo.plugintools.common.callback.c r6) {
        Intrinsics.checkNotNullParameter(r5, "itemView");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r5);
        this.b = r5;
        this.c = r6;
        this.d = new ArrayList();
        this.f = kotlin.k.b(new ToolPanelSeatsVH$mAdapter$2(this));
        YYRecyclerView r0 = (YYRecyclerView) r5.findViewById(R.id.seatRecy);
        this.g = r0;
        t().w(m1.class, SeatItemVH.h.a(r6));
        r0.setAdapter(t());
        r0.setLayoutManager(new GridLayoutManager(r5.getContext(), 4));
    }

    public static final /* synthetic */ List s(ToolPanelSeatsVH r0) {
        return r0.d;
    }

    private final me.drakeet.multitype.f t() {
        return (me.drakeet.multitype.f) this.f.getValue();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.plugintools.common.data.a r1) {
        u(r1);
    }

    public void u(@NotNull com.yy.hiyo.plugintools.common.data.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.d.clear();
        List<m1> r0 = this.d;
        List<m1> r3 = r2.a();
        if (r3 != null) goto L6;
        r3 = r.m();
    L6:
        r0.addAll(r3);
        t().notifyDataSetChanged();
    }
}
