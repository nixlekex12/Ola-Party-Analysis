package net.ihago.money.api.ad3d;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SeatStatus extends Enum<SeatStatus> implements WireEnum {
    private static final /* synthetic */ SeatStatus[] $VALUES = null;
    public static final ProtoAdapter<SeatStatus> ADAPTER = null;
    public static final SeatStatus SEAT_STATUS_LOCK = null;
    public static final SeatStatus SEAT_STATUS_NONE = null;
    public static final SeatStatus SEAT_STATUS_UNLOCK = null;
    public static final SeatStatus UNRECOGNIZED = null;
    private final int value;

    static {
        SeatStatus r0 = new SeatStatus("SEAT_STATUS_NONE", 0, 0);
        SEAT_STATUS_NONE = r0;
        SeatStatus r1 = new SeatStatus("SEAT_STATUS_LOCK", 1, 1);
        SEAT_STATUS_LOCK = r1;
        SeatStatus r3 = new SeatStatus("SEAT_STATUS_UNLOCK", 2, 2);
        SEAT_STATUS_UNLOCK = r3;
        SeatStatus r5 = new SeatStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SeatStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SeatStatus.class);
    }

    private SeatStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SeatStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return SEAT_STATUS_UNLOCK;
    L12:
        return SEAT_STATUS_LOCK;
    L14:
        return SEAT_STATUS_NONE;
    }

    public static SeatStatus valueOf(String r1) {
        return (SeatStatus) Enum.valueOf(SeatStatus.class, r1);
    }

    public static SeatStatus[] values() {
        return (SeatStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
