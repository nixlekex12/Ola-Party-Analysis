package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.animation.ValueAnimator;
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
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ELabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class ChannelRecommendGameVH extends BaseAnimatableVH<com.yy.appbase.recommend.bean.g> {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.c1 h;

    @NotNull
    private final String i;

    @NotNull
    private final kotlin.j j;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelRecommendGameVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1503a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, ChannelRecommendGameVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1503a(com.yy.appbase.common.event.c r1) {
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
            protected ChannelRecommendGameVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.c1 r8 = com.yy.hiyo.channel.module.recommend.databinding.c1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                ChannelRecommendGameVH r9 = new ChannelRecommendGameVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.c1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, ChannelRecommendGameVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1503a(r2);
        }
    }

    static {
        k = new a(null);
    }

    public ChannelRecommendGameVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.c1 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.h = r3;
        this.i = "ChannelRecommendGameVH";
        this.j = kotlin.k.b(new ChannelRecommendGameVH$animator$2(this));
        this.itemView.setOnClickListener(new t(this));
        CircleImageView r1 = r3.i;
        if (r1 == null) goto L5;
        r1.setOnClickListener(new u(this));
    L5:
        YYTextView r2 = r3.r;
        if (r2 == null) goto L8;
        com.yy.weight.extensions.k.H(r2);
    L8:
        YYTextView r4 = r3.p;
        if (r4 == null) goto L12;
        com.yy.weight.extensions.k.H(r4);
        return;
    }

    public static /* synthetic */ void G(ChannelRecommendGameVH r0, View r1) {
        I(r0, r1);
    }

    public static /* synthetic */ void H(ChannelRecommendGameVH r0, View r1) {
        J(r0, r1);
    }

    private static final void I(ChannelRecommendGameVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    private static final void J(ChannelRecommendGameVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    public static final /* synthetic */ ValueAnimator K(ChannelRecommendGameVH r0) {
        return r0.L();
    }

    private final ValueAnimator L() {
        Object r0 = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-animator>(...)");
        return (ValueAnimator) r0;
    }

    private final void O(com.yy.appbase.recommend.bean.g r8) {
        Group r0 = this.h.d;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
    L7:
        if (r8.isSameState() == false) goto L10;
        this.h.c.setVisibility(0);
        this.h.p.setText(com.yy.base.utils.x0.k(R.string.same_sate_anchor));
        this.h.p.setBackgroundResource(R.drawable.shape_channel_list_item_samestate_label);
        this.h.o.setImageResource(R.drawable.icon_same_state);
        return;
    L10:
        if (r8.getCardLabelId() != ELabel.ELabel_Playmate.getValue()) goto L25;
        ChannelLabelBox r1 = ChannelLabelBox.a;
        if (r1.e(r8.getCardLabelId()) == null) goto L25;
        this.h.c.setVisibility(8);
        Group r2 = this.h.d;
        if (r2 == null) goto L17;
        r2.setVisibility(0);
    L17:
        com.yy.hiyo.channel.base.bean.c r9 = r1.e(r8.getCardLabelId());
        if (r9 == null) goto L32;
        YYTextView r3 = this.h.s;
        if (r3 == null) goto L23;
        r3.setText(r9.b());
    L23:
        com.yy.base.imageloader.g.Q(this.h.b, CommonExtensionsKt.C(r9.c(), CrashConfig.DEFAULT_MAX_NO_OF_LINES, 50, false, 4, null));
        return;
    L32:
        return;
    L25:
        if (r8.getCardLabelId() != 0) goto L27;
    L29:
        this.h.c.setVisibility(8);
        return;
    L27:
        if (TextUtils.isEmpty(r8.getCardLabelMsg()) == true) goto L29;
        this.h.c.setVisibility(0);
        this.h.p.setText(r8.getCardLabelMsg());
        this.h.p.setBackgroundResource(R.drawable.shape_channel_list_item_label);
        String r4 = ChannelLabelBox.a.g(r8.getCardLabelId());
        com.yy.base.imageloader.g.Q(this.h.o, CommonExtensionsKt.C(r4, 10, 0, false, 6, null));
    }

    private final void Q(com.yy.appbase.recommend.bean.g r2) {
        String r3 = r2.getGid();
        switch(r3.hashCode()) {
            case -1743418833: goto L22;
            case -595039942: goto L18;
            case -534625684: goto L14;
            case 21675644: goto L10;
            case 103890722: goto L6;
            default: goto L25;
        };
    L25:
        int r4 = R.drawable.bg_game_default;
    L26:
        com.yy.base.imageloader.g.P(this.h.l, r4);
        return;
    L6:
        if (r3.equals("micup") == false) goto L25;
        r4 = R.drawable.bg_game_micup;
        goto L26
    L10:
        if (r3.equals("dayingjia") == false) goto L25;
        r4 = R.drawable.bg_game_bocai;
        goto L26
    L14:
        if (r3.equals("shuishiwodi_yn") == false) goto L25;
        r4 = R.drawable.bg_game_undercover;
        goto L26
    L18:
        if (r3.equals("nihuawocai_yn") == false) goto L25;
        r4 = R.drawable.bg_game_draw_and_guess;
        goto L26
    L22:
        if (r3.equals("yangyangxiaochu") == false) goto L25;
        r4 = R.drawable.bg_game_assist;
        goto L26
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void A() {
        ValueAnimator r0 = L();
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        com.yy.hiyo.channel.module.recommend.databinding.c1 r1 = this.h;
        RecycleImageView r2 = null;
        if (r1 == null) goto L8;
        RecycleImageView r3 = r1.l;
    L10:
        if (r3 == null) goto L13;
        r3.setScaleX(1.0f);
    L13:
        com.yy.hiyo.channel.module.recommend.databinding.c1 r4 = this.h;
        if (r4 == null) goto L16;
        r2 = r4.l;
    L16:
        if (r2 == null) goto L20;
        r2.setScaleY(1.0f);
        return;
    L20:
        return;
    L8:
        r3 = null;
        goto L10
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.c1 M() {
        return this.h;
    }

    public void N(@NotNull com.yy.appbase.recommend.bean.g r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        this.h.q.setText(r10.getName());
        this.h.r.setText(String.valueOf(r10.getPlayerNum()));
        this.h.l.setScaleX(1.0f);
        this.h.l.setScaleY(1.0f);
        P(r10);
        w();
        O(r10);
        if (TextUtils.isEmpty(r10.getGameBackground()) == true) goto L5;
        com.yy.base.imageloader.g.Q(this.h.l, r10.getGameBackground() + x1.v(130, 230, false));
    L6:
        RecycleImageView r0 = this.h.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivFlag");
        r0.setVisibility(8);
        GlobalNationManager r1 = GlobalNationManager.a;
        if (r1.m() == false) goto L17;
        String r3 = r1.f(r10.getOwnerCountry());
        if (r3 != null) goto L11;
        return;
    L11:
        if (r3.length() != 0) goto L13;
        boolean r11 = true;
    L14:
        if (r11 == true) goto L19;
        RecycleImageView r12 = this.h.k;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.ivFlag");
        r12.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.h.k, CommonExtensionsKt.C(r3, 20, 0, false, 6, null));
        return;
    L19:
        return;
    L13:
        r11 = false;
        goto L14
    L17:
        return;
    L5:
        Q(r10);
        goto L6
    }

    protected void P(@NotNull com.yy.appbase.recommend.bean.g r4) {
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
        com.yy.base.imageloader.g.S(this.h.h, r6, r0, r0);
        return;
    L8:
        r5 = r4.getAnchorAvatar();
        goto L9
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        N((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.appbase.recommend.bean.g r1 = getData();
        if (r1 == null) goto L5;
        int r2 = r1.getLabel();
    L6:
        String r3 = r0.g(r2);
        String r4 = this.i;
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
        com.yy.base.imageloader.g.R(this.h.n, CommonExtensionsKt.C(r3, 35, 0, false, 6, null), -1);
        return;
    L9:
        r7 = null;
        goto L10
    L5:
        r2 = -1;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void z() {
        com.yy.base.ani.a.c(L(), this.itemView, "");
        ValueAnimator r0 = L();
        if (r0 == null) goto L6;
        r0.start();
        return;
    }
}
