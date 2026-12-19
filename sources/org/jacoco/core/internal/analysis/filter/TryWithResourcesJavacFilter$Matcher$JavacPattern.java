package org.jacoco.core.internal.analysis.filter;

/* JADX INFO: loaded from: classes12.dex */
final enum TryWithResourcesJavacFilter$Matcher$JavacPattern extends Enum<TryWithResourcesJavacFilter$Matcher$JavacPattern> {
    private static final /* synthetic */ TryWithResourcesJavacFilter$Matcher$JavacPattern[] $VALUES = null;
    public static final TryWithResourcesJavacFilter$Matcher$JavacPattern FULL = null;
    public static final TryWithResourcesJavacFilter$Matcher$JavacPattern METHOD = null;
    public static final TryWithResourcesJavacFilter$Matcher$JavacPattern OMITTED_NULL_CHECK = null;
    public static final TryWithResourcesJavacFilter$Matcher$JavacPattern OPTIMAL = null;

    static {
        TryWithResourcesJavacFilter$Matcher$JavacPattern r0 = new TryWithResourcesJavacFilter$Matcher$JavacPattern("OPTIMAL", 0);
        OPTIMAL = r0;
        TryWithResourcesJavacFilter$Matcher$JavacPattern r1 = new TryWithResourcesJavacFilter$Matcher$JavacPattern("FULL", 1);
        FULL = r1;
        TryWithResourcesJavacFilter$Matcher$JavacPattern r3 = new TryWithResourcesJavacFilter$Matcher$JavacPattern("OMITTED_NULL_CHECK", 2);
        OMITTED_NULL_CHECK = r3;
        TryWithResourcesJavacFilter$Matcher$JavacPattern r5 = new TryWithResourcesJavacFilter$Matcher$JavacPattern("METHOD", 3);
        METHOD = r5;
        $VALUES = new TryWithResourcesJavacFilter$Matcher$JavacPattern[]{r0, r1, r3, r5};
    }

    private TryWithResourcesJavacFilter$Matcher$JavacPattern(String r1, int r2) {
        super(r1, r2);
    }

    public static TryWithResourcesJavacFilter$Matcher$JavacPattern valueOf(String r1) {
        return (TryWithResourcesJavacFilter$Matcher$JavacPattern) Enum.valueOf(TryWithResourcesJavacFilter$Matcher$JavacPattern.class, r1);
    }

    public static final TryWithResourcesJavacFilter$Matcher$JavacPattern[] values() {
        return (TryWithResourcesJavacFilter$Matcher$JavacPattern[]) $VALUES.clone();
    }
}
