package com.huawei.hms.hatool;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.huawei.secure.android.common.encrypt.hash.SHA;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class v0 {
    public static final String[] a = null;

    static {
        a = new String[]{"e2f856b9f9a4fd4cb2795aeaf83268e4bff189aaec05d691ffde76e075b82648", "173cf86fe9894a0f70dadd09d4fd88c380836099d4939f8c3754361bdc16a32b", "b368b110e3b565fe97c91f786e11bc48754cc8e4e6f21d8a94a68ac6ad67aaaf", "db48223fd9e143f7e133c57f5d08a4e38549ce3ebd921fe3b4003c26e5e35bed", "4bdecdf772491e35c4e8b48f88aee22bae1311984f2e1da4dfad0b78ee7f5163", "3081a0adab3018d57165e6dd24074bdbac640f6dbe21a9e24d3474a87ebf38b8", "db53fcdc9ab71e9bdd4eab257fe1aba7989ad2b24fbe3a85dfef72ea1dd6bae2", "d80f18e8081b624cc64985f87f70118f1702985d2e10dbc985ee7be334fd3c7d", "5fed96c85bd58c58aadbd465c172a4c9a794d8eb2f86cbc7bcee6caf4c7a2c5f", "07ff9b7aeeff969173c45b285fe0fecdbaae244576ff7a2796a36f1c0c11adb4", "92974c6802419e4d18b5ec536cbfa167b8e8eff09ec4c8510a5b95750b1e0c82", "403f14ad2f0e5eb3c4f3a0bcd5c1592cc4492662ad53191c92905255d4990656", "4230baa077b401374d0fc012375047e79ea0790d58d095ef18d97d95470c738d", "f8d927750a0952ffb5bd87dfb83d781ae65f7bed043a7886d1d3cdcfc94bb77a", "e9702f1e92e97fce49cdf81a5fa730a4e913554d09b3fe41e1d8a7fba00a8459", "24fbae40bcd50b759b26e3ba0f46aa25e932fa7da05f226d75ec507bcf53bce5"};
    }

    @TargetApi(9)
    public static String a(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L19;
        y.c("hmsSdk", "url is null");
        return r4;
    L19:
    L16:
        e = move-exception;
        y.b("hmsSdk", "getHostByURI error : " + e.getMessage());
        return null;
    L8:
        if (URLUtil.isNetworkUrl(r4) == true) goto L10;
    L14:
        y.b("hmsSdk", "url don't starts with https");     // Catch: URISyntaxException -> L16
        return null;
    L10:
        if (r4.toLowerCase(Locale.US).startsWith("http:") == true) goto L14;
        return new URI(r4).getHost();
    }

    public static String a(String r3, int r4) {
        if (TextUtils.isEmpty(r3) == true) goto L15;
        if (r4 <= 0) goto L15;
        String[] r5 = r3.split("\\.");
        if (r5.length >= r4) goto L10;
        return "";
    L10:
        StringBuffer r0 = new StringBuffer();
        r0.append(r5[r5.length - r4]);
        int r1 = 1;
    L11:
        if (r1 >= r4) goto L14;
        r0.append(".");
        r0.append(r5[(r5.length - r4) + r1]);
        r1 = r1 + 1;
        goto L11
    L14:
        return r0.toString();
    L15:
        y.c("hmsSdk", "url is null");
        return r3;
    }

    public static boolean a(String r3, String r4, int r5) {
        String r6 = a(r3);
        if (TextUtils.isEmpty(r6) == false) goto L5;
    L29:
        String r7 = "url or whitelistHash is null";
    L10:
        y.b("hmsSdk", r7);
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L29;
        String r8 = a(r6, r5);
        if (TextUtils.isEmpty(r8) == false) goto L13;
        r7 = "get urlLastNStr is null";
        goto L10
    L13:
        if (r4.equals(SHA.sha256Encrypt(r6)) == false) goto L17;
        return true;
    L17:
        if (r4.equals(SHA.sha256Encrypt(r8)) == true) goto L30;
        return false;
    L30:
        String r9 = r6.substring(0, r6.length() - r8.length());     // Catch: Exception -> L23 IndexOutOfBoundsException -> L26
        if (r9.endsWith(".") == true) goto L21;
        return false;
    L21:
        return r9.matches("^[A-Za-z0-9.-]+$");
    L26:
        e = e;
        StringBuilder r10 = new StringBuilder();
        String r11 = "IndexOutOfBoundsException";
    L25:
        r10.append(r11);
        r10.append(e.getMessage());
        r7 = r10.toString();
    L23:
        e = e;
        r10 = new StringBuilder();
        r11 = "Exception : ";
        goto L25
    }

    public static boolean b(String r7) {
        if (k1.a.booleanValue() == false) goto L5;
        return true;
    L5:
        String[] r0 = a;
        int r2 = r0.length;
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L11;
        if (a(r7, r0[r4], 2) == true) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return true;
    L11:
        return false;
    }
}
