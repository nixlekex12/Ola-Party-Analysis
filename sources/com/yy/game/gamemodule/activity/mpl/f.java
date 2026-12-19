package com.yy.game.gamemodule.activity.mpl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.activity.srv.mpl.PkResult;
import net.ihago.activity.srv.mpl.SingleResult;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    @NotNull
    public final List<e> a(@NotNull List<PkResult> r10) {
        Intrinsics.checkNotNullParameter(r10, "pkResults");
        ArrayList r0 = new ArrayList();
        Iterator<PkResult> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L6;
        PkResult r1 = r11.next();
        String r3 = r1.nick;
        Intrinsics.checkNotNullExpressionValue(r3, "item.nick");
        String r4 = r1.avatar;
        Intrinsics.checkNotNullExpressionValue(r4, "item.avatar");
        Integer r2 = r1.winCount;
        Intrinsics.checkNotNullExpressionValue(r2, "item.winCount");
        int r5 = r2.intValue();
        Integer r6 = r1.rank;
        Intrinsics.checkNotNullExpressionValue(r6, "item.rank");
        int r7 = r6.intValue();
        Integer r8 = r1.reward;
        Intrinsics.checkNotNullExpressionValue(r8, "item.reward");
        r0.add(new e(r3, r4, r5, r7, r8.intValue()));
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public final List<e> b(@NotNull List<SingleResult> r10) {
        Intrinsics.checkNotNullParameter(r10, "singleResults");
        ArrayList r0 = new ArrayList();
        Iterator<SingleResult> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L6;
        SingleResult r1 = r11.next();
        String r3 = r1.nick;
        Intrinsics.checkNotNullExpressionValue(r3, "item.nick");
        String r4 = r1.avatar;
        Intrinsics.checkNotNullExpressionValue(r4, "item.avatar");
        Integer r2 = r1.score;
        Intrinsics.checkNotNullExpressionValue(r2, "item.score");
        int r5 = r2.intValue();
        Integer r6 = r1.rank;
        Intrinsics.checkNotNullExpressionValue(r6, "item.rank");
        int r7 = r6.intValue();
        Integer r8 = r1.reward;
        Intrinsics.checkNotNullExpressionValue(r8, "item.reward");
        r0.add(new e(r3, r4, r5, r7, r8.intValue()));
        goto L4
    L6:
        return r0;
    }
}
