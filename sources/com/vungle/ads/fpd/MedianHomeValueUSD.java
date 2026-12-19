package com.vungle.ads.fpd;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum MedianHomeValueUSD extends Enum<MedianHomeValueUSD> {
    private static final /* synthetic */ MedianHomeValueUSD[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final MedianHomeValueUSD FROM_100K_TO_300K = null;
    public static final MedianHomeValueUSD FROM_1M1_TO_1M3 = null;
    public static final MedianHomeValueUSD FROM_1M3_TO_1M5 = null;
    public static final MedianHomeValueUSD FROM_1M5_TO_1M7 = null;
    public static final MedianHomeValueUSD FROM_300K_TO_500K = null;
    public static final MedianHomeValueUSD FROM_500K_TO_700K = null;
    public static final MedianHomeValueUSD FROM_700K_TO_900K = null;
    public static final MedianHomeValueUSD FROM_900K_TO_1M1 = null;
    public static final MedianHomeValueUSD OVER_1M7 = null;
    public static final MedianHomeValueUSD UNDER_100K = null;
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
        public final MedianHomeValueUSD fromPrice$vungle_ads_release(int r8) {
            MedianHomeValueUSD[] r0 = MedianHomeValueUSD.values();
            int r1 = r0.length;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L12;
            MedianHomeValueUSD r4 = r0[r3];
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
            return MedianHomeValueUSD.UNDER_100K;
        L8:
            r7 = false;
            goto L9
        L12:
            r4 = null;
            goto L13
        }
    }

    private static final /* synthetic */ MedianHomeValueUSD[] $values() {
        return new MedianHomeValueUSD[]{UNDER_100K, FROM_100K_TO_300K, FROM_300K_TO_500K, FROM_500K_TO_700K, FROM_700K_TO_900K, FROM_900K_TO_1M1, FROM_1M1_TO_1M3, FROM_1M3_TO_1M5, FROM_1M5_TO_1M7, OVER_1M7};
    }

    static {
        UNDER_100K = new MedianHomeValueUSD("UNDER_100K", 0, 0, new IntRange(Integer.MIN_VALUE, 100000));
        FROM_100K_TO_300K = new MedianHomeValueUSD("FROM_100K_TO_300K", 1, 1, new IntRange(100001, 300000));
        FROM_300K_TO_500K = new MedianHomeValueUSD("FROM_300K_TO_500K", 2, 2, new IntRange(300001, 500000));
        FROM_500K_TO_700K = new MedianHomeValueUSD("FROM_500K_TO_700K", 3, 3, new IntRange(500001, 700000));
        FROM_700K_TO_900K = new MedianHomeValueUSD("FROM_700K_TO_900K", 4, 4, new IntRange(700001, 900000));
        FROM_900K_TO_1M1 = new MedianHomeValueUSD("FROM_900K_TO_1M1", 5, 5, new IntRange(900001, 1100000));
        FROM_1M1_TO_1M3 = new MedianHomeValueUSD("FROM_1M1_TO_1M3", 6, 6, new IntRange(1100001, 1300000));
        FROM_1M3_TO_1M5 = new MedianHomeValueUSD("FROM_1M3_TO_1M5", 7, 7, new IntRange(1300001, 1500000));
        FROM_1M5_TO_1M7 = new MedianHomeValueUSD("FROM_1M5_TO_1M7", 8, 8, new IntRange(1500001, 1700000));
        OVER_1M7 = new MedianHomeValueUSD("OVER_1M7", 9, 9, new IntRange(1700001, Integer.MAX_VALUE));
        $VALUES = $values();
        Companion = new a(null);
    }

    private MedianHomeValueUSD(String r1, int r2, int r3, IntRange r4) {
        super(r1, r2);
        this.id = r3;
        this.range = r4;
    }

    public static MedianHomeValueUSD valueOf(String r1) {
        return (MedianHomeValueUSD) Enum.valueOf(MedianHomeValueUSD.class, r1);
    }

    public static MedianHomeValueUSD[] values() {
        return (MedianHomeValueUSD[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final IntRange getRange() {
        return this.range;
    }
}
