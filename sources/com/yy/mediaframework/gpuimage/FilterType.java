package com.yy.mediaframework.gpuimage;

/* JADX INFO: loaded from: classes8.dex */
public final enum FilterType extends Enum<FilterType> {
    private static final /* synthetic */ FilterType[] $VALUES = null;
    public static final FilterType BeautyFace = null;
    public static final FilterType MagicBeauty = null;
    public static final FilterType MagicBeautyLow = null;
    public static final FilterType MagicBeautyNew = null;
    public static final FilterType MagicBeautyNewLow = null;
    public static final FilterType Normal = null;
    public static final FilterType STBeauty = null;
    public static final FilterType SkinBeauty = null;
    public static final FilterType WaterMark = null;

    static {
        FilterType r0 = new FilterType("Normal", 0);
        Normal = r0;
        FilterType r1 = new FilterType("WaterMark", 1);
        WaterMark = r1;
        FilterType r3 = new FilterType("SkinBeauty", 2);
        SkinBeauty = r3;
        FilterType r5 = new FilterType("BeautyFace", 3);
        BeautyFace = r5;
        FilterType r7 = new FilterType("MagicBeauty", 4);
        MagicBeauty = r7;
        FilterType r9 = new FilterType("MagicBeautyLow", 5);
        MagicBeautyLow = r9;
        FilterType r11 = new FilterType("MagicBeautyNew", 6);
        MagicBeautyNew = r11;
        FilterType r13 = new FilterType("MagicBeautyNewLow", 7);
        MagicBeautyNewLow = r13;
        FilterType r15 = new FilterType("STBeauty", 8);
        STBeauty = r15;
        $VALUES = new FilterType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    private FilterType(String r1, int r2) {
        super(r1, r2);
    }

    public static FilterType valueOf(String r1) {
        return (FilterType) Enum.valueOf(FilterType.class, r1);
    }

    public static FilterType[] values() {
        return (FilterType[]) $VALUES.clone();
    }
}
