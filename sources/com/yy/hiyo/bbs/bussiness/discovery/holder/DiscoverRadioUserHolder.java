package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverRadioUserHolder extends DiscoverWithFollowHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.k> {

    @NotNull
    private final ViewGroup B;
    private final int C;
    private final RoundImageView D;
    private final CircleImageView E;
    private final YYTextView F;

    public DiscoverRadioUserHolder(@NotNull ViewGroup r13, int r14) {
        Intrinsics.checkNotNullParameter(r13, "parent");
        super(r13, r14, false, 4, null);
        this.B = r13;
        this.C = r14;
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.bgImage);
        this.D = r0;
        this.E = (CircleImageView) this.itemView.findViewById(R.id.avatarIv);
        YYTextView r15 = (YYTextView) this.itemView.findViewById(R.id.channelUsers);
        this.F = r15;
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(K(), 0, new AnonymousClass2(this), 1, null);
        Intrinsics.checkNotNullExpressionValue(r15, "channelUsers");
        com.yy.weight.extensions.k.D(r15, FontUtils.FontType.HagoNumber);
    }

    public static final /* synthetic */ void W(DiscoverRadioUserHolder r0, boolean r1) {
        r0.Y(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Y(boolean r10) {
        int r11 = this.C;
        if (r11 != 2) goto L5;
        int r2 = 139;
    L9:
        if (r11 != 2) goto L12;
        EntryInfo r12 = new EntryInfo(FirstEntType.IM, "3", "1");
    L15:
        EnterParam r13 = EnterParam.of(((com.yy.hiyo.bbs.bussiness.discovery.bean.k) getData()).j().baseInfo.getChannelId()).Z(r2).a0(r12).h0("73").e0(false).V();
        Intrinsics.checkNotNullExpressionValue(r13, "of(data.channel.baseInfo…\n                .build()");
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((t) r0.U(t.class)).zd(r13);
        if (this.C != 6) goto L18;
        int r1 = 29;
    L19:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.k(r1, ((com.yy.hiyo.bbs.bussiness.discovery.bean.k) getData()).g(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.k) getData()).h().uid, ((com.yy.hiyo.bbs.bussiness.discovery.bean.k) getData()).f(), "2", this.C);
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
        X((com.yy.hiyo.bbs.bussiness.discovery.bean.k) r1);
    }

    public void X(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.k r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.O(r11);
        com.yy.weight.extensions.k.E(F());
        if (f1.b(true) == true) goto L8;
        View r12 = A().getContentView();
        if (r12 == null) goto L7;
        com.yy.weight.extensions.k.E(r12);
    L7:
        com.yy.weight.extensions.k.Y(E());
        return;
    L8:
        View r1 = A().getContentView();
        if (r1 == null) goto L11;
        com.yy.weight.extensions.k.Y(r1);
    L11:
        com.yy.weight.extensions.k.E(E());
        String r2 = r11.j().baseInfo.roomAvatar;
        if (r2 != null) goto L14;
        String r3 = "";
    L15:
        String r4 = r11.h().avatar;
        if (r4 != null) goto L18;
        String r5 = "";
    L20:
        if ((!kotlin.text.h.C(r3)) == false) goto L22;
        com.yy.base.imageloader.g.Q(this.D, CommonExtensionsKt.B(r3, 252, 82, true));
        CircleImageView r0 = this.E;
        String r6 = CommonExtensionsKt.C(r3, 90, 0, false, 6, null);
    L23:
        com.yy.base.imageloader.g.Q(r0, r6);
        if (r11.j().dynamicInfo.onlines <= 0) goto L26;
        YYTextView r7 = this.F;
        Intrinsics.checkNotNullExpressionValue(r7, "channelUsers");
        com.yy.weight.extensions.k.Y(r7);
        this.F.setText(String.valueOf(r11.j().dynamicInfo.onlines));
        return;
    L26:
        YYTextView r13 = this.F;
        Intrinsics.checkNotNullExpressionValue(r13, "channelUsers");
        com.yy.weight.extensions.k.E(r13);
        return;
    L22:
        com.yy.base.imageloader.g.Q(this.D, CommonExtensionsKt.B(r5, 252, 82, true));
        r0 = this.E;
        r6 = CommonExtensionsKt.C(r5, 90, 0, false, 6, null);
        goto L23
    L18:
        r5 = r4;
        goto L20
    L14:
        r3 = r2;
        goto L15
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.weight.extensions.k.Y(G());
        if (G().m() == true) goto L6;
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = G();
        com.yy.hiyo.dyres.inner.d r2 = e1.o;
        Intrinsics.checkNotNullExpressionValue(r2, "people_avatar_in_video_wave");
        r0.m(r1, r2, true);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.weight.extensions.k.J(G());
        if (G().m() == false) goto L6;
        G().v();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        X((com.yy.hiyo.bbs.bussiness.discovery.bean.k) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_radio_content_layout;
    }
}
