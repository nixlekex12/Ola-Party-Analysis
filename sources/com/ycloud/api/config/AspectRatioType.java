package com.ycloud.api.config;

/* JADX INFO: loaded from: classes4.dex */
public final enum AspectRatioType extends Enum<AspectRatioType> {
    private static final /* synthetic */ AspectRatioType[] $VALUES = null;
    public static final AspectRatioType ASPECT_RATIO_16_9 = null;
    public static final AspectRatioType ASPECT_RATIO_1_1 = null;
    public static final AspectRatioType ASPECT_RATIO_4_3 = null;
    public static final AspectRatioType ASPECT_RATIO_OTHER = null;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AspectRatioType.values().length];
            a = r0;
            r0[AspectRatioType.ASPECT_RATIO_4_3.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[AspectRatioType.ASPECT_RATIO_16_9.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[AspectRatioType.ASPECT_RATIO_1_1.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[AspectRatioType.ASPECT_RATIO_OTHER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static {
        AspectRatioType r0 = new AspectRatioType("ASPECT_RATIO_4_3", 0);
        ASPECT_RATIO_4_3 = r0;
        AspectRatioType r1 = new AspectRatioType("ASPECT_RATIO_16_9", 1);
        ASPECT_RATIO_16_9 = r1;
        AspectRatioType r3 = new AspectRatioType("ASPECT_RATIO_1_1", 2);
        ASPECT_RATIO_1_1 = r3;
        AspectRatioType r5 = new AspectRatioType("ASPECT_RATIO_OTHER", 3);
        ASPECT_RATIO_OTHER = r5;
        $VALUES = new AspectRatioType[]{r0, r1, r3, r5};
    }

    private AspectRatioType(String r1, int r2) {
        super(r1, r2);
    }

    public static float toValue(AspectRatioType r1) {
        int r2 = a.a[r1.ordinal()];
        if (r2 != 1) goto L5;
        return 1.3333334f;
    L5:
        if (r2 != 2) goto L7;
        return 1.7777778f;
    L7:
        if (r2 == 3) goto L10;
        return 0.0f;
    L10:
        return 1.0f;
    }

    public static AspectRatioType valueOf(String r1) {
        return (AspectRatioType) Enum.valueOf(AspectRatioType.class, r1);
    }

    public static AspectRatioType[] values() {
        return (AspectRatioType[]) $VALUES.clone();
    }
}
