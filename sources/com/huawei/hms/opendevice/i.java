package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.aaid.encrypt.PushEncrypter;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.support.log.HMSLog;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class i extends PushPreferences {
    public static final String TAG = "i";
    public Context b;

    public i(Context r2) {
        super(r2, "push_client_self_info");
        this.b = r2;
    }

    public static i a(Context r1) {
        return new i(r1);
    }

    public String a(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L10;
        return "";
    L10:
        return PushEncrypter.decrypter(this.b, getString(r5));
    L7:
        e = move-exception;
        HMSLog.e(TAG, "getSecureData" + e.getMessage());
        return "";
    }

    public void a() {
        Map<String, ?> r0 = getAll();
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        if (r0.keySet().isEmpty() == true) goto L25;
        Iterator<String> r1 = r0.keySet().iterator();
    L9:
        if (r1.hasNext() == false) goto L26;
        String r2 = r1.next();
        if ("push_kit_auto_init_enabled".equals(r2) == true) goto L9;
        if ("_proxy_init".equals(r2) == true) goto L9;
        removeKey(r2);
        goto L9
    L26:
        return;
    }

    public boolean a(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L10;
        return false;
    L10:
        return saveString(r4, PushEncrypter.encrypter(this.b, r5));
    L7:
        e = move-exception;
        HMSLog.e(TAG, "saveSecureData" + e.getMessage());
        return false;
    }

    public String b(String r4) {
    L9:
        e = move-exception;
        HMSLog.e(TAG, "getSecureData" + e.getMessage());
        return "";
    L3:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return a("token_info_v2");
    L8:
        return a(r4);
    }

    public boolean b(String r3, String r4) {
    L9:
        e = move-exception;
        HMSLog.e(TAG, "saveSecureData" + e.getMessage());
        return false;
    L3:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return a("token_info_v2", r4);
    L8:
        return a(r3, r4);
    }

    public boolean c(String r4) {
    L9:
        e = move-exception;
        HMSLog.e(TAG, "removeToken" + e.getMessage());
        return false;
    L3:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return removeKey("token_info_v2");
    L8:
        return removeKey(r4);
    }
}
