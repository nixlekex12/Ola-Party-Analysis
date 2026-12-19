package org.apache.commons.lang3.text.translate;

/* JADX INFO: loaded from: classes10.dex */
public final enum NumericEntityUnescaper$OPTION extends Enum<NumericEntityUnescaper$OPTION> {
    private static final /* synthetic */ NumericEntityUnescaper$OPTION[] $VALUES = null;
    public static final NumericEntityUnescaper$OPTION errorIfNoSemiColon = null;
    public static final NumericEntityUnescaper$OPTION semiColonOptional = null;
    public static final NumericEntityUnescaper$OPTION semiColonRequired = null;

    static {
        NumericEntityUnescaper$OPTION r0 = new NumericEntityUnescaper$OPTION("semiColonRequired", 0);
        semiColonRequired = r0;
        NumericEntityUnescaper$OPTION r1 = new NumericEntityUnescaper$OPTION("semiColonOptional", 1);
        semiColonOptional = r1;
        NumericEntityUnescaper$OPTION r3 = new NumericEntityUnescaper$OPTION("errorIfNoSemiColon", 2);
        errorIfNoSemiColon = r3;
        $VALUES = new NumericEntityUnescaper$OPTION[]{r0, r1, r3};
    }

    private NumericEntityUnescaper$OPTION(String r1, int r2) {
        super(r1, r2);
    }

    public static NumericEntityUnescaper$OPTION valueOf(String r1) {
        return (NumericEntityUnescaper$OPTION) Enum.valueOf(NumericEntityUnescaper$OPTION.class, r1);
    }

    public static NumericEntityUnescaper$OPTION[] values() {
        return (NumericEntityUnescaper$OPTION[]) $VALUES.clone();
    }
}
