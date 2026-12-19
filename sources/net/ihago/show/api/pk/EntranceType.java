package net.ihago.show.api.pk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EntranceType extends Enum<EntranceType> implements WireEnum {
    private static final /* synthetic */ EntranceType[] $VALUES = null;
    public static final ProtoAdapter<EntranceType> ADAPTER = null;
    public static final EntranceType EntranceNone = null;
    public static final EntranceType EntranceNum = null;
    public static final EntranceType EntranceTxt = null;
    public static final EntranceType UNRECOGNIZED = null;
    private final int value;

    static {
        EntranceType r0 = new EntranceType("EntranceNone", 0, 0);
        EntranceNone = r0;
        EntranceType r1 = new EntranceType("EntranceTxt", 1, 1);
        EntranceTxt = r1;
        EntranceType r3 = new EntranceType("EntranceNum", 2, 2);
        EntranceNum = r3;
        EntranceType r5 = new EntranceType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EntranceType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EntranceType.class);
    }

    private EntranceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EntranceType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EntranceNum;
    L12:
        return EntranceTxt;
    L14:
        return EntranceNone;
    }

    public static EntranceType valueOf(String r1) {
        return (EntranceType) Enum.valueOf(EntranceType.class, r1);
    }

    public static EntranceType[] values() {
        return (EntranceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
