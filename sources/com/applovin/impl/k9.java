package com.applovin.impl;

import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class k9 implements x7 {
    public static final x7.c d = null;
    private final UUID a;
    private final MediaDrm b;
    private int c;

    private static class a {
        public static boolean a(MediaDrm r0, String r1) {
            return kz.a(r0, r1);
        }
    }

    static {
        d = new jz();
    }

    private k9(UUID r4) {
        a1.a(r4);
        a1.a(!r2.b.equals(r4), "Use C.CLEARKEY_UUID instead");
        this.a = r4;
        MediaDrm r0 = new MediaDrm(a(r4));
        this.b = r0;
        this.c = 1;
        if (r2.d.equals(r4) == true) goto L5;
        return;
    L5:
        if (e() == false) goto L9;
        a(r0);
        return;
    }

    private static w6.b a(UUID r8, List r9) {
        if (r2.d.equals(r8) == true) goto L7;
    L5:
        return (w6.b) r9.get(0);
    L7:
        if (yp.a >= 28) goto L9;
    L26:
        int r10 = 0;
    L28:
        if (r10 >= r9.size()) goto L5;
        w6.b r1 = (w6.b) r9.get(r10);
        int r3 = fi.d((byte[]) a1.a(r1.f));
        int r4 = yp.a;
        if (r4 >= 23) goto L33;
        if (r3 != 0) goto L33;
        return r1;
    L33:
        if (r4 < 23) goto L36;
        if (r3 != 1) goto L36;
        return r1;
    L36:
        r10 = r10 + 1;
        goto L28
    L9:
        if (r9.size() <= 1) goto L26;
        w6.b r11 = (w6.b) r9.get(0);
        int r2 = 0;
        int r5 = 0;
    L12:
        if (r2 >= r9.size()) goto L20;
        w6.b r6 = (w6.b) r9.get(r2);
        byte[] r7 = (byte[]) a1.a(r6.f);
        if (yp.a(r6.d, r11.d) == false) goto L26;
        if (yp.a(r6.c, r11.c) == false) goto L26;
        if (fi.a(r7) == false) goto L26;
        r5 = r5 + r7.length;
        r2 = r2 + 1;
        goto L12
    L20:
        byte[] r12 = new byte[r5];
        int r13 = 0;
        int r14 = 0;
    L22:
        if (r13 >= r9.size()) goto L25;
        byte[] r15 = (byte[]) a1.a(((w6.b) r9.get(r13)).f);
        int r16 = r15.length;
        System.arraycopy(r15, 0, r12, r14, r16);
        r14 = r14 + r16;
        r13 = r13 + 1;
        goto L22
    L25:
        return r11.a(r12);
    }

    private static String a(UUID r2, String r3) {
        if (yp.a < 26) goto L5;
    L12:
        return r3;
    L5:
        if (r2.c.equals(r2) == false) goto L12;
        if ("video/mp4".equals(r3) == false) goto L9;
        return "cenc";
    L9:
        if ("audio/mp4".equals(r3) == false) goto L12;
        return "cenc";
    }

    private static UUID a(UUID r2) {
        if (yp.a < 27) goto L5;
        return r2;
    L5:
        if (r2.c.equals(r2) == true) goto L7;
        return r2;
    L7:
        return r2.b;
    }

    private static void a(MediaDrm r2) {
        r2.setPropertyString("securityLevel", "L3");
    }

    public static /* synthetic */ void a(k9 r0, x7.b r1, MediaDrm r2, byte[] r3, int r4, int r5, byte[] r6) {
        r0.a(r1, r2, r3, r4, r5, r6);
    }

    private /* synthetic */ void a(x7.b r7, MediaDrm r8, byte[] r9, int r10, int r11, byte[] r12) {
        r7.a(this, r9, r10, r11, r12);
    }

    private static byte[] a(UUID r1, byte[] r2) {
        if (r2.c.equals(r1) == true) goto L5;
        return r2;
    L5:
        return g3.a(r2);
    }

    private static /* synthetic */ x7 b(UUID r2) {
        return c(r2);
    L4:
        kc.b("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + r2 + ".");
        return new e7();
    }

    private static byte[] b(UUID r3, byte[] r4) {
        UUID r0 = r2.e;
        if (r0.equals(r3) == false) goto L10;
        byte[] r1 = fi.a(r4, r3);
        if (r1 == null) goto L8;
        r4 = r1;
    L8:
        r4 = fi.a(r0, e(r4));
    L10:
        if (yp.a >= 23) goto L14;
        if (r2.d.equals(r3) == false) goto L14;
    L25:
        byte[] r5 = fi.a(r4, r3);
        if (r5 == null) goto L28;
        return r5;
    L28:
        return r4;
    L14:
        if (r0.equals(r3) == false) goto L28;
        if ("Amazon".equals(yp.c) == false) goto L28;
        String r2 = yp.d;
        if ("AFTB".equals(r2) == true) goto L25;
        if ("AFTS".equals(r2) == true) goto L25;
        if ("AFTM".equals(r2) == true) goto L25;
        if ("AFTT".equals(r2) == false) goto L28;
        goto L25
    }

    public static k9 c(UUID r2) {
        return new k9(r2);
    L7:
        e = move-exception;
        throw new tp(1, e);
    L4:
        e = move-exception;
        throw new tp(2, e);
    }

    public static /* synthetic */ x7 d(UUID r0) {
        return b(r0);
    }

    private static boolean e() {
        return "ASUS_Z00AD".equals(yp.d);
    }

    private static byte[] e(byte[] r7) {
        yg r0 = new yg(r7);
        int r1 = r0.m();
        short r2 = r0.o();
        short r3 = r0.o();
        if (r2 != 1) goto L14;
        if (r3 != 1) goto L14;
        short r5 = r0.o();
        Charset r6 = Charsets.UTF_16LE;
        String r4 = r0.a(r5, r6);
        if (r4.contains("<LA_URL>") == false) goto L9;
        return r7;
    L9:
        int r8 = r4.indexOf("</DATA>");
        if (r8 != (-1)) goto L12;
        kc.d("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
    L12:
        String r9 = r4.substring(0, r8) + "<LA_URL>https://x</LA_URL>" + r4.substring(r8);
        int r10 = r1 + 52;
        ByteBuffer r11 = ByteBuffer.allocate(r10);
        r11.order(ByteOrder.LITTLE_ENDIAN);
        r11.putInt(r10);
        r11.putShort(r2);
        r11.putShort(r3);
        r11.putShort((short) (r9.length() * 2));
        r11.put(r9.getBytes(r6));
        return r11.array();
    L14:
        kc.c("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
        return r7;
    }

    @Override // com.applovin.impl.x7
    public x7.a a(byte[] r9, List r10, int r11, HashMap r12) {
        w6.b r0 = null;
        if (r10 == null) goto L5;
        r0 = a(this.a, r10);
        byte[] r4 = b(this.a, (byte[]) a1.a(r0.f));
        String r5 = a(this.a, r0.d);
    L6:
        MediaDrm.KeyRequest r13 = this.b.getKeyRequest(r9, r4, r5, r11, r12);
        byte[] r14 = a(this.a, r13.getData());
        String r15 = r13.getDefaultUrl();
        if ("https://x".equals(r15) == false) goto L10;
        r15 = "";
    L10:
        if (TextUtils.isEmpty(r15) == false) goto L16;
        if (r0 == null) goto L16;
        if (TextUtils.isEmpty(r0.c) == true) goto L16;
        r15 = r0.c;
    L16:
        if (yp.a < 23) goto L18;
        int r16 = hz.a(r13);
    L20:
        return new x7.a(r14, r15, r16);
    L18:
        r16 = Integer.MIN_VALUE;
        goto L20
    L5:
        r4 = null;
        r5 = null;
        goto L6
    }

    public String a(String r2) {
        return this.b.getPropertyString(r2);
    }

    @Override // com.applovin.impl.x7
    public synchronized void a() {
        monitor-enter(this);
        int r0 = this.c - 1;     // Catch: Throwable -> L8
        this.c = r0;     // Catch: Throwable -> L8
        if (r0 != 0) goto L6;
        this.b.release();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.x7
    public void a(final x7.b r3) {
        MediaDrm r0 = this.b;
        if (r3 != null) goto L5;
        MediaDrm.OnEventListener r4 = null;
    L6:
        r0.setOnEventListener(r4);
        return;
    L5:
        r4 = new iz(this, r3);
        goto L6
    }

    @Override // com.applovin.impl.x7
    public void a(byte[] r2) {
        this.b.provideProvisionResponse(r2);
    }

    @Override // com.applovin.impl.x7
    public void a(byte[] r2, byte[] r3) {
        this.b.restoreKeys(r2, r3);
    }

    @Override // com.applovin.impl.x7
    public boolean a(byte[] r3, String r4) {
        if (yp.a >= 31) goto L5;
        MediaCrypto r0 = new MediaCrypto(this.a, r3);     // Catch: MediaCryptoException -> L13
        boolean r5 = r0.requiresSecureDecoderComponent(r4);     // Catch: Throwable -> L10
        r0.release();
        return r5;
    L10:
        th = move-exception;
        r0.release();
        throw th;
    L13:
        return true;
    L5:
        return a.a(this.b, r4);
    }

    @Override // com.applovin.impl.x7
    public x7.d b() {
        MediaDrm.ProvisionRequest r0 = this.b.getProvisionRequest();
        return new x7.d(r0.getData(), r0.getDefaultUrl());
    }

    @Override // com.applovin.impl.x7
    public Map b(byte[] r2) {
        return this.b.queryKeyStatus(r2);
    }

    @Override // com.applovin.impl.x7
    public byte[] b(byte[] r3, byte[] r4) {
        if (r2.c.equals(this.a) == false) goto L6;
        r4 = g3.b(r4);
    L6:
        return this.b.provideKeyResponse(r3, r4);
    }

    @Override // com.applovin.impl.x7
    public int c() {
        return 2;
    }

    @Override // com.applovin.impl.x7
    public void c(byte[] r2) {
        this.b.closeSession(r2);
    }

    @Override // com.applovin.impl.x7
    public /* bridge */ /* synthetic */ x4 d(byte[] r1) {
        return f(r1);
    }

    @Override // com.applovin.impl.x7
    public byte[] d() {
        return this.b.openSession();
    }

    public j9 f(byte[] r4) {
        if (yp.a < 21) goto L5;
    L9:
        boolean r0 = false;
    L11:
        return new j9(a(this.a), r4, r0);
    L5:
        if (r2.d.equals(this.a) == false) goto L9;
        if ("L3".equals(a("securityLevel")) == false) goto L9;
        r0 = true;
        goto L11
    }
}
