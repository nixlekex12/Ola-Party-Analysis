package com.yy.hiyo.bbs.bussiness.discovery.holder;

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
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.bussiness.discovery.PlayActionView;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverNewKaiheiUserHolder extends BaseDiscoverHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.h> {
    private final RoundImageView A;
    private final RoundImageView B;
    private final RoundImageView C;
    private final View D;
    private final SVGAImageView E;
    private final int F;
    private final YYImageView G;

    @NotNull
    private final ViewGroup y;
    private final int z;

    public DiscoverNewKaiheiUserHolder(@NotNull ViewGroup r14, int r15) {
        Intrinsics.checkNotNullParameter(r14, "parent");
        super(r14, r15, true);
        this.y = r14;
        this.z = r15;
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.image1);
        this.A = r0;
        RoundImageView r16 = (RoundImageView) this.itemView.findViewById(R.id.image2);
        this.B = r16;
        RoundImageView r17 = (RoundImageView) this.itemView.findViewById(R.id.image3);
        this.C = r17;
        this.D = this.itemView.findViewById(R.id.image1_cover);
        this.E = (SVGAImageView) this.itemView.findViewById(R.id.ldpkncl_anim);
        int r1 = (w0.i() - w0.d(104.0f)) / 3;
        this.F = r1;
        this.G = (YYImageView) this.itemView.findViewById(R.id.ldpcnclv_icon);
        ViewGroup.LayoutParams r2 = null;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r3 = r0.getLayoutParams();
    L6:
        if (r3 == null) goto L9;
        r3.width = r1;
    L9:
        if (r3 == null) goto L12;
        r3.height = r1;
    L12:
        if (r16 == null) goto L14;
        ViewGroup.LayoutParams r4 = r16.getLayoutParams();
    L15:
        if (r4 == null) goto L18;
        r4.width = r1;
    L18:
        if (r4 == null) goto L21;
        r4.height = r1;
    L21:
        if (r17 == null) goto L23;
        r2 = r17.getLayoutParams();
    L23:
        if (r2 == null) goto L26;
        r2.width = r1;
    L26:
        if (r2 == null) goto L29;
        r2.height = r1;
    L29:
        com.yy.weight.extensions.k.k(K(), 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass2(this), 1, null);
        com.yy.weight.extensions.k.k(r16, 0, new AnonymousClass3(this), 1, null);
        com.yy.weight.extensions.k.k(r17, 0, new AnonymousClass4(this), 1, null);
        PlayActionView r7 = new PlayActionView(this.itemView.getContext());
        N(r7);
        com.yy.weight.extensions.k.k(r7, 0, new AnonymousClass5(this), 1, null);
        return;
    L14:
        r4 = null;
        goto L15
    L5:
        r3 = null;
        goto L6
    }

    public static final /* synthetic */ int Q(DiscoverNewKaiheiUserHolder r0) {
        return r0.z;
    }

    public static final /* synthetic */ void R(DiscoverNewKaiheiUserHolder r0, BasePostInfo r1) {
        r0.T(r1);
    }

    public static final /* synthetic */ void S(DiscoverNewKaiheiUserHolder r0, boolean r1, boolean r2) {
        r0.V(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void T(BasePostInfo r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r1 = new Bundle();
        r1.putString("bbs_post_detail_postid", r4.getPostId());
        if (this.z != 2) goto L5;
        int r5 = 21;
    L6:
        r1.putInt("bbs_post_detail_from", r5);
        r1.putString("bbs_post_detail_token", ((com.yy.hiyo.bbs.bussiness.discovery.bean.h) getData()).f());
        r0.setData(r1);
        v.r().v(r0);
        return;
    L5:
        r5 = 18;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void V(boolean r10, boolean r11) {
        int r12 = this.z;
        if (r12 != 2) goto L5;
        int r1 = 139;
    L9:
        if (r12 != 2) goto L12;
        EntryInfo r13 = new EntryInfo(FirstEntType.IM, "3", "1");
    L15:
        EnterParam r14 = EnterParam.of(((com.yy.hiyo.bbs.bussiness.discovery.bean.h) getData()).j().baseInfo.getChannelId()).Z(r1).a0(r13).h0("73").e0(false).V();
        Intrinsics.checkNotNullExpressionValue(r14, "of(data.channel.baseInfo…\n                .build()");
        c0 r15 = ServiceManagerProxy.d();
        Intrinsics.e(r15);
        ((t) r15.U(t.class)).zd(r14);
        if (this.z != 6) goto L18;
        int r2 = 29;
    L19:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.k(r2, ((com.yy.hiyo.bbs.bussiness.discovery.bean.h) getData()).g(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.h) getData()).h().uid, ((com.yy.hiyo.bbs.bussiness.discovery.bean.h) getData()).f(), "2", this.z);
        return;
    L18:
        r2 = 23;
        goto L19
    L12:
        if (r12 != 6) goto L14;
        r13 = new EntryInfo(FirstEntType.DISCOVER_TAB, "7", "2");
        goto L15
    L14:
        r13 = new EntryInfo(FirstEntType.DISCOVER_TAB, "7", "1");
        goto L15
    L5:
        if (r12 != 6) goto L7;
        r1 = 202;
        goto L9
    L7:
        r1 = 119;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        U((com.yy.hiyo.bbs.bussiness.discovery.bean.h) r1);
    }

    public void U(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.h r8) {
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
        com.yy.base.imageloader.g.Q(this.G, r8.k().a());
        String r2 = r8.h().avatar;
        BasePostInfo r3 = (BasePostInfo) r.k0(r8.l(), 0);
        String r4 = null;
        if (r3 == null) goto L21;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r5 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r3);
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
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r12 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r11);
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
        RoundImageView r16 = this.A;
        if (r16 == null) goto L50;
        r16.setVisibility(0);
    L50:
        View r17 = this.D;
        if (r17 == null) goto L54;
        r17.setVisibility(0);
    L54:
        com.yy.base.imageloader.g.C(this.A, r2, 80, 80);
        if (TextUtils.isEmpty(r10) == true) goto L82;
        RoundImageView r18 = this.A;
        if (r18 == null) goto L59;
        r18.r(true, false, true, false);
    L59:
        View r19 = this.D;
        if (r19 == null) goto L62;
        r19.setBackgroundResource(R.drawable.bg_discover_new_party_kaihei_one);
    L62:
        RoundImageView r20 = this.B;
        if (r20 == null) goto L66;
        r20.setVisibility(0);
    L66:
        com.yy.base.imageloader.g.C(this.B, r10, 80, 80);
        if (TextUtils.isEmpty(r4) == true) goto L76;
        RoundImageView r21 = this.B;
        if (r21 == null) goto L71;
        r21.r(false, false, false, false);
    L71:
        RoundImageView r22 = this.C;
        if (r22 == null) goto L75;
        r22.setVisibility(0);
    L75:
        com.yy.base.imageloader.g.C(this.C, r4, 80, 80);
    L111:
        DyResLoader r23 = DyResLoader.a;
        SVGAImageView r24 = this.E;
        com.yy.hiyo.dyres.inner.d r25 = e1.f;
        Intrinsics.checkNotNullExpressionValue(r25, "discover_anim_game");
        r23.m(r24, r25, true);
        return;
    L76:
        RoundImageView r26 = this.B;
        if (r26 == null) goto L79;
        r26.r(false, true, false, true);
    L79:
        RoundImageView r27 = this.C;
        if (r27 == null) goto L111;
    L110:
        r27.setVisibility(4);
        goto L111
    L82:
        RoundImageView r28 = this.A;
        if (r28 == null) goto L85;
        r28.r(true, true, true, true);
    L85:
        View r29 = this.D;
        if (r29 == null) goto L88;
        r29.setBackgroundResource(R.drawable.bg_discover_new_party_kaihei_two);
    L88:
        RoundImageView r30 = this.B;
        if (r30 == null) goto L92;
        r30.setVisibility(4);
    L92:
        r27 = this.C;
        if (r27 != null) goto L110;
    L95:
        View r31 = this.D;
        if (r31 == null) goto L99;
        r31.setVisibility(4);
    L99:
        RoundImageView r32 = this.A;
        if (r32 == null) goto L103;
        r32.setVisibility(4);
    L103:
        RoundImageView r33 = this.B;
        if (r33 == null) goto L107;
        r33.setVisibility(4);
    L107:
        r27 = this.C;
        if (r27 != null) goto L110;
    L39:
        BasePostInfo r34 = (BasePostInfo) r.k0(r8.l(), 1);
        if (r34 == null) goto L45;
        VideoSectionInfo r35 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r34);
        if (r35 == null) goto L45;
        r4 = r35.getMSnap();
    L21:
        BasePostInfo r36 = (BasePostInfo) r.k0(r8.l(), 0);
        if (r36 == null) goto L26;
        VideoSectionInfo r37 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r36);
        if (r37 == null) goto L26;
        r10 = r37.getMSnap();
    L26:
        r10 = null;
        goto L27
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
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

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.weight.extensions.k.J(G());
        if (G().m() == false) goto L6;
        G().v();
    L6:
        if (this.E.m() == false) goto L9;
        this.E.I();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        U((com.yy.hiyo.bbs.bussiness.discovery.bean.h) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_kaihei_new_content_layout;
    }
}
