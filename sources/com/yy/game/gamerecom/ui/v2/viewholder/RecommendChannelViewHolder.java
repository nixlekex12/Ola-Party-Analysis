package com.yy.game.gamerecom.ui.v2.viewholder;

import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.SourceEntry;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.game.databinding.m;
import com.yy.game.gamerecom.RecomSP;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundImageView;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class RecommendChannelViewHolder extends com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.b> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final m d;

    @NotNull
    private final com.yy.game.gamerecom.a f;

    @Nullable
    private final String g;

    @NotNull
    private final j h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.game.gamerecom.ui.v2.viewholder.RecommendChannelViewHolder$a$a, reason: collision with other inner class name */
        public static final class C0961a extends BaseItemBinder<com.yy.game.gamerecom.bean.b, RecommendChannelViewHolder> {
            final /* synthetic */ com.yy.game.gamerecom.a b;
            final /* synthetic */ String c;

            C0961a(com.yy.game.gamerecom.a r1, String r2) {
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
            protected RecommendChannelViewHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                m r5 = m.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                r5.j.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
                return new RecommendChannelViewHolder(r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final me.drakeet.multitype.d<com.yy.game.gamerecom.bean.b, RecommendChannelViewHolder> a(@NotNull com.yy.game.gamerecom.a r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C0961a(r2, r3);
        }
    }

    static {
        i = new a(null);
    }

    public RecommendChannelViewHolder(@NotNull m r3, @NotNull com.yy.game.gamerecom.a r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, "callback");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.d = r3;
        this.f = r4;
        this.g = r5;
        this.h = k.b(RecommendChannelViewHolder$contentList$2.INSTANCE);
    }

    private final void A(final com.yy.game.gamerecom.bean.b r8) {
        this.itemView.setOnClickListener(new b(this, r8));
        com.yy.base.imageloader.g.R(this.d.i, r8.e(), R.drawable.icon_default_photo);
        this.d.k.setText(r8.b());
        this.d.j.setText(String.valueOf(r8.f()));
        this.d.l.setText(F(r8));
        RoundImageView r0 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mIvChannelTypeBg");
        com.yy.weight.extensions.k.Y(r0);
        RoundImageView r1 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.rivGameIcon");
        com.yy.weight.extensions.k.E(r1);
        YYImageView r2 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mIvChannelTagCenter");
        com.yy.weight.extensions.k.E(r2);
        YYImageView r3 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.mIvChannelTag");
        com.yy.weight.extensions.k.E(r3);
        RoundImageView r4 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.mIvMask");
        com.yy.weight.extensions.k.E(r4);
        int r5 = r8.d();
        int r6 = R.drawable.bg_recommend_channel_blue;
        if (r5 != 1) goto L5;
    L23:
        r6 = R.drawable.bg_recommend_channel_green;
        RoundImageView r9 = this.d.g;
        int r7 = R.drawable.bg_recommend_channel_chat;
    L24:
        r9.setImageResource(r7);
    L25:
        if (r6 == 0) goto L28;
        this.d.c.setBackgroundResource(r6);
        return;
    L28:
        return;
    L5:
        if (r5 != 200) goto L7;
    L15:
        RoundImageView r10 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.rivGameIcon");
        com.yy.weight.extensions.k.Y(r10);
        RoundImageView r11 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.mIvChannelTypeBg");
        com.yy.weight.extensions.k.E(r11);
        r6 = R.drawable.bg_recommend_channel_yellow;
        RoundImageView r12 = this.d.m;
        GameInfo r13 = r8.c();
        if (r13 == null) goto L18;
        String r14 = r13.getIconUrl();
    L19:
        if (r14 != null) goto L21;
        r14 = "";
    L22:
        com.yy.base.imageloader.g.Q(r12, r14);
        goto L25
    L21:
        Intrinsics.checkNotNullExpressionValue(r14, "data.gameInfo?.iconUrl ?: \"\"");
        goto L22
    L18:
        r14 = null;
        goto L19
    L7:
        if (r5 == 300) goto L15;
        switch(r5) {
            case 10: goto L23;
            case 11: goto L14;
            case 12: goto L14;
            case 13: goto L13;
            case 14: goto L12;
            case 15: goto L11;
            case 16: goto L23;
            case 17: goto L23;
            default: goto L9;
        };
    L9:
        switch(r5) {
            case 100: goto L15;
            case 101: goto L15;
            case 102: goto L15;
            case 103: goto L15;
            case 104: goto L15;
            default: goto L10;
        };
    L10:
        RoundImageView r15 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.mIvChannelTypeBg");
        com.yy.weight.extensions.k.E(r15);
        goto L25
    L11:
        r6 = R.drawable.bg_recommend_channel_purple;
        this.d.f.getVisibility();
        this.d.f.setImageResource(R.drawable.icon_recommend_channel_tag_multi_video);
        r9 = this.d.g;
        r7 = R.drawable.bg_recommend_channel_video;
        goto L24
    L12:
        RoundImageView r16 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.mIvChannelTypeBg");
        com.yy.weight.extensions.k.E(r16);
        RoundImageView r17 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.mIvMask");
        com.yy.weight.extensions.k.Y(r17);
        this.d.h.setImageDrawable(new ColorDrawable(1342177280));
        com.yy.base.imageloader.g.N(this.d.c, r8.e(), 40, R.drawable.bg_recommend_channel_blue);
        r6 = 0;
        goto L25
    L13:
        r6 = R.drawable.bg_recommend_channel_pink;
        r9 = this.d.g;
        r7 = R.drawable.bg_recommend_channel_date;
        goto L24
    L14:
        YYImageView r18 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.mIvChannelTag");
        com.yy.weight.extensions.k.Y(r18);
        this.d.d.setImageResource(R.drawable.icon_recommend_channel_tag_ktv);
        r9 = this.d.g;
        r7 = R.drawable.bg_recommend_channel_ktv;
        goto L24
    }

    private static final void B(RecommendChannelViewHolder r0, com.yy.game.gamerecom.bean.b r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.C(r1);
        r0.f.a(r1, "2");
    }

    private final void C(final com.yy.game.gamerecom.bean.b r4) {
        if (r4.g() == false) goto L5;
        SourceEntry r0 = SourceEntry.SE_GAME_EXIT_POPUP_NEW_USER;
    L6:
        final int r1 = r0.getValue();
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.f.class)).eM(new c(r4, r1, this));
        RecomSP r2 = RecomSP.a;
        r2.c(r4.a(), r2.a(r4.a()) - 1);
        com.yy.game.gamerecom.e.a.l(r4.a(), false);
        return;
    L5:
        r0 = SourceEntry.SE_GAME_EXIT_POPUP_OLD_USER;
        goto L6
    }

    private static final void D(final com.yy.game.gamerecom.bean.b r0, final int r1, final RecommendChannelViewHolder r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        Intrinsics.checkNotNullParameter(r0, "$data");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        u.W(new d(r0, r1, r2));
    }

    private static final void E(com.yy.game.gamerecom.bean.b r6, int r7, RecommendChannelViewHolder r8) {
        Intrinsics.checkNotNullParameter(r6, "$data");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        EnterParam r9 = EnterParam.of(r6.a()).e0(true).Z(r7).a0(new EntryInfo(FirstEntType.GAME, r8.g, null, 4, null)).V();
        t r10 = (t) ServiceManagerProxy.getService(t.class);
        if (r10 == null) goto L6;
        r10.zd(r9);
        return;
    }

    private final String F(com.yy.game.gamerecom.bean.b r2) {
        if (r2.g() == false) goto L5;
        String r3 = x0.k(R.string.slogan_game_exit_guide_new);
        String r0 = "{\n                Resour…_guide_new)\n            }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r3, r0);
        return r3;
    L5:
        r3 = x0.k(R.string.slogan_game_exit_guide_old);
        r0 = "{\n                Resour…_guide_old)\n            }";
        goto L6
    }

    public static /* synthetic */ void x(com.yy.game.gamerecom.bean.b r0, int r1, RecommendChannelViewHolder r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        D(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void y(com.yy.game.gamerecom.bean.b r0, int r1, RecommendChannelViewHolder r2) {
        E(r0, r1, r2);
    }

    public static /* synthetic */ void z(RecommendChannelViewHolder r0, com.yy.game.gamerecom.bean.b r1, View r2) {
        B(r0, r1, r2);
    }

    public void G(@NotNull com.yy.game.gamerecom.bean.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        A(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        G((com.yy.game.gamerecom.bean.b) r1);
    }
}
