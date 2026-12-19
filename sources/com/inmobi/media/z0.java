package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class z0 {

    @NotNull
    public static final z0 a = null;

    static {
        a = new z0();
    }

    public z0() {
    }

    public final boolean a(Context r3) {
        if (r3 == null) goto L13;
        r3.getPackageManager().getPackageInfo("com.android.vending", 0);     // Catch: PackageManager.NameNotFoundException -> L7
        return true;
    L7:
        e = move-exception;
        e.printStackTrace();
        return false;
    L13:
        return false;
    }

    public final boolean a(@NotNull Context r14, @NotNull String r15, @NotNull qb r16, @NotNull String r17, @Nullable l5 r18) {
        Intrinsics.checkNotNullParameter(r14, "context");
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r16, "redirectionValidator");
        Intrinsics.checkNotNullParameter(r17, "api");
        if (r18 == null) goto L7;
        r18.a("AppstoreLinkHandler", "In appStoreLinkHandled");
    L7:
        if (a(r15) == true) goto L9;
        return false;
    L9:
        Uri r1 = Uri.parse(r15);
        if (a(r14) == true) goto L12;
        int r0 = q3.a.a(r14, r15, r16, r17, r18);
        if (r0 == 0) goto L30;
        if (r0 == 1) goto L30;
        boolean r2 = false;
    L31:
        if (r2 == false) goto L36;
        if (r18 == null) goto L35;
        r18.a("AppstoreLinkHandler", "Playstore link handled successfully");
    L35:
        return true;
    L36:
        return false;
    L30:
        r2 = true;
        goto L31
    L12:
        if (r16.d() == true) goto L37;
        r16.a(Intrinsics.o("EX_", r17));
        return false;
    L37:
        Intent r3 = new Intent("android.intent.action.VIEW", r1);     // Catch: ActivityNotFoundException -> L20
        r3.setPackage("com.android.vending");     // Catch: ActivityNotFoundException -> L20
        r3.addFlags(268435456);     // Catch: ActivityNotFoundException -> L20
        r14.startActivity(r3);     // Catch: ActivityNotFoundException -> L20
        if (r18 == null) goto L19;
        r18.a("AppstoreLinkHandler", "Playstore link handled successfully");     // Catch: ActivityNotFoundException -> L20
    L19:
        return true;
    L20:
        e = move-exception;
        if (r18 == null) goto L40;
        r18.a("AppstoreLinkHandler", Intrinsics.o("Error message in processing appStoreLinkHandling: ", e.getMessage()));
        return false;
    L40:
        return false;
    }

    public final boolean a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        if (r5.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return false;
    L8:
        Uri r6 = Uri.parse(r5);
        if (Intrinsics.c("market", r6.getScheme()) == false) goto L11;
        return true;
    L11:
        if (Intrinsics.c("play.google.com", r6.getHost()) == false) goto L13;
        return true;
    L13:
        if (Intrinsics.c("market.android.com", r6.getHost()) == true) goto L19;
        return false;
    L19:
        return true;
    L5:
        r0 = false;
        goto L6
    }
}
