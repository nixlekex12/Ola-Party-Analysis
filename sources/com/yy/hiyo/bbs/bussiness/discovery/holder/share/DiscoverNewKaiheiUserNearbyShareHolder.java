package com.yy.hiyo.bbs.bussiness.discovery.holder.share;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.m;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.bussiness.discovery.PlayActionView;
import com.yy.hiyo.bbs.bussiness.discovery.bean.h;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverNewKaiheiUserNearbyShareHolder extends c<h> {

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

    public DiscoverNewKaiheiUserNearbyShareHolder(@NotNull ViewGroup r17, int r18, @NotNull Function2<? super Integer, ? super com.yy.hiyo.bbs.base.bean.c, Unit> r19) {
        Intrinsics.checkNotNullParameter(r17, "parent");
        Intrinsics.checkNotNullParameter(r19, "onInviteClickedListener");
        super(r17, r18, true, r19);
        this.A = r17;
        this.B = r18;
        RoundImageView r2 = (RoundImageView) this.itemView.findViewById(R.id.image1);
        this.C = r2;
        RoundImageView r1 = (RoundImageView) this.itemView.findViewById(R.id.image2);
        this.D = r1;
        RoundImageView r9 = (RoundImageView) this.itemView.findViewById(R.id.image3);
        this.E = r9;
        this.F = this.itemView.findViewById(R.id.image1_cover);
        this.G = (SVGAImageView) this.itemView.findViewById(R.id.ldpkncl_anim);
        int r3 = (w0.i() - w0.d(104.0f)) / 3;
        this.H = r3;
        this.I = (YYImageView) this.itemView.findViewById(R.id.ldpcnclv_icon);
        ViewGroup.LayoutParams r4 = null;
        if (r2 == null) goto L5;
        ViewGroup.LayoutParams r5 = r2.getLayoutParams();
    L6:
        if (r5 == null) goto L9;
        r5.width = r3;
    L9:
        if (r5 == null) goto L12;
        r5.height = r3;
    L12:
        if (r1 == null) goto L14;
        ViewGroup.LayoutParams r6 = r1.getLayoutParams();
    L15:
        if (r6 == null) goto L18;
        r6.width = r3;
    L18:
        if (r6 == null) goto L21;
        r6.height = r3;
    L21:
        if (r9 == null) goto L23;
        r4 = r9.getLayoutParams();
    L23:
        if (r4 == null) goto L26;
        r4.width = r3;
    L26:
        if (r4 == null) goto L29;
        r4.height = r3;
    L29:
        k.k(K(), 0, new AnonymousClass1(this), 1, null);
        k.k(r2, 0, new AnonymousClass2(this), 1, null);
        k.k(r1, 0, new AnonymousClass3(this), 1, null);
        k.k(r9, 0, new AnonymousClass4(this), 1, null);
        PlayActionView r10 = new PlayActionView(this.itemView.getContext());
        N(r10);
        k.k(r10, 0, new AnonymousClass5(this), 1, null);
        return;
    L14:
        r6 = null;
        goto L15
    L5:
        r5 = null;
        goto L6
    }

    public static final /* synthetic */ int S(DiscoverNewKaiheiUserNearbyShareHolder r0) {
        return r0.B;
    }

    public static final /* synthetic */ void T(DiscoverNewKaiheiUserNearbyShareHolder r0, BasePostInfo r1) {
        r0.V(r1);
    }

    public static final /* synthetic */ void U(DiscoverNewKaiheiUserNearbyShareHolder r0, boolean r1, boolean r2) {
        r0.X(r1, r2);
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
        r1.putString("bbs_post_detail_token", ((h) getData()).f());
        r0.setData(r1);
        v.r().v(r0);
        return;
    L5:
        r5 = 18;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void X(boolean r10, boolean r11) {
        int r0 = this.B;
        if (r0 != 2) goto L5;
        int r3 = 139;
    L8:
        String r4 = "3";
        if (r0 != 2) goto L11;
        EntryInfo r12 = new EntryInfo(FirstEntType.IM, "3", "1");
    L28:
        EnterParam r13 = EnterParam.of(((h) getData()).j().baseInfo.getChannelId()).Z(r3).a0(r12).h0("73").e0(false).V();
        Intrinsics.checkNotNullExpressionValue(r13, "of(data.channel.baseInfo…lse)\n            .build()");
        c0 r14 = ServiceManagerProxy.d();
        Intrinsics.e(r14);
        ((t) r14.U(t.class)).zd(r13);
        if (this.B != 6) goto L31;
        int r1 = 29;
    L32:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.k(r1, ((h) getData()).g(), ((h) getData()).h().uid, ((h) getData()).f(), "2", this.B);
        return;
    L31:
        r1 = 23;
        goto L32
    L11:
        String r2 = "7";
        if (r0 != 6) goto L20;
        FirstEntType r5 = FirstEntType.FRIENDS;
        if (r11 == true) goto L19;
        if (r10 == false) goto L18;
        r2 = "5";
        goto L19
    L18:
        r2 = "6";
    L19:
        EntryInfo r6 = new EntryInfo(r5, "2", r2);
    L27:
        r12 = r6;
        goto L28
    L20:
        FirstEntType r7 = FirstEntType.FRIENDS;
        if (r11 == false) goto L23;
        r4 = "7";
    L26:
        r6 = new EntryInfo(r7, "2", r4);
        goto L27
    L23:
        if (r10 == true) goto L26;
        r4 = "4";
        goto L26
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
        W((h) r1);
    }

    public void W(@NotNull h r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.O(r8);
        k.E(F());
        if (f1.b(true) == true) goto L8;
        View r9 = A().getContentView();
        if (r9 == null) goto L7;
        k.E(r9);
    L7:
        k.Y(E());
        return;
    L8:
        View r1 = A().getContentView();
        if (r1 == null) goto L11;
        k.Y(r1);
    L11:
        k.E(E());
        g.Q(this.I, r8.k().a());
        String r2 = r8.h().avatar;
        BasePostInfo r3 = (BasePostInfo) r.k0(r8.l(), 0);
        String r4 = null;
        if (r3 == null) goto L21;
        m r5 = o.d(r3);
        if (r5 == null) goto L21;
        ArrayList<PostImage> r6 = r5.a();
        if (r6 == null) goto L21;
        PostImage r7 = (PostImage) r.j0(r6);
        if (r7 == null) goto L21;
        String r10 = r7.getMUrl();
        if (r10 == null) goto L21;
    L27:
        BasePostInfo r11 = (BasePostInfo) r.k0(r8.l(), 1);
        if (r11 == null) goto L39;
        m r12 = o.d(r11);
        if (r12 == null) goto L39;
        ArrayList<PostImage> r13 = r12.a();
        if (r13 == null) goto L39;
        PostImage r14 = (PostImage) r.j0(r13);
        if (r14 == null) goto L39;
        String r15 = r14.getMUrl();
        if (r15 == null) goto L39;
        r4 = r15;
    L45:
        if (TextUtils.isEmpty(r2) == true) goto L95;
        RoundImageView r16 = this.C;
        if (r16 == null) goto L50;
        r16.setVisibility(0);
    L50:
        View r17 = this.F;
        if (r17 == null) goto L54;
        r17.setVisibility(0);
    L54:
        g.C(this.C, r2, 80, 80);
        if (TextUtils.isEmpty(r10) == true) goto L82;
        RoundImageView r18 = this.C;
        if (r18 == null) goto L59;
        r18.r(true, false, true, false);
    L59:
        View r19 = this.F;
        if (r19 == null) goto L62;
        r19.setBackgroundResource(R.drawable.bg_discover_new_party_kaihei_one);
    L62:
        RoundImageView r20 = this.D;
        if (r20 == null) goto L66;
        r20.setVisibility(0);
    L66:
        g.C(this.D, r10, 80, 80);
        if (TextUtils.isEmpty(r4) == true) goto L76;
        RoundImageView r21 = this.D;
        if (r21 == null) goto L71;
        r21.r(false, false, false, false);
    L71:
        RoundImageView r22 = this.E;
        if (r22 == null) goto L75;
        r22.setVisibility(0);
    L75:
        g.C(this.E, r4, 80, 80);
    L111:
        DyResLoader r23 = DyResLoader.a;
        SVGAImageView r24 = this.G;
        d r25 = e1.f;
        Intrinsics.checkNotNullExpressionValue(r25, "discover_anim_game");
        r23.m(r24, r25, true);
        return;
    L76:
        RoundImageView r26 = this.D;
        if (r26 == null) goto L79;
        r26.r(false, true, false, true);
    L79:
        RoundImageView r27 = this.E;
        if (r27 == null) goto L111;
    L110:
        r27.setVisibility(4);
        goto L111
    L82:
        RoundImageView r28 = this.C;
        if (r28 == null) goto L85;
        r28.r(true, true, true, true);
    L85:
        View r29 = this.F;
        if (r29 == null) goto L88;
        r29.setBackgroundResource(R.drawable.bg_discover_new_party_kaihei_two);
    L88:
        RoundImageView r30 = this.D;
        if (r30 == null) goto L92;
        r30.setVisibility(4);
    L92:
        r27 = this.E;
        if (r27 != null) goto L110;
    L95:
        View r31 = this.F;
        if (r31 == null) goto L99;
        r31.setVisibility(4);
    L99:
        RoundImageView r32 = this.C;
        if (r32 == null) goto L103;
        r32.setVisibility(4);
    L103:
        RoundImageView r33 = this.D;
        if (r33 == null) goto L107;
        r33.setVisibility(4);
    L107:
        r27 = this.E;
        if (r27 != null) goto L110;
    L39:
        BasePostInfo r34 = (BasePostInfo) r.k0(r8.l(), 1);
        if (r34 == null) goto L45;
        VideoSectionInfo r35 = o.i(r34);
        if (r35 == null) goto L45;
        r4 = r35.getMSnap();
    L21:
        BasePostInfo r36 = (BasePostInfo) r.k0(r8.l(), 0);
        if (r36 == null) goto L26;
        VideoSectionInfo r37 = o.i(r36);
        if (r37 == null) goto L26;
        r10 = r37.getMSnap();
    L26:
        r10 = null;
        goto L27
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
        W((h) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_kaihei_new_content_layout;
    }
}
