package com.yy.hiyo.bbs.bussiness.discovery.holder.share;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.g;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.f1;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverNewBBSUserNearbyShareHolder extends c<com.yy.hiyo.bbs.bussiness.discovery.bean.b> {
    private final int A;
    private final RoundImageView B;
    private final RoundImageView C;
    private final RoundImageView D;
    private final int E;

    public DiscoverNewBBSUserNearbyShareHolder(@NotNull ViewGroup r8, int r9, @NotNull Function2<? super Integer, ? super com.yy.hiyo.bbs.base.bean.c, Unit> r10) {
        Intrinsics.checkNotNullParameter(r8, "parent");
        Intrinsics.checkNotNullParameter(r10, "onInviteClickedListener");
        super(r8, r9, true, r10);
        this.A = r9;
        RoundImageView r11 = (RoundImageView) this.itemView.findViewById(R.id.image1);
        this.B = r11;
        RoundImageView r12 = (RoundImageView) this.itemView.findViewById(R.id.image2);
        this.C = r12;
        RoundImageView r13 = (RoundImageView) this.itemView.findViewById(R.id.image3);
        this.D = r13;
        int r6 = (w0.i() - w0.d(104.0f)) / 3;
        this.E = r6;
        k.k(r11, 0, new AnonymousClass1(this), 1, null);
        k.k(r12, 0, new AnonymousClass2(this), 1, null);
        k.k(r13, 0, new AnonymousClass3(this), 1, null);
        ViewGroup.LayoutParams r0 = null;
        if (r11 == null) goto L5;
        ViewGroup.LayoutParams r14 = r11.getLayoutParams();
    L6:
        if (r14 == null) goto L9;
        r14.width = r6;
    L9:
        if (r14 == null) goto L12;
        r14.height = r6;
    L12:
        if (r12 == null) goto L14;
        ViewGroup.LayoutParams r15 = r12.getLayoutParams();
    L15:
        if (r15 == null) goto L18;
        r15.width = r6;
    L18:
        if (r15 == null) goto L21;
        r15.height = r6;
    L21:
        if (r13 == null) goto L23;
        r0 = r13.getLayoutParams();
    L23:
        if (r0 == null) goto L26;
        r0.width = r6;
    L26:
        if (r0 == null) goto L30;
        r0.height = r6;
        return;
    L30:
        return;
    L14:
        r15 = null;
        goto L15
    L5:
        r14 = null;
        goto L6
    }

    public static final /* synthetic */ int S(DiscoverNewBBSUserNearbyShareHolder r0) {
        return r0.A;
    }

    public static final /* synthetic */ void T(DiscoverNewBBSUserNearbyShareHolder r0, BasePostInfo r1) {
        r0.U(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void U(BasePostInfo r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r1 = new Bundle();
        r1.putString("bbs_post_detail_postid", r4.getPostId());
        if (this.A != 2) goto L5;
        int r5 = 21;
    L6:
        r1.putInt("bbs_post_detail_from", r5);
        r1.putString("bbs_post_detail_token", ((com.yy.hiyo.bbs.bussiness.discovery.bean.b) getData()).f());
        r0.setData(r1);
        v.r().v(r0);
        return;
    L5:
        r5 = 18;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.share.c, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        V((com.yy.hiyo.bbs.bussiness.discovery.bean.b) r1);
    }

    public void V(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.b r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.O(r8);
        if (g.e() == false) goto L6;
        m.l("DiscoverNewBBSUseHolder", "setData : " + r8.h().uid, new Object[0]);
    L6:
        if (f1.b(false) == true) goto L11;
        View r9 = A().getContentView();
        if (r9 == null) goto L10;
        k.E(r9);
    L10:
        k.Y(E());
        return;
    L11:
        View r0 = A().getContentView();
        if (r0 == null) goto L14;
        k.Y(r0);
    L14:
        k.E(E());
        BasePostInfo r1 = (BasePostInfo) r.k0(r8.j(), 0);
        String r2 = null;
        if (r1 == null) goto L24;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r3 = o.d(r1);
        if (r3 == null) goto L24;
        ArrayList<PostImage> r4 = r3.a();
        if (r4 == null) goto L24;
        PostImage r5 = (PostImage) r.j0(r4);
        if (r5 == null) goto L24;
        String r6 = r5.getMUrl();
        if (r6 == null) goto L24;
    L30:
        BasePostInfo r7 = (BasePostInfo) r.k0(r8.j(), 1);
        if (r7 == null) goto L40;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r10 = o.d(r7);
        if (r10 == null) goto L40;
        ArrayList<PostImage> r11 = r10.a();
        if (r11 == null) goto L40;
        PostImage r12 = (PostImage) r.j0(r11);
        if (r12 == null) goto L40;
        String r13 = r12.getMUrl();
        if (r13 == null) goto L40;
    L46:
        BasePostInfo r14 = (BasePostInfo) r.k0(r8.j(), 2);
        if (r14 == null) goto L58;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r15 = o.d(r14);
        if (r15 == null) goto L58;
        ArrayList<PostImage> r16 = r15.a();
        if (r16 == null) goto L58;
        PostImage r17 = (PostImage) r.j0(r16);
        if (r17 == null) goto L58;
        String r18 = r17.getMUrl();
        if (r18 == null) goto L58;
        r2 = r18;
    L64:
        if (TextUtils.isEmpty(r6) == true) goto L104;
        RoundImageView r19 = this.B;
        if (r19 == null) goto L69;
        r19.setVisibility(0);
    L69:
        com.yy.base.imageloader.g.C(this.B, r6, 80, 80);
        if (TextUtils.isEmpty(r13) == true) goto L94;
        RoundImageView r20 = this.B;
        if (r20 == null) goto L74;
        r20.r(true, false, true, false);
    L74:
        RoundImageView r21 = this.C;
        if (r21 == null) goto L78;
        r21.setVisibility(0);
    L78:
        com.yy.base.imageloader.g.C(this.C, r13, 80, 80);
        if (TextUtils.isEmpty(r2) == true) goto L88;
        RoundImageView r22 = this.C;
        if (r22 == null) goto L83;
        r22.r(false, false, false, false);
    L83:
        RoundImageView r23 = this.D;
        if (r23 == null) goto L87;
        r23.setVisibility(0);
    L87:
        com.yy.base.imageloader.g.C(this.D, r2, 80, 80);
        return;
    L88:
        RoundImageView r24 = this.C;
        if (r24 == null) goto L91;
        r24.r(false, true, false, true);
    L91:
        RoundImageView r25 = this.D;
        if (r25 == null) goto L119;
    L115:
        r25.setVisibility(4);
        return;
    L119:
        return;
    L94:
        RoundImageView r26 = this.B;
        if (r26 == null) goto L97;
        r26.r(true, true, true, true);
    L97:
        RoundImageView r27 = this.C;
        if (r27 == null) goto L101;
        r27.setVisibility(4);
    L101:
        r25 = this.D;
        if (r25 != null) goto L115;
        return;
    L104:
        RoundImageView r28 = this.B;
        if (r28 == null) goto L108;
        r28.setVisibility(4);
    L108:
        RoundImageView r29 = this.C;
        if (r29 == null) goto L112;
        r29.setVisibility(4);
    L112:
        r25 = this.D;
        if (r25 != null) goto L115;
        return;
    L58:
        BasePostInfo r30 = (BasePostInfo) r.k0(r8.j(), 2);
        if (r30 == null) goto L64;
        VideoSectionInfo r31 = o.i(r30);
        if (r31 == null) goto L64;
        r2 = r31.getMSnap();
    L40:
        BasePostInfo r32 = (BasePostInfo) r.k0(r8.j(), 1);
        if (r32 == null) goto L45;
        VideoSectionInfo r33 = o.i(r32);
        if (r33 == null) goto L45;
        r13 = r33.getMSnap();
    L45:
        r13 = null;
    L24:
        BasePostInfo r34 = (BasePostInfo) r.k0(r8.j(), 0);
        if (r34 == null) goto L29;
        VideoSectionInfo r35 = o.i(r34);
        if (r35 == null) goto L29;
        r6 = r35.getMSnap();
    L29:
        r6 = null;
        goto L30
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.share.c, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        V((com.yy.hiyo.bbs.bussiness.discovery.bean.b) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_bbs_new_content_layout;
    }
}
