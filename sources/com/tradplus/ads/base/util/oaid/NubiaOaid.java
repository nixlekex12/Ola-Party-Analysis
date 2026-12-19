package com.tradplus.ads.base.util.oaid;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.appsflyer.internal.v;
import com.tradplus.ads.base.util.PrivacyDataInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class NubiaOaid {
    private Context context;

    public NubiaOaid(Context r1) {
        this.context = r1;
    }

    public final String getOaid() {
        Uri r1 = Uri.parse("content://cn.nubia.identity/identity");     // Catch: Exception -> L17 Exception -> L19
        if (PrivacyDataInfo.getInstance().getOSVersion() <= 17) goto L10;
        ContentProviderClient r2 = this.context.getContentResolver().acquireContentProviderClient(r1);     // Catch: Exception -> L17 Exception -> L19
        Bundle r3 = r2.call("getOAID", null, null);     // Catch: Exception -> L17 Exception -> L19
        if (PrivacyDataInfo.getInstance().getOSVersion() < 24) goto L9;
        v.a(r2);     // Catch: Exception -> L17 Exception -> L19
    L11:
        int r4 = -1;
        if (r3 == null) goto L14;
        r4 = r3.getInt("code", -1);     // Catch: Exception -> L17 Exception -> L19
    L14:
        if (r4 != 0) goto L24;
        return r3.getString("id");
    L24:
        return "";
    L9:
        r2.release();     // Catch: Exception -> L17 Exception -> L19
        goto L11
    L10:
        r3 = this.context.getContentResolver().call(r1, "getOAID", null, null);     // Catch: Exception -> L17 Exception -> L19
    L17:
        e = move-exception;
        e.printStackTrace();
        return "";
    }
}
