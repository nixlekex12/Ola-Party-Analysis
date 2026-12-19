package com.inmobi.media;

import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class j8 extends wb {
    public final /* synthetic */ i8 a;

    public j8(i8 r1) {
        this.a = r1;
    }

    @Override // com.inmobi.media.wb, com.inmobi.media.ke
    public void a() {
        i8.b r0 = this.a.v;
        if (r0 == null) goto L7;
        r0.a();
        return;
    }

    @Override // com.inmobi.media.wb
    public void a(@NotNull od r2) {
        Intrinsics.checkNotNullParameter(r2, "telemetryOnAdImpression");
        i8.b r0 = this.a.v;
        if (r0 == null) goto L7;
        r0.a(r2);
        return;
    }

    @Override // com.inmobi.media.wb
    public void a(@NotNull HashMap<Object, Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "params");
        i8.b r3 = this.a.v;
        if (r3 == null) goto L7;
        r3.e();
        return;
    }

    @Override // com.inmobi.media.wb
    public void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "log");
        i8.b r0 = this.a.v;
        if (r0 == null) goto L7;
        r0.a(r2);
        return;
    }

    @Override // com.inmobi.media.wb
    public void e(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
        i8.b r3 = this.a.v;
        if (r3 == null) goto L7;
        r3.c();
        return;
    }

    @Override // com.inmobi.media.wb
    public void f(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
        i8.b r3 = this.a.v;
        if (r3 == null) goto L7;
        r3.h();
        return;
    }

    @Override // com.inmobi.media.wb
    public void h() {
        i8.b r0 = this.a.v;
        if (r0 == null) goto L7;
        r0.d();
        return;
    }

    @Override // com.inmobi.media.wb
    public void i() {
        i8 r0 = this.a;
        if (r0.a != 0) goto L9;
        i8.b r1 = r0.v;
        if (r1 == null) goto L10;
        r1.f();
        return;
    L10:
        return;
    }

    @Override // com.inmobi.media.wb
    @NotNull
    public TimeoutConfigurations j() {
        return TimeoutConfigurations.Companion.a();
    }
}
