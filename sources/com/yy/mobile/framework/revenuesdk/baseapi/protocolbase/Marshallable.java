package com.yy.mobile.framework.revenuesdk.baseapi.protocolbase;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes10.dex */
public class Marshallable extends d {

    public static final enum ELenType extends Enum<ELenType> {
        private static final /* synthetic */ ELenType[] $VALUES = null;
        public static final ELenType E_INT16 = null;
        public static final ELenType E_INT32 = null;
        public static final ELenType E_INT64 = null;
        public static final ELenType E_NONE = null;

        static {
            ELenType r0 = new ELenType("E_INT16", 0);
            E_INT16 = r0;
            ELenType r1 = new ELenType("E_INT32", 1);
            E_INT32 = r1;
            ELenType r3 = new ELenType("E_INT64", 2);
            E_INT64 = r3;
            ELenType r5 = new ELenType("E_NONE", 3);
            E_NONE = r5;
            $VALUES = new ELenType[]{r0, r1, r3, r5};
        }

        private ELenType(String r1, int r2) {
            super(r1, r2);
        }

        public static ELenType valueOf(String r1) {
            return (ELenType) Enum.valueOf(ELenType.class, r1);
        }

        public static ELenType[] values() {
            return (ELenType[]) $VALUES.clone();
        }
    }

    public Marshallable() {
    }

    public final String e() throws Exception {
        int r0 = this.a.remaining();
        byte[] r1 = new byte[r0];
        a(r0);
        this.a.get(r1);
        return new String(r1, "UTF-8");
    }

    public final void f(String r2) {
        if (r2 == null) goto L11;
        byte[] r3 = r2.getBytes("utf-8");     // Catch: UnsupportedEncodingException -> L5
    L7:
        this.a.put(r3);
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        r3 = new byte[0];
        goto L7
    }
}
