package com.yy.hiyo.channel.plugins.audiopk.invite.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.r;
import common.Header;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.AcceptNotify;
import net.ihago.channel.srv.roompk.CancelInviteNotify;
import net.ihago.channel.srv.roompk.InviteNotify;
import net.ihago.channel.srv.roompk.InviteStatusNotify;
import net.ihago.channel.srv.roompk.PkNotify;
import net.ihago.channel.srv.roompk.RejectNotify;
import net.ihago.channel.srv.roompk.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a implements com.yy.hiyo.proto.callback.f<PkNotify> {

    @NotNull
    private final e a;

    public a(@NotNull e r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "notifyCallback");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        this.a = r2;
        r.o().B(this);
    }

    private final void b(int r10, PkNotify r11) {
        boolean r0 = this.a.ua(r10);
        if (r10 != Uri.UriInvite.getValue()) goto L8;
        InviteNotify r12 = r11.invite;
        m.l("FTAPkInviteNotify", "invite fromUid: %d, invitee: %d, fromCid: %s, id: %s, seconds: %d", new Object[]{r12.inviter, r12.invitee, r12.inviter_cid, r12.invite_id, r12.invite_seconds});
        if (r0 == false) goto L28;
        e r13 = this.a;
        String r1 = r12.invite_id;
        Intrinsics.checkNotNullExpressionValue(r1, "invite.invite_id");
        Long r2 = r12.inviter;
        Intrinsics.checkNotNullExpressionValue(r2, "invite.inviter");
        long r3 = r2.longValue();
        Integer r14 = r12.invite_seconds;
        Intrinsics.checkNotNullExpressionValue(r14, "invite.invite_seconds");
        r13.W9(r1, r3, r14.intValue());
        return;
    L28:
        return;
    L8:
        if (r10 != Uri.UriCancelInvite.getValue()) goto L13;
        CancelInviteNotify r15 = r11.cancel_invite;
        m.l("FTAPkInviteNotify", "cancel fromUid: %d, invitee: %d, fromCid: %s, id: %s", new Object[]{r15.inviter, r15.invitee, r15.inviter_cid, r15.invite_id});
        if (r0 == false) goto L30;
        e r16 = this.a;
        String r17 = r15.invite_id;
        Intrinsics.checkNotNullExpressionValue(r17, "cancel.invite_id");
        r16.ub(r17);
        return;
    L30:
        return;
    L13:
        if (r10 != Uri.UriAccept.getValue()) goto L18;
        AcceptNotify r18 = r11.accept;
        m.l("FTAPkInviteNotify", "accept fromUid: %d, invitee: %d, fromCid: %s, id: %s", new Object[]{r18.inviter, r18.invitee, r18.inviter_cid, r18.invite_id});
        if (r0 == false) goto L32;
        e r19 = this.a;
        String r110 = r18.invite_id;
        Intrinsics.checkNotNullExpressionValue(r110, "accept.invite_id");
        r19.v8(r110);
        return;
    L32:
        return;
    L18:
        if (r10 != Uri.UriReject.getValue()) goto L23;
        RejectNotify r111 = r11.reject;
        m.l("FTAPkInviteNotify", "reject fromUid: %d, invitee: %d, fromCid: %s, id: %s", new Object[]{r111.inviter, r111.invitee, r111.inviter_cid, r111.invite_id});
        if (r0 == false) goto L34;
        e r112 = this.a;
        String r113 = r111.invite_id;
        Intrinsics.checkNotNullExpressionValue(r113, "reject.invite_id");
        r112.Jc(r113);
        return;
    L34:
        return;
    L23:
        if (r10 != Uri.UriInviteStatus.getValue()) goto L36;
        InviteStatusNotify r114 = r11.invite_status;
        m.l("FTAPkInviteNotify", "invite_status fromUid: %d, cid: %s, duration: %d", new Object[]{r114.inviter, r114.inviter_cid, r114.invite_left_seconds});
        if (r0 == false) goto L37;
        e r115 = this.a;
        String r4 = r114.inviter_cid;
        Intrinsics.checkNotNullExpressionValue(r4, "invite.inviter_cid");
        Long r5 = r114.inviter;
        Intrinsics.checkNotNullExpressionValue(r5, "invite.inviter");
        r115.Cb(r4, r5.longValue(), (int) r114.invite_left_seconds.longValue());
        return;
    L37:
        return;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public final void a() {
        r.o().S(this);
    }

    public void c(@NotNull PkNotify r4) {
        Intrinsics.checkNotNullParameter(r4, "notify");
        String r0 = com.yy.appbase.extensions.a.a();
        if (CommonExtensionsKt.k(r0) == true) goto L5;
    L18:
        List<Integer> r1 = r4.uris;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.uris");
        Iterator<T> r2 = r1.iterator();
    L20:
        if (r2.hasNext() == false) goto L22;
        Integer r3 = (Integer) r2.next();
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        b(r3.intValue(), r4);
        goto L20
    L22:
        return;
    L5:
        if (CommonExtensionsKt.k(r4.header.roomid) == false) goto L18;
        if (p1.k(r0, r4.header.roomid) == true) goto L18;
        StringBuilder r5 = new StringBuilder();
        r5.append("邀请广播非当前房间 cur: ");
        r5.append(r0);
        r5.append(", notify: ");
        r5.append(r4.header.roomid);
        r5.append(", uris: ");
        r5.append(r4.uris);
        r5.append("， seqid: ");
        Header r6 = r4.header;
        if (r6 == null) goto L11;
        Long r7 = r6.seqid;
    L12:
        r5.append(r7);
        String r8 = r5.toString();
        if (com.yy.base.utils.g.e() == true) goto L17;
        m.d("FTAPkInviteNotify", "onNotify %s", new Object[]{r8});
        return;
    L17:
        throw new IllegalAccessException(r8);
    L11:
        r7 = null;
        goto L12
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.channel.srv.roompk";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        c((PkNotify) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
