package com.yy.hiyo.channel.component.wish;

import com.yy.hiyo.channel.component.wish.data.b;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements Comparator<b> {
    public a() {
    }

    public int a(@Nullable b r3, @Nullable b r4) {
        if (r3 == null) goto L28;
        if (r4 != null) goto L6;
        return 0;
    L6:
        if (r3.c().getFinished() == false) goto L12;
        if (r4.c().getFinished() == true) goto L12;
        return -1;
    L12:
        if (r3.c().getFinished() == true) goto L18;
        if (r4.c().getFinished() == false) goto L18;
        return 1;
    L18:
        if (Intrinsics.c(r3.c().getReward().reward_id, r4.c().getReward().reward_id) == false) goto L21;
        return r3.d() - r4.d();
    L21:
        if (r3.c().getFinished() == true) goto L23;
    L25:
        long r0 = r3.c().getId();
        long r5 = r4.c().getId();
    L27:
        return (int) (r0 - r5);
    L23:
        if (r4.c().getFinished() == false) goto L25;
        r0 = r4.a();
        r5 = r3.a();
        goto L27
    L28:
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(b r1, b r2) {
        return a(r1, r2);
    }
}
