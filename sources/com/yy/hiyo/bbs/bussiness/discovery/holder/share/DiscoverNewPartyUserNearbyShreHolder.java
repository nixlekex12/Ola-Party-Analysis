package com.yy.hiyo.bbs.bussiness.discovery.holder.share;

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
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.m;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.i;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverNewPartyUserNearbyShreHolder extends c<com.yy.hiyo.bbs.bussiness.discovery.bean.c> {

    @NotNull
    private final ViewGroup A;
    private final int B;
    private final RoundImageView C;
    private final RoundImageView D;
    private final RoundImageView E;
    private final View F;
    private final SVGAImageView G;
    private final int H;
    private final YYImageView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final YYTextView f911J;

    public DiscoverNewPartyUserNearbyShreHolder(@NotNull ViewGroup r10, int r11, @NotNull Function2<? super Integer, ? super com.yy.hiyo.bbs.base.bean.c, Unit> r12) {
        Intrinsics.checkNotNullParameter(r10, "parent");
        Intrinsics.checkNotNullParameter(r12, "onInviteClickedListener");
        super(r10, r11, true, r12);
        this.A = r10;
        this.B = r11;
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.image1);
        this.C = r0;
        RoundImageView r13 = (RoundImageView) this.itemView.findViewById(R.id.image2);
        this.D = r13;
        RoundImageView r14 = (RoundImageView) this.itemView.findViewById(R.id.image3);
        this.E = r14;
        this.F = this.itemView.findViewById(R.id.image1_cover);
        this.G = (SVGAImageView) this.itemView.findViewById(R.id.ldpcnclv_anim);
        int r15 = (w0.i() - w0.d(104.0f)) / 3;
        this.H = r15;
        this.I = (YYImageView) this.itemView.findViewById(R.id.ldpcnclv_icon);
        YYTextView r1 = (YYTextView) this.itemView.findViewById(R.id.ldpcnclv_plugin);
        this.f911J = r1;
        ViewGroup.LayoutParams r2 = null;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r3 = r0.getLayoutParams();
    L6:
        if (r3 == null) goto L9;
        r3.width = r15;
    L9:
        if (r3 == null) goto L12;
        r3.height = r15;
    L12:
        if (r13 == null) goto L14;
        ViewGroup.LayoutParams r4 = r13.getLayoutParams();
    L15:
        if (r4 == null) goto L18;
        r4.width = r15;
    L18:
        if (r4 == null) goto L21;
        r4.height = r15;
    L21:
        if (r14 == null) goto L23;
        r2 = r14.getLayoutParams();
    L23:
        if (r2 == null) goto L26;
        r2.width = r15;
    L26:
        if (r2 == null) goto L29;
        r2.height = r15;
    L29:
        k.k(K(), 0, new AnonymousClass1(this), 1, null);
        Intrinsics.checkNotNullExpressionValue(r1, "mPluginName");
        k.D(r1, FontUtils.FontType.HagoNumber);
        r1.setMaxWidth(r15 - w0.d(40.0f));
        k.k(r0, 0, new AnonymousClass2(this), 1, null);
        k.k(r13, 0, new AnonymousClass3(this), 1, null);
        k.k(r14, 0, new AnonymousClass4(this), 1, null);
        return;
    L14:
        r4 = null;
        goto L15
    L5:
        r3 = null;
        goto L6
    }

    public static final /* synthetic */ int S(DiscoverNewPartyUserNearbyShreHolder r0) {
        return r0.B;
    }

    public static final /* synthetic */ void T(DiscoverNewPartyUserNearbyShreHolder r0, BasePostInfo r1) {
        r0.V(r1);
    }

    public static final /* synthetic */ void U(DiscoverNewPartyUserNearbyShreHolder r0, boolean r1) {
        r0.Y(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void V(BasePostInfo r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r1 = new Bundle();
        r1.putString("bbs_post_detail_postid", r4.getPostId());
        if (this.B != 2) goto L5;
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

    private final void W(com.yy.hiyo.bbs.bussiness.discovery.bean.c r14) {
        if (r14 != null) goto L4;
        return;
    L4:
        ViewGroup.LayoutParams r0 = this.G.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        int r2 = r14.l().mode;
        if (r2 == 15) goto L14;
        if (r2 == 100) goto L14;
        if (r2 == 102) goto L14;
        if (r2 == 200) goto L14;
        if (r2 == 300) goto L14;
        if (r2 == 400) goto L14;
        switch(r2) {
            case 10: goto L16;
            case 11: goto L15;
            case 12: goto L14;
            case 13: goto L14;
            default: goto L16;
        };
    L15:
        r1.width = w0.d(84.0f);
        r1.height = w0.d(44.0f);
        r1.bottomMargin = w0.d(11.0f);
        int r3 = w0.d(0.0f);
    L18:
        r1.setMarginStart(r3);
        this.G.setLayoutParams(r1);
        int r15 = r14.l().mode;
        if (r15 == 15) goto L31;
        if (r15 == 100) goto L30;
        if (r15 == 102) goto L30;
        if (r15 == 200) goto L30;
        if (r15 == 300) goto L30;
        if (r15 == 400) goto L30;
        switch(r15) {
            case 10: goto L29;
            case 11: goto L28;
            case 12: goto L27;
            case 13: goto L27;
            default: goto L29;
        };
    L27:
        d r16 = e1.e;
    L32:
        DyResLoader r4 = DyResLoader.a;
        SVGAImageView r5 = this.G;
        Intrinsics.checkNotNullExpressionValue(r16, RemoteMessageConst.Notification.URL);
        r4.m(r5, r16, true);
        return;
    L28:
        r16 = e1.g;
        goto L32
    L29:
        r16 = e1.d;
    L30:
        r16 = e1.f;
        goto L32
    L31:
        r16 = e1.h;
        goto L32
    L16:
        r1.width = w0.d(30.0f);
        int r6 = w0.d(30.0f);
    L17:
        r1.height = r6;
        r1.bottomMargin = w0.d(25.0f);
        r3 = w0.d(6.0f);
    L14:
        r1.width = w0.d(50.0f);
        r6 = w0.d(60.0f);
        goto L17
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Y(boolean r10) {
        int r0 = this.B;
        if (r0 != 2) goto L5;
        int r3 = 139;
    L8:
        String r4 = "3";
        if (r0 != 2) goto L12;
        EntryInfo r11 = new EntryInfo(FirstEntType.IM, "3", "1");
    L24:
        EnterParam r12 = EnterParam.of(((com.yy.hiyo.bbs.bussiness.discovery.bean.c) getData()).j().baseInfo.getChannelId()).Z(r3).a0(r11).h0("73").e0(false).V();
        Intrinsics.checkNotNullExpressionValue(r12, "of(data.channel.baseInfo…lse)\n            .build()");
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        ((t) r1.U(t.class)).zd(r12);
        if (this.B != 6) goto L27;
        int r2 = 29;
    L28:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.k(r2, ((com.yy.hiyo.bbs.bussiness.discovery.bean.c) getData()).g(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.c) getData()).h().uid, ((com.yy.hiyo.bbs.bussiness.discovery.bean.c) getData()).f(), "2", this.B);
        return;
    L27:
        r2 = 23;
        goto L28
    L12:
        if (r0 != 6) goto L18;
        FirstEntType r5 = FirstEntType.FRIENDS;
        if (r10 == false) goto L16;
        String r13 = "5";
    L17:
        EntryInfo r6 = new EntryInfo(r5, "2", r13);
    L23:
        r11 = r6;
        goto L24
    L16:
        r13 = "6";
        goto L17
    L18:
        FirstEntType r7 = FirstEntType.FRIENDS;
        if (r10 == true) goto L22;
        r4 = "4";
    L22:
        r6 = new EntryInfo(r7, "2", r4);
        goto L23
    L5:
        if (r0 != 6) goto L7;
        r3 = 202;
        goto L8
    L7:
        r3 = 119;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.share.c, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        X((com.yy.hiyo.bbs.bussiness.discovery.bean.c) r1);
    }

    public void X(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.c r18) {
        Intrinsics.checkNotNullParameter(r18, RemoteMessageConst.DATA);
        super.O(r18);
        k.E(F());
        if (f1.b(true) == true) goto L8;
        View r1 = A().getContentView();
        if (r1 == null) goto L7;
        k.E(r1);
    L7:
        k.Y(E());
        return;
    L8:
        View r3 = A().getContentView();
        if (r3 == null) goto L11;
        k.Y(r3);
    L11:
        k.E(E());
        YYTextView r4 = this.f911J;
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
        YYImageView r10 = this.I;
        int r11 = R.drawable.icon_discover_newui_date;
    L49:
        g.P(r10, r11);
        goto L52
    L47:
        r10 = this.I;
        r11 = R.drawable.icon_discover_newui_sing;
        goto L49
    L48:
        r10 = this.I;
        r11 = R.drawable.icon_discover_newui_chat;
    L52:
        String r12 = r18.h().avatar;
        BasePostInfo r13 = (BasePostInfo) r.k0(r18.m(), 0);
        if (r13 == null) goto L62;
        m r14 = o.d(r13);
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
        m r110 = o.d(r19);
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
        RoundImageView r114 = this.C;
        if (r114 == null) goto L91;
        r114.setVisibility(0);
    L91:
        View r115 = this.F;
        if (r115 == null) goto L95;
        r115.setVisibility(0);
    L95:
        g.C(this.C, r12, 80, 80);
        if (TextUtils.isEmpty(r17) == true) goto L137;
        RoundImageView r20 = this.C;
        if (r20 == null) goto L100;
        r20.r(true, false, true, false);
    L100:
        View r21 = this.F;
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
        RoundImageView r23 = this.D;
        if (r23 == null) goto L121;
        r23.setVisibility(0);
    L121:
        g.C(this.D, r17, 80, 80);
        if (TextUtils.isEmpty(r6) == true) goto L131;
        RoundImageView r2 = this.D;
        if (r2 == null) goto L126;
        r2.r(false, false, false, false);
    L126:
        RoundImageView r24 = this.E;
        if (r24 == null) goto L130;
        r24.setVisibility(0);
    L130:
        g.C(this.E, r6, 80, 80);
    L179:
        W(r18);
        return;
    L131:
        RoundImageView r25 = this.D;
        if (r25 == null) goto L134;
        r25.r(false, true, false, true);
    L134:
        RoundImageView r26 = this.E;
        if (r26 == null) goto L179;
    L178:
        r26.setVisibility(4);
        goto L179
    L137:
        RoundImageView r27 = this.C;
        if (r27 == null) goto L140;
        r27.r(true, true, true, true);
    L140:
        View r28 = this.F;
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
        RoundImageView r31 = this.D;
        if (r31 == null) goto L160;
        r31.setVisibility(4);
    L160:
        r26 = this.E;
        if (r26 != null) goto L178;
    L163:
        View r32 = this.F;
        if (r32 == null) goto L167;
        r32.setVisibility(4);
    L167:
        RoundImageView r33 = this.C;
        if (r33 == null) goto L171;
        r33.setVisibility(4);
    L171:
        RoundImageView r34 = this.D;
        if (r34 == null) goto L175;
        r34.setVisibility(4);
    L175:
        r26 = this.E;
        if (r26 != null) goto L178;
    L80:
        BasePostInfo r117 = (BasePostInfo) r.k0(r18.m(), 1);
        if (r117 == null) goto L86;
        VideoSectionInfo r118 = o.i(r117);
        if (r118 == null) goto L86;
        r6 = r118.getMSnap();
    L62:
        BasePostInfo r35 = (BasePostInfo) r.k0(r18.m(), 0);
        if (r35 == null) goto L67;
        VideoSectionInfo r36 = o.i(r35);
        if (r36 == null) goto L67;
        r17 = r36.getMSnap();
    L67:
        r17 = null;
    L50:
        g.Q(this.I, r18.k());
        goto L52
    L51:
        r10 = this.I;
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
        i r38 = (i) r37.U(i.class);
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

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        k.Y(G());
        if (G().m() == true) goto L6;
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = G();
        d r2 = e1.p;
        Intrinsics.checkNotNullExpressionValue(r2, "people_avator_in_channel_wave");
        r0.m(r1, r2, true);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        k.J(G());
        if (G().m() == false) goto L6;
        G().v();
    L6:
        if (this.G.m() == false) goto L9;
        this.G.I();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.share.c, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        X((com.yy.hiyo.bbs.bussiness.discovery.bean.c) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_channel_new_content_layout_v2;
    }
}
