package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.bussiness.discovery.JoinActionView;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.t;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverVoiceCallGroupUserHolder extends BaseDiscoverHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.o> {

    @NotNull
    private final YYFrameLayout A;

    @NotNull
    private final kotlin.j B;

    @NotNull
    private final kotlin.j C;

    @NotNull
    private final kotlin.j D;
    private final int y;

    @NotNull
    private final YYTextView z;

    public DiscoverVoiceCallGroupUserHolder(@NotNull final ViewGroup r13, int r14) {
        Intrinsics.checkNotNullParameter(r13, "parent");
        super(r13, r14, f1.a());
        this.y = r14;
        View r15 = this.itemView.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.tv_desc)");
        this.z = (YYTextView) r15;
        View r16 = this.itemView.findViewById(R.id.avatar_container);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.avatar_container)");
        this.A = (YYFrameLayout) r16;
        LazyThreadSafetyMode r17 = LazyThreadSafetyMode.NONE;
        this.B = kotlin.k.a(r17, new DiscoverVoiceCallGroupUserHolder$joinActionView$2(r13, this));
        this.C = kotlin.k.a(r17, DiscoverVoiceCallGroupUserHolder$avatarSize$2.INSTANCE);
        this.D = kotlin.k.a(r17, DiscoverVoiceCallGroupUserHolder$avatarStartMargin$2.INSTANCE);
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void Q(boolean r24, boolean r25) {
        int r3 = this.y;
        if (r3 != 2) goto L5;
        int r5 = 139;
    L7:
        if (r3 != 2) goto L9;
        EntryInfo r4 = new EntryInfo(FirstEntType.IM, "3", "1");
    L10:
        EnterParam r6 = EnterParam.of(((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).j().baseInfo.getChannelId()).Z(r5).a0(r4).g0(r24).h0("73").e0(false).z0(r25).V();
        Intrinsics.checkNotNullExpressionValue(r6, "of(data.channel.baseInfo…rea)\n            .build()");
        if (r25 == false) goto L13;
        r6.setExtra("openVoiceCallPanel", Boolean.TRUE);
    L13:
        c0 r7 = ServiceManagerProxy.d();
        Intrinsics.e(r7);
        ((t) r7.U(t.class)).zd(r6);
        if (r24 == false) goto L16;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r8 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r9 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).j().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r9, "data.channel.baseInfo.channelId");
        r8.t(r9, ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).j().dynamicInfo.onlines, ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).m() + 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).g(), 2);
        return;
    L16:
        if (r25 == false) goto L18;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r13 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r14 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).j().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r14, "data.channel.baseInfo.channelId");
        r13.r(r14, ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).j().dynamicInfo.onlines, ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).m() + 1, 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).g(), 2);
        return;
    L18:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r10 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r11 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).j().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r11, "data.channel.baseInfo.channelId");
        r10.s(r11, ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).j().dynamicInfo.onlines, ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).m() + 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).g(), 2);
        return;
    L9:
        r4 = new EntryInfo(FirstEntType.FRIENDS, "2", "1");
        goto L10
    L5:
        r5 = 119;
        goto L7
    }

    static /* synthetic */ void R(DiscoverVoiceCallGroupUserHolder r1, boolean r2, boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = false;
    L8:
        r1.Q(r2, r3);
    }

    private final JoinActionView S() {
        return (JoinActionView) this.B.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    @NotNull
    protected String D() {
        String r0 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) getData()).j().baseInfo.name;
        Intrinsics.checkNotNullExpressionValue(r0, "data.channel.baseInfo.name");
        return r0;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        T((com.yy.hiyo.bbs.bussiness.discovery.bean.o) r1);
    }

    public void T(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.o r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
        super.O(r14);
        com.yy.base.imageloader.g.R(K(), CommonExtensionsKt.B(r14.j().baseInfo.avatar, 75, 75, true), R.drawable.ico_default_channel_cover);
        com.yy.weight.extensions.k.E(F());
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
        r6.u(r7, r14.j().dynamicInfo.onlines, r14.m() + 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), r14.g(), 2);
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
        T((com.yy.hiyo.bbs.bussiness.discovery.bean.o) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        if (f1.a() == false) goto L5;
        return R.layout.item_discover_people_voice_call_group_content_new_layout;
    L5:
        return R.layout.item_discover_people_voice_call_group_content_layout;
    }
}
