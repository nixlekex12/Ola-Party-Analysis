package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ELabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class e1 extends BaseAnimatableVH<com.yy.appbase.recommend.bean.g> {
    private static final int A = 0;
    private static final int B = 0;
    private static final int C = 0;

    @NotNull
    public static final a y = null;
    private static final int z = 0;
    private final CircleImageView h;
    private final YYTextView i;
    private final YYTextView j;
    private final RecycleImageView k;
    private final YYTextView l;
    private final RecycleImageView m;
    private final SVGAImageView n;
    private final RecycleImageView o;
    private final RecycleImageView p;
    private final CircleImageView q;
    private final YYImageView r;
    private final Group s;
    private final Group t;
    private final RecycleImageView u;
    private final YYTextView v;
    private final RecycleImageView w;

    @NotNull
    private final String x;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.e1$a$a, reason: collision with other inner class name */
        public static final class C1514a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, e1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1514a(com.yy.appbase.common.event.c r1) {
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
            protected e1 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_channel_list_recommend_room, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                e1 r6 = new e1(r5);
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
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, e1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1514a(r2);
        }
    }

    public static final class b extends com.yy.appbase.callback.g {
        final /* synthetic */ e1 a;
        final /* synthetic */ com.yy.appbase.recommend.bean.g b;

        b(e1 r1, com.yy.appbase.recommend.bean.g r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (this.a.x() == false) goto L5;
            this.a.C();
            return;
        L5:
            this.a.N(this.b);
        }
    }

    static {
        y = new a(null);
        z = com.yy.base.utils.i.e("#42BCFF");
        A = com.yy.base.utils.i.e("#FF85A5");
        B = com.yy.base.utils.i.e("#38D08D");
        C = com.yy.base.utils.i.e("#FFB717");
    }

    public e1(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "itemView");
        super(r5);
        CircleImageView r0 = (CircleImageView) r5.findViewById(R.id.ivAvatarShadow);
        this.h = r0;
        YYTextView r1 = (YYTextView) r5.findViewById(R.id.tvOnlineCount);
        this.i = r1;
        YYTextView r2 = (YYTextView) r5.findViewById(R.id.tvLabel);
        this.j = r2;
        this.k = (RecycleImageView) r5.findViewById(R.id.ivTag);
        this.l = (YYTextView) r5.findViewById(R.id.tvName);
        this.m = (RecycleImageView) r5.findViewById(R.id.ivFlag);
        this.n = (SVGAImageView) r5.findViewById(R.id.ivAnim);
        this.o = (RecycleImageView) r5.findViewById(R.id.ivBackground);
        this.p = (RecycleImageView) r5.findViewById(R.id.ivAvatar);
        this.q = (CircleImageView) r5.findViewById(R.id.ivSmallAvatar);
        this.r = (YYImageView) r5.findViewById(R.id.ivOnlineIcon);
        this.s = (Group) r5.findViewById(R.id.groupTopRightLabel);
        this.t = (Group) r5.findViewById(R.id.groupLabel);
        this.u = (RecycleImageView) r5.findViewById(R.id.rivLabel);
        this.v = (YYTextView) r5.findViewById(R.id.tvTopRightLabel);
        this.w = (RecycleImageView) r5.findViewById(R.id.bgTopRightLabel);
        this.x = "NewChannelRoomRecommendVH";
        r5.setOnClickListener(new c1(this));
        if (r0 == null) goto L5;
        r0.setOnClickListener(new d1(this));
    L5:
        if (r1 == null) goto L7;
        com.yy.weight.extensions.k.H(r1);
    L7:
        if (r2 == null) goto L10;
        com.yy.weight.extensions.k.H(r2);
        return;
    }

    public static /* synthetic */ void G(e1 r0, View r1) {
        J(r0, r1);
    }

    public static /* synthetic */ void H(e1 r0, View r1) {
        I(r0, r1);
    }

    private static final void I(e1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    private static final void J(e1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    private final void M(com.yy.appbase.recommend.bean.g r8) {
        Group r0 = this.s;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
    L7:
        if (r8.isSameState() == false) goto L10;
        this.t.setVisibility(0);
        this.j.setText(com.yy.base.utils.x0.k(R.string.same_sate_anchor));
        this.j.setBackgroundResource(R.drawable.shape_channel_list_item_samestate_label);
        com.yy.base.imageloader.g.Z(R.drawable.icon_same_state, this.u, com.yy.base.imageloader.d.a());
        return;
    L10:
        if (r8.getCardLabelId() != ELabel.ELabel_Playmate.getValue()) goto L25;
        ChannelLabelBox r1 = ChannelLabelBox.a;
        if (r1.e(r8.getCardLabelId()) == null) goto L25;
        this.t.setVisibility(8);
        Group r2 = this.s;
        if (r2 == null) goto L17;
        r2.setVisibility(0);
    L17:
        com.yy.hiyo.channel.base.bean.c r9 = r1.e(r8.getCardLabelId());
        if (r9 == null) goto L33;
        YYTextView r3 = this.v;
        if (r3 == null) goto L23;
        r3.setText(r9.b());
    L23:
        RecycleImageView r4 = this.w;
        String r10 = CommonExtensionsKt.C(r9.c(), CrashConfig.DEFAULT_MAX_NO_OF_LINES, 50, false, 4, null);
    L29:
        com.yy.base.imageloader.g.Q(r4, r10);
        return;
    L33:
        return;
    L25:
        if (r8.getCardLabelId() != 0) goto L27;
    L30:
        this.t.setVisibility(8);
        return;
    L27:
        if (TextUtils.isEmpty(r8.getCardLabelMsg()) == true) goto L30;
        this.t.setVisibility(0);
        this.j.setText(r8.getCardLabelMsg());
        this.j.setBackgroundResource(R.drawable.shape_channel_list_item_label);
        this.t.getReferencedIds();
        String r11 = ChannelLabelBox.a.g(r8.getCardLabelId());
        r4 = this.u;
        r10 = r11 + x1.s(75);
        goto L29
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void A() {
        SVGAImageView r0 = this.n;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        com.yy.appbase.recommend.bean.g r1 = getData();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        N(r1);
    }

    protected void K() {
        RecycleImageView r0 = this.o;
        if (r0 == null) goto L6;
        r0.yb();
        return;
    }

    public void L(@NotNull com.yy.appbase.recommend.bean.g r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.l.setText(r5.getName());
        YYTextView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setText(String.valueOf(r5.getPlayerNum()));
    L6:
        O(r5);
        w();
        P(r5.getPluginType());
        M(r5);
        RecycleImageView r1 = this.m;
        Intrinsics.checkNotNullExpressionValue(r1, "ivFlag");
        r1.setVisibility(8);
        GlobalNationManager r2 = GlobalNationManager.a;
        if (r2.m() == false) goto L16;
        String r3 = r2.f(r5.getOwnerCountry());
        if (r3 == null) goto L16;
        if (r3.length() != 0) goto L13;
        boolean r4 = true;
    L14:
        if (r4 == true) goto L16;
        RecycleImageView r6 = this.m;
        Intrinsics.checkNotNullExpressionValue(r6, "ivFlag");
        r6.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.m, r3);
        goto L16
    L13:
        r4 = false;
    L16:
        this.n.setCallback(new b(this, r5));
        N(r5);
    }

    protected void N(@NotNull com.yy.appbase.recommend.bean.g r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        int r3 = r2.getPluginType();
        if (r3 != 11) goto L5;
        int r4 = R.drawable.bg_ktv;
    L9:
        RecycleImageView r0 = this.o;
        if (r0 == null) goto L13;
        r0.setImageResource(r4);
        return;
    L13:
        return;
    L5:
        if (r3 == 13) goto L7;
        r4 = R.drawable.bg_chat;
        goto L9
    L7:
        r4 = R.drawable.bg_date;
        goto L9
    }

    protected void O(@NotNull com.yy.appbase.recommend.bean.g r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        int r1 = (int) r8.getOwnerGender();
        StringBuilder r0 = new StringBuilder();
        int r3 = 1;
        if (r8.getAnchorAvatar().length() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
    L11:
        String r4 = r8.getOwnerAvatar();
    L12:
        r0.append(r4);
        r0.append(x1.s(75));
        String r5 = r0.toString();
        int r6 = com.yy.appbase.ui.utils.b.a(r1);
        com.yy.base.imageloader.g.S(this.p, r5, r6, r6);
        int r7 = r8.getPluginType();
        if (r7 != 11) goto L15;
        this.q.setVisibility(0);
        this.q.setBackgroundResource(R.drawable.channel_decorate_ktv);
        return;
    L15:
        if (r7 == 13) goto L17;
        this.q.setVisibility(8);
        return;
    L17:
        this.q.setVisibility(0);
        if (r1 != 1) goto L20;
        List<String> r9 = r8.getGirlsOnSeatAvatar();
    L21:
        String r10 = (String) kotlin.collections.r.j0(r9);
        if (r1 != 1) goto L24;
        r3 = 0;
    L24:
        int r11 = com.yy.appbase.ui.utils.b.a(r3);
        if (p1.E(r10) == false) goto L27;
        this.q.setImageResource(r11);
        return;
    L27:
        com.yy.base.imageloader.g.S(this.q, r10 + x1.s(75), r11, r11);
        return;
    L20:
        r9 = r8.getBoysOnSeatAvatar();
        goto L21
    L8:
        if (r8.getPking() == true) goto L11;
        r4 = r8.getAnchorAvatar();
        goto L12
    L5:
        r2 = false;
        goto L6
    }

    protected void P(int r4) {
        if (r4 != 11) goto L5;
        int r5 = z;
        int r0 = R.drawable.bg_recommend_ktv_gradient;
        int r1 = R.drawable.ic_channel_list_channel_member_blue;
    L15:
        this.r.setImageResource(r1);
        this.i.setTextColor(r5);
        RecycleImageView r6 = this.o;
        if (r6 == null) goto L19;
        r6.setBackgroundResource(r0);
        return;
    L19:
        return;
    L5:
        if (r4 != 13) goto L7;
        r5 = A;
        r0 = R.drawable.bg_recommend_date_gradient;
        r1 = R.drawable.ic_channel_list_channel_member_pink;
        goto L15
    L7:
        if (r4 != 200) goto L9;
    L12:
        r5 = C;
        r0 = R.drawable.bg_recommend_game_gradient;
        r1 = R.drawable.ic_channel_list_channel_member_yellow;
        goto L15
    L9:
        if (r4 == 300) goto L12;
        switch(r4) {
            case 100: goto L12;
            case 101: goto L12;
            case 102: goto L12;
            case 103: goto L12;
            case 104: goto L12;
            default: goto L11;
        };
    L11:
        r5 = B;
        r0 = R.drawable.bg_recommend_chat_gradient;
        r1 = R.drawable.ic_channel_list_channel_member_green;
        goto L15
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        L((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.appbase.recommend.bean.g r1 = getData();
        if (r1 == null) goto L5;
        int r2 = r1.getLabel();
    L6:
        String r3 = r0.g(r2);
        String r4 = this.x;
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
        com.yy.base.imageloader.g.R(this.k, r3 + x1.s(75), -1);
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
        com.yy.appbase.recommend.bean.g r0 = getData();
        if (r0 == null) goto L20;
        int r1 = r0.getPluginType();
        if (r1 != 11) goto L7;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.module.recommend.v.a;
    L16:
        K();
        SVGAImageView r3 = this.n;
        if (r3 == null) goto L21;
        DyResLoader r4 = DyResLoader.a;
        Intrinsics.checkNotNullExpressionValue(r2, "svgaResource");
        r4.m(r3, r2, true);
        return;
    L21:
        return;
    L7:
        if (r1 != 13) goto L9;
        r2 = com.yy.hiyo.channel.module.recommend.v.n;
        goto L16
    L9:
        if (r1 != 16) goto L11;
    L13:
        r2 = com.yy.hiyo.channel.module.recommend.v.c;
        goto L16
    L11:
        if (r1 == 17) goto L13;
        r2 = com.yy.hiyo.channel.module.recommend.v.j;
        goto L16
    }
}
