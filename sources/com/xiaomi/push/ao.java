package com.xiaomi.push;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ao {

    public static class a extends an {
        public a() {
            super(1);
        }

        @Override // com.xiaomi.push.an
        public String a(Context r3, String r4, List<x> r5) {
            if (r5 != null) goto L6;
            URL r6 = new URL(r4);
        L5:
            return y.a(r3, r6);
        L6:
            Uri.Builder r7 = Uri.parse(r4).buildUpon();
            Iterator<x> r8 = r5.iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            x r0 = r8.next();
            r7.appendQueryParameter(r0.a(), r0.b());
            goto L8
        L10:
            r6 = new URL(r7.toString());
            goto L5
        }
    }

    static int a(int r1, int r2) {
        return (((((r2 + 243) / 1448) * 132) + 1080) + r1) + r2;
    }

    static int a(int r1, int r2, int r3) {
        return ((((((r2 + CrashConfig.DEFAULT_MAX_NO_OF_LINES) / 1448) * 132) + 1011) + r2) + r1) + r3;
    }

    private static int a(an r2, String r3, List<x> r4, String r5) {
        if (r2.a() != 1) goto L7;
        return a(r3.length(), a(r5));
    L7:
        if (r2.a() != 2) goto L10;
        int r6 = a(r4);
        return a(r3.length(), r6, a(r5));
    L10:
        return -1;
    }

    static int a(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L8;
        return 0;
    L8:
        return r2.getBytes("UTF-8").length;
    L7:
        return 0;
    }

    static int a(List<x> r3) {
        Iterator<x> r4 = r3.iterator();
        int r0 = 0;
    L4:
        if (r4.hasNext() == false) goto L12;
        x r1 = r4.next();
        if (TextUtils.isEmpty(r1.a()) == true) goto L9;
        r0 = r0 + r1.a().length();
    L9:
        if (TextUtils.isEmpty(r1.b()) == true) goto L4;
        r0 = r0 + r1.b().length();
        goto L4
    L12:
        return r0 * 2;
    }

    public static String a(Context r2, String r3, List<x> r4) {
        return a(r2, r3, r4, new a(), true);
    }

    public static String a(Context r20, String r21, List<x> r22, an r23, boolean r24) {
        if (y.m704a(r20) == true) goto L64;
    L55:
        return null;
    L64:
        ArrayList<String> r4 = new ArrayList();     // Catch: MalformedURLException -> L53
        if (r24 == false) goto L10;
        ag r6 = ak.a().m262a(r21);     // Catch: MalformedURLException -> L53
        if (r6 == null) goto L9;
        r4 = r6.a(r21);     // Catch: MalformedURLException -> L53
    L9:
        ag r13 = r6;
    L12:
        if (r4.contains(r21) == true) goto L14;
        r4.add(r21);     // Catch: MalformedURLException -> L53
    L14:
        Iterator<String> r5 = r4.iterator();     // Catch: MalformedURLException -> L53
        String r7 = null;
    L15:
        if (r5.hasNext() == false) goto L77;
        String r14 = r5.next();     // Catch: MalformedURLException -> L53
        if (r22 == null) goto L20;
        ArrayList r15 = new ArrayList(r22);     // Catch: MalformedURLException -> L53
    L21:
        long r16 = System.currentTimeMillis();     // Catch: MalformedURLException -> L53
    L46:
        e = move-exception;
        IOException r18 = e;
        String r0 = r7;
    L48:
        if (r13 == null) goto L50;
        r13.a(r14, System.currentTimeMillis() - r16, a(r23, r14, r15, r0), r18);     // Catch: MalformedURLException -> L53
    L50:
        r18.printStackTrace();     // Catch: MalformedURLException -> L53
        r7 = r0;
        goto L15
    L23:
        if (r23.m273a(r20, r14, r15) == false) goto L52;
        String r12 = r23.a(r20, r14, r15);     // Catch: IOException -> L46
    L43:
        e = e;
        String r19 = r12;
    L45:
        String r110 = r19;
        r18 = e;
        r0 = r110;
        goto L48
    L27:
        if (TextUtils.isEmpty(r12) == false) goto L28;
        if (r13 == null) goto L41;
        r19 = r12;
        r13.a(r14, System.currentTimeMillis() - r16, a(r23, r14, r15, r12), null);     // Catch: IOException -> L39
    L42:
        r7 = r19;
    L39:
        e = e;
        goto L45
    L41:
        r19 = r12;
        goto L42
    L28:
        if (r13 == null) goto L76;
        r13.a(r14, System.currentTimeMillis() - r16, a(r23, r14, r15, r12));     // Catch: IOException -> L31
    L31:
        e = move-exception;
        r18 = e;
        r0 = r12;
    L76:
        return r12;
    L52:
        return r7;
    L20:
        r15 = null;
        goto L21
    L77:
        return r7;
    L10:
        r13 = null;
    L53:
        e = move-exception;
        e.printStackTrace();
        goto L55
    }
}
