package com.huawei.agconnect.config.impl;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.android.HwBuildEx;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes4.dex */
public class e implements g {
    private final d a;
    private SecretKey b;

    e(d r1) {
        this.a = r1;
        a();
    }

    private SecretKey a() {
        String r1 = this.a.a("/code/code1", null);     // Catch: Throwable -> L10
        String r2 = this.a.a("/code/code2", null);     // Catch: Throwable -> L10
        String r3 = this.a.a("/code/code3", null);     // Catch: Throwable -> L10
        String r4 = this.a.a("/code/code4", null);     // Catch: Throwable -> L10
        if (r1 == null) goto L12;
        if (r2 == null) goto L12;
        if (r3 == null) goto L12;
        if (r4 == null) goto L12;
        this.b = i.a(Hex.decodeHexString(r1), Hex.decodeHexString(r2), Hex.decodeHexString(r3), Hex.decodeHexString(r4), HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L10
    L12:
        return this.b;
    L10:
        Log.e("ExclamationMark", "Exception when reading the 'K&I' for 'Config'.");
        this.b = null;
        goto L12
    }

    public static boolean a(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L7:
        return false;
    L5:
        if (Pattern.matches("^\\[!([A-Fa-f0-9]*)]", r1) == false) goto L7;
        return true;
    }

    static String b(String r2) {
        Matcher r3 = Pattern.compile("^\\[!([A-Fa-f0-9]*)]").matcher(r2);     // Catch: Throwable -> L8
        if (r3.find() == false) goto L7;
        return r3.group(1);
    L7:
        return "";
    L8:
        Log.e("ExclamationMark", "getRawString exception");
        return "";
    }

    @Override // com.huawei.agconnect.config.impl.g
    public String a(String r4, String r5) {
        if (this.b != null) goto L8;
        String r6 = "mKey is null, return default value";
    L5:
        Log.e("ExclamationMark", r6);
        return r5;
    L8:
        if (a(r4) == true) goto L13;
        return r5;
    L13:
        return new String(i.a(this.b, Hex.decodeHexString(b(r4))), "UTF-8");
    L11:
        r6 = "UnsupportedEncodingException||GeneralSecurityException||IllegalArgumentException";
        goto L5
    }
}
