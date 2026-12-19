package net.ihago.ymicro.api.interactivegamematch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomState extends Enum<RoomState> implements WireEnum {
    private static final /* synthetic */ RoomState[] $VALUES = null;
    public static final ProtoAdapter<RoomState> ADAPTER = null;
    public static final RoomState ERS_MATCHING = null;
    public static final RoomState ERS_NONE = null;
    public static final RoomState ERS_OVER = null;
    public static final RoomState ERS_PLAYING = null;
    public static final RoomState ERS_READY = null;
    public static final RoomState UNRECOGNIZED = null;
    private final int value;

    static {
        RoomState r0 = new RoomState("ERS_NONE", 0, 0);
        ERS_NONE = r0;
        RoomState r1 = new RoomState("ERS_MATCHING", 1, 1);
        ERS_MATCHING = r1;
        RoomState r3 = new RoomState("ERS_READY", 2, 2);
        ERS_READY = r3;
        RoomState r5 = new RoomState("ERS_PLAYING", 3, 3);
        ERS_PLAYING = r5;
        RoomState r7 = new RoomState("ERS_OVER", 4, 4);
        ERS_OVER = r7;
        RoomState r9 = new RoomState("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new RoomState[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomState.class);
    }

    private RoomState(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomState fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return ERS_OVER;
    L16:
        return ERS_PLAYING;
    L18:
        return ERS_READY;
    L20:
        return ERS_MATCHING;
    L22:
        return ERS_NONE;
    }

    public static RoomState valueOf(String r1) {
        return (RoomState) Enum.valueOf(RoomState.class, r1);
    }

    public static RoomState[] values() {
        return (RoomState[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
