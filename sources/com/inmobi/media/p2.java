package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class p2 {

    @NotNull
    public static final p2 a = null;

    static {
        a = new p2();
    }

    public p2() {
    }

    public final int a(@Nullable Context r2, @NotNull String r3, @Nullable ResolveInfo r4, @NotNull qb r5, @NotNull String r6) throws ActivityNotFoundException {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "redirectionValidator");
        Intrinsics.checkNotNullParameter(r6, "api");
        if (r2 != null) goto L7;
        return 7;
    L7:
        if (r5.d() == true) goto L10;
        r5.a(Intrinsics.o("EX_", r6));
        return 8;
    L10:
        Intent r7 = c(r3);
        String r8 = null;
        if (r4 != null) goto L13;
        ActivityInfo r9 = null;
    L14:
        if (r9 == null) goto L30;
        if (r4 == null) goto L19;
        ActivityInfo r10 = r4.activityInfo;
        if (r10 == null) goto L19;
        String r11 = r10.packageName;
    L21:
        if (r11 == null) goto L30;
        if (r4 == null) goto L28;
        ActivityInfo r12 = r4.activityInfo;
        if (r12 == null) goto L28;
        r8 = r12.name;
    L28:
        if (r8 == null) goto L30;
        ActivityInfo r13 = r4.activityInfo;
        r7.setClassName(r13.packageName, r13.name);
    L19:
        r11 = null;
    L30:
        r7.setFlags(268435456);
        r2.startActivity(r7);
        return 0;
    L13:
        r9 = r4.activityInfo;
        goto L14
    }

    public final int a(@Nullable Context r4, @NotNull String r5, @NotNull qb r6, @NotNull String r7) throws URISyntaxException, ActivityNotFoundException {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r6, "redirectionValidator");
        Intrinsics.checkNotNullParameter(r7, "api");
        if (r4 != null) goto L7;
        return 7;
    L7:
        if (r6.d() == true) goto L21;
        r6.a(Intrinsics.o("EX_", r7));
        return 8;
    L21:
        Intent r1 = Intent.parseUri(r5, 0);     // Catch: ActivityNotFoundException -> L13
        r1.setFlags(268435456);     // Catch: ActivityNotFoundException -> L13
        r4.startActivity(r1);     // Catch: ActivityNotFoundException -> L13
        return 0;
    L13:
        e = move-exception;
        Uri r2 = Uri.parse(r5);
        String r8 = b(r5);
        if (Intrinsics.c(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, r2.getScheme()) == true) goto L17;
    L20:
        throw e;
    L17:
        if (r2.a(r8) == false) goto L20;
        Intrinsics.e(r8);
        return a(r4, r8, r6, r7);
    }

    @Nullable
    public final String a(@Nullable Context r11, @NotNull String r12, @Nullable String r13, @NotNull qb r14, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r14, "redirectionValidator");
        Intrinsics.checkNotNullParameter(r15, "api");
        if (r11 != null) goto L6;
        return null;
    L6:
        if (r14.d() == true) goto L26;
        r14.a(Intrinsics.o("EX_", r15));
        return null;
    L26:
        Intent r3 = Intent.parseUri(r12, 0);     // Catch: Exception -> L24
        if (r3.resolveActivity(r11.getPackageManager()) == null) goto L14;
        r3.setFlags(268435456);     // Catch: Exception -> L24
        r11.startActivity(r3);     // Catch: Exception -> L24
        return r12;
    L14:
        Intrinsics.checkNotNullExpressionValue("p2", "TAG");     // Catch: Exception -> L24
        if (r2.a(r13) == false) goto L18;
        Intrinsics.e(r13);     // Catch: Exception -> L24
        return a(r11, r13, null, r14, r15);
    L18:
        Uri r16 = Uri.parse(r12);     // Catch: Exception -> L24
        String r17 = b(r12);     // Catch: Exception -> L24
        if (Intrinsics.c(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, r16.getScheme()) == true) goto L21;
    L25:
        return null;
    L21:
        if (r2.a(r17) == false) goto L25;
        String r5 = URLDecoder.decode(r17, "UTF-8");     // Catch: Exception -> L24
        Intrinsics.checkNotNullExpressionValue(r5, "decode(newFallbackUrl, \"UTF-8\")");     // Catch: Exception -> L24
        return a(r11, r5, null, r14, r15);
    L24:
        Intrinsics.checkNotNullExpressionValue("p2", "TAG");
        goto L25
    }

    public final boolean a(@Nullable Context r3, @Nullable String r4) {
        if (r4 == null) goto L8;
        if (r3 != null) goto L12;
        Uri r5 = Uri.parse(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "parse(url)");
        return a(r5);
    L12:
        if (new Intent("android.intent.action.VIEW", Uri.parse(r4)).resolveActivity(r3.getPackageManager()) == null) goto L8;
        return true;
    L8:
        return false;
    }

    public final boolean a(@NotNull Uri r3) {
        Intrinsics.checkNotNullParameter(r3, "uri");
        if (Intrinsics.c("http", r3.getScheme()) == false) goto L5;
    L8:
        return true;
    L5:
        if (Intrinsics.c("https", r3.getScheme()) == true) goto L8;
        return false;
    }

    public final boolean a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Uri r4 = Uri.parse(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "uri");
        if (a(r4) == true) goto L5;
    L11:
        return false;
    L5:
        if (Intrinsics.c("play.google.com", r4.getHost()) == true) goto L11;
        if (Intrinsics.c("market.android.com", r4.getHost()) == true) goto L11;
        if (Intrinsics.c("market", r4.getScheme()) == true) goto L11;
        return true;
    }

    public final String b(String r3) {
        return Intent.parseUri(r3, 1).getStringExtra("browser_fallback_url");
    L5:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("p2", "TAG");
        Intrinsics.o("Exception while getting Fallback Url :", e.getMessage());
        return null;
    }

    @NotNull
    public final Intent c(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        Uri r0 = Uri.parse(r7);
        if (kotlin.text.h.A(r0.getScheme(), CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, false, 2, null) == false) goto L5;
        Intent r8 = Intent.parseUri(r7, 1);
        Intrinsics.checkNotNullExpressionValue(r8, "{\n            Intent.par…_INTENT_SCHEME)\n        }");
        return r8;
    L5:
        Intent r9 = new Intent();
        r9.setAction("android.intent.action.VIEW");
        r9.setData(r0);
        return r9;
    }
}
