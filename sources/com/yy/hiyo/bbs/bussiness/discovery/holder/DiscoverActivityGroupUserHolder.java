package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.bussiness.discovery.JoinActionView;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.t;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverActivityGroupUserHolder extends BaseDiscoverHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.a> {

    @NotNull
    private final YYTextView A;

    @NotNull
    private final kotlin.j B;
    private final int y;

    @NotNull
    private final YYTextView z;

    public DiscoverActivityGroupUserHolder(@NotNull final ViewGroup r13, int r14) {
        Intrinsics.checkNotNullParameter(r13, "parent");
        super(r13, r14, f1.a());
        this.y = r14;
        View r15 = this.itemView.findViewById(R.id.tv_activity_name);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.tv_activity_name)");
        this.z = (YYTextView) r15;
        View r16 = this.itemView.findViewById(R.id.tv_time);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.tv_time)");
        this.A = (YYTextView) r16;
        this.B = kotlin.k.a(LazyThreadSafetyMode.NONE, new DiscoverActivityGroupUserHolder$joinActionView$2(r13, this));
        com.yy.weight.extensions.k.k(this.itemView, 0, new AnonymousClass1(this), 1, null);
        View r0 = A().getContentView();
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass2(this), 1, null);
    L5:
        com.yy.weight.extensions.k.k(K(), 0, new AnonymousClass3(this), 1, null);
        com.yy.weight.extensions.k.Y(I());
        K().setBorderRadius(w0.d(6.0f));
        y().setBorderRadius(w0.d(6.0f));
    }

    public static final /* synthetic */ void Q(DiscoverActivityGroupUserHolder r0) {
        r0.S();
    }

    public static final /* synthetic */ void R(DiscoverActivityGroupUserHolder r0) {
        r0.T();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void S() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).j().baseInfo.getChannelId());
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.i2("0", "", "", null);
        return;
    L9:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void T() {
        String r0 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).j().baseInfo.getChannelId();
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        Intrinsics.checkNotNullExpressionValue(r0, "cid");
        com.yy.hiyo.channel.base.bean.i r3 = new com.yy.hiyo.channel.base.bean.i(r0);
        r3.b(1);
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L15;
        r1.vj(r3);
        return;
    L15:
        return;
    L5:
        if (kotlin.text.h.C(r0) == true) goto L8;
        r2 = false;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void U(boolean r22) {
        int r2 = this.y;
        if (r2 != 2) goto L5;
        int r4 = 139;
    L7:
        if (r2 != 2) goto L9;
        EntryInfo r3 = new EntryInfo(FirstEntType.IM, "3", "1");
    L10:
        EnterParam r5 = EnterParam.of(((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).j().baseInfo.getChannelId()).Z(r4).a0(r3).g0(r22).h0("73").e0(false).V();
        Intrinsics.checkNotNullExpressionValue(r5, "of(data.channel.baseInfo…lse)\n            .build()");
        c0 r6 = ServiceManagerProxy.d();
        Intrinsics.e(r6);
        ((t) r6.U(t.class)).zd(r5);
        if (r22 == false) goto L13;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r7 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r8 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).j().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r8, "data.channel.baseInfo.channelId");
        r7.t(r8, ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).j().dynamicInfo.onlines, ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).m() + 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).g(), 3);
        return;
    L13:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r12 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r13 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).j().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r13, "data.channel.baseInfo.channelId");
        r12.s(r13, ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).j().dynamicInfo.onlines, ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).m() + 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).g(), 3);
        return;
    L9:
        r3 = new EntryInfo(FirstEntType.FRIENDS, "2", "1");
        goto L10
    L5:
        r4 = 119;
        goto L7
    }

    static /* synthetic */ void V(DiscoverActivityGroupUserHolder r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.U(r1);
    }

    private final JoinActionView W() {
        return (JoinActionView) this.B.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    @NotNull
    protected String D() {
        String r0 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) getData()).j().baseInfo.name;
        Intrinsics.checkNotNullExpressionValue(r0, "data.channel.baseInfo.name");
        return r0;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        X((com.yy.hiyo.bbs.bussiness.discovery.bean.a) r1);
    }

    public void X(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.a r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
        super.O(r14);
        com.yy.base.imageloader.g.R(K(), CommonExtensionsKt.B(r14.j().baseInfo.avatar, 75, 75, true), R.drawable.ico_default_channel_cover);
        com.yy.weight.extensions.k.E(F());
        N(W());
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
        String r4 = String.valueOf(r14.l());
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
        r6.u(r7, r14.j().dynamicInfo.onlines, r14.m() + 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), r14.g(), 3);
        return;
    L15:
        r4 = r14.l() + " | " + r1;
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
        X((com.yy.hiyo.bbs.bussiness.discovery.bean.a) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_activity_group_content_layout;
    }
}
