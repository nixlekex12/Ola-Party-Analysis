package com.tencent.tcr.sdk.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public interface Mouse {

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.api.Mouse$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static enum CursorStyle extends Enum<CursorStyle> {
        private static final /* synthetic */ CursorStyle[] $VALUES = null;
        public static final CursorStyle HUGE = null;
        public static final CursorStyle NORMAL = null;

        static {
            final String r1 = "NORMAL";
            final int r2 = 0;
            CursorStyle r0 = new AnonymousClass1(r1, r2);
            NORMAL = r0;
            final String r3 = "HUGE";
            final int r4 = 1;
            CursorStyle r5 = new AnonymousClass2(r3, r4);
            HUGE = r5;
            $VALUES = new CursorStyle[]{r0, r5};
        }

        private CursorStyle(String r1, int r2) {
            super(r1, r2);
        }

        public /* synthetic */ CursorStyle(String r1, int r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        public static CursorStyle valueOf(String r1) {
            return (CursorStyle) Enum.valueOf(CursorStyle.class, r1);
        }

        public static CursorStyle[] values() {
            return (CursorStyle[]) $VALUES.clone();
        }
    }

    public static enum KeyType extends Enum<KeyType> {
        private static final /* synthetic */ KeyType[] $VALUES = null;
        public static final KeyType BACKWARD = null;
        public static final KeyType FORWARD = null;
        public static final KeyType LEFT = null;
        public static final KeyType MIDDLE = null;
        public static final KeyType RIGHT = null;

        static {
            final String r1 = "LEFT";
            final int r2 = 0;
            KeyType r0 = new AnonymousClass1(r1, r2);
            LEFT = r0;
            final String r3 = "RIGHT";
            final int r4 = 1;
            KeyType r5 = new AnonymousClass2(r3, r4);
            RIGHT = r5;
            final String r6 = "MIDDLE";
            final int r7 = 2;
            KeyType r8 = new AnonymousClass3(r6, r7);
            MIDDLE = r8;
            final String r9 = "FORWARD";
            final int r10 = 3;
            KeyType r11 = new AnonymousClass4(r9, r10);
            FORWARD = r11;
            final String r12 = "BACKWARD";
            final int r13 = 4;
            KeyType r14 = new AnonymousClass5(r12, r13);
            BACKWARD = r14;
            $VALUES = new KeyType[]{r0, r5, r8, r11, r14};
        }

        private KeyType(String r1, int r2) {
            super(r1, r2);
        }

        public /* synthetic */ KeyType(String r1, int r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        public static KeyType valueOf(String r1) {
            return (KeyType) Enum.valueOf(KeyType.class, r1);
        }

        public static KeyType[] values() {
            return (KeyType[]) $VALUES.clone();
        }
    }

    void onMouseDeltaMove(int r1, int r2);

    void onMouseKey(KeyType r1, boolean r2);

    void onMouseMoveTo(int r1, int r2);

    void onMouseScroll(float r1);

    void setMouseCursorStyle(@NonNull CursorStyle r1);
}
