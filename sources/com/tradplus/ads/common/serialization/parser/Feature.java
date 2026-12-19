package com.tradplus.ads.common.serialization.parser;

/* JADX INFO: loaded from: classes4.dex */
public final enum Feature extends Enum<Feature> {
    private static final /* synthetic */ Feature[] $VALUES = null;
    public static final Feature AllowArbitraryCommas = null;
    public static final Feature AllowComment = null;
    public static final Feature AllowISO8601DateFormat = null;
    public static final Feature AllowSingleQuotes = null;
    public static final Feature AllowUnQuotedFieldNames = null;
    public static final Feature AutoCloseSource = null;
    public static final Feature CustomMapDeserializer = null;
    public static final Feature DisableASM = null;
    public static final Feature DisableCircularReferenceDetect = null;
    public static final Feature DisableFieldSmartMatch = null;
    public static final Feature DisableSpecialKeyDetect = null;
    public static final Feature ErrorOnEnumNotMatch = null;
    public static final Feature IgnoreAutoType = null;
    public static final Feature IgnoreNotMatch = null;
    public static final Feature InitStringFieldAsEmpty = null;
    public static final Feature InternFieldNames = null;
    public static final Feature NonStringKeyAsString = null;
    public static final Feature OrderedField = null;
    public static final Feature SafeMode = null;
    public static final Feature SortFeidFastMatch = null;
    public static final Feature SupportArrayToBean = null;
    public static final Feature SupportAutoType = null;
    public static final Feature SupportNonPublicField = null;
    public static final Feature TrimStringFieldValue = null;
    public static final Feature UseBigDecimal = null;
    public static final Feature UseObjectArray = null;
    public final int mask;

    private static /* synthetic */ Feature[] $values() {
        return new Feature[]{AutoCloseSource, AllowComment, AllowUnQuotedFieldNames, AllowSingleQuotes, InternFieldNames, AllowISO8601DateFormat, AllowArbitraryCommas, UseBigDecimal, IgnoreNotMatch, SortFeidFastMatch, DisableASM, DisableCircularReferenceDetect, InitStringFieldAsEmpty, SupportArrayToBean, OrderedField, DisableSpecialKeyDetect, UseObjectArray, SupportNonPublicField, IgnoreAutoType, DisableFieldSmartMatch, SupportAutoType, NonStringKeyAsString, CustomMapDeserializer, ErrorOnEnumNotMatch, SafeMode, TrimStringFieldValue};
    }

    static {
        AutoCloseSource = new Feature("AutoCloseSource", 0);
        AllowComment = new Feature("AllowComment", 1);
        AllowUnQuotedFieldNames = new Feature("AllowUnQuotedFieldNames", 2);
        AllowSingleQuotes = new Feature("AllowSingleQuotes", 3);
        InternFieldNames = new Feature("InternFieldNames", 4);
        AllowISO8601DateFormat = new Feature("AllowISO8601DateFormat", 5);
        AllowArbitraryCommas = new Feature("AllowArbitraryCommas", 6);
        UseBigDecimal = new Feature("UseBigDecimal", 7);
        IgnoreNotMatch = new Feature("IgnoreNotMatch", 8);
        SortFeidFastMatch = new Feature("SortFeidFastMatch", 9);
        DisableASM = new Feature("DisableASM", 10);
        DisableCircularReferenceDetect = new Feature("DisableCircularReferenceDetect", 11);
        InitStringFieldAsEmpty = new Feature("InitStringFieldAsEmpty", 12);
        SupportArrayToBean = new Feature("SupportArrayToBean", 13);
        OrderedField = new Feature("OrderedField", 14);
        DisableSpecialKeyDetect = new Feature("DisableSpecialKeyDetect", 15);
        UseObjectArray = new Feature("UseObjectArray", 16);
        SupportNonPublicField = new Feature("SupportNonPublicField", 17);
        IgnoreAutoType = new Feature("IgnoreAutoType", 18);
        DisableFieldSmartMatch = new Feature("DisableFieldSmartMatch", 19);
        SupportAutoType = new Feature("SupportAutoType", 20);
        NonStringKeyAsString = new Feature("NonStringKeyAsString", 21);
        CustomMapDeserializer = new Feature("CustomMapDeserializer", 22);
        ErrorOnEnumNotMatch = new Feature("ErrorOnEnumNotMatch", 23);
        SafeMode = new Feature("SafeMode", 24);
        TrimStringFieldValue = new Feature("TrimStringFieldValue", 25);
        $VALUES = $values();
    }

    private Feature(String r1, int r2) {
        super(r1, r2);
        this.mask = 1 << ordinal();
    }

    public static boolean isEnabled(int r0, Feature r1) {
        if ((r0 & r1.mask) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static int jsonCfg(int r0, Feature r1, boolean r2) {
        int r3 = r1.mask;
        if (r2 == false) goto L6;
        return r0 | r3;
    L6:
        return r0 & (~r3);
    }

    public static int of(Feature[] r4) {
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

    public static Feature valueOf(String r1) {
        return (Feature) Enum.valueOf(Feature.class, r1);
    }

    public static Feature[] values() {
        return (Feature[]) $VALUES.clone();
    }

    public final int getMask() {
        return this.mask;
    }
}
