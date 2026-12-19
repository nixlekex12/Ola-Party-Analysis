package org.chromium.base.compat;

import android.annotation.TargetApi;
import android.content.pm.PackageInfo;
import android.net.LinkProperties;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import com.huawei.hms.adapter.internal.AvailableCode;
import org.chromium.base.annotations.VerifiesOnP;

/* JADX INFO: loaded from: classes10.dex */
@TargetApi(AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
@VerifiesOnP
public final class l {
    public static long a(PackageInfo r2) {
        return androidx.core.content.pm.d.a(r2);
    }

    public static String b(LinkProperties r0) {
        return j.a(r0);
    }

    public static SignalStrength c(TelephonyManager r0) {
        return com.huawei.hms.framework.common.b.a(r0);
    }

    public static boolean d(LinkProperties r0) {
        return k.a(r0);
    }
}
