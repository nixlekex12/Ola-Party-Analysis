package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class z8 extends a {

    @NotNull
    private PkPointLuckBagConfigInfo a;

    public z8() {
        this.a = new PkPointLuckBagConfigInfo(null, 1, null);
    }

    public static /* synthetic */ void a(String r0, z8 r1) {
        c(r0, r1);
    }

    private static final void c(String r1, z8 r2) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        PkPointLuckBagConfigInfo r3 = (PkPointLuckBagConfigInfo) com.yy.base.utils.json.a.j(r1, PkPointLuckBagConfigInfo.class);
        if (r3 == null) goto L6;
        r2.a = r3;
        return;
    }

    @NotNull
    public final PkPointLuckBagConfigInfo b() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PK_POINT_LUCK_BAG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable final String r2) {
        if (r2 == null) goto L5;
        com.yy.base.taskexecutor.u.q(new y8(r2, this));
        return;
    }
}
