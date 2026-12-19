package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class TeamUpHallVH extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.i1> implements com.yy.hiyo.channel.module.recommend.v6.viewholder.b {

    @NotNull
    public static final a h = null;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.TeamUpHallVH$a$a, reason: collision with other inner class name */
        public static final class C1456a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.i1, TeamUpHallVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1456a(com.yy.appbase.common.event.c r1) {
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
            protected TeamUpHallVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.channel_list_group_team_up_hall, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                TeamUpHallVH r6 = new TeamUpHallVH(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.i1, TeamUpHallVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1456a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public TeamUpHallVH(@NotNull final View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        this.d = kotlin.k.a(r0, new TeamUpHallVH$mSvgaView$2(r3));
        this.f = kotlin.k.a(r0, new TeamUpHallVH$mActionBtn$2(r3));
        this.g = kotlin.k.a(r0, new TeamUpHallVH$tvName$2(r3));
        TextView r1 = z();
        Intrinsics.checkNotNullExpressionValue(r1, "tvName");
        com.yy.weight.extensions.k.H(r1);
        com.yy.weight.press.d.d(r3, true);
        r3.setOnClickListener(new y2(this));
    }

    public static /* synthetic */ void w(TeamUpHallVH r0, View r1) {
        x(r0, r1);
    }

    private static final void x(TeamUpHallVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.i1 r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    private final SVGAImageView y() {
        return (SVGAImageView) this.d.getValue();
    }

    private final TextView z() {
        return (TextView) this.g.getValue();
    }

    public void A(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.i1 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        DyResLoader r5 = DyResLoader.a;
        SVGAImageView r0 = y();
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.channel.module.recommend.v.P;
        Intrinsics.checkNotNullExpressionValue(r1, "team_up_hall_avatar");
        r5.m(r0, r1, true);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.b
    public void f() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.b
    public void j() {
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        y().I();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        y().A();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.hiyo.channel.module.recommend.base.bean.i1) r1);
    }
}
