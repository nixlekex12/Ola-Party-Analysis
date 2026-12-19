package com.vungle.ads.fpd;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum LengthOfResidence extends Enum<LengthOfResidence> {
    private static final /* synthetic */ LengthOfResidence[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final LengthOfResidence ELEVEN_TO_TWENTY_YEARS = null;
    public static final LengthOfResidence FIFTY_ONE_TO_SIXTY_YEARS = null;
    public static final LengthOfResidence FORTY_ONE_TO_FIFTY_YEARS = null;
    public static final LengthOfResidence LESS_THAN_ONE_YEAR = null;
    public static final LengthOfResidence ONE_TO_FIVE_YEARS = null;
    public static final LengthOfResidence OVER_SEVENTY_ONE_YEARS = null;
    public static final LengthOfResidence SIXTY_ONE_TO_SEVENTY_YEARS = null;
    public static final LengthOfResidence SIX_TO_TEN_YEARS = null;
    public static final LengthOfResidence THIRTY_ONE_TO_FORTY_YEARS = null;
    public static final LengthOfResidence TWENTY_ONE_TO_THIRTY_YEARS = null;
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
        public final LengthOfResidence fromYears$vungle_ads_release(int r8) {
            LengthOfResidence[] r0 = LengthOfResidence.values();
            int r1 = r0.length;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L12;
            LengthOfResidence r4 = r0[r3];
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
            return LengthOfResidence.LESS_THAN_ONE_YEAR;
        L8:
            r7 = false;
            goto L9
        L12:
            r4 = null;
            goto L13
        }
    }

    private static final /* synthetic */ LengthOfResidence[] $values() {
        return new LengthOfResidence[]{LESS_THAN_ONE_YEAR, ONE_TO_FIVE_YEARS, SIX_TO_TEN_YEARS, ELEVEN_TO_TWENTY_YEARS, TWENTY_ONE_TO_THIRTY_YEARS, THIRTY_ONE_TO_FORTY_YEARS, FORTY_ONE_TO_FIFTY_YEARS, FIFTY_ONE_TO_SIXTY_YEARS, SIXTY_ONE_TO_SEVENTY_YEARS, OVER_SEVENTY_ONE_YEARS};
    }

    static {
        LESS_THAN_ONE_YEAR = new LengthOfResidence("LESS_THAN_ONE_YEAR", 0, 0, new IntRange(Integer.MIN_VALUE, 0));
        ONE_TO_FIVE_YEARS = new LengthOfResidence("ONE_TO_FIVE_YEARS", 1, 1, new IntRange(1, 5));
        SIX_TO_TEN_YEARS = new LengthOfResidence("SIX_TO_TEN_YEARS", 2, 2, new IntRange(6, 10));
        ELEVEN_TO_TWENTY_YEARS = new LengthOfResidence("ELEVEN_TO_TWENTY_YEARS", 3, 3, new IntRange(11, 20));
        TWENTY_ONE_TO_THIRTY_YEARS = new LengthOfResidence("TWENTY_ONE_TO_THIRTY_YEARS", 4, 4, new IntRange(21, 30));
        THIRTY_ONE_TO_FORTY_YEARS = new LengthOfResidence("THIRTY_ONE_TO_FORTY_YEARS", 5, 5, new IntRange(31, 40));
        FORTY_ONE_TO_FIFTY_YEARS = new LengthOfResidence("FORTY_ONE_TO_FIFTY_YEARS", 6, 6, new IntRange(41, 50));
        FIFTY_ONE_TO_SIXTY_YEARS = new LengthOfResidence("FIFTY_ONE_TO_SIXTY_YEARS", 7, 7, new IntRange(51, 60));
        SIXTY_ONE_TO_SEVENTY_YEARS = new LengthOfResidence("SIXTY_ONE_TO_SEVENTY_YEARS", 8, 8, new IntRange(61, 70));
        OVER_SEVENTY_ONE_YEARS = new LengthOfResidence("OVER_SEVENTY_ONE_YEARS", 9, 9, new IntRange(71, Integer.MAX_VALUE));
        $VALUES = $values();
        Companion = new a(null);
    }

    private LengthOfResidence(String r1, int r2, int r3, IntRange r4) {
        super(r1, r2);
        this.id = r3;
        this.range = r4;
    }

    public static LengthOfResidence valueOf(String r1) {
        return (LengthOfResidence) Enum.valueOf(LengthOfResidence.class, r1);
    }

    public static LengthOfResidence[] values() {
        return (LengthOfResidence[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final IntRange getRange() {
        return this.range;
    }
}
