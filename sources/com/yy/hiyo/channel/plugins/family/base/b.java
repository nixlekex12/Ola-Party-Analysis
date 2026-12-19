package com.yy.hiyo.channel.plugins.family.base;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetFamilyConfigRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    @NotNull
    public static final a a(@NotNull GetFamilyConfigRes r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        a r0 = new a();
        Integer r1 = r3.leave_family_froze;
        Intrinsics.checkNotNullExpressionValue(r1, "leave_family_froze");
        r0.c(r1.intValue());
        r0.b((int) r3.disband_family_froze_hours.longValue());
        return r0;
    }
}
