package ikxd.nearby;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EULbsNearbyTime extends Enum<EULbsNearbyTime> implements WireEnum {
    private static final /* synthetic */ EULbsNearbyTime[] $VALUES = null;
    public static final ProtoAdapter<EULbsNearbyTime> ADAPTER = null;
    public static final EULbsNearbyTime EULbsNearbyTimeOneDay = null;
    public static final EULbsNearbyTime EULbsNearbyTimeSevenDay = null;
    public static final EULbsNearbyTime EULbsNearbyTimeUnknown = null;
    public static final EULbsNearbyTime UNRECOGNIZED = null;
    private final int value;

    static {
        EULbsNearbyTime r0 = new EULbsNearbyTime("EULbsNearbyTimeUnknown", 0, 0);
        EULbsNearbyTimeUnknown = r0;
        EULbsNearbyTime r1 = new EULbsNearbyTime("EULbsNearbyTimeOneDay", 1, 1);
        EULbsNearbyTimeOneDay = r1;
        EULbsNearbyTime r3 = new EULbsNearbyTime("EULbsNearbyTimeSevenDay", 2, 7);
        EULbsNearbyTimeSevenDay = r3;
        EULbsNearbyTime r5 = new EULbsNearbyTime("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EULbsNearbyTime[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EULbsNearbyTime.class);
    }

    private EULbsNearbyTime(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EULbsNearbyTime fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 7) goto L10;
        return UNRECOGNIZED;
    L10:
        return EULbsNearbyTimeSevenDay;
    L12:
        return EULbsNearbyTimeOneDay;
    L14:
        return EULbsNearbyTimeUnknown;
    }

    public static EULbsNearbyTime valueOf(String r1) {
        return (EULbsNearbyTime) Enum.valueOf(EULbsNearbyTime.class, r1);
    }

    public static EULbsNearbyTime[] values() {
        return (EULbsNearbyTime[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
