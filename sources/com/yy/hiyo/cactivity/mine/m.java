package com.yy.hiyo.cactivity.mine;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.AwardConfig;
import net.ihago.channel.srv.callact.AwardGift;
import net.ihago.channel.srv.callact.AwardGrade;
import net.ihago.channel.srv.callact.WinAward;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class m {
    public static final /* synthetic */ long a(WinAward r2) {
        return b(r2);
    }

    private static final long b(WinAward r5) {
        List<AwardConfig> r0 = r5.act_info.award_config;
        Intrinsics.checkNotNullExpressionValue(r0, "act_info.award_config");
        Iterator<T> r1 = r0.iterator();
    L3:
        Long r2 = null;
        if (r1.hasNext() == false) goto L8;
        Object r3 = r1.next();
        if (Intrinsics.c(((AwardConfig) r3).rank_type, r5.rank_type) == false) goto L3;
    L9:
        AwardConfig r4 = (AwardConfig) r3;
        if (r4 == null) goto L25;
        List<AwardGrade> r6 = r4.grades;
        if (r6 == null) goto L25;
        Iterator<T> r7 = r6.iterator();
    L15:
        if (r7.hasNext() == false) goto L19;
        Object r8 = r7.next();
        if (Intrinsics.c(((AwardGrade) r8).grade_type, r5.winner.grade_type) == false) goto L15;
    L20:
        AwardGrade r9 = (AwardGrade) r8;
        if (r9 == null) goto L25;
        AwardGift r10 = r9.gift;
        if (r10 == null) goto L25;
        r2 = r10.diamond;
        goto L25
    L19:
        r8 = null;
    L25:
        if (r2 != null) goto L28;
        return 0;
    L28:
        return r2.longValue();
    L8:
        r3 = null;
        goto L9
    }
}
