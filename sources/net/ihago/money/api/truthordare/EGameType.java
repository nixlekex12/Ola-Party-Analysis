package net.ihago.money.api.truthordare;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EGameType extends Enum<EGameType> implements WireEnum {
    private static final /* synthetic */ EGameType[] $VALUES = null;
    public static final ProtoAdapter<EGameType> ADAPTER = null;
    public static final EGameType GT_COUPLE = null;
    public static final EGameType GT_NORMAL = null;
    public static final EGameType UNRECOGNIZED = null;
    private final int value;

    static {
        EGameType r0 = new EGameType("GT_NORMAL", 0, 0);
        GT_NORMAL = r0;
        EGameType r1 = new EGameType("GT_COUPLE", 1, 1);
        GT_COUPLE = r1;
        EGameType r3 = new EGameType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EGameType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EGameType.class);
    }

    private EGameType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EGameType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return GT_COUPLE;
    L10:
        return GT_NORMAL;
    }

    public static EGameType valueOf(String r1) {
        return (EGameType) Enum.valueOf(EGameType.class, r1);
    }

    public static EGameType[] values() {
        return (EGameType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
