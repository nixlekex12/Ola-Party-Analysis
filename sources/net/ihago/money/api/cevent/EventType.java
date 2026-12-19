package net.ihago.money.api.cevent;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EventType extends Enum<EventType> implements WireEnum {
    private static final /* synthetic */ EventType[] $VALUES = null;
    public static final ProtoAdapter<EventType> ADAPTER = null;
    public static final EventType None = null;
    public static final EventType Share = null;
    public static final EventType UNRECOGNIZED = null;
    private final int value;

    static {
        EventType r0 = new EventType("None", 0, 0);
        None = r0;
        EventType r1 = new EventType("Share", 1, 12);
        Share = r1;
        EventType r3 = new EventType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EventType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EventType.class);
    }

    private EventType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EventType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 12) goto L8;
        return UNRECOGNIZED;
    L8:
        return Share;
    L10:
        return None;
    }

    public static EventType valueOf(String r1) {
        return (EventType) Enum.valueOf(EventType.class, r1);
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
