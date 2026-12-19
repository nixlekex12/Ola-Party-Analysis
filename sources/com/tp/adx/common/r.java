package com.tp.adx.common;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class r implements Runnable {
    public final /* synthetic */ q a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;

    public class a implements q {
        public final /* synthetic */ r a;

        public a(r r1) {
            this.a = r1;
        }

        @Override // com.tp.adx.common.q
        public void a(String r2) {
            this.a.a.a("no oaid");
        }

        @Override // com.tp.adx.common.q
        public void a(String r2, boolean r3) {
            q r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }
    }

    public r(q r1, String r2, Context r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        q r0 = new a(this);
        String r1 = this.b;     // Catch: Throwable -> L64
        byte r2 = -1;
        switch(r1.hashCode()) {
            case -2053026509: goto L28;
            case -1712043046: goto L25;
            case -602397472: goto L22;
            case 2018896: goto L19;
            case 2432928: goto L16;
            case 73239724: goto L13;
            case 630905871: goto L10;
            case 2141820391: goto L7;
            default: goto L30;
        };     // Catch: Throwable -> L64
    L30:
        switch(r2) {
            case 0: goto L61;
            case 1: goto L60;
            case 2: goto L60;
            case 3: goto L59;
            case 4: goto L58;
            case 5: goto L57;
            case 6: goto L57;
            case 7: goto L32;
            default: goto L31;
        };     // Catch: Throwable -> L64
    L31:
        r0 = this.a;     // Catch: Throwable -> L64
        String r3 = "TradPlus get oaid failded";
    L56:
        r0.a(r3);     // Catch: Throwable -> L64
        return;
    L32:
        Context r4 = this.c;     // Catch: Throwable -> L64
        r4.getPackageManager().getPackageInfo("com.meizu.flyme.openidsdk", 0);     // Catch: Throwable -> L35
    L37:
        Uri r6 = Uri.parse("content://com.meizu.flyme.openidsdk/");     // Catch: Throwable -> L64
        ContentResolver r5 = r4.getContentResolver();     // Catch: Throwable -> L64
        r3 = "Empty";
        String r7 = null;
        Cursor r8 = r5.query(r6, null, null, new String[]{"oaid"}, null);     // Catch: Throwable -> L52
        if (r8 != null) goto L43;
    L48:
        r0.a(r7, false);     // Catch: Throwable -> L52
        if (r8 == null) goto L55;
        r8.close();     // Catch: Throwable -> L52
    L55:
        if (TextUtils.isEmpty(r7) == true) goto L56;
        return;
    L43:
        if (r8.isClosed() == true) goto L48;
        r8.moveToFirst();     // Catch: Throwable -> L52
        int r9 = r8.getColumnIndex("value");     // Catch: Throwable -> L52
        if (r9 <= 0) goto L48;
        r7 = r8.getString(r9);     // Catch: Throwable -> L52
    L52:
        th = move-exception;
        r3 = th.getMessage();     // Catch: Throwable -> L64
        goto L55
    L35:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L64
        goto L37
    L57:
        new b(this.c).a(r0);     // Catch: Throwable -> L64
        return;
    L58:
        new x(this.c).a(r0);     // Catch: Throwable -> L64
        return;
    L59:
        h r10 = new h(this.c);     // Catch: Throwable -> L64
        r10.d = r0;     // Catch: Throwable -> L64
        r10.b();     // Catch: Throwable -> L64
        return;
    L60:
        new t(this.c).a(r0);     // Catch: Throwable -> L64
        return;
    L61:
        new c(this.c).a(r0);     // Catch: Throwable -> L64
        return;
    L7:
        if (r1.equals("HUAWEI") == false) goto L30;
        r2 = 3;
        goto L30
    L10:
        if (r1.equals("MOTOLORA") == false) goto L30;
        r2 = 6;
        goto L30
    L13:
        if (r1.equals("MEIZU") == false) goto L30;
        r2 = 7;
        goto L30
    L16:
        if (r1.equals("OPPO") == false) goto L30;
        r2 = 1;
        goto L30
    L19:
        if (r1.equals("ASUS") == false) goto L30;
        r2 = 0;
        goto L30
    L22:
        if (r1.equals("ONEPLUS") == false) goto L30;
        r2 = 2;
        goto L30
    L25:
        if (r1.equals("SAMSUNG") == false) goto L30;
        r2 = 4;
        goto L30
    L28:
        if (r1.equals("LENOVO") == false) goto L30;
        r2 = 5;
    L64:
        th = move-exception;
        q r11 = this.a;
        if (r11 == null) goto L81;
        r11.a(th.getMessage());
        return;
    }
}
