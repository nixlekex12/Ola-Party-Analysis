package net.ihago.ymicro.srv.gamemall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CurrencyType extends Enum<CurrencyType> implements WireEnum {
    private static final /* synthetic */ CurrencyType[] $VALUES = null;
    public static final ProtoAdapter<CurrencyType> ADAPTER = null;
    public static final CurrencyType ECT_CRYSTAL = null;
    public static final CurrencyType ECT_GAME_COIN = null;
    public static final CurrencyType ECT_NONE = null;
    public static final CurrencyType UNRECOGNIZED = null;
    private final int value;

    static {
        CurrencyType r0 = new CurrencyType("ECT_NONE", 0, 0);
        ECT_NONE = r0;
        CurrencyType r1 = new CurrencyType("ECT_GAME_COIN", 1, 1);
        ECT_GAME_COIN = r1;
        CurrencyType r3 = new CurrencyType("ECT_CRYSTAL", 2, 2);
        ECT_CRYSTAL = r3;
        CurrencyType r5 = new CurrencyType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new CurrencyType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(CurrencyType.class);
    }

    private CurrencyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CurrencyType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ECT_CRYSTAL;
    L12:
        return ECT_GAME_COIN;
    L14:
        return ECT_NONE;
    }

    public static CurrencyType valueOf(String r1) {
        return (CurrencyType) Enum.valueOf(CurrencyType.class, r1);
    }

    public static CurrencyType[] values() {
        return (CurrencyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
