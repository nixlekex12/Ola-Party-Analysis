package com.facebook.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class n {

    @NotNull
    public static final n a = null;

    @NotNull
    private static final HashSet<String> b = null;

    static {
        a = new n();
        b = kotlin.collections.s0.e(new String[]{"8a3c4b262d721acd49a4bf97d5213199c86fa2b9", "cc2751449a350f668590264ed76692694a80308a", "a4b7452e2ed8f5f191058ca7bbfd26b0d3214bfc", "df6b721c8b4d3b6eb44c861d4415007e5a35fc95", "9b8f518b086098de3d77736f9458a3d2f6f95a37", "2438bce1ddb7bd026d5ff89f598b3b5e5bb824b3", "c56fb7d591ba6704df047fd98f535372fea00211"});
    }

    private n() {
    }

    @JvmStatic
    public static final boolean a(@NotNull Context r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "packageName");
        String r1 = Build.BRAND;
        int r2 = r7.getApplicationInfo().flags;
        Intrinsics.checkNotNullExpressionValue(r1, "brand");
        if (kotlin.text.h.P(r1, "generic", false, 2, null) == true) goto L5;
    L24:
        PackageInfo r9 = r7.getPackageManager().getPackageInfo(r8, 64);     // Catch: PackageManager.NameNotFoundException -> L23
        Signature[] r10 = r9.signatures;     // Catch: PackageManager.NameNotFoundException -> L23
        if (r10 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue(r10, "packageInfo.signatures");     // Catch: PackageManager.NameNotFoundException -> L23
        if (r10.length != 0) goto L12;
        boolean r11 = true;
    L13:
        if (r11 == true) goto L29;
        Signature[] r12 = r9.signatures;     // Catch: PackageManager.NameNotFoundException -> L23
        Intrinsics.checkNotNullExpressionValue(r12, "packageInfo.signatures");     // Catch: PackageManager.NameNotFoundException -> L23
        int r13 = r12.length;     // Catch: PackageManager.NameNotFoundException -> L23
        int r0 = 0;
    L16:
        if (r0 >= r13) goto L21;
        Signature r3 = r12[r0];     // Catch: PackageManager.NameNotFoundException -> L23
        HashSet<String> r4 = b;     // Catch: PackageManager.NameNotFoundException -> L23
        z0 r5 = z0.a;     // Catch: PackageManager.NameNotFoundException -> L23
        byte[] r6 = r3.toByteArray();     // Catch: PackageManager.NameNotFoundException -> L23
        Intrinsics.checkNotNullExpressionValue(r6, "it.toByteArray()");     // Catch: PackageManager.NameNotFoundException -> L23
        if (kotlin.collections.r.Y(r4, z0.H0(r6)) == false) goto L31;
        r0 = r0 + 1;
        goto L16
    L31:
        return false;
    L21:
        return true;
    L29:
        return false;
    L12:
        r11 = false;
        goto L13
    L28:
        return false;
    L30:
        return false;
    L5:
        if ((r2 & 2) == 0) goto L24;
        return true;
    }
}
