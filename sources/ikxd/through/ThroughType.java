package ikxd.through;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ThroughType extends Enum<ThroughType> implements WireEnum {
    private static final /* synthetic */ ThroughType[] $VALUES = null;
    public static final ProtoAdapter<ThroughType> ADAPTER = null;
    public static final ThroughType ThroughTypeBroadcast = null;
    public static final ThroughType ThroughTypeUnicast = null;
    public static final ThroughType UNRECOGNIZED = null;
    private final int value;

    static {
        ThroughType r0 = new ThroughType("ThroughTypeUnicast", 0, 0);
        ThroughTypeUnicast = r0;
        ThroughType r1 = new ThroughType("ThroughTypeBroadcast", 1, 1);
        ThroughTypeBroadcast = r1;
        ThroughType r3 = new ThroughType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ThroughType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ThroughType.class);
    }

    private ThroughType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ThroughType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ThroughTypeBroadcast;
    L10:
        return ThroughTypeUnicast;
    }

    public static ThroughType valueOf(String r1) {
        return (ThroughType) Enum.valueOf(ThroughType.class, r1);
    }

    public static ThroughType[] values() {
        return (ThroughType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
