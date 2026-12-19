package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverNewPartyUserHolder extends DiscoverWithFollowHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.c> {

    @NotNull
    private final ViewGroup B;
    private final int C;
    private final RoundImageView D;
    private final RoundImageView E;
    private final RoundImageView F;
    private final View G;
    private final SVGAImageView H;
    private final int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final YYImageView f910J;
    private final YYTextView K;

    public DiscoverNewPartyUserHolder(@NotNull ViewGroup r11, int r12) {
        Intrinsics.checkNotNullParameter(r11, "parent");
        super(r11, r12, true);
        this.B = r11;
        this.C = r12;
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.image1);
        this.D = r0;
        RoundImageView r13 = (RoundImageView) this.itemView.findViewById(R.id.image2);
        this.E = r13;
        RoundImageView r14 = (RoundImageView) this.itemView.findViewById(R.id.image3);
        this.F = r14;
        this.G = this.itemView.findViewById(R.id.image1_cover);
        this.H = (SVGAImageView) this.itemView.findViewById(R.id.ldpcnclv_anim);
        int r1 = (w0.i() - w0.d(104.0f)) / 3;
        this.I = r1;
        this.f910J = (YYImageView) this.itemView.findViewById(R.id.ldpcnclv_icon);
        YYTextView r2 = (YYTextView) this.itemView.findViewById(R.id.ldpcnclv_plugin);
        this.K = r2;
        ViewGroup.LayoutParams r3 = null;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r4 = r0.getLayoutParams();
    L6:
        if (r4 == null) goto L9;
        r4.width = r1;
    L9:
        if (r4 == null) goto L12;
        r4.height = r1;
    L12:
        if (r13 == null) goto L14;
        ViewGroup.LayoutParams r5 = r13.getLayoutParams();
    L15:
        if (r5 == null) goto L18;
        r5.width = r1;
    L18:
        if (r5 == null) goto L21;
        r5.height = r1;
    L21:
        if (r14 == null) goto L23;
        r3 = r14.getLayoutParams();
    L23:
        if (r3 == null) goto L26;
        r3.width = r1;
    L26:
        if (r3 == null) goto L29;
        r3.height = r1;
    L29:
        com.yy.weight.extensions.k.k(K(), 0, new AnonymousClass1(this), 1, null);
        Intrinsics.checkNotNullExpressionValue(r2, "mPluginName");
        com.yy.weight.extensions.k.D(r2, FontUtils.FontType.HagoNumber);
        r2.setMaxWidth(r1 - w0.d(40.0f));
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass2(this), 1, null);
        com.yy.weight.extensions.k.k(r13, 0, new AnonymousClass3(this), 1, null);
        com.yy.weight.extensions.k.k(r14, 0, new AnonymousClass4(this), 1, null);
        return;
    L14:
        r5 = null;
        goto L15
    L5:
        r4 = null;
        goto L6
    }

    public static final /* synthetic */ int W(DiscoverNewPartyUserHolder r0) {
        return r0.C;
    }

    public static final /* synthetic */ void X(DiscoverNewPartyUserHolder r0, BasePostInfo r1) {
        r0.Z(r1);
    }

    public static final /* synthetic */ void Y(DiscoverNewPartyUserHolder r0, boolean r1) {
        r0.c0(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Z(BasePostInfo r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r1 = new Bundle();
        r1.putString("bbs_post_detail_postid", r4.getPostId());
        if (this.C != 2) goto L5;
        int r5 = 21;
    L6:
        r1.putInt("bbs_post_detail_from", r5);
        r1.putString("bbs_post_detail_token", ((com.yy.hiyo.bbs.bussiness.discovery.bean.c) getData()).f());
        r0.setData(r1);
        v.r().v(r0);
        return;
    L5:
        r5 = 18;
        goto L6
    }

    private final void a0(com.yy.hiyo.bbs.bussiness.discovery.bean.c r14) {
        if (r14 != null) goto L4;
        return;
    L4:
        ViewGroup.LayoutParams r0 = this.H.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        int r2 = r14.l().mode;
        if (r2 == 15) goto L16;
        if (r2 == 100) goto L16;
        if (r2 == 200) goto L16;
        if (r2 == 300) goto L16;
        if (r2 == 400) goto L16;
        if (r2 == 102) goto L16;
        if (r2 == 103) goto L16;
        switch(r2) {
            case 10: goto L18;
            case 11: goto L17;
            case 12: goto L16;
            case 13: goto L16;
            default: goto L18;
        };
    L17:
        r1.width = w0.d(84.0f);
        r1.height = w0.d(44.0f);
        r1.bottomMargin = w0.d(11.0f);
        int r3 = w0.d(0.0f);
    L20:
        r1.setMarginStart(r3);
        this.H.setLayoutParams(r1);
        int r15 = r14.l().mode;
        if (r15 == 15) goto L33;
        if (r15 == 100) goto L32;
        if (r15 == 102) goto L32;
        if (r15 == 200) goto L32;
        if (r15 == 300) goto L32;
        if (r15 == 400) goto L32;
        switch(r15) {
            case 10: goto L31;
            case 11: goto L30;
            case 12: goto L29;
            case 13: goto L29;
            default: goto L31;
        };
    L29:
        com.yy.hiyo.dyres.inner.d r16 = e1.e;
    L34:
        DyResLoader r4 = DyResLoader.a;
        SVGAImageView r5 = this.H;
        Intrinsics.checkNotNullExpressionValue(r16, RemoteMessageConst.Notification.URL);
        r4.m(r5, r16, true);
        return;
    L30:
        r16 = e1.g;
        goto L34
    L31:
        r16 = e1.d;
    L32:
        r16 = e1.f;
        goto L34
    L33:
        r16 = e1.h;
        goto L34
    L18:
        r1.width = w0.d(30.0f);
        int r6 = w0.d(30.0f);
    L19:
        r1.height = r6;
        r1.bottomMargin = w0.d(25.0f);
        r3 = w0.d(6.0f);
    L16:
        r1.width = w0.d(50.0f);
        r6 = w0.d(60.0f);
        goto L19
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c0(boolean r10) {
        int r11 = this.C;
        if (r11 != 2) goto L5;
        int r2 = 139;
    L9:
        if (r11 != 2) goto L12;
        EntryInfo r12 = new EntryInfo(FirstEntType.IM, "3", "1");
    L15:
        EnterParam r13 = EnterParam.of(((com.yy.hiyo.bbs.bussiness.discovery.bean.c) getData()).j().baseInfo.getChannelId()).Z(r2).a0(r12).h0("73").e0(false).V();
        Intrinsics.checkNotNullExpressionValue(r13, "of(data.channel.baseInfo…\n                .build()");
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((t) r0.U(t.class)).zd(r13);
        if (this.C != 6) goto L18;
        int r1 = 29;
    L19:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.k(r1, ((com.yy.hiyo.bbs.bussiness.discovery.bean.c) getData()).g(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.c) getData()).h().uid, ((com.yy.hiyo.bbs.bussiness.discovery.bean.c) getData()).f(), "2", this.C);
        return;
    L18:
        r1 = 23;
        goto L19
    L12:
        if (r11 != 6) goto L14;
        r12 = new EntryInfo(FirstEntType.DISCOVER_TAB, "7", "2");
        goto L15
    L14:
        r12 = new EntryInfo(FirstEntType.DISCOVER_TAB, "7", "1");
        goto L15
    L5:
        if (r11 != 6) goto L7;
        r2 = 202;
        goto L9
    L7:
        r2 = 119;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        b0((com.yy.hiyo.bbs.bussiness.discovery.bean.c) r1);
    }

    public void b0(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.c r18) {
        Intrinsics.checkNotNullParameter(r18, RemoteMessageConst.DATA);
        super.O(r18);
        com.yy.weight.extensions.k.E(F());
        if (f1.b(true) == true) goto L8;
        View r1 = A().getContentView();
        if (r1 == null) goto L7;
        com.yy.weight.extensions.k.E(r1);
    L7:
        com.yy.weight.extensions.k.Y(E());
        return;
    L8:
        View r3 = A().getContentView();
        if (r3 == null) goto L11;
        com.yy.weight.extensions.k.Y(r3);
    L11:
        com.yy.weight.extensions.k.E(E());
        YYTextView r4 = this.K;
        int r5 = r18.l().mode;
        String r6 = null;
        if (r5 == 15) goto L36;
        if (r5 == 100) goto L25;
        if (r5 == 102) goto L25;
        if (r5 == 200) goto L25;
        if (r5 == 300) goto L25;
        if (r5 == 400) goto L25;
        switch(r5) {
            case 10: goto L24;
            case 11: goto L22;
            case 12: goto L21;
            case 13: goto L21;
            default: goto L24;
        };
    L21:
        int r7 = R.string.discover_pluging_dating;
    L23:
        String r8 = x0.k(r7);
    L37:
        r4.setText(r8);
        int r9 = r18.l().mode;
        if (r9 == 15) goto L51;
        if (r9 == 100) goto L50;
        if (r9 == 102) goto L50;
        if (r9 == 200) goto L50;
        if (r9 == 300) goto L50;
        if (r9 == 400) goto L50;
        switch(r9) {
            case 10: goto L48;
            case 11: goto L47;
            case 12: goto L46;
            case 13: goto L46;
            default: goto L52;
        };
    L46:
        YYImageView r10 = this.f910J;
        int r11 = R.drawable.icon_discover_newui_date;
    L49:
        com.yy.base.imageloader.g.P(r10, r11);
        goto L52
    L47:
        r10 = this.f910J;
        r11 = R.drawable.icon_discover_newui_sing;
        goto L49
    L48:
        r10 = this.f910J;
        r11 = R.drawable.icon_discover_newui_chat;
    L52:
        String r12 = r18.h().avatar;
        BasePostInfo r13 = (BasePostInfo) r.k0(r18.m(), 0);
        if (r13 == null) goto L62;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r14 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r13);
        if (r14 == null) goto L62;
        ArrayList<PostImage> r15 = r14.a();
        if (r15 == null) goto L62;
        PostImage r16 = (PostImage) r.j0(r15);
        if (r16 == null) goto L62;
        String r17 = r16.getMUrl();
        if (r17 == null) goto L62;
    L68:
        BasePostInfo r19 = (BasePostInfo) r.k0(r18.m(), 1);
        if (r19 == null) goto L80;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r110 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r19);
        if (r110 == null) goto L80;
        ArrayList<PostImage> r111 = r110.a();
        if (r111 == null) goto L80;
        PostImage r112 = (PostImage) r.j0(r111);
        if (r112 == null) goto L80;
        String r113 = r112.getMUrl();
        if (r113 == null) goto L80;
        r6 = r113;
    L86:
        if (TextUtils.isEmpty(r12) == true) goto L163;
        RoundImageView r114 = this.D;
        if (r114 == null) goto L91;
        r114.setVisibility(0);
    L91:
        View r115 = this.G;
        if (r115 == null) goto L95;
        r115.setVisibility(0);
    L95:
        com.yy.base.imageloader.g.C(this.D, r12, 80, 80);
        if (TextUtils.isEmpty(r17) == true) goto L137;
        RoundImageView r20 = this.D;
        if (r20 == null) goto L100;
        r20.r(true, false, true, false);
    L100:
        View r21 = this.G;
        if (r21 == null) goto L117;
        int r116 = r18.l().mode;
        if (r116 == 15) goto L115;
        if (r116 == 100) goto L114;
        if (r116 == 102) goto L114;
        if (r116 == 200) goto L114;
        if (r116 == 300) goto L114;
        if (r116 == 400) goto L114;
        switch(r116) {
            case 10: goto L113;
            case 11: goto L112;
            case 12: goto L111;
            case 13: goto L111;
            default: goto L113;
        };
    L111:
        int r22 = R.drawable.bg_discover_new_party_date_one;
    L116:
        r21.setBackgroundResource(r22);
        goto L117
    L112:
        r22 = R.drawable.bg_discover_new_party_ktv_one;
        goto L116
    L113:
        r22 = R.drawable.bg_discover_new_party_chat_one;
    L114:
        r22 = R.drawable.bg_discover_new_party_kaihei_one;
        goto L116
    L115:
        r22 = R.drawable.bg_discover_new_party_live_one;
    L117:
        RoundImageView r23 = this.E;
        if (r23 == null) goto L121;
        r23.setVisibility(0);
    L121:
        com.yy.base.imageloader.g.C(this.E, r17, 80, 80);
        if (TextUtils.isEmpty(r6) == true) goto L131;
        RoundImageView r2 = this.E;
        if (r2 == null) goto L126;
        r2.r(false, false, false, false);
    L126:
        RoundImageView r24 = this.F;
        if (r24 == null) goto L130;
        r24.setVisibility(0);
    L130:
        com.yy.base.imageloader.g.C(this.F, r6, 80, 80);
    L179:
        a0(r18);
        return;
    L131:
        RoundImageView r25 = this.E;
        if (r25 == null) goto L134;
        r25.r(false, true, false, true);
    L134:
        RoundImageView r26 = this.F;
        if (r26 == null) goto L179;
    L178:
        r26.setVisibility(4);
        goto L179
    L137:
        RoundImageView r27 = this.D;
        if (r27 == null) goto L140;
        r27.r(true, true, true, true);
    L140:
        View r28 = this.G;
        if (r28 == null) goto L156;
        int r29 = r18.l().mode;
        int r30 = R.drawable.bg_discover_new_party_chat_two;
        if (r29 == 15) goto L154;
        if (r29 == 100) goto L153;
        if (r29 == 102) goto L153;
        if (r29 == 200) goto L153;
        if (r29 == 300) goto L153;
        if (r29 == 400) goto L153;
        switch(r29) {
            case 10: goto L155;
            case 11: goto L152;
            case 12: goto L151;
            case 13: goto L151;
            default: goto L155;
        };
    L151:
        r30 = R.drawable.bg_discover_new_party_date_two;
        goto L155
    L152:
        r30 = R.drawable.bg_discover_new_party_ktv_two;
    L155:
        r28.setBackgroundResource(r30);
    L153:
        r30 = R.drawable.bg_discover_new_party_kaihei_two;
        goto L155
    L154:
        r30 = R.drawable.bg_discover_new_party_live_two;
    L156:
        RoundImageView r31 = this.E;
        if (r31 == null) goto L160;
        r31.setVisibility(4);
    L160:
        r26 = this.F;
        if (r26 != null) goto L178;
    L163:
        View r32 = this.G;
        if (r32 == null) goto L167;
        r32.setVisibility(4);
    L167:
        RoundImageView r33 = this.D;
        if (r33 == null) goto L171;
        r33.setVisibility(4);
    L171:
        RoundImageView r34 = this.E;
        if (r34 == null) goto L175;
        r34.setVisibility(4);
    L175:
        r26 = this.F;
        if (r26 != null) goto L178;
    L80:
        BasePostInfo r117 = (BasePostInfo) r.k0(r18.m(), 1);
        if (r117 == null) goto L86;
        VideoSectionInfo r118 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r117);
        if (r118 == null) goto L86;
        r6 = r118.getMSnap();
    L62:
        BasePostInfo r35 = (BasePostInfo) r.k0(r18.m(), 0);
        if (r35 == null) goto L67;
        VideoSectionInfo r36 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r35);
        if (r36 == null) goto L67;
        r17 = r36.getMSnap();
    L67:
        r17 = null;
    L50:
        com.yy.base.imageloader.g.Q(this.f910J, r18.k());
        goto L52
    L51:
        r10 = this.f910J;
        r11 = R.drawable.icon_discover_newui_multivideo;
        goto L49
    L22:
        r7 = R.string.discover_plugin_ktv;
        goto L23
    L24:
        r8 = x0.k(R.string.discover_plugin_chat);
    L25:
        c0 r37 = ServiceManagerProxy.d();
        if (r37 == null) goto L30;
        com.yy.hiyo.game.service.i r38 = (com.yy.hiyo.game.service.i) r37.U(com.yy.hiyo.game.service.i.class);
        if (r38 == null) goto L30;
        GameInfo r39 = r38.getGameInfoByIdWithType(r18.l().getId(), GameInfoSource.IN_VOICE_ROOM);
    L31:
        if (r39 == null) goto L33;
        r8 = r39.getGname();
    L34:
        if (r8 != null) goto L37;
        r7 = R.string.title_voice_room_game_list;
        goto L23
    L33:
        r8 = null;
    L30:
        r39 = null;
        goto L31
    L36:
        r7 = R.string.multi_video_main_page_title;
        goto L23
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.weight.extensions.k.Y(G());
        if (G().m() == true) goto L6;
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = G();
        com.yy.hiyo.dyres.inner.d r2 = e1.p;
        Intrinsics.checkNotNullExpressionValue(r2, "people_avator_in_channel_wave");
        r0.m(r1, r2, true);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.weight.extensions.k.J(G());
        if (G().m() == false) goto L6;
        G().v();
    L6:
        if (this.H.m() == false) goto L9;
        this.H.I();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        b0((com.yy.hiyo.bbs.bussiness.discovery.bean.c) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_channel_new_content_layout_v2;
    }
}
