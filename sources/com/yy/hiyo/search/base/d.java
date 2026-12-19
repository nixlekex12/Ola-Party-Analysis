package com.yy.hiyo.search.base;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    private final List<Integer> a(String r4, String r5) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 > r5.length()) goto L9;
        int r2 = h.d0(r5, r4, r1, true);
        if (r2 < 0) goto L8;
        r0.add(Integer.valueOf(r2));
    L8:
        r1 = r1 + r4.length();
        goto L4
    L9:
        return r0;
    }

    @JvmStatic
    public static final void b(@NotNull String r2, @NotNull Map<String, String> r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "map");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", r2).q(r3));
    }

    public static /* synthetic */ void c(String r0, Map r1, int r2, Object r3) {
        if ((r2 & 2) == 0) goto L5;
        r1 = j0.h();
    L5:
        b(r0, r1);
    }

    @JvmStatic
    @NotNull
    public static final SpannableString e(@NotNull String r6, @NotNull String r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r7, "matchWords");
        SpannableString r0 = new SpannableString(r6);
        if (r7.length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        return r0;
    L8:
        Iterator<Integer> r2 = a.a(r7, r6).iterator();
    L10:
        if (r2.hasNext() == false) goto L21;
        int r3 = r2.next().intValue();
        int r4 = r7.length() + r3;
        if (r3 < 0) goto L10;
        if (r3 > r6.length()) goto L10;
        if (r3 > r4) goto L10;
        if (r4 <= r6.length()) goto L20;
        r4 = r6.length();
    L20:
        r0.setSpan(new ForegroundColorSpan(x0.b(r8)), r3, r4, 17);
        goto L10
    L21:
        return r0;
    L5:
        r1 = false;
        goto L6
    }

    public static /* synthetic */ SpannableString f(String r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 4) == 0) goto L6;
        r2 = R.color.color_ffc102;
    L6:
        return e(r0, r1, r2);
    }

    @NotNull
    public final SpannableString d(@NotNull String r16, @NotNull String r17, int r18, int r19) {
        Intrinsics.checkNotNullParameter(r16, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r17, "matchWords");
        SpannableString r6 = new SpannableString(r16);     // Catch: Exception -> L23
        boolean r8 = true;
        if (r16.length() != 0) goto L6;
        boolean r7 = true;
    L7:
        if (r7 == false) goto L10;
        return r6;
    L10:
        if (r17.length() == 0) goto L14;
        r8 = false;
    L14:
        if (r8 == false) goto L17;
        r6.setSpan(new ForegroundColorSpan(r18), 0, r16.length(), 17);     // Catch: Exception -> L23
        return r6;
    L17:
        Locale r9 = Locale.getDefault();     // Catch: Exception -> L23
        Intrinsics.checkNotNullExpressionValue(r9, "getDefault()");     // Catch: Exception -> L23
        String r10 = r16.toLowerCase(r9);     // Catch: Exception -> L23
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).toLowerCase(locale)");     // Catch: Exception -> L23
        Locale r11 = Locale.getDefault();     // Catch: Exception -> L23
        Intrinsics.checkNotNullExpressionValue(r11, "getDefault()");     // Catch: Exception -> L23
        String r12 = r17.toLowerCase(r11);     // Catch: Exception -> L23
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).toLowerCase(locale)");     // Catch: Exception -> L23
        int r3 = h.h0(r10, r12, 0, false, 6, null);     // Catch: Exception -> L23
        if (r3 >= 0) goto L21;
        r6.setSpan(new ForegroundColorSpan(r18), 0, r16.length(), 17);     // Catch: Exception -> L23
        return r6;
    L21:
        r6.setSpan(new ForegroundColorSpan(r18), 0, r3, 17);     // Catch: Exception -> L23
        r6.setSpan(new ForegroundColorSpan(r19), r3, r17.length() + r3, 17);     // Catch: Exception -> L23
        r6.setSpan(new ForegroundColorSpan(r18), Math.min(r3 + r17.length(), r16.length()), r16.length(), 17);     // Catch: Exception -> L23
        return r6;
    L6:
        r7 = false;
    L23:
        e = move-exception;
        m.d("SearchHelper", "setMatchWords error: " + Log.getStackTraceString(e), new Object[0]);
        return new SpannableString(r16);
    }
}
