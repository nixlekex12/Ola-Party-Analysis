package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ELabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class k extends com.yy.hiyo.channel.module.recommend.v2.viewholder.d<com.yy.appbase.recommend.bean.g> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.q0 f;

    @NotNull
    private final String g;
    private final int h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.k$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1520a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, k> {
            final /* synthetic */ boolean b;
            final /* synthetic */ com.yy.appbase.common.event.c c;

            C1520a(boolean r1, com.yy.appbase.common.event.c r2) {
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
            protected k q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.q0 r8 = com.yy.hiyo.channel.module.recommend.databinding.q0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                k r9 = new k(r8, this.b);
                r9.v(this.c);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.q0.c(r10, r6, false);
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
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, k> a(@Nullable com.yy.appbase.common.event.c r2, boolean r3) {
            return new C1520a(r3, r2);
        }
    }

    static {
        i = new a(null);
    }

    public k(@NotNull com.yy.hiyo.channel.module.recommend.databinding.q0 r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r7, "binding");
        YYConstraintLayout r0 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r7;
        this.g = "ChannelGameVH";
        this.h = com.yy.base.utils.w0.i() / 2;
        this.itemView.setOnClickListener(new i(this));
        CircleImageView r1 = r7.j;
        if (r1 == null) goto L5;
        r1.setOnClickListener(new j(this));
    L5:
        YYTextView r2 = r7.s;
        if (r2 == null) goto L8;
        com.yy.weight.extensions.k.H(r2);
    L8:
        ViewGroup.LayoutParams r3 = r7.m.getLayoutParams();
        Intrinsics.f(r3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r4 = (ConstraintLayout.LayoutParams) r3;
        if (r8 == false) goto L11;
        double r5 = ((double) com.yy.base.utils.a1.f().m()) * 0.42d;
        int r6 = (int) r5;
        this.itemView.getLayoutParams().width = r6;
        int r9 = (int) (r5 * 1.3d);
        this.itemView.getLayoutParams().height = r9;
        r7.k.getLayoutParams().height = r9;
        ((ViewGroup.MarginLayoutParams) r4).topMargin = com.yy.appbase.f.a + com.yy.appbase.f.m;
        r7.m.setBorderRadius(0);
        Guideline r10 = r7.h;
        float r11 = 0.62f;
    L12:
        r10.setGuidelinePercent(r11);
        return;
    L11:
        ((ViewGroup.MarginLayoutParams) r4).topMargin = com.yy.appbase.f.B;
        r7.k.getLayoutParams().height = 0;
        r7.m.setBorderRadius(com.yy.base.utils.w0.d(5.0f));
        this.itemView.getLayoutParams().width = -1;
        this.itemView.getLayoutParams().height = -2;
        r10 = r7.h;
        r11 = 0.63f;
        goto L12
    }

    private static final void A(k r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L5;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
    L5:
        RoomTrack.INSTANCE.partyGameItemClick(false);
    }

    private final void C(com.yy.appbase.recommend.bean.g r8) {
        Group r0 = this.f.f;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
    L7:
        if (r8.getCardLabelId() != ELabel.ELabel_Playmate.getValue()) goto L22;
        ChannelLabelBox r1 = ChannelLabelBox.a;
        if (r1.e(r8.getCardLabelId()) == null) goto L22;
        this.f.d.setVisibility(8);
        Group r2 = this.f.f;
        if (r2 == null) goto L14;
        r2.setVisibility(0);
    L14:
        com.yy.hiyo.channel.base.bean.c r9 = r1.e(r8.getCardLabelId());
        if (r9 == null) goto L28;
        YYTextView r3 = this.f.t;
        if (r3 == null) goto L20;
        r3.setText(r9.b());
    L20:
        com.yy.base.imageloader.g.Q(this.f.b, CommonExtensionsKt.C(r9.c(), CrashConfig.DEFAULT_MAX_NO_OF_LINES, 50, false, 4, null));
        return;
    L28:
        return;
    L22:
        if (r8.getCardLabelId() != 0) goto L24;
    L26:
        this.f.d.setVisibility(8);
        return;
    L24:
        if (TextUtils.isEmpty(r8.getCardLabelMsg()) == true) goto L26;
        this.f.d.setVisibility(0);
        this.f.q.setText(r8.getCardLabelMsg());
        String r4 = ChannelLabelBox.a.g(r8.getCardLabelId());
        com.yy.base.imageloader.g.Q(this.f.p, CommonExtensionsKt.C(r4, 10, 10, false, 4, null));
    }

    private final void E(com.yy.appbase.recommend.bean.g r2) {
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

    public static /* synthetic */ void x(k r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void y(k r0, View r1) {
        A(r0, r1);
    }

    private static final void z(k r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L5;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
    L5:
        RoomTrack.INSTANCE.partyGameItemClick(false);
    }

    public void B(@NotNull com.yy.appbase.recommend.bean.g r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.setData(r12);
        this.f.r.setText(r12.getName());
        this.f.s.setText(String.valueOf(r12.getPlayerNum()));
        D(r12);
        w();
        C(r12);
        RecycleImageView r0 = this.f.l;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivFlag");
        r0.setVisibility(8);
        GlobalNationManager r1 = GlobalNationManager.a;
        if (r1.m() == false) goto L13;
        String r5 = r1.f(r12.getOwnerCountry());
        if (r5 == null) goto L13;
        if (r5.length() != 0) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == true) goto L13;
        RecycleImageView r3 = this.f.l;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.ivFlag");
        r3.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.f.l, CommonExtensionsKt.C(r5, 20, 20, false, 4, null));
        goto L13
    L9:
        r2 = false;
    L13:
        if (TextUtils.isEmpty(r12.getGameBackground()) == true) goto L17;
        RoundImageView r4 = this.f.m;
        StringBuilder r6 = new StringBuilder();
        String r7 = r12.getGameBackground();
    L15:
        r6.append(r7);
        int r8 = this.h;
        r6.append(x1.v(r8, r8, false));
        com.yy.base.imageloader.g.Q(r4, r6.toString());
    L21:
        if (TextUtils.isEmpty(r12.getGameHeadPic()) == false) goto L23;
        this.f.c.setVisibility(8);
        return;
    L23:
        this.f.c.setVisibility(0);
        this.f.d.setVisibility(8);
        com.yy.base.imageloader.g.Q(this.f.c, r12.getGameHeadPic() + x1.v(130, 230, false));
        return;
    L17:
        if (TextUtils.isEmpty(r12.getGameBackgroundPic()) == true) goto L19;
        r4 = this.f.m;
        r6 = new StringBuilder();
        r7 = r12.getGameBackgroundPic();
        goto L15
    L19:
        E(r12);
        goto L21
    }

    protected void D(@NotNull com.yy.appbase.recommend.bean.g r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        int r0 = com.yy.appbase.ui.utils.b.a((int) r4.getOwnerGender());
        StringBuilder r1 = new StringBuilder();
        if (r4.getAnchorAvatar().length() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        String r5 = r4.getOwnerAvatar();
    L9:
        r1.append(r5);
        r1.append(x1.s(75));
        String r6 = r1.toString();
        com.yy.base.imageloader.g.S(this.f.i, r6, r0, r0);
        return;
    L8:
        r5 = r4.getAnchorAvatar();
        goto L9
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        RoomTrack.INSTANCE.partyGameItemShow(false);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.appbase.recommend.bean.g) r1);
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
        com.yy.base.imageloader.g.R(this.f.o, r3 + x1.q(35, 35), -1);
        return;
    L9:
        r7 = null;
        goto L10
    L5:
        r2 = -1;
        goto L6
    }
}
