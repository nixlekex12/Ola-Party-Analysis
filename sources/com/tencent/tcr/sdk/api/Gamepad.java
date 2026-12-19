package com.tencent.tcr.sdk.api;

/* JADX INFO: loaded from: classes4.dex */
public interface Gamepad {

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.api.Gamepad$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static enum KeyType extends Enum<KeyType> {
        private static final /* synthetic */ KeyType[] $VALUES = null;
        public static final KeyType LS = null;
        public static final KeyType LT = null;
        public static final KeyType RS = null;
        public static final KeyType RT = null;

        static {
            final String r1 = "LS";
            final int r2 = 0;
            KeyType r0 = new AnonymousClass1(r1, r2);
            LS = r0;
            final String r3 = "RS";
            final int r4 = 1;
            KeyType r5 = new AnonymousClass2(r3, r4);
            RS = r5;
            final String r6 = "LT";
            final int r7 = 2;
            KeyType r8 = new AnonymousClass3(r6, r7);
            LT = r8;
            final String r9 = "RT";
            final int r10 = 3;
            KeyType r11 = new AnonymousClass4(r9, r10);
            RT = r11;
            $VALUES = new KeyType[]{r0, r5, r8, r11};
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

    void connectGamepad();

    void disconnectGamepad();

    void onGamepadKey(int r1, boolean r2);

    void onGamepadStick(KeyType r1, int r2, int r3);

    void onGamepadTrigger(KeyType r1, int r2, boolean r3);
}
