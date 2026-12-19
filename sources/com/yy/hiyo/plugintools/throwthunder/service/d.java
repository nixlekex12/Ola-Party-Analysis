package com.yy.hiyo.plugintools.throwthunder.service;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.throwthunder.BcThunderMsg;
import net.ihago.money.api.throwthunder.EUri;
import net.ihago.money.api.throwthunder.ThunderResMsg;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements f<BcThunderMsg> {

    @NotNull
    private final c a;

    public d(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    private final boolean a(BcThunderMsg r5) {
        String r0 = com.yy.appbase.extensions.a.a();
        if (CommonExtensionsKt.k(r0) == true) goto L5;
    L10:
        return true;
    L5:
        if (CommonExtensionsKt.k(r5.header.roomid) == false) goto L10;
        if (p1.k(r0, r5.header.roomid) == true) goto L10;
        m.d("ThrowThunderNotify", "onNotify %s", new Object[]{"广播非当前房间 cur: " + r0 + ", notify: " + r5.header.roomid + ", uri: " + r5.uri});
        return false;
    }

    private final void c(int r4, BcThunderMsg r5) {
        m.l("ThrowThunderNotify", "parseNotify uri=" + r4 + 65292 + r5.header.seqid, new Object[0]);
        if (r4 != EUri.Uri_Ready_Game.getValue()) goto L6;
        c r6 = this.a;
        Integer r7 = r5.status;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.status");
        r6.d(r7.intValue(), null);
        return;
    L6:
        if (r4 != EUri.Uri_Mic_Thunder.getValue()) goto L9;
        c r8 = this.a;
        Integer r0 = r5.status;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.status");
        r8.d(r0.intValue(), r5.mic_thunder);
        return;
    L9:
        if (r4 != EUri.Uri_Thunder_Res.getValue()) goto L12;
        c r9 = this.a;
        Integer r1 = r5.status;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.status");
        int r2 = r1.intValue();
        ThunderResMsg r3 = r5.thunder_res;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.thunder_res");
        Integer r10 = r5.game_over_reason;
        Intrinsics.checkNotNullExpressionValue(r10, "notify.game_over_reason");
        r9.c(r2, r3, r10.intValue());
        return;
    L12:
        if (r4 != EUri.Uri_Force_End.getValue()) goto L15;
        c r11 = this.a;
        Integer r12 = r5.status;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.status");
        int r13 = r12.intValue();
        Integer r14 = r5.force_close_reason;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.force_close_reason");
        r11.a(r13, r14.intValue());
        return;
    L15:
        if (r4 != EUri.Uri_Pop_Guide.getValue()) goto L18;
        this.a.b();
        return;
    L18:
        if (r4 != EUri.Uri_Refresh_Time.getValue()) goto L26;
        c r15 = this.a;
        Long r16 = r5.interval;
        Intrinsics.checkNotNullExpressionValue(r16, "notify.interval");
        r15.e(r16.longValue());
        return;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public void b(@NotNull BcThunderMsg r3) {
        Intrinsics.checkNotNullParameter(r3, "notify");
        if (a(r3) == true) goto L5;
        return;
    L5:
        Integer r0 = r3.uri;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.uri");
        c(r0.intValue(), r3);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.money.api.throwthunder";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        b((BcThunderMsg) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
