package com.yy.hiyo.proto;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes9.dex */
public final enum RoomPluginType extends Enum<RoomPluginType> implements WireEnum {
    private static final /* synthetic */ RoomPluginType[] $VALUES = null;
    public static final ProtoAdapter<RoomPluginType> ADAPTER = null;
    public static final RoomPluginType RPT_CLOUDGAMING = null;
    public static final RoomPluginType RPT_COUNTER = null;
    public static final RoomPluginType RPT_FANS_TREASUREBOX = null;
    public static final RoomPluginType RPT_KAIKOUZHONG = null;
    public static final RoomPluginType RPT_NONE = null;
    public static final RoomPluginType RPT_PARTYWHEEL = null;
    public static final RoomPluginType RPT_ROOMPK = null;
    public static final RoomPluginType RPT_THROWTHUNDER = null;
    public static final RoomPluginType RPT_TRUTHORDARE = null;
    public static final RoomPluginType RPT_TURNTABLE_CHALLENGE = null;
    public static final RoomPluginType RPT_VOTER = null;
    public static final RoomPluginType RPT_WISH_LIST = null;
    public static final RoomPluginType UNRECOGNIZED = null;
    private final int value;

    static {
        RoomPluginType r0 = new RoomPluginType("RPT_NONE", 0, 0);
        RPT_NONE = r0;
        RoomPluginType r1 = new RoomPluginType("RPT_COUNTER", 1, 1);
        RPT_COUNTER = r1;
        RoomPluginType r3 = new RoomPluginType("RPT_ROOMPK", 2, 2);
        RPT_ROOMPK = r3;
        RoomPluginType r5 = new RoomPluginType("RPT_TURNTABLE_CHALLENGE", 3, 3);
        RPT_TURNTABLE_CHALLENGE = r5;
        RoomPluginType r7 = new RoomPluginType("RPT_FANS_TREASUREBOX", 4, 4);
        RPT_FANS_TREASUREBOX = r7;
        RoomPluginType r9 = new RoomPluginType("RPT_PARTYWHEEL", 5, 5);
        RPT_PARTYWHEEL = r9;
        RoomPluginType r11 = new RoomPluginType("RPT_TRUTHORDARE", 6, 6);
        RPT_TRUTHORDARE = r11;
        RoomPluginType r13 = new RoomPluginType("RPT_THROWTHUNDER", 7, 7);
        RPT_THROWTHUNDER = r13;
        RoomPluginType r15 = new RoomPluginType("RPT_VOTER", 8, 8);
        RPT_VOTER = r15;
        RoomPluginType r14 = new RoomPluginType("RPT_WISH_LIST", 9, 9);
        RPT_WISH_LIST = r14;
        RoomPluginType r12 = new RoomPluginType("RPT_KAIKOUZHONG", 10, 10);
        RPT_KAIKOUZHONG = r12;
        RoomPluginType r10 = new RoomPluginType("RPT_CLOUDGAMING", 11, 11);
        RPT_CLOUDGAMING = r10;
        RoomPluginType r8 = new RoomPluginType("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r8;
        $VALUES = new RoomPluginType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomPluginType.class);
    }

    private RoomPluginType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomPluginType fromValue(int r0) {
        switch(r0) {
            case 0: goto L28;
            case 1: goto L26;
            case 2: goto L24;
            case 3: goto L22;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L16;
            case 7: goto L14;
            case 8: goto L12;
            case 9: goto L10;
            case 10: goto L8;
            case 11: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return RPT_CLOUDGAMING;
    L8:
        return RPT_KAIKOUZHONG;
    L10:
        return RPT_WISH_LIST;
    L12:
        return RPT_VOTER;
    L14:
        return RPT_THROWTHUNDER;
    L16:
        return RPT_TRUTHORDARE;
    L18:
        return RPT_PARTYWHEEL;
    L20:
        return RPT_FANS_TREASUREBOX;
    L22:
        return RPT_TURNTABLE_CHALLENGE;
    L24:
        return RPT_ROOMPK;
    L26:
        return RPT_COUNTER;
    L28:
        return RPT_NONE;
    }

    public static RoomPluginType valueOf(String r1) {
        return (RoomPluginType) Enum.valueOf(RoomPluginType.class, r1);
    }

    public static RoomPluginType[] values() {
        return (RoomPluginType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
