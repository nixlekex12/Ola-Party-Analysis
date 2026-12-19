package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.app.Activity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.roomfloat.JumpType;
import com.yy.hiyo.tools.revenue.roomnotify.UiType;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.floatingmsg.StyleType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e0 {
    public e0() {
    }

    @NotNull
    public final d a(@NotNull Activity r3, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r4, @NotNull com.yy.appbase.roomfloat.a r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "roomFloatPresenter");
        Intrinsics.checkNotNullParameter(r5, "floatMsgInfo");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        if ((r5 instanceof com.yy.hiyo.channel.module.follow.bean.a) == false) goto L7;
        return new x(r3, r4, (com.yy.hiyo.channel.module.follow.bean.a) r5, r6);
    L7:
        if ((r5 instanceof com.yy.appbase.roomfloat.c) == false) goto L11;
        return new t(r3, r4, (com.yy.appbase.roomfloat.c) r5, r6);
    L11:
        if ((r5 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.d) == false) goto L15;
        return new y0(r3, r4, (com.yy.hiyo.channel.anchorfansclub.floatmsg.d) r5, r6);
    L15:
        if ((r5 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.b) == false) goto L19;
        return new j(r3, r4, (com.yy.hiyo.channel.anchorfansclub.floatmsg.b) r5, r6);
    L19:
        if ((r5 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.c) == false) goto L23;
        return new x0(r3, r4, (com.yy.hiyo.channel.anchorfansclub.floatmsg.c) r5, r6);
    L23:
        if ((r5 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.f) == false) goto L27;
        return new s0(r3, r4, r5, r6);
    L27:
        if ((r5 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.e) == false) goto L31;
        return new p0(r3, r4, r5, r6);
    L31:
        if (r5.s() != JumpType.CPGift) goto L35;
        return new m(r3, r4, r5, r6);
    L35:
        if (r5.s() != JumpType.JoinFamily) goto L39;
        return new p(r3, r4, r5, r6);
    L39:
        if (r5.x() != UiType.RANK.getValue()) goto L43;
        return new m0(r3, r4, r5, r6);
    L43:
        if (r5.x() != StyleType.StyleSendGift.getValue()) goto L47;
        return new i0(r3, r4, r5, r6);
    L47:
        if (r5.x() != StyleType.StyleThemeRoomOpen.getValue()) goto L51;
        return new g(r3, r4, r5, r6);
    L51:
        return new d0(r3, r4, r5, r6);
    }
}
