package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.annotations.ExtraProperty;

/* JADX INFO: loaded from: classes2.dex */
@ExtraProperty
public @interface Protobuf {

    public static final enum IntEncoding extends Enum<IntEncoding> {
        private static final /* synthetic */ IntEncoding[] $VALUES = null;
        public static final IntEncoding DEFAULT = null;
        public static final IntEncoding FIXED = null;
        public static final IntEncoding SIGNED = null;

        static {
            IntEncoding r0 = new IntEncoding("DEFAULT", 0);
            DEFAULT = r0;
            IntEncoding r1 = new IntEncoding("SIGNED", 1);
            SIGNED = r1;
            IntEncoding r3 = new IntEncoding("FIXED", 2);
            FIXED = r3;
            $VALUES = new IntEncoding[]{r0, r1, r3};
        }

        private IntEncoding(String r1, int r2) {
            super(r1, r2);
        }

        public static IntEncoding valueOf(String r1) {
            return (IntEncoding) Enum.valueOf(IntEncoding.class, r1);
        }

        public static IntEncoding[] values() {
            return (IntEncoding[]) $VALUES.clone();
        }
    }

    IntEncoding intEncoding() default IntEncoding.DEFAULT;

    int tag();
}
