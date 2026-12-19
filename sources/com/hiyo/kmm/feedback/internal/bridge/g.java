package com.hiyo.kmm.feedback.internal.bridge;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.hiyo.kmm.feedback.j;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    @NotNull
    public final String a() {
        j r0 = j.a;
        String r1 = r0.a().getPackageManager().getPackageInfo(r0.a().getPackageName(), 0).versionName;
        Intrinsics.checkNotNullExpressionValue(r1, "FeedbackManager.appConte…            ).versionName");
        return r1;
    }

    @NotNull
    public final String b() {
        Object r0 = j.a.a().getSystemService("connectivity");
        if ((r0 instanceof ConnectivityManager) == true) goto L5;
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L5:
        if (Build.VERSION.SDK_INT < 23) goto L7;
        NetworkInfo r1 = ((ConnectivityManager) r0).getActiveNetworkInfo();
    L8:
        if (r1 != null) goto L10;
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L10:
        if (r1.getType() != 0) goto L16;
        String r2 = r1.getSubtypeName();
        if (r2 != null) goto L15;
        return "";
    L15:
        return r2;
    L16:
        String r3 = r1.getTypeName();
        if (r3 != null) goto L20;
        return "";
    L20:
        return r3;
    L7:
        r1 = null;
        goto L8
    }

    @NotNull
    public final String c() {
        String r0 = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(r0, "RELEASE");
        return r0;
    }

    @NotNull
    public final String d() {
        String r0 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r0, "MODEL");
        return r0;
    }

    @NotNull
    public final String e() {
        Object r0 = j.a.a().getSystemService("phone");
        if ((r0 instanceof TelephonyManager) == false) goto L6;
        String r1 = ((TelephonyManager) r0).getSimOperatorName();
        Intrinsics.checkNotNullExpressionValue(r1, "manager.simOperatorName");
        return r1;
    L6:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    }

    public final long f() {
        return System.currentTimeMillis();
    }
}
