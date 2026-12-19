package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.cz;
import com.xiaomi.push.dl;
import com.xiaomi.push.dm;
import com.xiaomi.push.dp;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.dv;
import com.xiaomi.push.dw;
import com.xiaomi.push.dx;
import com.xiaomi.push.dz;
import com.xiaomi.push.eb;
import com.xiaomi.push.ed;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;

/* JADX INFO: loaded from: classes4.dex */
public class bt {
    public static ef a(Context r1, dq r2) {
        if (r2.m503b() == false) goto L6;
        return null;
    L6:
        byte[] r3 = r2.m501a();
        ef r4 = a(r2.a(), r2.f424b);
        if (r4 == null) goto L9;
        ee.a(r4, r3);
    L9:
        return r4;
    }

    private static ef a(cz r1, boolean r2) {
        switch(bu.a[r1.ordinal()]) {
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L8;
            case 10: goto L7;
            default: goto L4;
        };
    L4:
        return null;
    L8:
        if (r2 == true) goto L10;
        dm r3 = new dm();
        r3.a(true);
        return r3;
    L10:
        return new dt();
    L7:
        return new dp();
    L14:
        return new dw();
    L16:
        return new dp();
    L18:
        return new dl();
    L20:
        return new dx();
    L22:
        return new ed();
    L24:
        return new dz();
    L26:
        return new eb();
    L28:
        return new dv();
    }
}
