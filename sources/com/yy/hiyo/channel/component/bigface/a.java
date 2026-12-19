package com.yy.hiyo.channel.component.bigface;

import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.pushsvc.BuildConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public final String a(long r3) {
        String r4 = x0.l(R.string.short_tips_x_day, new Object[]{Integer.valueOf((int) Math.ceil(r3 / ((long) 86400)))});
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.short_tips_x_day, day)");
        return r4;
    }

    @NotNull
    public final String b(long r7) {
        if (r7 < 86400) goto L5;
        String r8 = x0.l(R.string.short_tips_x_day, new Object[]{Integer.valueOf((int) Math.ceil(r7 / ((long) 86400)))});
        Intrinsics.checkNotNullExpressionValue(r8, "{\n            val day: I…ips_x_day, day)\n        }");
        return r8;
    L5:
        long r0 = BuildConfig.VERSION_CODE;
        long r2 = r7 / r0;
        long r9 = r7 % r0;
        long r1 = 60;
        long r4 = r9 / r1;
        long r10 = r9 % r1;
        StringBuilder r3 = new StringBuilder();
        r3.append(r2);
        r3.append(':');
        r3.append(r4);
        r3.append(':');
        r3.append(r10);
        return r3.toString();
    }
}
