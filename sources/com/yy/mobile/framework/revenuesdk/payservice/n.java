package com.yy.mobile.framework.revenuesdk.payservice;

import android.content.Context;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class n {

    class a implements Comparator<com.yy.mobile.framework.revenuesdk.payapi.e> {
        a() {
        }

        public int a(com.yy.mobile.framework.revenuesdk.payapi.e r4, com.yy.mobile.framework.revenuesdk.payapi.e r5) {
            if (r4.a() >= r5.a()) goto L5;
            return 1;
        L5:
            return -1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.yy.mobile.framework.revenuesdk.payapi.e r1, com.yy.mobile.framework.revenuesdk.payapi.e r2) {
            return a(r1, r2);
        }
    }

    private static String a(long r2) {
        return "SP_NAME_PAID_PRODUCTS" + r2;
    }

    public static List<com.yy.mobile.framework.revenuesdk.payapi.e> b(Context r3, long r4) {
        LinkedList r0 = new LinkedList();
        Iterator<Map.Entry<String, ?>> r5 = r3.getSharedPreferences(a(r4), 0).getAll().entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        Map.Entry<String, ?> r6 = r5.next();
        String r7 = r6.getKey();
        r0.add(new com.yy.mobile.framework.revenuesdk.payapi.e(r7, Long.parseLong(r6.getValue().toString())));     // Catch: Exception -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L4
    L10:
        Collections.sort(r0, new a());
        return r0;
    }

    public static void c(Context r0, long r1, String r3) {
        r0.getSharedPreferences(a(r1), 0).edit().putLong(r3, System.currentTimeMillis()).commit();
    }
}
