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
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverChannelUserHolderV2 extends DiscoverWithFollowHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.c> {

    @NotNull
    private final ViewGroup B;
    private final int C;
    private final RoundImageView D;
    private final YYTextView E;
    private final YYTextView F;

    public DiscoverChannelUserHolderV2(@NotNull ViewGroup r13, int r14) {
        Intrinsics.checkNotNullParameter(r13, "parent");
        super(r13, r14, false, 4, null);
        this.B = r13;
        this.C = r14;
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.bgImage);
        this.D = r0;
        this.E = (YYTextView) this.itemView.findViewById(R.id.channelName);
        YYTextView r15 = (YYTextView) this.itemView.findViewById(R.id.channelUsers);
        this.F = r15;
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(K(), 0, new AnonymousClass2(this), 1, null);
        Intrinsics.checkNotNullExpressionValue(r15, "channelUsers");
        com.yy.weight.extensions.k.D(r15, FontUtils.FontType.HagoNumber);
    }

    public static final /* synthetic */ void W(DiscoverChannelUserHolderV2 r0, boolean r1) {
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
        X((com.yy.hiyo.bbs.bussiness.discovery.bean.c) r1);
    }

    public void X(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.c r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.O(r7);
        com.yy.weight.extensions.k.E(F());
        if (f1.b(true) == true) goto L9;
        View r8 = A().getContentView();
        if (r8 == null) goto L7;
        com.yy.weight.extensions.k.E(r8);
    L7:
        View r9 = E();
    L8:
        com.yy.weight.extensions.k.Y(r9);
        return;
    L9:
        View r1 = A().getContentView();
        if (r1 == null) goto L12;
        com.yy.weight.extensions.k.Y(r1);
    L12:
        com.yy.weight.extensions.k.E(E());
        String r2 = r7.h().avatar;
        if (r2 != null) goto L15;
        r2 = "";
    L15:
        com.yy.base.imageloader.g.Q(this.D, CommonExtensionsKt.B(r2, 252, 82, true));
        this.E.setText(r7.j().baseInfo.name);
        if (r7.j().dynamicInfo.onlines <= 0) goto L18;
        this.F.setText(String.valueOf(r7.j().dynamicInfo.onlines));
        r9 = this.F;
        Intrinsics.checkNotNullExpressionValue(r9, "channelUsers");
        goto L8
    L18:
        YYTextView r10 = this.F;
        Intrinsics.checkNotNullExpressionValue(r10, "channelUsers");
        com.yy.weight.extensions.k.E(r10);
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
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        X((com.yy.hiyo.bbs.bussiness.discovery.bean.c) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_channel_content_layout_v2;
    }
}
