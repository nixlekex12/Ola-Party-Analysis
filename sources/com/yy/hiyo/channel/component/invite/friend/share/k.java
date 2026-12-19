package com.yy.hiyo.channel.component.invite.friend.share;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.starry.ShareRoomReq;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    @Nullable
    private final com.yy.hiyo.channel.base.service.j a;

    public k(@Nullable com.yy.hiyo.channel.base.service.j r1) {
        this.a = r1;
    }

    private final void a(String r4, long r5) {
        m.l("RadioShareReport", "doReportShare " + r4 + ", " + r5, new Object[0]);
        r.o().I(r4, new ShareRoomReq.Builder().room_id(r4).anchor_uid(Long.valueOf(r5)).build(), new com.yy.hiyo.proto.callback.k("ShareRoomReq"));
    }

    public final void b(int r3) {
        com.yy.hiyo.channel.base.service.j r0 = this.a;
        if (r0 == null) goto L22;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L23;
        ChannelPluginData r2 = r1.yf();
        if (r2 != null) goto L9;
        return;
    L9:
        if (r3 != 10) goto L11;
        return;
    L11:
        if (ChannelDefine.n(r2.mode) == true) goto L13;
        return;
    L13:
        if (r2.isVideoMode() == false) goto L27;
        String r4 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r4, "channel.channelId");
        ChannelDetailInfo r5 = this.a.x().a1();
        if (r5 == null) goto L19;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L19;
        Long r7 = Long.valueOf(r6.ownerUid);
    L20:
        a(r4, CommonExtensionsKt.p(r7));
        return;
    L19:
        r7 = null;
        goto L20
    L27:
        return;
    L23:
        return;
    }
}
