package com.vungle.ads.fpd;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum AgeRange extends Enum<AgeRange> {
    private static final /* synthetic */ AgeRange[] $VALUES = null;
    public static final AgeRange AGE_18_20 = null;
    public static final AgeRange AGE_21_30 = null;
    public static final AgeRange AGE_31_40 = null;
    public static final AgeRange AGE_41_50 = null;
    public static final AgeRange AGE_51_60 = null;
    public static final AgeRange AGE_61_70 = null;
    public static final AgeRange AGE_71_75 = null;

    @NotNull
    public static final a Companion = null;
    public static final AgeRange OTHERS = null;
    private final int id;

    @NotNull
    private final IntRange range;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final AgeRange fromAge$vungle_ads_release(int r8) {
            AgeRange[] r0 = AgeRange.values();
            int r1 = r0.length;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L12;
            AgeRange r4 = r0[r3];
            IntRange r5 = r4.getRange();
            int r6 = r5.d();
            if (r8 > r5.e()) goto L8;
            if (r6 > r8) goto L8;
            boolean r7 = true;
        L9:
            if (r7 == true) goto L13;
            r3 = r3 + 1;
        L13:
            if (r4 == null) goto L15;
            return r4;
        L15:
            return AgeRange.OTHERS;
        L8:
            r7 = false;
            goto L9
        L12:
            r4 = null;
            goto L13
        }
    }

    private static final /* synthetic */ AgeRange[] $values() {
        return new AgeRange[]{AGE_18_20, AGE_21_30, AGE_31_40, AGE_41_50, AGE_51_60, AGE_61_70, AGE_71_75, OTHERS};
    }

    static {
        AGE_18_20 = new AgeRange("AGE_18_20", 0, 1, new IntRange(18, 20));
        AGE_21_30 = new AgeRange("AGE_21_30", 1, 2, new IntRange(21, 30));
        AGE_31_40 = new AgeRange("AGE_31_40", 2, 3, new IntRange(31, 40));
        AGE_41_50 = new AgeRange("AGE_41_50", 3, 4, new IntRange(41, 50));
        AGE_51_60 = new AgeRange("AGE_51_60", 4, 5, new IntRange(51, 60));
        AGE_61_70 = new AgeRange("AGE_61_70", 5, 6, new IntRange(61, 70));
        AGE_71_75 = new AgeRange("AGE_71_75", 6, 7, new IntRange(71, 75));
        OTHERS = new AgeRange("OTHERS", 7, 0, new IntRange(Integer.MIN_VALUE, Integer.MAX_VALUE));
        $VALUES = $values();
        Companion = new a(null);
    }

    private AgeRange(String r1, int r2, int r3, IntRange r4) {
        super(r1, r2);
        this.id = r3;
        this.range = r4;
    }

    public static AgeRange valueOf(String r1) {
        return (AgeRange) Enum.valueOf(AgeRange.class, r1);
    }

    public static AgeRange[] values() {
        return (AgeRange[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final IntRange getRange() {
        return this.range;
    }
}
