package com.yy.hiyo.plugintools.voter.ui.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.voter.data.VoterStatus;
import com.yy.hiyo.plugintools.voter.data.e;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.money.api.vote.EVoteStatWay;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class UserVoterVH extends BaseVoterVH<e> {

    @NotNull
    public static final a n = null;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    @NotNull
    private final j m;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.voter.ui.vh.UserVoterVH$a$a, reason: collision with other inner class name */
        public static final class C2250a extends BaseItemBinder<e, UserVoterVH> {
            final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
            final /* synthetic */ com.yy.hiyo.plugintools.voter.callback.a c;

            C2250a(com.yy.hiyo.channel.base.service.j r1, com.yy.hiyo.plugintools.voter.callback.a r2) {
                this.b = r1;
                this.c = r2;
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
            protected UserVoterVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_voter_user, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new UserVoterVH(r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<e, UserVoterVH> a(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull com.yy.hiyo.plugintools.voter.callback.a r3) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            Intrinsics.checkNotNullParameter(r3, "callback");
            return new C2250a(r2, r3);
        }
    }

    static {
        n = new a(null);
    }

    public UserVoterVH(@NotNull final View r2, @NotNull com.yy.hiyo.channel.base.service.j r3, @NotNull com.yy.hiyo.plugintools.voter.callback.a r4) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.k = k.b(new UserVoterVH$avatarIv$2(r2));
        this.l = k.b(new UserVoterVH$nickTv$2(r2));
        this.m = k.b(new UserVoterVH$rankTv$2(r2));
    }

    public static /* synthetic */ void N(UserVoterVH r0, e r1, View r2) {
        T(r0, r1, r2);
    }

    private final RecycleImageView O() {
        return (RecycleImageView) this.k.getValue();
    }

    private final YYTextView P() {
        return (YYTextView) this.l.getValue();
    }

    private final YYTextView Q() {
        return (YYTextView) this.m.getValue();
    }

    private final void R(e r4) {
        com.yy.hiyo.plugintools.voter.callback.a r0 = v();
        Long r5 = r4.f().uinfo.uid;
        Intrinsics.checkNotNullExpressionValue(r5, "data.mItem.uinfo.uid");
        r0.X(r5.longValue());
    }

    private static final void T(UserVoterVH r0, e r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.R(r1);
    }

    @Override // com.yy.hiyo.plugintools.voter.ui.vh.BaseVoterVH
    public void K() {
        String r0 = getData().f().uinfo.nick;
        if (r0.length() < 12) goto L6;
        StringBuilder r1 = new StringBuilder();
        Intrinsics.checkNotNullExpressionValue(r0, "tempNick");
        String r2 = r0.substring(0, 10);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r2);
        r1.append("...");
        r0 = r1.toString();
    L6:
        if (x().getData().getVoteStatWay() != EVoteStatWay.STAT_FREE.getValue()) goto L11;
        if (x().getData().isSelected() == true) goto L11;
    L13:
        P().setTextColor(i.e("#ffffff"));
        YYTextView r3 = P();
    L14:
        r3.setText(r0);
        return;
    L11:
        if (x().getData().getPickList().contains(getData().f().id) == false) goto L13;
        P().setTextColor(i.e("#FFEF16"));
        r3 = P();
        r0 = r0 + x0.k(R.string.tips_vote_item_selected);
        goto L14
    }

    @Override // com.yy.hiyo.plugintools.voter.ui.vh.BaseVoterVH
    public void L() {
        if (x().getData().getStatus() != VoterStatus.END) goto L22;
        YYTextView r0 = Q();
        Intrinsics.checkNotNullExpressionValue(r0, "rankTv");
        com.yy.weight.extensions.k.I(r0);
        Q().setVisibility(0);
        int r1 = getData().a() + 1;
        if (r1 > 3) goto L17;
        Q().setTextColor(i.e("#272735"));
        YYTextView r4 = Q();
        StringBuilder r5 = new StringBuilder();
        r5.append('0');
        r5.append(r1);
        r4.setText(r5.toString());
        if (r1 != 1) goto L9;
        YYTextView r2 = Q();
        int r3 = R.drawable.ic_vote_rank_top_one;
    L15:
        r2.setBackground(x0.e(r3));
    L21:
        FontUtils.d(Q(), FontUtils.b(FontUtils.FontType.HagoTitle));
        return;
    L9:
        if (r1 == 2) goto L13;
        if (r1 != 3) goto L21;
        r2 = Q();
        r3 = R.drawable.ic_vote_rank_top_three;
        goto L15
    L13:
        r2 = Q();
        r3 = R.drawable.ic_vote_rank_top_two;
        goto L15
    L17:
        if (getData().a() > 9) goto L19;
        Q().setTextColor(i.e("#80FFFFFF"));
        YYTextView r6 = Q();
        StringBuilder r7 = new StringBuilder();
        r7.append('0');
        r7.append(r1);
        String r8 = r7.toString();
    L20:
        r6.setText(r8);
        goto L21
    L19:
        Q().setTextColor(i.e("#80FFFFFF"));
        r6 = Q();
        r8 = String.valueOf(r1);
        goto L20
    L22:
        Q().setVisibility(8);
    }

    public void S(@NotNull final e r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        g.C(O(), r4.f().uinfo.avatar, 40, 40);
        O().setOnClickListener(new c(this, r4));
    }

    @Override // com.yy.hiyo.plugintools.voter.ui.vh.BaseVoterVH, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        S((e) r1);
    }
}
