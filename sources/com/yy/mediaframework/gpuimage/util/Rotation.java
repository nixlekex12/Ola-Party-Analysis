package com.yy.mediaframework.gpuimage.util;

/* JADX INFO: loaded from: classes8.dex */
public final enum Rotation extends Enum<Rotation> {
    private static final /* synthetic */ Rotation[] $VALUES = null;
    public static final Rotation NORMAL = null;
    public static final Rotation ROTATION_180 = null;
    public static final Rotation ROTATION_270 = null;
    public static final Rotation ROTATION_90 = null;

    /* JADX INFO: renamed from: com.yy.mediaframework.gpuimage.util.Rotation$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation = null;

        static {
            int[] r0 = new int[Rotation.values().length];
            $SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation = r0;
            r0[Rotation.NORMAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation[Rotation.ROTATION_90.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation[Rotation.ROTATION_180.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation[Rotation.ROTATION_270.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static {
        Rotation r0 = new Rotation("NORMAL", 0);
        NORMAL = r0;
        Rotation r1 = new Rotation("ROTATION_90", 1);
        ROTATION_90 = r1;
        Rotation r3 = new Rotation("ROTATION_180", 2);
        ROTATION_180 = r3;
        Rotation r5 = new Rotation("ROTATION_270", 3);
        ROTATION_270 = r5;
        $VALUES = new Rotation[]{r0, r1, r3, r5};
    }

    private Rotation(String r1, int r2) {
        super(r1, r2);
    }

    public static Rotation fromInt(int r2) {
        if (r2 == 0) goto L22;
        if (r2 == 90) goto L20;
        if (r2 == 180) goto L18;
        if (r2 == 270) goto L16;
        if (r2 != 360) goto L14;
        return NORMAL;
    L14:
        throw new IllegalStateException(r2 + " is an unknown rotation. Needs to be either 0, 90, 180 or 270!");
    L16:
        return ROTATION_270;
    L18:
        return ROTATION_180;
    L20:
        return ROTATION_90;
    L22:
        return NORMAL;
    }

    public static Rotation valueOf(String r1) {
        return (Rotation) Enum.valueOf(Rotation.class, r1);
    }

    public static Rotation[] values() {
        return (Rotation[]) $VALUES.clone();
    }

    public int asInt() {
        int r0 = AnonymousClass1.$SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation[ordinal()];
        if (r0 != 1) goto L5;
        return 0;
    L5:
        if (r0 != 2) goto L7;
        return 90;
    L7:
        if (r0 != 3) goto L9;
        return 180;
    L9:
        if (r0 != 4) goto L13;
        return 270;
    L13:
        throw new IllegalStateException("Unknown Rotation!");
    }
}
