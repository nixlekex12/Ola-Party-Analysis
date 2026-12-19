package com.tradplus.ads.base.util.oaid;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class MeizuOaid {
    private Context context;

    public MeizuOaid(Context r1) {
        this.context = r1;
    }

    public final void getOaid(OaidCallback r9) {
        this.context.getPackageManager().getPackageInfo("com.meizu.flyme.openidsdk", 0);     // Catch: Throwable -> L5
    L7:
        Uri r3 = Uri.parse("content://com.meizu.flyme.openidsdk/");
        String r1 = null;
        Cursor r2 = this.context.getContentResolver().query(r3, null, null, new String[]{"oaid"}, null);     // Catch: Throwable -> L22
        if (r2 != null) goto L12;
    L17:
        if (r9 == null) goto L19;
        r9.onSuccuss(r1, false);     // Catch: Throwable -> L22
    L19:
        if (r2 == null) goto L21;
        r2.close();     // Catch: Throwable -> L22
    L21:
        String r0 = "Empty";
    L25:
        if (TextUtils.isEmpty(r1) == false) goto L33;
        if (r9 == null) goto L34;
        r9.onFail(r0);
        return;
    L34:
        return;
    L33:
        return;
    L12:
        if (r2.isClosed() == true) goto L17;
        r2.moveToFirst();     // Catch: Throwable -> L22
        int r4 = r2.getColumnIndex("value");     // Catch: Throwable -> L22
        if (r4 <= 0) goto L17;
        r1 = r2.getString(r4);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        r0 = th.getMessage();
    L5:
        th = move-exception;
        th.printStackTrace();
        goto L7
    }
}
