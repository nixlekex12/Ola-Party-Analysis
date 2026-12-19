package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EventTracking extends Enum<EventTracking> implements WireEnum {
    private static final /* synthetic */ EventTracking[] $VALUES = null;
    public static final ProtoAdapter<EventTracking> ADAPTER = null;
    public static final EventTracking EVENT_TRACKING_ALGO = null;
    public static final EventTracking EVENT_TRACKING_BIZ = null;
    public static final EventTracking EVENT_TRACKING_COLD_BOOST = null;
    public static final EventTracking EVENT_TRACKING_DDL = null;
    public static final EventTracking EVENT_TRACKING_FIXED_TOP = null;
    public static final EventTracking EVENT_TRACKING_UNSPECIFIED = null;
    public static final EventTracking EVENT_TRACKING_WEAK_RELATION = null;
    public static final EventTracking UNRECOGNIZED = null;
    private final int value;

    static {
        EventTracking r0 = new EventTracking("EVENT_TRACKING_UNSPECIFIED", 0, 0);
        EVENT_TRACKING_UNSPECIFIED = r0;
        EventTracking r1 = new EventTracking("EVENT_TRACKING_COLD_BOOST", 1, 1);
        EVENT_TRACKING_COLD_BOOST = r1;
        EventTracking r3 = new EventTracking("EVENT_TRACKING_FIXED_TOP", 2, 2);
        EVENT_TRACKING_FIXED_TOP = r3;
        EventTracking r5 = new EventTracking("EVENT_TRACKING_ALGO", 3, 3);
        EVENT_TRACKING_ALGO = r5;
        EventTracking r7 = new EventTracking("EVENT_TRACKING_DDL", 4, 4);
        EVENT_TRACKING_DDL = r7;
        EventTracking r9 = new EventTracking("EVENT_TRACKING_BIZ", 5, 5);
        EVENT_TRACKING_BIZ = r9;
        EventTracking r11 = new EventTracking("EVENT_TRACKING_WEAK_RELATION", 6, 6);
        EVENT_TRACKING_WEAK_RELATION = r11;
        EventTracking r13 = new EventTracking("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new EventTracking[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(EventTracking.class);
    }

    private EventTracking(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EventTracking fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return EVENT_TRACKING_WEAK_RELATION;
    L8:
        return EVENT_TRACKING_BIZ;
    L10:
        return EVENT_TRACKING_DDL;
    L12:
        return EVENT_TRACKING_ALGO;
    L14:
        return EVENT_TRACKING_FIXED_TOP;
    L16:
        return EVENT_TRACKING_COLD_BOOST;
    L18:
        return EVENT_TRACKING_UNSPECIFIED;
    }

    public static EventTracking valueOf(String r1) {
        return (EventTracking) Enum.valueOf(EventTracking.class, r1);
    }

    public static EventTracking[] values() {
        return (EventTracking[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
