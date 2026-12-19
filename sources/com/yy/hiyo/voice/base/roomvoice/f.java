package com.yy.hiyo.voice.base.roomvoice;

import android.os.SystemClock;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes9.dex */
public class f {
    private long a;
    private int b;

    public f() {
    }

    public boolean a() {
        long r0 = SystemClock.elapsedRealtime() - this.a;
        if (r0 > 0) goto L5;
    L10:
        return false;
    L5:
        if (r0 >= 3000) goto L10;
        if (this.b <= 30) goto L10;
        m.d("RoomUpdateTrace", "isTraceUnNormal!!!!!!! dur:%d, count:%d", new Object[]{Long.valueOf(r0), Integer.valueOf(this.b)});
        return true;
    }

    public void b() {
        long r0 = SystemClock.elapsedRealtime();
        long r2 = this.a;
        if (r2 != 0) goto L5;
    L8:
        this.b = 0;
        this.a = r0;
    L9:
        this.b++;
        return;
    L5:
        if ((r0 - r2) > 3000) goto L8;
        if ((r0 - r2) >= 0) goto L9;
        goto L8
    }
}
