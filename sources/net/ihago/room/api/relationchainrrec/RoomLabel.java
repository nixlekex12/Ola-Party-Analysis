package net.ihago.room.api.relationchainrrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomLabel extends Enum<RoomLabel> implements WireEnum {
    private static final /* synthetic */ RoomLabel[] $VALUES = null;
    public static final ProtoAdapter<RoomLabel> ADAPTER = null;
    public static final RoomLabel ELR_CHOICENESS = null;
    public static final RoomLabel ERL_FOLLOWEE = null;
    public static final RoomLabel ERL_HAVE_SEATS = null;
    public static final RoomLabel ERL_MY_CHANNEL_ROOM = null;
    public static final RoomLabel ERL_NONE = null;
    public static final RoomLabel ERL_SAME_CITY = null;
    public static final RoomLabel UNRECOGNIZED = null;
    private final int value;

    static {
        RoomLabel r0 = new RoomLabel("ERL_NONE", 0, 0);
        ERL_NONE = r0;
        RoomLabel r1 = new RoomLabel("ERL_HAVE_SEATS", 1, 1);
        ERL_HAVE_SEATS = r1;
        RoomLabel r3 = new RoomLabel("ERL_SAME_CITY", 2, 2);
        ERL_SAME_CITY = r3;
        RoomLabel r5 = new RoomLabel("ERL_FOLLOWEE", 3, 3);
        ERL_FOLLOWEE = r5;
        RoomLabel r7 = new RoomLabel("ERL_MY_CHANNEL_ROOM", 4, 4);
        ERL_MY_CHANNEL_ROOM = r7;
        RoomLabel r9 = new RoomLabel("ELR_CHOICENESS", 5, 5);
        ELR_CHOICENESS = r9;
        RoomLabel r11 = new RoomLabel("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new RoomLabel[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomLabel.class);
    }

    private RoomLabel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomLabel fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return ELR_CHOICENESS;
    L18:
        return ERL_MY_CHANNEL_ROOM;
    L20:
        return ERL_FOLLOWEE;
    L22:
        return ERL_SAME_CITY;
    L24:
        return ERL_HAVE_SEATS;
    L26:
        return ERL_NONE;
    }

    public static RoomLabel valueOf(String r1) {
        return (RoomLabel) Enum.valueOf(RoomLabel.class, r1);
    }

    public static RoomLabel[] values() {
        return (RoomLabel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
