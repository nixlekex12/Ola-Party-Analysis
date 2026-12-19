package com.xiaomi.push.service;

import com.huawei.hms.framework.common.ContainerUtils;
import com.inmobi.ads.controllers.PublisherCallbacks;

/* JADX INFO: loaded from: classes4.dex */
public class bh {
    private static int a = 8;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f723a;
    private int b;
    private int c;
    private int d;

    static {
    }

    public bh() {
        this.d = -666;
        this.f723a = new byte[256];
        this.c = 0;
        this.b = 0;
    }

    public static int a(byte r0) {
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return r0 + PublisherCallbacks.NORMAL_FLOW;
    }

    private void a() {
        this.c = 0;
        this.b = 0;
    }

    private void a(int r8, byte[] r9, boolean r10) {
        int r0 = r9.length;
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= 256) goto L6;
        this.f723a[r2] = (byte) r2;
        r2 = r2 + 1;
        goto L4
    L6:
        this.c = 0;
        this.b = 0;
    L7:
        int r3 = this.b;
        if (r3 >= r8) goto L10;
        int r5 = ((this.c + a(this.f723a[r3])) + a(r9[this.b % r0])) % 256;
        this.c = r5;
        a(this.f723a, this.b, r5);
        this.b++;
        goto L7
    L10:
        if (r8 == 256) goto L12;
        this.d = ((this.c + a(this.f723a[r8])) + a(r9[r8 % r0])) % 256;
    L12:
        if (r10 == false) goto L24;
        StringBuilder r11 = new StringBuilder();
        r11.append("S_");
        int r12 = r8 - 1;
        r11.append(r12);
        r11.append(":");
    L14:
        if (r1 > r8) goto L16;
        r11.append(" ");
        r11.append(a(this.f723a[r1]));
        r1 = r1 + 1;
        goto L14
    L16:
        r11.append("   j_");
        r11.append(r12);
        r11.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r11.append(this.c);
        r11.append("   j_");
        r11.append(r8);
        r11.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r11.append(this.d);
        r11.append("   S_");
        r11.append(r12);
        r11.append("[j_");
        r11.append(r12);
        r11.append("]=");
        r11.append(a(this.f723a[this.c]));
        r11.append("   S_");
        r11.append(r12);
        r11.append("[j_");
        r11.append(r8);
        r11.append("]=");
        r11.append(a(this.f723a[this.d]));
        if (this.f723a[1] == 0) goto L19;
        r11.append("   S[1]!=0");
    L19:
        com.xiaomi.channel.commonutils.logger.b.m189a(r11.toString());
        return;
    }

    private void a(byte[] r3) {
        a(256, r3, false);
    }

    private static void a(byte[] r2, int r3, int r4) {
        byte r0 = r2[r3];
        r2[r3] = r2[r4];
        r2[r4] = r0;
    }

    public static byte[] a(String r4, String r5) {
        byte[] r6 = com.xiaomi.push.aa.m247a(r4);
        byte[] r7 = r5.getBytes();
        byte[] r0 = new byte[(r6.length + 1) + r7.length];
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= r6.length) goto L6;
        r0[r2] = r6[r2];
        r2 = r2 + 1;
        goto L4
    L6:
        r0[r6.length] = 95;
    L8:
        if (r1 >= r7.length) goto L10;
        r0[(r6.length + 1) + r1] = r7[r1];
        r1 = r1 + 1;
        goto L8
    L10:
        return r0;
    }

    public static byte[] a(byte[] r0, String r1) {
        return a(r0, com.xiaomi.push.aa.m247a(r1));
    }

    public static byte[] a(byte[] r4, byte[] r5) {
        byte[] r0 = new byte[r5.length];
        bh r1 = new bh();
        r1.a(r4);
        r1.a();
        int r6 = 0;
    L4:
        if (r6 >= r5.length) goto L6;
        r0[r6] = (byte) (r5[r6] ^ r1.m661a());
        r6 = r6 + 1;
        goto L4
    L6:
        return r0;
    }

    public static byte[] a(byte[] r5, byte[] r6, boolean r7, int r8, int r9) {
        if (r8 < 0) goto L16;
        if (r8 > r6.length) goto L16;
        if ((r8 + r9) > r6.length) goto L16;
        int r0 = 0;
        if (r7 == true) goto L10;
        byte[] r10 = new byte[r9];
        int r1 = 0;
    L11:
        bh r2 = new bh();
        r2.a(r5);
        r2.a();
    L12:
        if (r0 >= r9) goto L14;
        r10[r1 + r0] = (byte) (r6[r8 + r0] ^ r2.m661a());
        r0 = r0 + 1;
        goto L12
    L14:
        return r10;
    L10:
        r10 = r6;
        r1 = r8;
    L16:
        throw new IllegalArgumentException("start = " + r8 + " len = " + r9);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    byte m661a() {
        int r0 = (this.b + 1) % 256;
        this.b = r0;
        int r1 = (this.c + a(this.f723a[r0])) % 256;
        this.c = r1;
        a(this.f723a, this.b, r1);
        byte[] r2 = this.f723a;
        return r2[(a(r2[this.b]) + a(this.f723a[this.c])) % 256];
    }
}
