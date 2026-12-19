package com.tradplus.ads.common.serialization.serializer;

/* JADX INFO: loaded from: classes4.dex */
public final enum SerializerFeature extends Enum<SerializerFeature> {
    private static final /* synthetic */ SerializerFeature[] $VALUES = null;
    public static final SerializerFeature BeanToArray = null;
    public static final SerializerFeature BrowserCompatible = null;
    public static final SerializerFeature BrowserSecure = null;
    public static final SerializerFeature DisableCheckSpecialChar = null;
    public static final SerializerFeature DisableCircularReferenceDetect = null;
    public static final SerializerFeature[] EMPTY = null;
    public static final SerializerFeature IgnoreErrorGetter = null;
    public static final SerializerFeature IgnoreNonFieldGetter = null;
    public static final SerializerFeature MapSortField = null;
    public static final SerializerFeature NotWriteDefaultValue = null;
    public static final SerializerFeature NotWriteRootClassName = null;
    public static final SerializerFeature PrettyFormat = null;
    public static final SerializerFeature QuoteFieldNames = null;
    public static final SerializerFeature SkipTransientField = null;
    public static final SerializerFeature SortField = null;
    public static final SerializerFeature UseISO8601DateFormat = null;
    public static final SerializerFeature UseSingleQuotes = null;
    public static final int WRITE_MAP_NULL_FEATURES = 0;
    public static final SerializerFeature WriteBigDecimalAsPlain = null;
    public static final SerializerFeature WriteClassName = null;
    public static final SerializerFeature WriteDateUseDateFormat = null;
    public static final SerializerFeature WriteEnumUsingName = null;
    public static final SerializerFeature WriteEnumUsingToString = null;
    public static final SerializerFeature WriteMapNullValue = null;
    public static final SerializerFeature WriteNonStringKeyAsString = null;
    public static final SerializerFeature WriteNonStringValueAsString = null;
    public static final SerializerFeature WriteNullBooleanAsFalse = null;
    public static final SerializerFeature WriteNullListAsEmpty = null;
    public static final SerializerFeature WriteNullNumberAsZero = null;
    public static final SerializerFeature WriteNullStringAsEmpty = null;
    public static final SerializerFeature WriteSlashAsSpecial = null;

    @Deprecated
    public static final SerializerFeature WriteTabAsSpecial = null;
    public final int mask;

    private static /* synthetic */ SerializerFeature[] $values() {
        return new SerializerFeature[]{QuoteFieldNames, UseSingleQuotes, WriteMapNullValue, WriteEnumUsingToString, WriteEnumUsingName, UseISO8601DateFormat, WriteNullListAsEmpty, WriteNullStringAsEmpty, WriteNullNumberAsZero, WriteNullBooleanAsFalse, SkipTransientField, SortField, WriteTabAsSpecial, PrettyFormat, WriteClassName, DisableCircularReferenceDetect, WriteSlashAsSpecial, BrowserCompatible, WriteDateUseDateFormat, NotWriteRootClassName, DisableCheckSpecialChar, BeanToArray, WriteNonStringKeyAsString, NotWriteDefaultValue, BrowserSecure, IgnoreNonFieldGetter, WriteNonStringValueAsString, IgnoreErrorGetter, WriteBigDecimalAsPlain, MapSortField};
    }

    static {
        QuoteFieldNames = new SerializerFeature("QuoteFieldNames", 0);
        UseSingleQuotes = new SerializerFeature("UseSingleQuotes", 1);
        SerializerFeature r0 = new SerializerFeature("WriteMapNullValue", 2);
        WriteMapNullValue = r0;
        WriteEnumUsingToString = new SerializerFeature("WriteEnumUsingToString", 3);
        WriteEnumUsingName = new SerializerFeature("WriteEnumUsingName", 4);
        UseISO8601DateFormat = new SerializerFeature("UseISO8601DateFormat", 5);
        SerializerFeature r1 = new SerializerFeature("WriteNullListAsEmpty", 6);
        WriteNullListAsEmpty = r1;
        SerializerFeature r3 = new SerializerFeature("WriteNullStringAsEmpty", 7);
        WriteNullStringAsEmpty = r3;
        SerializerFeature r4 = new SerializerFeature("WriteNullNumberAsZero", 8);
        WriteNullNumberAsZero = r4;
        SerializerFeature r5 = new SerializerFeature("WriteNullBooleanAsFalse", 9);
        WriteNullBooleanAsFalse = r5;
        SkipTransientField = new SerializerFeature("SkipTransientField", 10);
        SortField = new SerializerFeature("SortField", 11);
        WriteTabAsSpecial = new SerializerFeature("WriteTabAsSpecial", 12);
        PrettyFormat = new SerializerFeature("PrettyFormat", 13);
        WriteClassName = new SerializerFeature("WriteClassName", 14);
        DisableCircularReferenceDetect = new SerializerFeature("DisableCircularReferenceDetect", 15);
        WriteSlashAsSpecial = new SerializerFeature("WriteSlashAsSpecial", 16);
        BrowserCompatible = new SerializerFeature("BrowserCompatible", 17);
        WriteDateUseDateFormat = new SerializerFeature("WriteDateUseDateFormat", 18);
        NotWriteRootClassName = new SerializerFeature("NotWriteRootClassName", 19);
        DisableCheckSpecialChar = new SerializerFeature("DisableCheckSpecialChar", 20);
        BeanToArray = new SerializerFeature("BeanToArray", 21);
        WriteNonStringKeyAsString = new SerializerFeature("WriteNonStringKeyAsString", 22);
        NotWriteDefaultValue = new SerializerFeature("NotWriteDefaultValue", 23);
        BrowserSecure = new SerializerFeature("BrowserSecure", 24);
        IgnoreNonFieldGetter = new SerializerFeature("IgnoreNonFieldGetter", 25);
        WriteNonStringValueAsString = new SerializerFeature("WriteNonStringValueAsString", 26);
        IgnoreErrorGetter = new SerializerFeature("IgnoreErrorGetter", 27);
        WriteBigDecimalAsPlain = new SerializerFeature("WriteBigDecimalAsPlain", 28);
        MapSortField = new SerializerFeature("MapSortField", 29);
        $VALUES = $values();
        EMPTY = new SerializerFeature[0];
        WRITE_MAP_NULL_FEATURES = (((r0.getMask() | r5.getMask()) | r1.getMask()) | r4.getMask()) | r3.getMask();
    }

    private SerializerFeature(String r1, int r2) {
        super(r1, r2);
        this.mask = 1 << ordinal();
    }

    public static boolean isEnabled(int r0, int r1, SerializerFeature r2) {
        int r3 = r2.mask;
        if ((r0 & r3) == 0) goto L5;
    L8:
        return true;
    L5:
        if ((r1 & r3) != 0) goto L8;
        return false;
    }

    public static boolean isEnabled(int r0, SerializerFeature r1) {
        if ((r0 & r1.mask) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static int jsonCfg(int r0, SerializerFeature r1, boolean r2) {
        int r3 = r1.mask;
        if (r2 == false) goto L6;
        return r0 | r3;
    L6:
        return r0 & (~r3);
    }

    public static int of(SerializerFeature[] r4) {
        int r0 = 0;
        if (r4 != null) goto L5;
        return 0;
    L5:
        int r1 = r4.length;
        int r2 = 0;
    L6:
        if (r0 >= r1) goto L8;
        r2 = r2 | r4[r0].mask;
        r0 = r0 + 1;
        goto L6
    L8:
        return r2;
    }

    public static SerializerFeature valueOf(String r1) {
        return (SerializerFeature) Enum.valueOf(SerializerFeature.class, r1);
    }

    public static SerializerFeature[] values() {
        return (SerializerFeature[]) $VALUES.clone();
    }

    public final int getMask() {
        return this.mask;
    }
}
