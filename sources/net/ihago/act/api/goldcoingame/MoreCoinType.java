package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum MoreCoinType extends Enum<MoreCoinType> implements WireEnum {
    private static final /* synthetic */ MoreCoinType[] $VALUES = null;
    public static final ProtoAdapter<MoreCoinType> ADAPTER = null;
    public static final MoreCoinType UNRECOGNIZED = null;
    public static final MoreCoinType kDailyLogin = null;
    public static final MoreCoinType kNewUserAward = null;
    public static final MoreCoinType kPlayGame = null;
    public static final MoreCoinType kUnKnown = null;
    private final int value;

    static {
        MoreCoinType r0 = new MoreCoinType("kUnKnown", 0, 0);
        kUnKnown = r0;
        MoreCoinType r1 = new MoreCoinType("kDailyLogin", 1, 1);
        kDailyLogin = r1;
        MoreCoinType r3 = new MoreCoinType("kPlayGame", 2, 2);
        kPlayGame = r3;
        MoreCoinType r5 = new MoreCoinType("kNewUserAward", 3, 3);
        kNewUserAward = r5;
        MoreCoinType r7 = new MoreCoinType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new MoreCoinType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(MoreCoinType.class);
    }

    private MoreCoinType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MoreCoinType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kNewUserAward;
    L14:
        return kPlayGame;
    L16:
        return kDailyLogin;
    L18:
        return kUnKnown;
    }

    public static MoreCoinType valueOf(String r1) {
        return (MoreCoinType) Enum.valueOf(MoreCoinType.class, r1);
    }

    public static MoreCoinType[] values() {
        return (MoreCoinType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
