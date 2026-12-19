package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.s0;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.f1;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverBBSUserHolder extends DiscoverWithFollowHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.b> {
    private final int B;
    private final RoundImageView C;
    private final RoundImageView D;
    private final RoundImageView E;
    private final View F;
    private final View G;
    private final View H;
    private final YYLinearLayout I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final YYTextView f909J;

    public DiscoverBBSUserHolder(@NotNull ViewGroup r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "parent");
        super(r8, r9, false, 4, null);
        this.B = r9;
        this.C = (RoundImageView) this.itemView.findViewById(R.id.image1);
        this.D = (RoundImageView) this.itemView.findViewById(R.id.image2);
        this.E = (RoundImageView) this.itemView.findViewById(R.id.image3);
        this.F = this.itemView.findViewById(R.id.image1_stroke_cover);
        this.G = this.itemView.findViewById(R.id.image2_stroke_cover);
        this.H = this.itemView.findViewById(R.id.image3_stroke_cover);
        YYLinearLayout r0 = (YYLinearLayout) this.itemView.findViewById(R.id.tagContainer);
        this.I = r0;
        this.f909J = (YYTextView) this.itemView.findViewById(R.id.tagTextView);
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void W(DiscoverBBSUserHolder r0, BasePostInfo r1) {
        r0.Z(r1);
    }

    public static final /* synthetic */ void X(DiscoverBBSUserHolder r0) {
        r0.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Y(BasePostInfo r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r1 = new Bundle();
        r1.putString("bbs_post_detail_postid", r4.getPostId());
        if (this.B != 2) goto L5;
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void Z(BasePostInfo r10) {
        Y(r10);
        if (this.B != 6) goto L5;
        int r1 = 29;
    L6:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.k(r1, ((com.yy.hiyo.bbs.bussiness.discovery.bean.b) getData()).g(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.b) getData()).h().uid, ((com.yy.hiyo.bbs.bussiness.discovery.bean.b) getData()).f(), "1", this.B);
        return;
    L5:
        r1 = 23;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a0() {
        s0 r0 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.b) getData()).k();
        if (r0 == null) goto L5;
        String r1 = r0.b();
    L6:
        String r2 = r1;
        if (r2 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == false) goto L15;
        return;
    L15:
        v.r().d(com.yy.appbase.a.s.a, -1, -1, new w0(r2, 13, false, 4, null));
        long r4 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.b) getData()).g();
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.l(r4);
        return;
    L9:
        if (kotlin.text.h.C(r2) == true) goto L12;
        r3 = false;
        goto L13
    L5:
        r1 = null;
        goto L6
    }

    private final void b0(RoundImageView r11, View r12, final BasePostInfo r13) {
        StringBuilder r0 = new StringBuilder();
        r0.append("loadPostImage post :");
        if (r13 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        boolean r2 = false;
        com.yy.base.logger.m.l("DiscoverBBSUserHolder", r0.toString(), new Object[0]);
        if (r13 != null) goto L10;
        com.yy.weight.extensions.k.J(r11);
        com.yy.weight.extensions.k.J(r12);
        return;
    L10:
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r3 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r13);
        if (r3 == null) goto L18;
        ArrayList<PostImage> r4 = r3.a();
        if (r4 == null) goto L18;
        PostImage r5 = (PostImage) r.j0(r4);
        if (r5 == null) goto L18;
        String r6 = r5.getMUrl();
        if (r6 == null) goto L18;
    L22:
        String r7 = r6;
        com.yy.base.logger.m.l("DiscoverBBSUserHolder", "url : " + r7, new Object[0]);
        if (r7 != null) goto L25;
    L26:
        r2 = true;
    L27:
        if (r2 == false) goto L29;
        com.yy.weight.extensions.k.J(r11);
        com.yy.weight.extensions.k.J(r12);
        return;
    L29:
        com.yy.weight.extensions.k.Y(r11);
        com.yy.weight.extensions.k.Y(r12);
        com.yy.base.imageloader.g.R(r11, CommonExtensionsKt.C(r7, 80, 0, false, 6, null), R.drawable.bg_post_image_placeholder);
        com.yy.weight.extensions.k.k(r11, 0, new DiscoverBBSUserHolder$loadPostImage$1(this, r13), 1, null);
        return;
    L25:
        if (r7.length() != 0) goto L27;
    L18:
        VideoSectionInfo r8 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r13);
        if (r8 == null) goto L21;
        r6 = r8.getMSnap();
        goto L22
    L21:
        r6 = null;
        goto L22
    L5:
        r1 = "not null";
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        c0((com.yy.hiyo.bbs.bussiness.discovery.bean.b) r1);
    }

    public void c0(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.O(r5);
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("DiscoverBBSUserHolder", "setData : " + r5.h().uid, new Object[0]);
    L6:
        if (f1.b(false) == true) goto L11;
        View r6 = A().getContentView();
        if (r6 == null) goto L10;
        com.yy.weight.extensions.k.E(r6);
    L10:
        com.yy.weight.extensions.k.Y(E());
        return;
    L11:
        View r0 = A().getContentView();
        if (r0 == null) goto L14;
        com.yy.weight.extensions.k.Y(r0);
    L14:
        com.yy.weight.extensions.k.E(E());
        RoundImageView r1 = this.C;
        Intrinsics.checkNotNullExpressionValue(r1, "image1");
        View r2 = this.F;
        Intrinsics.checkNotNullExpressionValue(r2, "image1StrokeCover");
        b0(r1, r2, (BasePostInfo) r.k0(r5.j(), 0));
        RoundImageView r3 = this.D;
        Intrinsics.checkNotNullExpressionValue(r3, "image2");
        View r4 = this.G;
        Intrinsics.checkNotNullExpressionValue(r4, "image2StrokeCover");
        b0(r3, r4, (BasePostInfo) r.k0(r5.j(), 1));
        RoundImageView r7 = this.E;
        Intrinsics.checkNotNullExpressionValue(r7, "image3");
        View r8 = this.H;
        Intrinsics.checkNotNullExpressionValue(r8, "image3StrokeCover");
        b0(r7, r8, (BasePostInfo) r.k0(r5.j(), 2));
        s0 r9 = r5.k();
        if (r9 != null) goto L17;
    L22:
        YYLinearLayout r10 = this.I;
        Intrinsics.checkNotNullExpressionValue(r10, "selfIeTagContainer");
        com.yy.weight.extensions.k.E(r10);
        return;
    L17:
        if (kotlin.text.h.C(r9.b()) == true) goto L22;
        if (kotlin.text.h.C(r9.a()) == true) goto L22;
        YYLinearLayout r11 = this.I;
        Intrinsics.checkNotNullExpressionValue(r11, "selfIeTagContainer");
        com.yy.weight.extensions.k.Y(r11);
        this.f909J.setText(r9.a());
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        c0((com.yy.hiyo.bbs.bussiness.discovery.bean.b) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_bbs_content_layout;
    }
}
