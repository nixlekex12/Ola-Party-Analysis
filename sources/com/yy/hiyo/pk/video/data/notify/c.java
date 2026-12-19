package com.yy.hiyo.pk.video.data.notify;

import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.pksys.BcLv;
import net.ihago.money.api.pksys.PkSysMsg;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f<PkSysMsg> {

    @NotNull
    private final a a;

    public c(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public void a(@NotNull PkSysMsg r9) {
        Intrinsics.checkNotNullParameter(r9, "notify");
        String r0 = com.yy.appbase.extensions.a.a();
        if (p1.G(r9.header.roomid) == true) goto L5;
    L10:
        Integer r1 = r9.uri;
        int r2 = PkSysMsg.LvUri.Lv.getValue();
        if (r1 != null) goto L14;
    L16:
        int r3 = PkSysMsg.LvUri.Medal.getValue();
        if (r1 != null) goto L20;
    L22:
        int r4 = PkSysMsg.LvUri.PkRes.getValue();
        if (r1 != null) goto L26;
        return;
    L26:
        if (r1.intValue() != r4) goto L31;
        a r5 = this.a;
        Long r6 = r9.my_power;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.my_power");
        long r7 = r6.longValue();
        Long r8 = r9.other_power;
        Intrinsics.checkNotNullExpressionValue(r8, "notify.other_power");
        r5.c(r7, r8.longValue());
        m.l("FTPK_PkData", "onPkLevelNotify PkRes, seqId:" + r9.header.seqid + ", my_power:" + r9.my_power + ", other_power:" + r9.other_power + ", ", new Object[0]);
        return;
    L31:
        return;
    L20:
        if (r1.intValue() != r3) goto L22;
        a r10 = this.a;
        BcLv r11 = r9.my_stage;
        Intrinsics.checkNotNullExpressionValue(r11, "notify.my_stage");
        BcLv r12 = r9.other_stage;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.other_stage");
        r10.a(r11, r12);
        m.l("FTPK_PkData", "onPkLevelNotify Medal, seqId:" + r9.header.seqid + ", stage:" + r9.my_stage.stage + ", lv:" + r9.my_stage.lv + ", other_stage:" + r9.other_stage.stage + ", other_lv:" + r9.other_stage.lv, new Object[0]);
        return;
    L14:
        if (r1.intValue() != r2) goto L16;
        a r13 = this.a;
        BcLv r14 = r9.my_stage;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.my_stage");
        r13.b(r14);
        m.l("FTPK_PkData", "onPkLevelNotify Lv, seqId:" + r9.header.seqid + ", stage:" + r9.my_stage.stage + ", lv:" + r9.my_stage.lv, new Object[0]);
        return;
    L5:
        if (p1.G(r0) == false) goto L10;
        if (p1.k(r0, r9.header.roomid) == true) goto L10;
        m.d("FTPK_PkData", "PK收到非当前房间的广播 " + r9.header.roomid + ", 当前：" + r0 + ", uri: " + r9.uri, new Object[0]);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.money.api.pksys";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        a((PkSysMsg) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
