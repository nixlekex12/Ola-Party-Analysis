package com.ycloud.toolbox.transition;

import com.ycloud.api.common.h;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static long a(List<h> r4) {
        if (r4 != null) goto L5;
        return 0;
    L5:
        int r0 = 0;
        int r1 = 0;
    L7:
        if (r0 >= r4.size()) goto L10;
        r1 = (int) (((int) (r1 + ((r4.get(r0).b * 1000.0f) * 1000.0f))) - ((r4.get(r0).c * 1000.0f) * 1000.0f));
        r0 = r0 + 1;
        goto L7
    L10:
        return r1;
    }

    public static long b(long r4, List<h> r6, int r7) {
        if (r6 != null) goto L4;
        return r4;
    L4:
        long r0 = 0;
        int r2 = 0;
    L6:
        if (r2 >= r7) goto L9;
        r0 = (long) (((long) (r0 + ((r6.get(r2).b * 1000.0f) * 1000.0f))) - ((r6.get(r2).c * 1000.0f) * 1000.0f));
        r2 = r2 + 1;
        goto L6
    L9:
        return (long) ((r0 + r4) - ((r6.get(r7).c * 1000.0f) * 1000.0f));
    }

    public static a c(long r7, List<h> r9) {
        if (r9 != null) goto L4;
        return null;
    L4:
        if (r9.size() == 0) goto L25;
        long r0 = 0;
        int r2 = 0;
    L8:
        if (r0 >= r7) goto L12;
        int r5 = r2 + 1;
        if (r5 >= r9.size()) goto L12;
        r0 = (long) (((long) (r0 + ((r9.get(r5 - 1).b * 1000.0f) * 1000.0f))) - ((r9.get(r5).c * 1000.0f) * 1000.0f));
        r2 = r5;
    L12:
        if (r2 <= 0) goto L15;
        if (r0 <= r7) goto L15;
        r0 = (long) (((long) (r0 - ((r9.get(r2 - 1).b * 1000.0f) * 1000.0f))) + ((r9.get(r2).c * 1000.0f) * 1000.0f));
        r2 = r2 - 1;
    L15:
        long r8 = r7 - r0;
        a r1 = new a();
        if (r8 >= ((r9.get(r2).c * 1000.0f) * 1000.0f)) goto L18;
        int r3 = r2 - 1;
        r1.a = r3;
        r1.b = ((long) (((r9.get(r3).b * 1000.0f) * 1000.0f) - ((r9.get(r2).c * 1000.0f) * 1000.0f))) + r8;
    L19:
        r1.c = r8;
        return r1;
    L18:
        r1.a = r2;
        r1.b = r8;
        r8 = -1;
        goto L19
    L25:
        return null;
    }
}
