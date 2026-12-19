package net.ihago.room.srv.discover_players;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Distance extends Enum<Distance> implements WireEnum {
    private static final /* synthetic */ Distance[] $VALUES = null;
    public static final ProtoAdapter<Distance> ADAPTER = null;
    public static final Distance DISTANCE_INVALID = null;
    public static final Distance DISTANCE_NONE = null;
    public static final Distance UNRECOGNIZED = null;
    private final int value;

    static {
        Distance r0 = new Distance("DISTANCE_NONE", 0, 0);
        DISTANCE_NONE = r0;
        Distance r1 = new Distance("DISTANCE_INVALID", 1, -1);
        DISTANCE_INVALID = r1;
        Distance r3 = new Distance("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new Distance[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(Distance.class);
    }

    private Distance(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Distance fromValue(int r1) {
        if (r1 == (-1)) goto L10;
        if (r1 == 0) goto L8;
        return UNRECOGNIZED;
    L8:
        return DISTANCE_NONE;
    L10:
        return DISTANCE_INVALID;
    }

    public static Distance valueOf(String r1) {
        return (Distance) Enum.valueOf(Distance.class, r1);
    }

    public static Distance[] values() {
        return (Distance[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
