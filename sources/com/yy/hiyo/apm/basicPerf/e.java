package com.yy.hiyo.apm.basicPerf;

import android.content.Context;
import android.os.Build;
import com.yy.base.g;
import com.yy.base.utils.h1;
import com.yy.base.utils.q0;
import com.yy.base.utils.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.apm.basicPerf.memory.PssInfo;
import com.yy.hiyo.apm.basicPerf.memory.RamInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final com.yy.hiyo.apm.basicPerf.cpu.a b = null;

    static {
        a = new e();
        b = new com.yy.hiyo.apm.basicPerf.cpu.a();
    }

    private e() {
    }

    @NotNull
    public final PerfData a(@NotNull String r25, int r26) {
        Intrinsics.checkNotNullParameter(r25, "gameId");
        int r6 = u.f();
        ArrayList r11 = new ArrayList();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r2 >= r6) goto L5;
        String r3 = u.i(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "getCurFreq(i)");
        r11.add(r3);
        r2 = r2 + 1;
        goto L3
    L5:
        ChannelData r15 = new ChannelData(r25, r26);
        float r4 = b.d();
        String r5 = u.g();
        Intrinsics.checkNotNullExpressionValue(r5, "cpuName");
        String r7 = u.h();
        Intrinsics.checkNotNullExpressionValue(r7, "getCpuTemp()");
        CpuData r16 = new CpuData(r4, r5, r7, r6, u.o(), u.p(), r11);
        com.yy.hiyo.apm.basicPerf.memory.a r0 = com.yy.hiyo.apm.basicPerf.memory.a.a;
        Context r8 = g.b;
        Intrinsics.checkNotNullExpressionValue(r8, "sApplicationContext");
        PssInfo r9 = r0.a(r8);
        Context r10 = g.b;
        Intrinsics.checkNotNullExpressionValue(r10, "sApplicationContext");
        RamInfo r12 = r0.b(r10);
        int r13 = r9.getTotalPssKb() / Segment.SHARE_MINIMUM;
        long r14 = 0;
        if (r12 == null) goto L8;
        long r17 = r12.getAvailMemKb() / ((long) Segment.SHARE_MINIMUM);
    L9:
        if (r12 == null) goto L11;
        r14 = r12.getTotalMemKb() / ((long) Segment.SHARE_MINIMUM);
    L11:
        MemoryData r18 = new MemoryData(r13, r17, r14);
        long r19 = 1048576;
        DiskData r20 = new DiskData(w1.Z() / r19, w1.a0() / r19);
        String r21 = q0.c(g.b);
        if (Intrinsics.c(r21, "WIFI") == false) goto L14;
        r1 = q0.b(g.b);
    L17:
        Intrinsics.checkNotNullExpressionValue(r21, "netWorkType");
        NetworkData r22 = new NetworkData(r21, r1);
        String r23 = Build.BRAND;
        String r110 = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(r110, "DEVICE");
        return new PerfData(r110, r23 + ' ' + Build.MODEL, r15, r16, r18, r20, r22, 0, TJ.FLAG_FORCESSE3, null);
    L14:
        h1 r24 = q0.a(g.b);
        if (r24 == null) goto L17;
        r1 = r24.a();
        goto L17
    L8:
        r17 = 0;
        goto L9
    }
}
