package com.apm.insight.runtime;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private static j a;

    static {
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x004b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:25:0x004b */
    public static JSONArray a(String r8) {
        Closeable r1 = null;
        if (TextUtils.isEmpty(r8) == false) goto L31;
        return null;
    L31:
        JSONArray r0 = new JSONArray();     // Catch: Throwable -> L17 IOException -> L19
        BufferedReader r2 = new BufferedReader(new FileReader(r8));     // Catch: Throwable -> L17 IOException -> L19
        File r3 = new File(r8);     // Catch: IOException -> L15 Throwable -> L24
        if (r3.length() <= 512000) goto L9;
        r2.skip(r3.length() - 512000);     // Catch: IOException -> L15 Throwable -> L24
    L9:
        String r9 = r2.readLine();     // Catch: IOException -> L15 Throwable -> L24
        if (r9 == null) goto L13;
        r0.put(r9);     // Catch: IOException -> L15 Throwable -> L24
        goto L9
    L13:
        com.apm.insight.l.k.a(r2);
        return r0;
    L15:
        e = e;
    L21:
        e.printStackTrace();     // Catch: Throwable -> L24
        com.apm.insight.l.k.a(r2);
        return null;
    L19:
        e = e;
        r2 = null;
    L17:
        th = th;
    L26:
        com.apm.insight.l.k.a(r1);
        throw th;
    L24:
        th = th;
        r1 = r2;
        goto L26
    }

    public static void a(j r0) {
        a = r0;
    }

    public static JSONArray b(String r4) {
        if (a == null) goto L16;
        if (com.apm.insight.i.f().equals(r4) == false) goto L16;
        return a(a.a());
    L8:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
    L16:
        return a(com.apm.insight.l.f.a(r4, com.apm.insight.i.i().getLogcatDumpCount(), com.apm.insight.i.i().getLogcatLevel()).getAbsolutePath());
    L13:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        return null;
    }
}
