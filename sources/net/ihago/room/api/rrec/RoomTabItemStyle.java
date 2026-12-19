package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomTabItemStyle extends Enum<RoomTabItemStyle> implements WireEnum {
    private static final /* synthetic */ RoomTabItemStyle[] $VALUES = null;
    public static final ProtoAdapter<RoomTabItemStyle> ADAPTER = null;
    public static final RoomTabItemStyle DEFAULT = null;
    public static final RoomTabItemStyle GAME_TAB_STYLE = null;
    public static final RoomTabItemStyle NT_IMMERSIVE_STYLE = null;
    public static final RoomTabItemStyle UNRECOGNIZED = null;
    private final int value;

    static {
        RoomTabItemStyle r0 = new RoomTabItemStyle("DEFAULT", 0, 0);
        DEFAULT = r0;
        RoomTabItemStyle r1 = new RoomTabItemStyle("GAME_TAB_STYLE", 1, 1);
        GAME_TAB_STYLE = r1;
        RoomTabItemStyle r3 = new RoomTabItemStyle("NT_IMMERSIVE_STYLE", 2, 11);
        NT_IMMERSIVE_STYLE = r3;
        RoomTabItemStyle r5 = new RoomTabItemStyle("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RoomTabItemStyle[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomTabItemStyle.class);
    }

    private RoomTabItemStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomTabItemStyle fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 11) goto L10;
        return UNRECOGNIZED;
    L10:
        return NT_IMMERSIVE_STYLE;
    L12:
        return GAME_TAB_STYLE;
    L14:
        return DEFAULT;
    }

    public static RoomTabItemStyle valueOf(String r1) {
        return (RoomTabItemStyle) Enum.valueOf(RoomTabItemStyle.class, r1);
    }

    public static RoomTabItemStyle[] values() {
        return (RoomTabItemStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
