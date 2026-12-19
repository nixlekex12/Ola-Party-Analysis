package com.yy.hiidostatis.inner.util.cipher;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static final ThreadLocal<Cipher> b = null;
    private final byte[] a;

    /* JADX INFO: renamed from: com.yy.hiidostatis.inner.util.cipher.a$a, reason: collision with other inner class name */
    static class C1018a extends ThreadLocal<Cipher> {
        C1018a() {
        }

        protected Cipher a() {
            return Cipher.getInstance("AES/CBC/NoPadding");
        L4:
            e = move-exception;
            throw new RuntimeException(e);
        }

        @Override // java.lang.ThreadLocal
        protected /* bridge */ /* synthetic */ Cipher initialValue() {
            return a();
        }
    }

    static {
        b = new C1018a();
    }

    public a(byte[] r2) {
        if (r2 == null) goto L7;
        this.a = d.a(r2);
        return;
    L7:
        throw new IllegalArgumentException("Key is null");
    }

    private IvParameterSpec a() {
        byte[] r0 = this.a;
        byte[] r1 = new byte[r0.length];
        System.arraycopy(r0, 0, r1, 0, r0.length);
        return new IvParameterSpec(r1);
    }

    private byte[] d(byte[] r4) {
        int r0 = r4.length % 16;
        if (r0 != 0) goto L5;
        return r4;
    L5:
        if (r0 != 0) goto L7;
        int r1 = r4.length;
    L8:
        byte[] r2 = new byte[r1];
        System.arraycopy(r4, 0, r2, 0, r4.length);
        return r2;
    L7:
        r1 = (r4.length + 16) - r0;
        goto L8
    }

    public byte[] b(byte[] r6, int r7, int r8) throws Exception {
        Cipher r0 = b.get();     // Catch: Throwable -> L4
        r0.init(2, new SecretKeySpec(this.a, "AES"), a());     // Catch: Throwable -> L4
        return r0.doFinal(r6, r7, r8);
    L4:
        th = move-exception;
        throw new Exception(th);
    }

    public byte[] c(byte[] r5) throws Exception {
        Cipher r0 = b.get();     // Catch: Throwable -> L4
        r0.init(1, new SecretKeySpec(this.a, "AES"), a());     // Catch: Throwable -> L4
        return r0.doFinal(d(r5));
    L4:
        th = move-exception;
        throw new Exception(th);
    }
}
