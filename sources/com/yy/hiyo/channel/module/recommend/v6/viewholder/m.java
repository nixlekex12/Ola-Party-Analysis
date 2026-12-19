package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.channel.base.widget.BigGameEmptySeatView;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ELabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class m extends com.yy.hiyo.channel.module.recommend.v2.viewholder.d<com.yy.appbase.recommend.bean.g> {

    @NotNull
    public static final a m = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.r0 f;

    @NotNull
    private final String g;
    private final int h;

    @Nullable
    private List<String> i;
    private boolean j;

    @NotNull
    private final ArrayList<RecycleImageView> k;

    @NotNull
    private final ArrayList<String> l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.m$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1521a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, m> {
            final /* synthetic */ boolean b;
            final /* synthetic */ com.yy.appbase.common.event.c c;

            C1521a(boolean r1, com.yy.appbase.common.event.c r2) {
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
            protected m q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.r0 r8 = com.yy.hiyo.channel.module.recommend.databinding.r0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                m r9 = new m(r8, this.b);
                r9.v(this.c);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.r0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ BaseItemBinder b(a r0, com.yy.appbase.common.event.c r1, boolean r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            return r0.a(r1, r2);
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, m> a(@Nullable com.yy.appbase.common.event.c r2, boolean r3) {
            return new C1521a(r3, r2);
        }
    }

    static {
        m = new a(null);
    }

    public m(@NotNull com.yy.hiyo.channel.module.recommend.databinding.r0 r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r6 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r6, "binding.root");
        super(r6);
        this.f = r4;
        this.g = "ChannelGameVH";
        this.h = com.yy.base.utils.w0.i() / 2;
        ArrayList<RecycleImageView> r7 = new ArrayList(4);
        this.k = r7;
        this.l = new ArrayList(4);
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PARTY_GAME_CONFIG);
        List<String> r2 = null;
        if ((r0 instanceof com.yy.appbase.unifyconfig.config.data.e) == false) goto L5;
        com.yy.appbase.unifyconfig.config.data.e r1 = (com.yy.appbase.unifyconfig.config.data.e) r0;
    L6:
        if (r1 == null) goto L8;
        r2 = r1.b();
    L8:
        this.i = r2;
        this.itemView.setOnClickListener(new l(this));
        YYTextView r3 = r4.r;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvLabel");
        com.yy.weight.extensions.k.H(r3);
        YYTextView r8 = r4.t;
        if (r8 == null) goto L11;
        com.yy.weight.extensions.k.H(r8);
    L11:
        r7.add(r4.d);
        r7.add(r4.f);
        r7.add(r4.g);
        r7.add(r4.h);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void A(com.yy.appbase.recommend.bean.g r8) {
        Group r0 = this.f.k;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
    L7:
        if (r8.getCardLabelId() != ELabel.ELabel_Playmate.getValue()) goto L22;
        ChannelLabelBox r1 = ChannelLabelBox.a;
        if (r1.e(r8.getCardLabelId()) == null) goto L22;
        this.f.j.setVisibility(8);
        Group r2 = this.f.k;
        if (r2 == null) goto L14;
        r2.setVisibility(0);
    L14:
        com.yy.hiyo.channel.base.bean.c r9 = r1.e(r8.getCardLabelId());
        if (r9 == null) goto L31;
        YYTextView r3 = this.f.u;
        if (r3 == null) goto L20;
        r3.setText(r9.b());
    L20:
        com.yy.base.imageloader.g.Q(this.f.c, CommonExtensionsKt.C(r9.c(), CrashConfig.DEFAULT_MAX_NO_OF_LINES, 50, false, 4, null));
        return;
    L31:
        return;
    L22:
        if (r8.isScreenLiving() == false) goto L25;
        this.f.j.setVisibility(0);
        this.f.r.setText(com.yy.base.utils.x0.k(R.string.tip_label_screen_living));
        com.yy.base.imageloader.g.Z(R.drawable.icon_screen_living, this.f.q, com.yy.base.imageloader.d.a());
        return;
    L25:
        if (r8.getCardLabelId() != 0) goto L27;
    L29:
        this.f.j.setVisibility(8);
        return;
    L27:
        if (TextUtils.isEmpty(r8.getCardLabelMsg()) == true) goto L29;
        this.f.j.setVisibility(0);
        this.f.r.setText(r8.getCardLabelMsg());
        String r4 = ChannelLabelBox.a.g(r8.getCardLabelId());
        com.yy.base.imageloader.g.Q(this.f.q, CommonExtensionsKt.C(r4, 10, 10, false, 4, null));
    }

    private final void B(com.yy.appbase.recommend.bean.g r7) {
        this.l.clear();
        if (this.j == false) goto L5;
        ArrayList<String> r0 = this.l;
        List<String> r8 = r7.getAvatarOnGameSeat();
    L6:
        r0.addAll(r8);
        if (this.l.size() <= 4) goto L10;
        Collections.shuffle(this.l);
        ArrayList r9 = new ArrayList(com.yy.base.utils.r.w(this.l, 0, 4));
        this.l.clear();
        this.l.addAll(r9);
    L10:
        if (this.l.isEmpty() == false) goto L12;
        BigGameEmptySeatView r10 = this.f.i;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.civBigEmpty");
        com.yy.weight.extensions.k.Y(r10);
    L13:
        Iterator<T> r11 = this.k.iterator();
        int r1 = 0;
    L15:
        if (r11.hasNext() == false) goto L24;
        Object r2 = r11.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L19;
        kotlin.collections.r.v();
    L19:
        RecycleImageView r4 = (RecycleImageView) r2;
        String r5 = (String) kotlin.collections.r.k0(this.l, r1);
        if (p1.G(r5) == false) goto L22;
        r4.setVisibility(0);
        com.yy.base.imageloader.g.S(r4, r5 + x1.s(75), R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a(0));
    L23:
        r1 = r3;
        goto L15
    L22:
        r4.setVisibility(8);
        goto L23
    L24:
        return;
    L12:
        BigGameEmptySeatView r12 = this.f.i;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.civBigEmpty");
        com.yy.weight.extensions.k.E(r12);
        goto L13
    L5:
        this.l.addAll(r7.getGirlsOnSeatAvatar());
        r0 = this.l;
        r8 = r7.getBoysOnSeatAvatar();
        goto L6
    }

    private final void C(com.yy.appbase.recommend.bean.g r2) {
        String r3 = r2.getGid();
        switch(r3.hashCode()) {
            case -1743418833: goto L26;
            case -595039942: goto L22;
            case -534625684: goto L18;
            case 2369055: goto L14;
            case 21675644: goto L10;
            case 103890722: goto L6;
            default: goto L29;
        };
    L29:
        int r4 = R.drawable.bg_game_default;
    L30:
        com.yy.base.imageloader.g.P(this.f.m, r4);
        return;
    L6:
        if (r3.equals("micup") == false) goto L29;
        r4 = R.drawable.bg_game_micup;
        goto L30
    L10:
        if (r3.equals("dayingjia") == false) goto L29;
        r4 = R.drawable.bg_game_bocai;
        goto L30
    L14:
        if (r3.equals("MLBB") == false) goto L29;
        r4 = R.drawable.bg_game_mlbb;
        goto L30
    L18:
        if (r3.equals("shuishiwodi_yn") == false) goto L29;
        r4 = R.drawable.bg_game_undercover;
        goto L30
    L22:
        if (r3.equals("nihuawocai_yn") == false) goto L29;
        r4 = R.drawable.bg_game_draw_and_guess;
        goto L30
    L26:
        if (r3.equals("yangyangxiaochu") == false) goto L29;
        r4 = R.drawable.bg_game_assist;
        goto L30
    }

    public static /* synthetic */ void x(m r0, View r1) {
        y(r0, r1);
    }

    private static final void y(m r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L5;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
    L5:
        RoomTrack.INSTANCE.partyGameItemClick(true);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        RoomTrack r0 = RoomTrack.INSTANCE;
        r0.partyGameItemShow(true);
        r0.partyGameItemHeadShow(this.k.size());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.appbase.recommend.bean.g r1 = getData();
        if (r1 == null) goto L5;
        int r2 = r1.getLabel();
    L6:
        String r3 = r0.g(r2);
        String r4 = this.g;
        StringBuilder r5 = new StringBuilder();
        r5.append("loadLabel newLabel: ");
        r5.append(r3);
        r5.append(' ');
        com.yy.appbase.recommend.bean.g r6 = getData();
        if (r6 == null) goto L9;
        String r7 = r6.getName();
    L10:
        r5.append(r7);
        com.yy.base.logger.m.l(r4, r5.toString(), new Object[0]);
        com.yy.base.imageloader.g.R(this.f.p, r3 + x1.q(36, 36), -1);
        return;
    L9:
        r7 = null;
        goto L10
    L5:
        r2 = -1;
        goto L6
    }

    public void z(@NotNull com.yy.appbase.recommend.bean.g r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.setData(r12);
        List<String> r0 = this.i;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        this.j = r2;
        this.f.s.setText(r12.getName());
        if (this.j == false) goto L11;
        YYTextView r3 = this.f.t;
        StringBuilder r4 = new StringBuilder();
        r4.append(r12.getOnGameSeatNum());
        r4.append(" / ");
        int r5 = r12.getAllGameSeatNum();
    L12:
        r4.append(r5);
        r3.setText(r4.toString());
        B(r12);
        w();
        A(r12);
        RecycleImageView r6 = this.f.n;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.ivFlag");
        r6.setVisibility(8);
        GlobalNationManager r7 = GlobalNationManager.a;
        if (r7.m() == false) goto L23;
        String r8 = r7.f(r12.getOwnerCountry());
        if (r8 == null) goto L23;
        if (r8.length() == 0) goto L20;
        r1 = false;
    L20:
        if (r1 == true) goto L23;
        RecycleImageView r9 = this.f.n;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.ivFlag");
        r9.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.f.n, CommonExtensionsKt.C(r8, 20, 20, false, 4, null));
    L23:
        if (TextUtils.isEmpty(r12.getGameBackground()) == true) goto L27;
        RoundImageView r10 = this.f.m;
        StringBuilder r11 = new StringBuilder();
        String r13 = r12.getGameBackground();
    L25:
        r11.append(r13);
        int r14 = this.h;
        r11.append(x1.v(r14, r14, false));
        com.yy.base.imageloader.g.Q(r10, r11.toString());
        return;
    L27:
        if (TextUtils.isEmpty(r12.getGameBackgroundPic()) == true) goto L29;
        r10 = this.f.m;
        r11 = new StringBuilder();
        r13 = r12.getGameBackgroundPic();
        goto L25
    L29:
        C(r12);
        return;
    L11:
        r3 = this.f.t;
        r4 = new StringBuilder();
        r4.append(r12.getOnSeatNum());
        r4.append(" / ");
        r5 = r12.getTotalSeatNum();
        goto L12
    L5:
        if (r0.contains(r12.getGid()) != true) goto L7;
        r2 = true;
        goto L8
    }
}
