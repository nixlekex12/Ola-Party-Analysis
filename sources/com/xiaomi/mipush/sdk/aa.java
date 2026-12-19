package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.cz;
import com.xiaomi.push.dk;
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
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class aa {
    protected static <T extends ef<T, ?>> dq a(Context r7, T r8, cz r9) {
        return a(r7, r8, r9, !r9.equals(cz.a), r7.getPackageName(), a.m195a(r7).m196a());
    }

    protected static <T extends ef<T, ?>> dq a(Context r7, T r8, cz r9, boolean r10, String r11, String r12) {
        return a(r7, r8, r9, r10, r11, r12, true);
    }

    protected static <T extends ef<T, ?>> dq a(Context r4, T r5, cz r6, boolean r7, String r8, String r9, boolean r10) {
        byte[] r11 = ee.a(r5);
        if (r11 != null) goto L7;
        String r12 = "invoke convertThriftObjectToBytes method, return null.";
    L5:
        com.xiaomi.channel.commonutils.logger.b.m189a(r12);
        return null;
    L7:
        dq r1 = new dq();
        if (r7 == false) goto L16;
        String r13 = a.m195a(r4).d();
        if (TextUtils.isEmpty(r13) == false) goto L18;
        r12 = "regSecret is empty, return null";
        goto L5
    L18:
        r11 = com.xiaomi.channel.commonutils.android.b.b(com.xiaomi.push.aa.m247a(r13), r11);     // Catch: Exception -> L15
    L15:
        com.xiaomi.channel.commonutils.logger.b.d("encryption error. ");
    L16:
        dk r14 = new dk();
        r14.f346a = 5;
        r14.f347a = "fakeid";
        r1.a(r14);
        r1.a(ByteBuffer.wrap(r11));
        r1.a(r6);
        r1.b(r10);
        r1.b(r8);
        r1.a(r7);
        r1.a(r9);
        return r1;
    }

    public static ef a(Context r1, dq r2) {
        if (r2.m503b() == false) goto L12;
        byte[] r0 = g.a(r1, r2, c.b);
        if (r0 != null) goto L17;
        r0 = com.xiaomi.push.aa.m247a(a.m195a(r1).d());
    L17:
        byte[] r3 = com.xiaomi.channel.commonutils.android.b.a(r0, r2.m501a());     // Catch: Exception -> L9
    L13:
        ef r4 = a(r2.a(), r2.f424b);
        if (r4 == null) goto L16;
        ee.a(r4, r3);
    L16:
        return r4;
    L9:
        e = move-exception;
        throw new o("the aes decrypt failed.", e);
    L12:
        r3 = r2.m501a();
        goto L13
    }

    private static ef a(cz r1, boolean r2) {
        switch(ab.a[r1.ordinal()]) {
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

    protected static <T extends ef<T, ?>> dq b(Context r7, T r8, cz r9, boolean r10, String r11, String r12) {
        return a(r7, r8, r9, r10, r11, r12, false);
    }
}
