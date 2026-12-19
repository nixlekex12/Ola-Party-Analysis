package net.ihago.money.api.anchorlevel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum StatType extends Enum<StatType> implements WireEnum {
    private static final /* synthetic */ StatType[] $VALUES = null;
    public static final ProtoAdapter<StatType> ADAPTER = null;
    public static final StatType StatTypeAll = null;
    public static final StatType StatTypeLive = null;
    public static final StatType StatTypeNone = null;
    public static final StatType StatTypeParty = null;
    public static final StatType UNRECOGNIZED = null;
    private final int value;

    static {
        StatType r0 = new StatType("StatTypeNone", 0, 0);
        StatTypeNone = r0;
        StatType r1 = new StatType("StatTypeParty", 1, 1);
        StatTypeParty = r1;
        StatType r3 = new StatType("StatTypeLive", 2, 2);
        StatTypeLive = r3;
        StatType r5 = new StatType("StatTypeAll", 3, 3);
        StatTypeAll = r5;
        StatType r7 = new StatType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new StatType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(StatType.class);
    }

    private StatType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static StatType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return StatTypeAll;
    L14:
        return StatTypeLive;
    L16:
        return StatTypeParty;
    L18:
        return StatTypeNone;
    }

    public static StatType valueOf(String r1) {
        return (StatType) Enum.valueOf(StatType.class, r1);
    }

    public static StatType[] values() {
        return (StatType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
