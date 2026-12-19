package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.bussiness.discovery.JoinActionView;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.t;
import com.yy.weight.image.RoundImageView;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverPartyGroupUserHolder extends BaseDiscoverHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.j> {
    private final YYTextView A;
    private final YYTextView B;

    @NotNull
    private final kotlin.j C;
    private final int y;
    private final RoundImageView z;

    public DiscoverPartyGroupUserHolder(@NotNull final ViewGroup r13, int r14) {
        Intrinsics.checkNotNullParameter(r13, "parent");
        super(r13, r14, f1.a());
        this.y = r14;
        this.z = (RoundImageView) this.itemView.findViewById(R.id.bgImage);
        this.A = (YYTextView) this.itemView.findViewById(R.id.channelName);
        YYTextView r15 = (YYTextView) this.itemView.findViewById(R.id.channelUsers);
        this.B = r15;
        this.C = kotlin.k.a(LazyThreadSafetyMode.NONE, new DiscoverPartyGroupUserHolder$joinActionView$2(r13, this));
        com.yy.weight.extensions.k.k(this.itemView, 0, new AnonymousClass1(this), 1, null);
        View r0 = A().getContentView();
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass2(this), 1, null);
    L5:
        com.yy.weight.extensions.k.k(K(), 0, new AnonymousClass3(this), 1, null);
        Intrinsics.checkNotNullExpressionValue(r15, "channelUsers");
        com.yy.weight.extensions.k.D(r15, FontUtils.FontType.HagoNumber);
        com.yy.weight.extensions.k.Y(I());
        K().setBorderRadius(w0.d(6.0f));
        y().setBorderRadius(w0.d(6.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Q(String r23, boolean r24, boolean r25) {
        int r2 = this.y;
        if (r2 != 2) goto L5;
        int r4 = 139;
    L7:
        if (r2 != 2) goto L9;
        EntryInfo r3 = new EntryInfo(FirstEntType.IM, "3", "1");
    L10:
        EnterParam r5 = EnterParam.of(r23).Z(r4).a0(r3).g0(r24).h0("73").e0(false).V();
        if (r25 == false) goto L13;
        r5.setExtra("from_discover_people_party_card", Boolean.TRUE);
    L13:
        t r6 = (t) ServiceManagerProxy.getService(t.class);
        if (r6 == null) goto L17;
        r6.zd(r5);
    L17:
        if (r24 == false) goto L19;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r7 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r8 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).j().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r8, "data.channel.baseInfo.channelId");
        r7.t(r8, ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).j().dynamicInfo.onlines, ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).o() + 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).g(), 1);
        return;
    L19:
        if (r25 == false) goto L21;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r12 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r13 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).j().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r13, "data.channel.baseInfo.channelId");
        r12.r(r13, ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).j().dynamicInfo.onlines, ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).o() + 1, 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).g(), 1);
        return;
    L21:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r0 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r9 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).j().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r9, "data.channel.baseInfo.channelId");
        r0.s(r9, ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).j().dynamicInfo.onlines, ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).o() + 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).g(), 1);
        return;
    L9:
        r3 = new EntryInfo(FirstEntType.FRIENDS, "2", "1");
        goto L10
    L5:
        r4 = 119;
        goto L7
    }

    static /* synthetic */ void R(DiscoverPartyGroupUserHolder r1, String r2, boolean r3, boolean r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = false;
    L8:
        r1.Q(r2, r3, r4);
    }

    private final JoinActionView S() {
        return (JoinActionView) this.C.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    @NotNull
    protected String D() {
        return ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) getData()).n();
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        T((com.yy.hiyo.bbs.bussiness.discovery.bean.j) r1);
    }

    public void T(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.j r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
        super.O(r14);
        com.yy.weight.extensions.k.E(F());
        com.yy.base.imageloader.g.R(K(), CommonExtensionsKt.B(r14.l(), 75, 75, true), R.drawable.ico_default_channel_cover);
        N(S());
        B().setImageResource(R.drawable.icon_bbs_member);
        com.yy.weight.extensions.k.E(C());
        com.yy.weight.extensions.k.Y(x());
        GroupChatClassificationData r0 = r14.k();
        if (r0 == null) goto L5;
        String r1 = r0.getName();
    L6:
        YYTextView r2 = x();
        if (r1 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == false) goto L15;
        String r4 = String.valueOf(r14.m());
    L16:
        r2.setText(r4);
        View r5 = A().getContentView();
        if (r5 == null) goto L19;
        com.yy.weight.extensions.k.E(r5);
    L19:
        com.yy.weight.extensions.k.Y(E());
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r6 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r7 = r14.j().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r7, "data.channel.baseInfo.channelId");
        r6.u(r7, r14.j().dynamicInfo.onlines, r14.o() + 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), r14.g(), 1);
        return;
    L15:
        r4 = r14.m() + " | " + r1;
        goto L16
    L9:
        if (kotlin.text.h.C(r1) == true) goto L12;
        r3 = false;
        goto L13
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        T((com.yy.hiyo.bbs.bussiness.discovery.bean.j) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        if (f1.a() == false) goto L5;
        return R.layout.item_discover_people_party_group_content_new_layout;
    L5:
        return R.layout.item_discover_people_party_group_content_layout;
    }
}
