package com.tradplus.ads.base.util.oaid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.Signature;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.AdConfig;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class OppoOaid {
    ServiceConnection c;
    private Context context;
    OppoOaidInterface oppoOaidInterface;

    public OppoOaid(Context r2) {
        this.c = new AnonymousClass1(this);
        this.context = r2;
    }

    private String getOaid(String r10) {
        String r0 = this.context.getPackageName();
        String r1 = null;
        Signature[] r2 = this.context.getPackageManager().getPackageInfo(r0, 64).signatures;     // Catch: Exception -> L5
    L7:
        if (r2 == null) goto L21;
        if (r2.length <= 0) goto L21;
        int r3 = 0;
        byte[] r4 = r2[0].toByteArray();
        MessageDigest r5 = MessageDigest.getInstance("SHA1");     // Catch: Exception -> L18
        if (r5 == null) goto L21;
        byte[] r6 = r5.digest(r4);     // Catch: Exception -> L18
        StringBuilder r7 = new StringBuilder();     // Catch: Exception -> L18
        int r8 = r6.length;     // Catch: Exception -> L18
    L14:
        if (r3 >= r8) goto L16;
        r7.append(Integer.toHexString((r6[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 256).substring(1, 3));     // Catch: Exception -> L18
        r3 = r3 + 1;     // Catch: Exception -> L18
        goto L14
    L16:
        r1 = r7.toString();     // Catch: Exception -> L18
    L18:
        e = move-exception;
        e.printStackTrace();
    L21:
        return ((OppoOaidInterface.OppoOaidBinder.OppoOaidInterfaceImpl) this.oppoOaidInterface).getOaid(r0, r1, r10);
    L5:
        e = move-exception;
        e.printStackTrace();
        r2 = null;
        goto L7
    }

    public final String getOaid(OaidCallback r6) {
        String r2 = "";
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        return "";
    L5:
        Intent r0 = new Intent();
        r0.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        r0.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        if (this.context.bindService(r0, this.c, 1) == false) goto L18;
        SystemClock.sleep(3000);     // Catch: Throwable -> L10
    L13:
        if (this.oppoOaidInterface == null) goto L18;
        r2 = getOaid("OUID");
        if (r6 == null) goto L18;
        r6.onSuccuss(r2, false);
    L10:
        th = move-exception;
        th.printStackTrace();
    L18:
        if (TextUtils.isEmpty(r2) == false) goto L21;
        if (r6 == null) goto L21;
        r6.onFail("Empty");
    L21:
        return r2;
    }
}
