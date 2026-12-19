package com.xiaomi.push;

import android.net.Uri;
import android.text.TextUtils;
import java.security.InvalidParameterException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class ab {
    public static String a(String r3) {
        return String.valueOf(aa.a(MessageDigest.getInstance("SHA1").digest(r3.getBytes("UTF-8"))));
    L7:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a("CloudCoder.hash4SHA1 ", e);
        throw new IllegalStateException("failed to SHA1");
    }

    public static String a(String r4, String r5, Map<String, String> r6, String r7) {
        if (TextUtils.isEmpty(r7) == true) goto L27;
        ArrayList r0 = new ArrayList();
        if (r4 == null) goto L7;
        r0.add(r4.toUpperCase());
    L7:
        if (r5 == null) goto L9;
        r0.add(Uri.parse(r5).getEncodedPath());
    L9:
        boolean r8 = true;
        if (r6 != null) goto L12;
    L17:
        r0.add(r7);
        StringBuilder r9 = new StringBuilder();
        Iterator r10 = r0.iterator();
    L19:
        if (r10.hasNext() == false) goto L25;
        String r1 = (String) r10.next();
        if (r8 == true) goto L23;
        r9.append('&');
    L23:
        r9.append(r1);
        r8 = false;
        goto L19
    L25:
        return a(r9.toString());
    L12:
        if (r6.isEmpty() == true) goto L17;
        Iterator r11 = new TreeMap(r6).entrySet().iterator();
    L15:
        if (r11.hasNext() == false) goto L17;
        Map.Entry r2 = (Map.Entry) r11.next();
        r0.add(String.format("%s=%s", new Object[]{r2.getKey(), r2.getValue()}));
        goto L15
    L27:
        throw new InvalidParameterException("security is not nullable");
    }
}
