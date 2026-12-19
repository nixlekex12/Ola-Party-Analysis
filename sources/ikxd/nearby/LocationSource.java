package ikxd.nearby;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum LocationSource extends Enum<LocationSource> implements WireEnum {
    private static final /* synthetic */ LocationSource[] $VALUES = null;
    public static final ProtoAdapter<LocationSource> ADAPTER = null;
    public static final LocationSource UNRECOGNIZED = null;
    public static final LocationSource kLocationSourceClientIp = null;
    public static final LocationSource kLocationSourceClientSdk = null;
    public static final LocationSource kLocationSourceUnknown = null;
    private final int value;

    static {
        LocationSource r0 = new LocationSource("kLocationSourceUnknown", 0, 0);
        kLocationSourceUnknown = r0;
        LocationSource r1 = new LocationSource("kLocationSourceClientSdk", 1, 1);
        kLocationSourceClientSdk = r1;
        LocationSource r3 = new LocationSource("kLocationSourceClientIp", 2, 2);
        kLocationSourceClientIp = r3;
        LocationSource r5 = new LocationSource("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new LocationSource[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(LocationSource.class);
    }

    private LocationSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static LocationSource fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kLocationSourceClientIp;
    L12:
        return kLocationSourceClientSdk;
    L14:
        return kLocationSourceUnknown;
    }

    public static LocationSource valueOf(String r1) {
        return (LocationSource) Enum.valueOf(LocationSource.class, r1);
    }

    public static LocationSource[] values() {
        return (LocationSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
