package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC29741t {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 18);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{25, 95, 67, 90, 91, 103, 96, 122, 107, 124, 125, 122, 103, 122, 103, 111, 98, 3, 20, 6, 16, 3, 21, 20, 21, 46, 7, 24, 21, 20, 30};
    }

    static {
        A01 = new String[]{"SZD1gnuwYC0ZDT5XCpN5wGg04vpvlXtv", "38Pkme0hctlwOycqXgIFmSt4EwGMsPu", "PZ5YSJhnqoOlFoXIJ", "MKZOkal4amZt32sY0duMnYWyMVrdvNv7", "PmMqC", "MtvBWYcgrX5nN2Ecp9gb0xGXALHF8kJ8", "836OSMulKGxVhnpon", "Ud77gBKi5ZcurXFgX0oEk2YfAMQgAhDP"};
        A01();
    }

    public static void A02(C3780Yn r12, C30856c r13, FS r14) {
        r13.A0c(new C30836a(r14.A10().A01(), C3551Po.A04, C3551Po.A04, r14.A0S(), A00(17, 14, 99)));
        boolean r6 = r14.A0m();
        if (r6 == false) goto L5;
        C6Y r3 = new C6Y(r14.A0M(), r14.A0S(), A00(17, 14, 99));
        r3.A04 = true;
        r3.A03 = A00(0, 5, 37);
        r13.A0X(r3);
    L5:
        boolean isDSL = C3585Qw.A03();
        boolean r4 = C3369Ih.A2R(r12, isDSL);
        C6Y r7 = new C6Y(r14.A0x().A0D().A08(), r14.A0S(), A00(17, 14, 99), r14.A0x().A0D().A05());
        if (r6 == false) goto L13;
        if (r4 == true) goto L13;
        r13.A0X(r7);
    L9:
        r13.A0c(new C30836a(r14.A0x().A0D().A07(), AbstractC29691o.A00(r14.A0x().A0D()), AbstractC29691o.A01(r14.A0x().A0D()), r14.A0S(), A00(17, 14, 99)));
        Iterator<String> r5 = r14.A0x().A0G().A01().iterator();
    L10:
        boolean isDSL2 = r5.hasNext();
        if (isDSL2 == false) goto L14;
        String url = r5.next();
        r13.A0c(new C30836a(url, -1, -1, r14.A0S(), A00(17, 14, 99)));
        goto L10
    L14:
        return;
    L13:
        r13.A0a(r7);
        goto L9
    }

    public static void A03(C3780Yn r13, C30856c r14, FS r15) {
        int r7 = 0;
        Iterator<C1G> r6 = r15.A14().iterator();
    L4:
        if (r6.hasNext() == false) goto L21;
        C1G r0 = r6.next();
        C30836a r8 = new C30836a(r0.A0D().A07(), AbstractC29691o.A00(r0.A0D()), AbstractC29691o.A01(r0.A0D()), r15.A0S(), A00(5, 12, 28));
        if (r7 != 0) goto L20;
        r14.A0b(r8);
    L8:
        Iterator<String> r5 = r0.A0G().A01().iterator();
    L9:
        boolean r4 = r5.hasNext();
        String[] r3 = A01;
        String r2 = r3[2];
        String r1 = r3[6];
        if (r2.length() != r1.length()) goto L12;
        String[] r9 = A01;
        r9[0] = "d4OGgqInyGax2uUwuJ6rocUy9OK0g6RJ";
        r9[7] = "8ZRzgNChvbJeQD0ONiajCC1PQNrhJWUQ";
        if (r4 == false) goto L17;
        r14.A0c(new C30836a(r5.next(), -1, -1, r15.A0S(), A00(5, 12, 28)));
        goto L9
    L17:
        if (TextUtils.isEmpty(r0.A0D().A08()) == true) goto L19;
        new C6Y(r0.A0D().A08(), r15.A0S(), A00(5, 12, 28), r0.A0D().A05()).A04 = false;
    L19:
        r7 = r7 + 1;
        goto L4
    L12:
        throw new RuntimeException();
    L20:
        r14.A0c(r8);
        goto L8
    }
}
