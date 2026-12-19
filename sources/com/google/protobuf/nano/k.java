package com.google.protobuf.nano;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class k {
    public static final boolean[] EMPTY_BOOLEAN_ARRAY = null;
    public static final byte[] EMPTY_BYTES = null;
    public static final byte[][] EMPTY_BYTES_ARRAY = null;
    public static final double[] EMPTY_DOUBLE_ARRAY = null;
    public static final float[] EMPTY_FLOAT_ARRAY = null;
    public static final int[] EMPTY_INT_ARRAY = null;
    public static final long[] EMPTY_LONG_ARRAY = null;
    public static final String[] EMPTY_STRING_ARRAY = null;
    static final int TAG_TYPE_BITS = 3;
    static final int TAG_TYPE_MASK = 7;
    static final int WIRETYPE_END_GROUP = 4;
    static final int WIRETYPE_FIXED32 = 5;
    static final int WIRETYPE_FIXED64 = 1;
    static final int WIRETYPE_LENGTH_DELIMITED = 2;
    static final int WIRETYPE_START_GROUP = 3;
    static final int WIRETYPE_VARINT = 0;

    static {
        EMPTY_INT_ARRAY = new int[0];
        EMPTY_LONG_ARRAY = new long[0];
        EMPTY_FLOAT_ARRAY = new float[0];
        EMPTY_DOUBLE_ARRAY = new double[0];
        EMPTY_BOOLEAN_ARRAY = new boolean[0];
        EMPTY_STRING_ARRAY = new String[0];
        EMPTY_BYTES_ARRAY = new byte[0][];
        EMPTY_BYTES = new byte[0];
    }

    private k() {
    }

    public static final int getRepeatedFieldArrayLength(a r3, int r4) throws IOException {
        int r0 = r3.getPosition();
        r3.skipField(r4);
        int r1 = 1;
    L4:
        if (r3.readTag() != r4) goto L6;
        r3.skipField(r4);
        r1 = r1 + 1;
        goto L4
    L6:
        r3.rewindToPosition(r0);
        return r1;
    }

    public static int getTagFieldNumber(int r0) {
        return r0 >>> 3;
    }

    static int getTagWireType(int r0) {
        return r0 & 7;
    }

    static int makeTag(int r0, int r1) {
        return (r0 << 3) | r1;
    }

    public static boolean parseUnknownField(a r0, int r1) throws IOException {
        return r0.skipField(r1);
    }
}
