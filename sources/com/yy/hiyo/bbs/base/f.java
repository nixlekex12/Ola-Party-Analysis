package com.yy.hiyo.bbs.base;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.os.Vibrator;
import com.live.party.R;
import com.yy.appbase.util.a0;
import com.yy.appbase.util.b0;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.pushsvc.BuildConfig;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @NotNull
    public static final f a = null;
    private static final Pattern b = null;

    static {
        a = new f();
        b = Pattern.compile("[a-zA-Z][a-zA-Z]_other");
    }

    private f() {
    }

    @NotNull
    public final String a(@Nullable Long r8) {
        if (r8 == null) goto L15;
        long r0 = r8.longValue();
        long r1 = r8.longValue();
        if (r0 < 1000000) goto L8;
        long r2 = 1000000;
        long r5 = (r8.longValue() % r2) / ((long) 100000);
        StringBuilder r9 = new StringBuilder();
        r9.append(r1 / r2);
        r9.append('.');
        r9.append(r5);
        char r3 = 'm';
    L6:
        r9.append(r3);
        return r9.toString();
    L8:
        long r4 = r8.longValue();
        if (r1 < 1000) goto L12;
        long r6 = 1000;
        long r7 = (r8.longValue() % r6) / ((long) 100);
        r9 = new StringBuilder();
        r9.append(r4 / r6);
        r9.append('.');
        r9.append(r7);
        r3 = 'k';
        goto L6
    L12:
        if (r4 >= 0) goto L14;
        return "0";
    L14:
        return String.valueOf(r8);
    L15:
        return "0";
    }

    @NotNull
    public final String b(@Nullable Long r10) {
        long r0 = System.currentTimeMillis() / ((long) 1000);
        if (r10 != null) goto L5;
    L25:
        String r11 = x0.k(R.string.tips_post_time_in_1_minute);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.tips_post_time_in_1_minute)");
        return r11;
    L5:
        if (0 >= r10.longValue()) goto L25;
        long r1 = r0 - r10.longValue();
        if (r1 >= 60) goto L11;
        String r12 = x0.k(R.string.tips_post_time_in_1_minute);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.tips_post_time_in_1_minute)");
        return r12;
    L11:
        if (r1 >= 3600) goto L15;
        String r13 = x0.l(R.string.tips_post_time_in_1_hour, new Object[]{Long.valueOf(r1 / ((long) 60))});
        String r2 = "getString(R.string.tips_…in_1_hour, diffTime / 60)";
    L13:
        Intrinsics.checkNotNullExpressionValue(r13, r2);
        return r13;
    L15:
        if (r1 >= 86400) goto L18;
        r13 = x0.l(R.string.tips_post_time_in_1_day, new Object[]{Long.valueOf(r1 / ((long) BuildConfig.VERSION_CODE))});
        r2 = "getString(R.string.tips_…n_1_day, diffTime / 3600)";
        goto L13
    L18:
        if (r1 >= 2592000) goto L21;
        r13 = x0.l(R.string.tips_post_time_in_1_mounth, new Object[]{Long.valueOf(r1 / ((long) 86400))});
        r2 = "getString(R.string.tips_…mounth, diffTime / 86400)";
        goto L13
    L21:
        if (r1 >= 31104000) goto L23;
        r13 = x0.l(R.string.tips_post_time_in_1_year, new Object[]{Long.valueOf(r1 / ((long) 2592000))});
        r2 = "getString(R.string.tips_…year, diffTime / 2592000)";
        goto L13
    L23:
        r13 = x0.l(R.string.tips_post_time_greater_than_1_year, new Object[]{Long.valueOf(r1 / ((long) 31104000))});
        r2 = "getString(R.string.tips_…ear, diffTime / 31104000)";
        goto L13
    }

    @NotNull
    public final String c(@Nullable Long r10) {
        long r0 = System.currentTimeMillis() / ((long) 1000);
        if (r10 != null) goto L5;
    L19:
        String r11 = x0.k(R.string.tips_post_time_in_1_minute);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.tips_post_time_in_1_minute)");
        return r11;
    L5:
        if (0 >= r10.longValue()) goto L19;
        long r1 = r0 - r10.longValue();
        if (r1 >= 60) goto L11;
        String r12 = x0.k(R.string.tips_post_time_in_1_minute);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.tips_post_time_in_1_minute)");
        return r12;
    L11:
        if (r1 >= 3600) goto L15;
        String r13 = x0.l(R.string.tips_post_time_in_1_h, new Object[]{Long.valueOf(r1 / ((long) 60))});
        String r2 = "getString(R.string.tips_…me_in_1_h, diffTime / 60)";
    L13:
        Intrinsics.checkNotNullExpressionValue(r13, r2);
        return r13;
    L15:
        if (r1 >= 86400) goto L17;
        r13 = x0.l(R.string.tips_post_time_in_1_d, new Object[]{Long.valueOf(r1 / ((long) BuildConfig.VERSION_CODE))});
        r2 = "getString(R.string.tips_…_in_1_d, diffTime / 3600)";
        goto L13
    L17:
        r13 = x0.l(R.string.tips_post_time_in_1_m, new Object[]{Long.valueOf(Math.min(7, r1 / ((long) 86400)))});
        r2 = "getString(R.string.tips_…min(7, diffTime / 86400))";
        goto L13
    }

    @NotNull
    public final String d(@Nullable Long r10) {
        long r0 = System.currentTimeMillis() / ((long) 1000);
        if (r10 != null) goto L5;
    L19:
        String r11 = x0.k(R.string.tips_post_time_in_1_minute);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.tips_post_time_in_1_minute)");
        return r11;
    L5:
        if (0 >= r10.longValue()) goto L19;
        long r1 = r0 - r10.longValue();
        if (r1 >= 60) goto L11;
        String r12 = x0.k(R.string.tips_post_time_in_1_minute);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.tips_post_time_in_1_minute)");
        return r12;
    L11:
        if (r1 >= 3600) goto L15;
        String r13 = x0.l(R.string.tips_post_time_in_1_hour, new Object[]{Long.valueOf(r1 / ((long) 60))});
        String r2 = "getString(R.string.tips_…in_1_hour, diffTime / 60)";
    L13:
        Intrinsics.checkNotNullExpressionValue(r13, r2);
        return r13;
    L15:
        if (r1 >= 86400) goto L17;
        r13 = x0.l(R.string.tips_post_time_in_1_day, new Object[]{Long.valueOf(r1 / ((long) BuildConfig.VERSION_CODE))});
        r2 = "getString(R.string.tips_…n_1_day, diffTime / 3600)";
        goto L13
    L17:
        r13 = x0.l(R.string.tips_post_time_in_1_mounth, new Object[]{Long.valueOf(Math.min(7, r1 / ((long) 86400)))});
        r2 = "getString(R.string.tips_…min(7, diffTime / 86400))";
        goto L13
    }

    @NotNull
    public final String e(@Nullable Integer r9) {
        if (r9 != null) goto L4;
        return "";
    L4:
        if (r9.intValue() < 1) goto L14;
        int r0 = r9.intValue() / BuildConfig.VERSION_CODE;
        int r10 = r9.intValue() % BuildConfig.VERSION_CODE;
        int r2 = r10 / 60;
        int r11 = r10 % 60;
        if (r0 > 0) goto L9;
        d0 r1 = d0.a;
        String r12 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r2), Integer.valueOf(r11)}, 2));
    L10:
        Intrinsics.checkNotNullExpressionValue(r12, "format(format, *args)");
        return r12;
    L9:
        d0 r6 = d0.a;
        r12 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r0), Integer.valueOf(r2), Integer.valueOf(r11)}, 3));
        goto L10
    L14:
        return "";
    }

    public final int f(@Nullable String r1) {
        return p1.A(r1);
    }

    public final boolean g(@Nullable String r2) {
        if (r.e(r2) == false) goto L7;
        return false;
    L7:
        return b.matcher(r2).matches();
    }

    public final boolean h() {
        if (com.yy.appbase.account.b.r() == false) goto L6;
        Message r0 = new Message();
        r0.what = com.yy.framework.core.d.MSG_BASE_LOGIN_OPEN_WINDOW;
        com.yy.framework.core.v.r().v(r0);
        return true;
    L6:
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public final void i(@Nullable Context r5) {
        Vibrator r6 = q1.p(r5);
        if (r6 != null) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L7;
        b0.a(r6, a0.a(150, -1));
        return;
    L7:
        r6.vibrate(150);
    }
}
