package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class w5 implements u2.e {

    @NotNull
    public static final w5 a = null;

    @NotNull
    public static final kotlin.j b = null;

    @Nullable
    public static t3 c;

    @NotNull
    public static u6 d;

    public static final class a extends Lambda implements Function0<CrashConfig> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public CrashConfig invoke() {
            return (CrashConfig) u2.a.a("crashReporting", vc.b(), w5.a);
        }
    }

    static {
        a = new w5();
        kotlin.j r0 = kotlin.k.b(a.a);
        b = r0;
        d = new u6((CrashConfig) r0.getValue());
        Context r1 = vc.d();
        if (r1 == null) goto L7;
        c = new t3(r1, (CrashConfig) r0.getValue(), vc.f());
        return;
    }

    public w5() {
    }

    public final void a() {
        t3 r0 = c;
        if (r0 == null) goto L9;
        Iterator<T> r1 = r0.c.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        ((s3) r1.next()).a();
    L9:
        u6 r2 = d;
        r2.c();
        vc.f().a(new int[]{2, 1, 152, 150, 151}, r2.d);
    }

    @Override // com.inmobi.media.u2.e
    public void a(@NotNull Config r7) {
        Intrinsics.checkNotNullParameter(r7, "config");
        if ((r7 instanceof CrashConfig) == false) goto L13;
        u6 r1 = d;
        CrashConfig r8 = (CrashConfig) r7;
        r1.getClass();
        Intrinsics.checkNotNullParameter(r8, "crashConfig");
        r1.a = r8;
        y5 r3 = r1.c;
        r3.getClass();
        Intrinsics.checkNotNullParameter(r8, "config");
        rc r0 = r3.a;
        r0.a = r8.getCrashConfig().getSamplingPercent();
        rc r2 = r3.b;
        r2.a = r8.getCatchConfig().getSamplingPercent();
        rc r4 = r3.c;
        r4.a = r8.getANRConfig().getWatchdog().getSamplingPercent();
        rc r5 = r3.d;
        r5.a = r8.getANRConfig().getAppExitReason().getSamplingPercent();
        k4 r6 = r1.b;
        if (r6 == null) goto L8;
        r6.a(r8.getEventConfig());
    L8:
        t3 r9 = c;
        if (r9 == null) goto L14;
        Intrinsics.checkNotNullParameter(r8, "crashConfig");
        r9.a = r8;
        return;
    L14:
        return;
    }

    public final void a(@NotNull g2 r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        d.a(r2);
    }
}
