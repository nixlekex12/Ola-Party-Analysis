package com.yy.hiyo.bbs;

import android.os.SystemClock;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 {

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final long c;

    public g1(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, "key");
        this.a = r2;
        this.b = r3;
        this.c = SystemClock.uptimeMillis();
    }

    private final void b(long r6, boolean r8, long r9) {
        boolean r0 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        if (r8 == true) goto L6;
        com.yy.base.logger.m.d(this.a, "request: %s, error: %s!", new Object[]{this.b, String.valueOf(r9)});
    L6:
        if (com.yy.base.utils.c1.d() == false) goto L17;
        if (r8 == false) goto L9;
    L12:
        String r1 = this.b;
        if (r8 == false) goto L15;
        r9 = 0;
    L15:
        com.yy.yylite.commonbase.hiido.i.I(r1, r6, String.valueOf(r9));
        return;
    L9:
        if (r.o().v() == false) goto L11;
        if (r0 == true) goto L12;
    L11:
        com.yy.yylite.commonbase.hiido.i.I(this.b, r6, "250");
        return;
    }

    public final void a(boolean r11, long r12) {
        b(SystemClock.uptimeMillis() - this.c, r11, r12);
    }
}
