package com.yy.hiyo.channel.plugins.radio.lunmic.service;

import biz.UserInfo;
import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.carousel.KickOffNotify;
import net.ihago.channel.srv.carousel.Notify;
import net.ihago.channel.srv.carousel.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends com.yy.hiyo.channel.plugins.radio.service.notify.b {

    @NotNull
    private final f c;

    public e(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "loopMicCallback");
        this.c = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.service.notify.b
    public void c(int r4, @NotNull Notify r5) {
        Intrinsics.checkNotNullParameter(r5, "notify");
        super.c(r4, r5);
        if (r4 != Uri.UriTurn.getValue()) goto L6;
        m.l(a(), "Uri.UriTurn:" + r5.turn.anchor.uid, new Object[0]);
        f r6 = this.c;
        UserInfo r0 = r5.turn.anchor;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.turn.anchor");
        Boolean r7 = r5.turn.is_auto_show;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.turn.is_auto_show");
        r6.d(r0, r7.booleanValue());
        return;
    L6:
        if (r4 != Uri.UriWaitCount.getValue()) goto L9;
        f r8 = this.c;
        Long r9 = r5.wait_count_notify.count;
        Intrinsics.checkNotNullExpressionValue(r9, "notify.wait_count_notify.count");
        r8.b(r9.longValue());
        return;
    L9:
        if (r4 != Uri.UriRoleUpdate.getValue()) goto L12;
        m.l(a(), "Uri.UriRoleUpdate: uid:" + r5.role_update_notify.uid + ", is_anchor: " + r5.role_update_notify.is_anchor, new Object[0]);
        f r10 = this.c;
        Long r1 = r5.role_update_notify.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.role_update_notify.uid");
        long r2 = r1.longValue();
        Boolean r11 = r5.role_update_notify.is_anchor;
        Intrinsics.checkNotNullExpressionValue(r11, "notify.role_update_notify.is_anchor");
        r10.c(r2, r11.booleanValue());
        return;
    L12:
        if (r4 != Uri.UriKickOff.getValue()) goto L18;
        m.l(a(), "Uri.UriKickOff, cid:" + r5.kick_off_notify.cid + ", uid:" + r5.kick_off_notify.uid, new Object[0]);
        f r12 = this.c;
        KickOffNotify r13 = r5.kick_off_notify;
        Intrinsics.checkNotNullExpressionValue(r13, "notify.kick_off_notify");
        r12.a(r13);
        return;
    }
}
