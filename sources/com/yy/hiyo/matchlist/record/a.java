package com.yy.hiyo.matchlist.record;

import com.yy.appbase.account.b;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ymicro.api.hmmatch.MatchHistoryItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public static final long a(@NotNull MatchHistoryItem r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Long r0 = r5.uid;
        long r1 = b.n();
        if (r0 != null) goto L6;
    L8:
        Long r6 = r5.uid;
        String r2 = "this.uid";
    L9:
        Intrinsics.checkNotNullExpressionValue(r6, r2);
        return r6.longValue();
    L6:
        if (r0.longValue() != r1) goto L8;
        r6 = r5.target;
        r2 = "this.target";
        goto L9
    }
}
