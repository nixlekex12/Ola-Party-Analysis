package com.yy.hiyo.virtualmetaboltbase;

/* JADX INFO: loaded from: classes9.dex */
public final enum QualityLevel extends Enum<QualityLevel> {
    private static final /* synthetic */ QualityLevel[] $VALUES = null;
    public static final QualityLevel HIGH = null;
    public static final QualityLevel LOW = null;
    public static final QualityLevel MIDDLE = null;
    private final int value;

    private static final /* synthetic */ QualityLevel[] $values() {
        return new QualityLevel[]{HIGH, MIDDLE, LOW};
    }

    static {
        HIGH = new QualityLevel("HIGH", 0, 0);
        MIDDLE = new QualityLevel("MIDDLE", 1, 1);
        LOW = new QualityLevel("LOW", 2, 2);
        $VALUES = $values();
    }

    private QualityLevel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static QualityLevel valueOf(String r1) {
        return (QualityLevel) Enum.valueOf(QualityLevel.class, r1);
    }

    public static QualityLevel[] values() {
        return (QualityLevel[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
