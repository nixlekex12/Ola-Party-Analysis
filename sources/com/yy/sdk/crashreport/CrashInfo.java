package com.yy.sdk.crashreport;

/* JADX INFO: loaded from: classes10.dex */
public class CrashInfo extends ReportInfo {

    public static final enum CrashType extends Enum<CrashType> {
        private static final /* synthetic */ CrashType[] $VALUES = null;
        public static final CrashType CrashTypeCS = null;
        public static final CrashType CrashTypeFlutter = null;
        public static final CrashType CrashTypeJava = null;
        public static final CrashType CrashTypeJavaError = null;
        public static final CrashType CrashTypeNative = null;
        private int mValue;

        static {
            CrashType r0 = new CrashType("CrashTypeJava", 0, 0);
            CrashTypeJava = r0;
            CrashType r1 = new CrashType("CrashTypeNative", 1, 1);
            CrashTypeNative = r1;
            CrashType r3 = new CrashType("CrashTypeFlutter", 2, 2);
            CrashTypeFlutter = r3;
            CrashType r5 = new CrashType("CrashTypeJavaError", 3, 3);
            CrashTypeJavaError = r5;
            CrashType r7 = new CrashType("CrashTypeCS", 4, 4);
            CrashTypeCS = r7;
            $VALUES = new CrashType[]{r0, r1, r3, r5, r7};
        }

        private CrashType(String r1, int r2, int r3) {
            super(r1, r2);
            this.mValue = r3;
        }

        public static String toString(int r0) {
            return toString(valueOf(r0));
        }

        public static String toString(CrashType r1) {
            int r2 = a.a[r1.ordinal()];
            if (r2 != 1) goto L5;
            return "NATIVE_CRASH";
        L5:
            if (r2 != 2) goto L7;
            return "FLUTTER_CRASH";
        L7:
            if (r2 != 3) goto L9;
            return "JAVA_ERROR";
        L9:
            if (r2 == 4) goto L12;
            return "JAVA_CRASH";
        L12:
            return "CS_CRASH";
        }

        public static CrashType valueOf(int r1) {
            if (r1 == 0) goto L22;
            if (r1 == 1) goto L20;
            if (r1 == 2) goto L18;
            if (r1 == 3) goto L16;
            if (r1 == 4) goto L14;
            return CrashTypeJava;
        L14:
            return CrashTypeCS;
        L16:
            return CrashTypeJavaError;
        L18:
            return CrashTypeFlutter;
        L20:
            return CrashTypeNative;
        L22:
            return CrashTypeJava;
        }

        public static CrashType valueOf(String r1) {
            return (CrashType) Enum.valueOf(CrashType.class, r1);
        }

        public static CrashType[] values() {
            return (CrashType[]) $VALUES.clone();
        }

        public int getValue() {
            return this.mValue;
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CrashType.values().length];
            a = r0;
            r0[CrashType.CrashTypeNative.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[CrashType.CrashTypeFlutter.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[CrashType.CrashTypeJavaError.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[CrashType.CrashTypeCS.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public CrashInfo() {
    }

    public static CrashInfo generateCrashInfo(CrashType r4, String... r5) {
        CrashInfo r0 = new CrashInfo();
        r0.crashId = i.n();
        r0.history = ActivityHistory.INSTANCE.getHistory();
        r0.crashType = CrashType.toString(r4);
        int r6 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r6) goto L10;
        String r2 = r5[r1];
        if (r2 == null) goto L9;
        if (r2.isEmpty() == true) goto L9;
        r0.fileList.add(r2);
    L9:
        r1 = r1 + 1;
        goto L3
    L10:
        r0.nyyData = i.x(r0);
        return r0;
    }
}
