package com.yy.appbase.risk;

import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements com.platform.riskcontrol.sdk.core.utils.b {
    public a() {
    }

    @Override // com.platform.riskcontrol.sdk.core.utils.b
    public void a(@Nullable Object r3, @Nullable String r4, @NotNull Object... r5) {
        Intrinsics.checkNotNullParameter(r5, "args");
        m.d(r3, r4, new Object[]{r5});
    }

    @Override // com.platform.riskcontrol.sdk.core.utils.b
    public void b(@Nullable Object r2, @Nullable String r3) {
        m.l(r2, r3, new Object[0]);
    }

    @Override // com.platform.riskcontrol.sdk.core.utils.b
    public void e(@Nullable Object r2, @Nullable String r3) {
        m.w(r2, r3, new Object[0]);
    }

    @Override // com.platform.riskcontrol.sdk.core.utils.b
    public void g(@Nullable Object r1, @Nullable String r2) {
    }
}
