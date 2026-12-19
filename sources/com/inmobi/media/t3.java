package com.inmobi.media;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class t3 implements s3.a {

    @NotNull
    public volatile CrashConfig a;

    @NotNull
    public final h8 b;

    @NotNull
    public final List<s3> c;

    public t3(@NotNull Context r7, @NotNull CrashConfig r8, @NotNull h8 r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "crashConfig");
        Intrinsics.checkNotNullParameter(r9, "eventBus");
        this.a = r8;
        this.b = r9;
        List<s3> r10 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(r10, "synchronizedList(ArrayList())");
        this.c = r10;
        if (c() == false) goto L7;
        r10.add(new g3(Thread.getDefaultUncaughtExceptionHandler(), this));
    L7:
        if (b() == false) goto L13;
        if (u3.a.D() == false) goto L13;
        r10.add(new u0(r7, this, this.a.getANRConfig().getAppExitReason().getIncidentWaitInterval(), this.a.getANRConfig().getAppExitReason().getMaxNumberOfLines()));
    L13:
        if (a() == false) goto L17;
        r10.add(new a(this.a.getANRConfig().getWatchdog().getInterval(), this));
        return;
    }

    @Override // com.inmobi.media.s3.a
    public void a(@NotNull x5 r6) {
        Intrinsics.checkNotNullParameter(r6, "incidentEvent");
        if ((r6 instanceof v0) == false) goto L9;
        if (this.a.getANRConfig().getAppExitReason().getEnabled() == false) goto L9;
        int r0 = 152;
    L20:
        this.b.b(new e2(r0, r6.a, kotlin.collections.j0.e(kotlin.o.a(RemoteMessageConst.DATA, r6))));
        return;
    L9:
        if ((r6 instanceof h3) == false) goto L15;
        if (this.a.getCrashConfig().getEnabled() == false) goto L15;
        r0 = 150;
    L15:
        if ((r6 instanceof ff) == true) goto L17;
        return;
    L17:
        if (this.a.getANRConfig().getWatchdog().getEnabled() == false) goto L23;
        r0 = 151;
        goto L20
    }

    public final boolean a() {
        return this.a.getANRConfig().getWatchdog().getEnabled();
    }

    public final boolean b() {
        return this.a.getANRConfig().getAppExitReason().getEnabled();
    }

    public final boolean c() {
        return this.a.getCrashConfig().getEnabled();
    }
}
