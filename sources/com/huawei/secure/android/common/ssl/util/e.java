package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.os.AsyncTask;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class e extends AsyncTask<Context, Integer, Boolean> {
    private static final String a = null;

    static {
        a = e.class.getSimpleName();
    }

    public e() {
    }

    protected Boolean a(Context... r7) {
        long r0 = System.currentTimeMillis();
        InputStream r8 = BksUtil.getBksFromTss(r7[0]);     // Catch: Exception -> L5
    L7:
        g.a(a, "doInBackground: get bks from hms tss cost : " + (System.currentTimeMillis() - r0) + " ms");
        if (r8 == null) goto L12;
        f.a(r8);
        return Boolean.TRUE;
    L12:
        return Boolean.FALSE;
    L5:
        e = move-exception;
        g.b(a, "doInBackground: exception : " + e.getMessage());
        r8 = null;
        goto L7
    }

    protected void a(Boolean r2) {
        if (r2.booleanValue() == false) goto L5;
        g.c(a, "onPostExecute: upate done");
        return;
    L5:
        g.b(a, "onPostExecute: upate failed");
    }

    protected void a(Integer... r2) {
        g.c(a, "onProgressUpdate");
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ Boolean doInBackground(Context[] r1) {
        return a(r1);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(Boolean r1) {
        a(r1);
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        g.a(a, "onPreExecute");
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onProgressUpdate(Integer[] r1) {
        a(r1);
    }
}
