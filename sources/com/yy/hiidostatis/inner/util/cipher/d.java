package com.yy.hiidostatis.inner.util.cipher;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static final char[] a = null;
    private static final ThreadLocal<MessageDigest> b = null;

    static class a extends ThreadLocal<MessageDigest> {
        a() {
        }

        protected MessageDigest a() {
            return MessageDigest.getInstance("MD5");
        L4:
            e = move-exception;
            throw new RuntimeException(e);
        }

        @Override // java.lang.ThreadLocal
        protected /* bridge */ /* synthetic */ MessageDigest initialValue() {
            return a();
        }
    }

    static {
        a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        b = new a();
    }

    public static byte[] a(byte[] r1) {
        MessageDigest r0 = b.get();
        r0.reset();
        r0.update(r1);
        return r0.digest();
    }
}
