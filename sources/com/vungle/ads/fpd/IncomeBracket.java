package com.vungle.ads.fpd;

import com.huawei.hms.android.HwBuildEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum IncomeBracket extends Enum<IncomeBracket> {
    private static final /* synthetic */ IncomeBracket[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final IncomeBracket FROM_100K_TO_200K = null;
    public static final IncomeBracket FROM_10K_TO_30K = null;
    public static final IncomeBracket FROM_200K_TO_300K = null;
    public static final IncomeBracket FROM_300K_TO_500K = null;
    public static final IncomeBracket FROM_30K_TO_50K = null;
    public static final IncomeBracket FROM_500K_TO_700K = null;
    public static final IncomeBracket FROM_50K_TO_70K = null;
    public static final IncomeBracket FROM_70K_TO_100K = null;
    public static final IncomeBracket OVER_700K = null;
    public static final IncomeBracket UNDER_10K = null;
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
        public final IncomeBracket fromIncome$vungle_ads_release(int r8) {
            IncomeBracket[] r0 = IncomeBracket.values();
            int r1 = r0.length;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L12;
            IncomeBracket r4 = r0[r3];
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
            return IncomeBracket.UNDER_10K;
        L8:
            r7 = false;
            goto L9
        L12:
            r4 = null;
            goto L13
        }
    }

    private static final /* synthetic */ IncomeBracket[] $values() {
        return new IncomeBracket[]{UNDER_10K, FROM_10K_TO_30K, FROM_30K_TO_50K, FROM_50K_TO_70K, FROM_70K_TO_100K, FROM_100K_TO_200K, FROM_200K_TO_300K, FROM_300K_TO_500K, FROM_500K_TO_700K, OVER_700K};
    }

    static {
        UNDER_10K = new IncomeBracket("UNDER_10K", 0, 0, new IntRange(Integer.MIN_VALUE, HwBuildEx.VersionCodes.CUR_DEVELOPMENT));
        FROM_10K_TO_30K = new IncomeBracket("FROM_10K_TO_30K", 1, 1, new IntRange(10001, 30000));
        FROM_30K_TO_50K = new IncomeBracket("FROM_30K_TO_50K", 2, 2, new IntRange(30001, 50000));
        FROM_50K_TO_70K = new IncomeBracket("FROM_50K_TO_70K", 3, 3, new IntRange(50001, 70000));
        FROM_70K_TO_100K = new IncomeBracket("FROM_70K_TO_100K", 4, 4, new IntRange(70001, 100000));
        FROM_100K_TO_200K = new IncomeBracket("FROM_100K_TO_200K", 5, 5, new IntRange(100001, 200000));
        FROM_200K_TO_300K = new IncomeBracket("FROM_200K_TO_300K", 6, 6, new IntRange(200001, 300000));
        FROM_300K_TO_500K = new IncomeBracket("FROM_300K_TO_500K", 7, 7, new IntRange(300001, 500000));
        FROM_500K_TO_700K = new IncomeBracket("FROM_500K_TO_700K", 8, 8, new IntRange(500001, 700000));
        OVER_700K = new IncomeBracket("OVER_700K", 9, 9, new IntRange(700001, Integer.MAX_VALUE));
        $VALUES = $values();
        Companion = new a(null);
    }

    private IncomeBracket(String r1, int r2, int r3, IntRange r4) {
        super(r1, r2);
        this.id = r3;
        this.range = r4;
    }

    public static IncomeBracket valueOf(String r1) {
        return (IncomeBracket) Enum.valueOf(IncomeBracket.class, r1);
    }

    public static IncomeBracket[] values() {
        return (IncomeBracket[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final IntRange getRange() {
        return this.range;
    }
}
