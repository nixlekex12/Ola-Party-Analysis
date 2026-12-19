package com.yy.base.taskexecutor.monitor;

import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    public d(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "switchSpKey");
        Intrinsics.checkNotNullParameter(r3, "sampleRateSpKey");
        Intrinsics.checkNotNullParameter(r4, "lastDaySpKey");
        Intrinsics.checkNotNullParameter(r5, "lastDayHitSpKey");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ d(String r1, String r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = r1 + "_lastDaySpKey";
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = r1 + "_lastDayHitSpKey";
    L8:
        this(r1, r2, r3, r4);
    }

    private final boolean b() {
        long r3 = d1.n(this.c, 0);
        if (r3 <= 0) goto L9;
        if (s1.r(r3, System.currentTimeMillis()) == false) goto L9;
        return d1.g(this.d, false);
    L9:
        if (d1.e(this.b) == true) goto L12;
        com.yy.base.logger.m.d("SampleSwitch", "had no sampleRateSpKey false", new Object[0]);
        return false;
    L12:
        boolean r0 = c(d1.l(this.b, 0));
        d1.x(this.c, System.currentTimeMillis());
        d1.u(this.d, r0);
        return r0;
    }

    private final boolean c(int r5) {
        if ((Math.random() * ((double) 100)) > r5) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean a() {
        if (d1.g(this.a, true) == true) goto L6;
        com.yy.base.logger.m.l("SampleSwitch", "enable switch off", new Object[0]);
        return false;
    L6:
        boolean r0 = b();
        com.yy.base.logger.m.l("SampleSwitch", "enable switch open and hit: " + r0, new Object[0]);
        return r0;
    }
}
