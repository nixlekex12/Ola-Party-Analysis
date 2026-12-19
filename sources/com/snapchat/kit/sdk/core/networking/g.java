package com.snapchat.kit.sdk.core.networking;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import okhttp3.CertificatePinner;

/* JADX INFO: loaded from: classes4.dex */
class g {
    private static final List<String> a = null;

    static {
        a = Arrays.asList(new String[]{"sha256/1XUWswVGCeFUaI5FKrhY7R+dIrDXIzTtDy/WDGcjAoY=", "sha256/8ca6Zwz8iOTfUpc8rkIPCgid1HQUT+WAbEIAZOFZEik=", "sha256/uUwZgwDOxcBXrQcntwu+kYFpkiVkOaezL0WYEZ3anJc=", "sha256/I/Lt/z7ekCWanjD0Cvj5EqXls2lOaThEA0H2Bg4BT/o=", "sha256/Wd8xe/qfTwq3ylFNd3IpaqLHZbh2ZNCLluVzmeNkcpw=", "sha256/O4rGMvpV1NfGyWRRTZ6v92jubDQNBdwlK+E35oZJ9qo=", "sha256/i7WTqTvh0OioIruIfFR4kMPnBqrS2rdiVPl/s2uC/CY=", "sha256/WoiWRyIOVNa9ihaBciRSC7XHjliYS9VwUGOIud4PB18=", "sha256/r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E=", "sha256/Fe7TOVlLME+M+Ee0dzcdjW/sYfTbKwGvWJ58U7Ncrkw="});
    }

    static synchronized CertificatePinner a() {
        monitor-enter(g.class);
        CertificatePinner.Builder r1 = new CertificatePinner.Builder();     // Catch: Throwable -> L21
        String r2 = Uri.parse("https://api.snapkit.com").getHost();     // Catch: NullPointerException -> L18 Throwable -> L21
        goto L20
    L7:
        if (TextUtils.isEmpty(r2) == false) goto L11;
        CertificatePinner r3 = r1.build();     // Catch: Throwable -> L21
        monitor-exit(g.class);
        return r3;
    L11:
        Iterator<String> r4 = a.iterator();     // Catch: Throwable -> L21
    L13:
        if (r4.hasNext() == false) goto L15;
        r1.add(r2, new String[]{r4.next()});     // Catch: Throwable -> L21
        goto L13
    L15:
        CertificatePinner r5 = r1.build();     // Catch: Throwable -> L21
        monitor-exit(g.class);
        return r5;
    L20:
        return r1.build();
    L21:
        th = move-exception;
        throw th;
    }
}
