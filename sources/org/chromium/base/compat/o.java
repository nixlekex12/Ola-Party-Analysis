package org.chromium.base.compat;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.NetworkCapabilities;
import android.net.TransportInfo;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.util.Set;
import org.chromium.base.annotations.VerifiesOnQ;

/* JADX INFO: loaded from: classes10.dex */
@VerifiesOnQ
@TargetApi(AvailableCode.HMS_IS_SPOOF)
public final class o {
    public static Set<String> a(Context r0) {
        return m.a(r0);
    }

    public static TransportInfo b(NetworkCapabilities r0) {
        return n.a(r0);
    }
}
