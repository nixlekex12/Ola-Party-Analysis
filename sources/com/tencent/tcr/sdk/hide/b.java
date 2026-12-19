package com.tencent.tcr.sdk.hide;

import android.os.Process;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ d d;

    public b(d r1, int r2, String r3, String r4) {
        this.d = r1;
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Override // java.lang.Runnable
    public void run() {
        d r0 = this.d;
        int r1 = this.a;
        String r2 = this.b;
        String r3 = this.c;
        r0.getClass();
        if (r1 != 2) goto L5;
        char r4 = 'V';
    L19:
        if (com.tencent.component.utils.j.a() >= 314572800) goto L22;
        r0.a(r0.b(), 1);
    L22:
        if (r0.e != null) goto L24;
    L36:
    L30:
        e = move-exception;
        Log.e("LogFileWriter", "createWriter failed： " + e);
    L33:
        if (r0.e == null) goto L38;
        r0.e.write(d.h.format(Long.valueOf(System.currentTimeMillis())) + " " + r4 + " " + Process.myPid() + " " + Process.myTid() + " " + r2 + " " + r3.trim() + '\n');
        return;
    L38:
        return;
    L27:
        if (r0.e != null) goto L33;
        r0.a();     // Catch: IOException -> L30
        goto L33
    L24:
        if (r0.f.length() < 20971520) goto L36;
        r0.e.flush();
        r0.e.close();
        r0.e = null;
        goto L36
    L5:
        if (r1 != 3) goto L7;
        r4 = 'D';
        goto L19
    L7:
        if (r1 != 4) goto L9;
        r4 = 'I';
        goto L19
    L9:
        if (r1 != 5) goto L11;
        r4 = 'W';
        goto L19
    L11:
        if (r1 == 6) goto L13;
        r4 = 0;
        goto L19
    L13:
        r4 = 'E';
        goto L19
    }
}
