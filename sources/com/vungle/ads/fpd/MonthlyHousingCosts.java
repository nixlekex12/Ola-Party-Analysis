package com.vungle.ads.fpd;

import com.facebook.ads.AdError;
import com.google.android.gms.common.ConnectionResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum MonthlyHousingCosts extends Enum<MonthlyHousingCosts> {
    private static final /* synthetic */ MonthlyHousingCosts[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final MonthlyHousingCosts FROM_1000_TO_1500 = null;
    public static final MonthlyHousingCosts FROM_1500_TO_2000 = null;
    public static final MonthlyHousingCosts FROM_2000_TO_2500 = null;
    public static final MonthlyHousingCosts FROM_2500_TO_3000 = null;
    public static final MonthlyHousingCosts FROM_3000_TO_3500 = null;
    public static final MonthlyHousingCosts FROM_3500_TO_4000 = null;
    public static final MonthlyHousingCosts FROM_4000_TO_4500 = null;
    public static final MonthlyHousingCosts FROM_500_TO_1000 = null;
    public static final MonthlyHousingCosts OVER_4500 = null;
    public static final MonthlyHousingCosts UNDER_500 = null;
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
        public final MonthlyHousingCosts fromCost$vungle_ads_release(int r8) {
            MonthlyHousingCosts[] r0 = MonthlyHousingCosts.values();
            int r1 = r0.length;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L12;
            MonthlyHousingCosts r4 = r0[r3];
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
            return MonthlyHousingCosts.UNDER_500;
        L8:
            r7 = false;
            goto L9
        L12:
            r4 = null;
            goto L13
        }
    }

    private static final /* synthetic */ MonthlyHousingCosts[] $values() {
        return new MonthlyHousingCosts[]{UNDER_500, FROM_500_TO_1000, FROM_1000_TO_1500, FROM_1500_TO_2000, FROM_2000_TO_2500, FROM_2500_TO_3000, FROM_3000_TO_3500, FROM_3500_TO_4000, FROM_4000_TO_4500, OVER_4500};
    }

    static {
        UNDER_500 = new MonthlyHousingCosts("UNDER_500", 0, 0, new IntRange(Integer.MIN_VALUE, 500));
        FROM_500_TO_1000 = new MonthlyHousingCosts("FROM_500_TO_1000", 1, 1, new IntRange(501, 1000));
        FROM_1000_TO_1500 = new MonthlyHousingCosts("FROM_1000_TO_1500", 2, 2, new IntRange(1001, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED));
        FROM_1500_TO_2000 = new MonthlyHousingCosts("FROM_1500_TO_2000", 3, 3, new IntRange(1501, AdError.SERVER_ERROR_CODE));
        FROM_2000_TO_2500 = new MonthlyHousingCosts("FROM_2000_TO_2500", 4, 4, new IntRange(AdError.INTERNAL_ERROR_CODE, 2500));
        FROM_2500_TO_3000 = new MonthlyHousingCosts("FROM_2500_TO_3000", 5, 5, new IntRange(2501, 3000));
        FROM_3000_TO_3500 = new MonthlyHousingCosts("FROM_3000_TO_3500", 6, 6, new IntRange(AdError.MEDIATION_ERROR_CODE, 3500));
        FROM_3500_TO_4000 = new MonthlyHousingCosts("FROM_3500_TO_4000", 7, 7, new IntRange(3501, 4000));
        FROM_4000_TO_4500 = new MonthlyHousingCosts("FROM_4000_TO_4500", 8, 8, new IntRange(4001, 4500));
        OVER_4500 = new MonthlyHousingCosts("OVER_4500", 9, 9, new IntRange(4501, Integer.MAX_VALUE));
        $VALUES = $values();
        Companion = new a(null);
    }

    private MonthlyHousingCosts(String r1, int r2, int r3, IntRange r4) {
        super(r1, r2);
        this.id = r3;
        this.range = r4;
    }

    public static MonthlyHousingCosts valueOf(String r1) {
        return (MonthlyHousingCosts) Enum.valueOf(MonthlyHousingCosts.class, r1);
    }

    public static MonthlyHousingCosts[] values() {
        return (MonthlyHousingCosts[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final IntRange getRange() {
        return this.range;
    }
}
