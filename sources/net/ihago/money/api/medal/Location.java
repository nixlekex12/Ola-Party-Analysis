package net.ihago.money.api.medal;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Location extends Enum<Location> implements WireEnum {
    private static final /* synthetic */ Location[] $VALUES = null;
    public static final ProtoAdapter<Location> ADAPTER = null;
    public static final Location LocationActivity = null;
    public static final Location LocationLevel = null;
    public static final Location LocationNone = null;
    public static final Location LocationOperate = null;
    public static final Location UNRECOGNIZED = null;
    private final int value;

    static {
        Location r0 = new Location("LocationNone", 0, 0);
        LocationNone = r0;
        Location r1 = new Location("LocationLevel", 1, 1);
        LocationLevel = r1;
        Location r3 = new Location("LocationOperate", 2, 2);
        LocationOperate = r3;
        Location r5 = new Location("LocationActivity", 3, 3);
        LocationActivity = r5;
        Location r7 = new Location("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new Location[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(Location.class);
    }

    private Location(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Location fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return LocationActivity;
    L14:
        return LocationOperate;
    L16:
        return LocationLevel;
    L18:
        return LocationNone;
    }

    public static Location valueOf(String r1) {
        return (Location) Enum.valueOf(Location.class, r1);
    }

    public static Location[] values() {
        return (Location[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
