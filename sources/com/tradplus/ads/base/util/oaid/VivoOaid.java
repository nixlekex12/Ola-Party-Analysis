package com.tradplus.ads.base.util.oaid;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class VivoOaid {
    String a;
    private boolean c;
    private Context context;

    public VivoOaid(Context r2) {
        this.c = false;
        this.a = null;
        this.context = r2;
    }

    public final String getOaid() {
        String r0 = null;
        Uri r3 = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");     // Catch: Throwable -> L10 Exception -> L12
        Cursor r1 = this.context.getContentResolver().query(r3, null, null, null, null);     // Catch: Throwable -> L10 Exception -> L12
        if (r1 != null) goto L6;
    L14:
        return r0;
    L6:
        if (r1.moveToNext() == false) goto L8;
        r0 = r1.getString(r1.getColumnIndex("value"));     // Catch: Throwable -> L10 Exception -> L12
    L8:
        r1.close();     // Catch: Throwable -> L10 Exception -> L12
    L12:
        e = move-exception;
        e.printStackTrace();
        goto L14
    }
}
