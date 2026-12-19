package net.ihago.money.api.anchortask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SweepType extends Enum<SweepType> implements WireEnum {
    private static final /* synthetic */ SweepType[] $VALUES = null;
    public static final ProtoAdapter<SweepType> ADAPTER = null;
    public static final SweepType UNRECOGNIZED = null;
    public static final SweepType kTypeSweepNone = null;
    public static final SweepType kTypeWhiteLight = null;
    private final int value;

    static {
        SweepType r0 = new SweepType("kTypeSweepNone", 0, 0);
        kTypeSweepNone = r0;
        SweepType r1 = new SweepType("kTypeWhiteLight", 1, 1);
        kTypeWhiteLight = r1;
        SweepType r3 = new SweepType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new SweepType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(SweepType.class);
    }

    private SweepType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SweepType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kTypeWhiteLight;
    L10:
        return kTypeSweepNone;
    }

    public static SweepType valueOf(String r1) {
        return (SweepType) Enum.valueOf(SweepType.class, r1);
    }

    public static SweepType[] values() {
        return (SweepType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
