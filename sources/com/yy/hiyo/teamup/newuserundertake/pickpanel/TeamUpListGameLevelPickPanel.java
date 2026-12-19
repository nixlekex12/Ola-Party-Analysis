package com.yy.hiyo.teamup.newuserundertake.pickpanel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.recommend.bean.g;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.base.bean.b2;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpListGameLevelPickPanel extends YYConstraintLayout {

    @NotNull
    public static final a o = null;

    @NotNull
    private final String d;

    @NotNull
    private final String f;

    @NotNull
    private final List<Object> g;

    @NotNull
    private final f h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    @Nullable
    private g m;

    @NotNull
    private final List<String> n;

    public final class RankItemVH extends BaseVH<b2> {

        @NotNull
        private final j d;

        @NotNull
        private final j f;

        @NotNull
        private final j g;
        final /* synthetic */ TeamUpListGameLevelPickPanel h;

        public RankItemVH(@NotNull TeamUpListGameLevelPickPanel r2, final View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            this.h = r2;
            super(r3, null, 2, null);
            this.d = k.b(new TeamUpListGameLevelPickPanel$RankItemVH$mRankTitle$2(r3));
            this.f = k.b(new TeamUpListGameLevelPickPanel$RankItemVH$mSelectLabel$2(r3));
            this.g = k.b(new TeamUpListGameLevelPickPanel$RankItemVH$mRankIcon$2(r3));
        }

        private static final void B(TeamUpListGameLevelPickPanel r1, b2 r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$selectBean");
            if (TeamUpListGameLevelPickPanel.s3(r1).contains(r2.e()) == false) goto L5;
            TeamUpListGameLevelPickPanel.s3(r1).remove(r2.e());
        L6:
            com.yy.hiyo.teamup.newuserundertake.a.a.a();
            TeamUpListGameLevelPickPanel.r3(r1).notifyDataSetChanged();
            return;
        L5:
            TeamUpListGameLevelPickPanel.s3(r1).add(r2.e());
            goto L6
        }

        public static /* synthetic */ void w(TeamUpListGameLevelPickPanel r0, b2 r1, View r2) {
            B(r0, r1, r2);
        }

        private final YYImageView x() {
            return (YYImageView) this.g.getValue();
        }

        private final YYTextView y() {
            return (YYTextView) this.d.getValue();
        }

        private final YYImageView z() {
            return (YYImageView) this.f.getValue();
        }

        public void A(@NotNull final b2 r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            super.setData(r5);
            YYImageView r0 = z();
            Intrinsics.checkNotNullExpressionValue(r0, "mSelectLabel");
            com.yy.weight.extensions.k.J(r0);
            final TeamUpListGameLevelPickPanel r1 = this.h;
            if (TeamUpListGameLevelPickPanel.s3(r1).contains(r5.e()) == false) goto L5;
            YYImageView r2 = z();
            Intrinsics.checkNotNullExpressionValue(r2, "mSelectLabel");
            com.yy.weight.extensions.k.Y(r2);
            View r3 = this.itemView;
            int r4 = R.drawable.bg_ffc102_stroke22_corner;
        L6:
            r3.setBackgroundResource(r4);
            y().setText(r5.d());
            this.itemView.setOnClickListener(new com.yy.hiyo.teamup.newuserundertake.pickpanel.a(r1, r5));
            String r6 = CommonExtensionsKt.h(r5.b());
            if (r6 == null) goto L9;
            YYImageView r7 = x();
            Intrinsics.checkNotNullExpressionValue(r7, "mRankIcon");
            com.yy.weight.extensions.k.Y(r7);
            com.yy.base.imageloader.g.C(x(), r6, 42, 42);
            return;
        L9:
            YYImageView r8 = x();
            Intrinsics.checkNotNullExpressionValue(r8, "mRankIcon");
            com.yy.weight.extensions.k.E(r8);
            Unit r9 = Unit.a;
            return;
        L5:
            r3 = this.itemView;
            r4 = R.drawable.bg_eeeeee_1stroke_22corner;
            goto L6
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void setData(Object r1) {
            A((b2) r1);
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<b2, RankItemVH> {
        final /* synthetic */ TeamUpListGameLevelPickPanel b;

        b(TeamUpListGameLevelPickPanel r1) {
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
        protected RankItemVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_rank_select, r4, false);
            TeamUpListGameLevelPickPanel r0 = this.b;
            Intrinsics.checkNotNullExpressionValue(r5, "itemView");
            return new RankItemVH(r0, r5);
        }
    }

    static {
        o = new a(null);
    }

    private final RoundImageView getMGameIcon() {
        return (RoundImageView) this.j.getValue();
    }

    private final YYTextView getMGameName() {
        return (YYTextView) this.k.getValue();
    }

    private final RecyclerView getMRecyclerView() {
        return (RecyclerView) this.i.getValue();
    }

    private final YYTextView getMSelectBtn() {
        return (YYTextView) this.l.getValue();
    }

    public static final /* synthetic */ f r3(TeamUpListGameLevelPickPanel r0) {
        return r0.h;
    }

    public static final /* synthetic */ List s3(TeamUpListGameLevelPickPanel r0) {
        return r0.n;
    }

    @NotNull
    public final BaseItemBinder<b2, RankItemVH> getBinder() {
        return new b(this);
    }

    @NotNull
    public final String getGid() {
        return this.d;
    }

    @NotNull
    public final String getTAG() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setDefaultRoomInfo(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "channelRoom");
        this.m = r2;
    }

    public final void setGameLevelList(@Nullable List<b2> r3) {
        if (r3 == null) goto L7;
        Iterator<T> r4 = r3.iterator();
    L5:
        if (r4.hasNext() == false) goto L9;
        b2 r0 = (b2) r4.next();
        this.g.add(r0);
        goto L5
    L9:
        return;
    }
}
