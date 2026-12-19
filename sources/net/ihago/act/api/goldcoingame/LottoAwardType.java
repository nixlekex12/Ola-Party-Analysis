package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum LottoAwardType extends Enum<LottoAwardType> implements WireEnum {
    private static final /* synthetic */ LottoAwardType[] $VALUES = null;
    public static final ProtoAdapter<LottoAwardType> ADAPTER = null;
    public static final LottoAwardType UNRECOGNIZED = null;
    public static final LottoAwardType kLottoTypeCoin = null;
    public static final LottoAwardType kLottoTypeCurrency = null;
    public static final LottoAwardType kLottoTypeObject = null;
    public static final LottoAwardType kLottoTypePhoneCharge = null;
    private final int value;

    static {
        LottoAwardType r0 = new LottoAwardType("kLottoTypeCoin", 0, 0);
        kLottoTypeCoin = r0;
        LottoAwardType r1 = new LottoAwardType("kLottoTypePhoneCharge", 1, 1);
        kLottoTypePhoneCharge = r1;
        LottoAwardType r3 = new LottoAwardType("kLottoTypeCurrency", 2, 2);
        kLottoTypeCurrency = r3;
        LottoAwardType r5 = new LottoAwardType("kLottoTypeObject", 3, 3);
        kLottoTypeObject = r5;
        LottoAwardType r7 = new LottoAwardType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new LottoAwardType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(LottoAwardType.class);
    }

    private LottoAwardType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static LottoAwardType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kLottoTypeObject;
    L14:
        return kLottoTypeCurrency;
    L16:
        return kLottoTypePhoneCharge;
    L18:
        return kLottoTypeCoin;
    }

    public static LottoAwardType valueOf(String r1) {
        return (LottoAwardType) Enum.valueOf(LottoAwardType.class, r1);
    }

    public static LottoAwardType[] values() {
        return (LottoAwardType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
