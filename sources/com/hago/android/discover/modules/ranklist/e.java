package com.hago.android.discover.modules.ranklist;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.recommend.api.discovery.RankUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final /* synthetic */ boolean a(RankUser r0) {
        return c(r0);
    }

    @NotNull
    public static final String b(@NotNull RankUser r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return "RankUser{rank=" + r2.rank + ", total_users=" + r2.total_users + ", on_top_rank=" + r2.on_top_rank + ", high_icon=" + r2.high_icon + '}';
    }

    private static final boolean c(RankUser r4) {
        Boolean r0 = r4.on_top_rank;
        Intrinsics.checkNotNullExpressionValue(r0, "on_top_rank");
        if (r0.booleanValue() == false) goto L9;
        Integer r1 = r4.rank;
        Intrinsics.checkNotNullExpressionValue(r1, "rank");
        if (r1.intValue() < 1) goto L9;
        Integer r2 = r4.rank;
        Intrinsics.checkNotNullExpressionValue(r2, "rank");
        if (r2.intValue() > ((int) r4.total_users.longValue())) goto L9;
        return true;
    L9:
        return false;
    }
}
