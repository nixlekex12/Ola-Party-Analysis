package com.yy.hiyo.bbs.bussiness.discovery.holder.share;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.imageloader.g;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.m;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.bussiness.discovery.bean.k;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverNewLiveUserNearbyShareHolder extends c<k> {

    @NotNull
    private final ViewGroup A;
    private final int B;
    private final RoundImageView C;
    private final RoundImageView D;
    private final RoundImageView E;
    private final View F;
    private final SVGAImageView G;
    private final int H;

    public DiscoverNewLiveUserNearbyShareHolder(@NotNull ViewGroup r9, int r10, @NotNull Function2<? super Integer, ? super com.yy.hiyo.bbs.base.bean.c, Unit> r11) {
        Intrinsics.checkNotNullParameter(r9, "parent");
        Intrinsics.checkNotNullParameter(r11, "onInviteClickedListener");
        super(r9, r10, true, r11);
        this.A = r9;
        this.B = r10;
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.image1);
        this.C = r0;
        RoundImageView r12 = (RoundImageView) this.itemView.findViewById(R.id.image2);
        this.D = r12;
        RoundImageView r13 = (RoundImageView) this.itemView.findViewById(R.id.image3);
        this.E = r13;
        this.F = this.itemView.findViewById(R.id.image1_cover);
        this.G = (SVGAImageView) this.itemView.findViewById(R.id.ldprncl_anim);
        int r14 = (w0.i() - w0.d(104.0f)) / 3;
        this.H = r14;
        ViewGroup.LayoutParams r1 = null;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
    L6:
        if (r2 == null) goto L9;
        r2.width = r14;
    L9:
        if (r2 == null) goto L12;
        r2.height = r14;
    L12:
        if (r12 == null) goto L14;
        ViewGroup.LayoutParams r3 = r12.getLayoutParams();
    L15:
        if (r3 == null) goto L18;
        r3.width = r14;
    L18:
        if (r3 == null) goto L21;
        r3.height = r14;
    L21:
        if (r13 == null) goto L23;
        r1 = r13.getLayoutParams();
    L23:
        if (r1 == null) goto L26;
        r1.width = r14;
    L26:
        if (r1 == null) goto L29;
        r1.height = r14;
    L29:
        com.yy.weight.extensions.k.k(K(), 0, new AnonymousClass1(this), 1, null);
        View r15 = this.itemView.findViewById(R.id.ldpcnclv_plugin);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById<YY…ew>(R.id.ldpcnclv_plugin)");
        com.yy.weight.extensions.k.D((TextView) r15, FontUtils.FontType.HagoNumber);
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass2(this), 1, null);
        com.yy.weight.extensions.k.k(r12, 0, new AnonymousClass3(this), 1, null);
        com.yy.weight.extensions.k.k(r13, 0, new AnonymousClass4(this), 1, null);
        return;
    L14:
        r3 = null;
        goto L15
    L5:
        r2 = null;
        goto L6
    }

    public static final /* synthetic */ int S(DiscoverNewLiveUserNearbyShareHolder r0) {
        return r0.B;
    }

    public static final /* synthetic */ void T(DiscoverNewLiveUserNearbyShareHolder r0, BasePostInfo r1) {
        r0.V(r1);
    }

    public static final /* synthetic */ void U(DiscoverNewLiveUserNearbyShareHolder r0, boolean r1) {
        r0.X(r1);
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
        r1.putString("bbs_post_detail_token", ((k) getData()).f());
        r0.setData(r1);
        v.r().v(r0);
        return;
    L5:
        r5 = 18;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void X(boolean r10) {
        int r0 = this.B;
        if (r0 != 2) goto L5;
        int r3 = 139;
    L8:
        String r4 = "3";
        if (r0 != 2) goto L12;
        EntryInfo r11 = new EntryInfo(FirstEntType.IM, "3", "1");
    L24:
        EnterParam r12 = EnterParam.of(((k) getData()).j().baseInfo.getChannelId()).Z(r3).a0(r11).h0("73").e0(false).V();
        Intrinsics.checkNotNullExpressionValue(r12, "of(data.channel.baseInfo…lse)\n            .build()");
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        ((t) r1.U(t.class)).zd(r12);
        if (this.B != 6) goto L27;
        int r2 = 29;
    L28:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.k(r2, ((k) getData()).g(), ((k) getData()).h().uid, ((k) getData()).f(), "2", this.B);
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
        W((k) r1);
    }

    public void W(@NotNull k r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.O(r8);
        com.yy.weight.extensions.k.E(F());
        if (f1.b(true) == true) goto L8;
        View r9 = A().getContentView();
        if (r9 == null) goto L7;
        com.yy.weight.extensions.k.E(r9);
    L7:
        com.yy.weight.extensions.k.Y(E());
        return;
    L8:
        View r1 = A().getContentView();
        if (r1 == null) goto L11;
        com.yy.weight.extensions.k.Y(r1);
    L11:
        com.yy.weight.extensions.k.E(E());
        if (TextUtils.isEmpty(r8.j().baseInfo.roomAvatar) == false) goto L14;
        String r2 = r8.h().avatar;
    L15:
        BasePostInfo r3 = (BasePostInfo) r.k0(r8.k(), 0);
        String r4 = null;
        if (r3 == null) goto L25;
        m r5 = o.d(r3);
        if (r5 == null) goto L25;
        ArrayList<PostImage> r6 = r5.a();
        if (r6 == null) goto L25;
        PostImage r7 = (PostImage) r.j0(r6);
        if (r7 == null) goto L25;
        String r10 = r7.getMUrl();
        if (r10 == null) goto L25;
    L31:
        BasePostInfo r11 = (BasePostInfo) r.k0(r8.k(), 1);
        if (r11 == null) goto L43;
        m r12 = o.d(r11);
        if (r12 == null) goto L43;
        ArrayList<PostImage> r13 = r12.a();
        if (r13 == null) goto L43;
        PostImage r14 = (PostImage) r.j0(r13);
        if (r14 == null) goto L43;
        String r15 = r14.getMUrl();
        if (r15 == null) goto L43;
        r4 = r15;
    L49:
        if (TextUtils.isEmpty(r2) == true) goto L99;
        RoundImageView r16 = this.C;
        if (r16 == null) goto L54;
        r16.setVisibility(0);
    L54:
        View r17 = this.F;
        if (r17 == null) goto L58;
        r17.setVisibility(0);
    L58:
        g.C(this.C, r2, 80, 80);
        if (TextUtils.isEmpty(r10) == true) goto L86;
        RoundImageView r18 = this.C;
        if (r18 == null) goto L63;
        r18.r(true, false, true, false);
    L63:
        View r19 = this.F;
        if (r19 == null) goto L66;
        r19.setBackgroundResource(R.drawable.bg_discover_new_party_live_one);
    L66:
        RoundImageView r20 = this.D;
        if (r20 == null) goto L70;
        r20.setVisibility(0);
    L70:
        g.C(this.D, r10, 80, 80);
        if (TextUtils.isEmpty(r4) == true) goto L80;
        RoundImageView r21 = this.D;
        if (r21 == null) goto L75;
        r21.r(false, false, false, false);
    L75:
        RoundImageView r22 = this.E;
        if (r22 == null) goto L79;
        r22.setVisibility(0);
    L79:
        g.C(this.E, r4, 80, 80);
    L115:
        DyResLoader r23 = DyResLoader.a;
        SVGAImageView r24 = this.G;
        d r25 = e1.h;
        Intrinsics.checkNotNullExpressionValue(r25, "discover_anim_live");
        r23.m(r24, r25, true);
        return;
    L80:
        RoundImageView r26 = this.D;
        if (r26 == null) goto L83;
        r26.r(false, true, false, true);
    L83:
        RoundImageView r27 = this.E;
        if (r27 == null) goto L115;
    L114:
        r27.setVisibility(4);
        goto L115
    L86:
        RoundImageView r28 = this.C;
        if (r28 == null) goto L89;
        r28.r(true, true, true, true);
    L89:
        View r29 = this.F;
        if (r29 == null) goto L92;
        r29.setBackgroundResource(R.drawable.bg_discover_new_party_live_two);
    L92:
        RoundImageView r30 = this.D;
        if (r30 == null) goto L96;
        r30.setVisibility(4);
    L96:
        r27 = this.E;
        if (r27 != null) goto L114;
    L99:
        View r31 = this.F;
        if (r31 == null) goto L103;
        r31.setVisibility(4);
    L103:
        RoundImageView r32 = this.C;
        if (r32 == null) goto L107;
        r32.setVisibility(4);
    L107:
        RoundImageView r33 = this.D;
        if (r33 == null) goto L111;
        r33.setVisibility(4);
    L111:
        r27 = this.E;
        if (r27 != null) goto L114;
    L43:
        BasePostInfo r34 = (BasePostInfo) r.k0(r8.k(), 1);
        if (r34 == null) goto L49;
        VideoSectionInfo r35 = o.i(r34);
        if (r35 == null) goto L49;
        r4 = r35.getMSnap();
    L25:
        BasePostInfo r36 = (BasePostInfo) r.k0(r8.k(), 0);
        if (r36 == null) goto L30;
        VideoSectionInfo r37 = o.i(r36);
        if (r37 == null) goto L30;
        r10 = r37.getMSnap();
    L30:
        r10 = null;
        goto L31
    L14:
        r2 = r8.j().baseInfo.roomAvatar;
        goto L15
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.weight.extensions.k.Y(G());
        if (G().m() == true) goto L6;
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = G();
        d r2 = e1.o;
        Intrinsics.checkNotNullExpressionValue(r2, "people_avatar_in_video_wave");
        r0.m(r1, r2, true);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.weight.extensions.k.J(G());
        if (G().m() == false) goto L6;
        G().v();
    L6:
        if (this.G.m() == false) goto L9;
        this.G.I();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.share.c, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        W((k) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_radio_new_content_layout;
    }
}
