package com.yy.hiyo.videoeffect.face;

/* JADX INFO: loaded from: classes9.dex */
public final enum AccDirection$CLOCKWISE_ANGLE extends Enum<AccDirection$CLOCKWISE_ANGLE> {
    private static final /* synthetic */ AccDirection$CLOCKWISE_ANGLE[] $VALUES = null;
    public static final AccDirection$CLOCKWISE_ANGLE Deg0 = null;
    public static final AccDirection$CLOCKWISE_ANGLE Deg180 = null;
    public static final AccDirection$CLOCKWISE_ANGLE Deg270 = null;
    public static final AccDirection$CLOCKWISE_ANGLE Deg90 = null;
    private int value;

    static {
        AccDirection$CLOCKWISE_ANGLE r0 = new AccDirection$CLOCKWISE_ANGLE("Deg0", 0, 0);
        Deg0 = r0;
        AccDirection$CLOCKWISE_ANGLE r1 = new AccDirection$CLOCKWISE_ANGLE("Deg90", 1, 1);
        Deg90 = r1;
        AccDirection$CLOCKWISE_ANGLE r3 = new AccDirection$CLOCKWISE_ANGLE("Deg180", 2, 2);
        Deg180 = r3;
        AccDirection$CLOCKWISE_ANGLE r5 = new AccDirection$CLOCKWISE_ANGLE("Deg270", 3, 3);
        Deg270 = r5;
        $VALUES = new AccDirection$CLOCKWISE_ANGLE[]{r0, r1, r3, r5};
    }

    private AccDirection$CLOCKWISE_ANGLE(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AccDirection$CLOCKWISE_ANGLE valueOf(String r1) {
        return (AccDirection$CLOCKWISE_ANGLE) Enum.valueOf(AccDirection$CLOCKWISE_ANGLE.class, r1);
    }

    public static AccDirection$CLOCKWISE_ANGLE[] values() {
        return (AccDirection$CLOCKWISE_ANGLE[]) $VALUES.clone();
    }

    public int getValue() {
        return this.value;
    }
}
