package com.yy.hiyo.user.base;

import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @JvmStatic
    @NotNull
    public static final String a(int r2) {
        Calendar r0 = Calendar.getInstance();
        r0.setTime(new Date());
        r0.add(6, r2);
        String r3 = new SimpleDateFormat("yyyy-MM-dd").format(r0.getTime());
        Intrinsics.checkNotNullExpressionValue(r3, "dateFormat.format(calendar.time)");
        return r3;
    }

    @JvmStatic
    public static final long b(long r4) {
        m.l("TimeConvertHelper", "RuntimeContext.sIsDebuggable = " + g.f + ", currentTimeMillis = " + System.currentTimeMillis() + ", serviceRealTime = " + s1.l(), new Object[0]);
        if (g.f == false) goto L5;
        long r0 = System.currentTimeMillis();
    L7:
        return ((r0 / ((long) 1000)) - r4) / ((long) 86400);
    L5:
        r0 = s1.l();
        goto L7
    }

    @JvmStatic
    @Nullable
    public static final String c(@Nullable String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
        return r7;
    L5:
        if (r7 == null) goto L7;
        List r0 = h.J0(r7, new String[]{"-"}, false, 0, 6, null);
    L9:
        if (r0 != null) goto L11;
    L13:
        boolean r3 = false;
    L14:
        if (r3 == false) goto L17;
        int r8 = p1.O((String) r.k0(r0, 0), AdError.SERVER_ERROR_CODE);
        int r1 = p1.O((String) r.k0(r0, 1), 1);
        int r2 = p1.O((String) r.k0(r0, 2), 1);
        Calendar r4 = Calendar.getInstance();
        r4.set(r8, r1 - 1, r2);
        return com.yy.base.utils.d.a.b(r4.getTime(), "yyyyMMdd");
    L17:
        return r7;
    L11:
        if (r0.size() != 3) goto L13;
        r3 = true;
        goto L14
    L7:
        r0 = null;
        goto L9
    }
}
