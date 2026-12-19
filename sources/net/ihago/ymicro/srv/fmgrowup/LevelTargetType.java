package net.ihago.ymicro.srv.fmgrowup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum LevelTargetType extends Enum<LevelTargetType> implements WireEnum {
    private static final /* synthetic */ LevelTargetType[] $VALUES = null;
    public static final ProtoAdapter<LevelTargetType> ADAPTER = null;
    public static final LevelTargetType LEVEL_TARGET_FM_ACT_DAYS = null;
    public static final LevelTargetType LEVEL_TARGET_FM_COVER = null;
    public static final LevelTargetType LEVEL_TARGET_FM_KIND = null;
    public static final LevelTargetType LEVEL_TARGET_FM_MEMBER_COUNT = null;
    public static final LevelTargetType LEVEL_TARGET_FM_ROOM_ACT = null;
    public static final LevelTargetType LEVEL_TARGET_FM_ZONE = null;
    public static final LevelTargetType LEVEL_TARGET_NONE = null;
    public static final LevelTargetType UNRECOGNIZED = null;
    private final int value;

    static {
        LevelTargetType r0 = new LevelTargetType("LEVEL_TARGET_NONE", 0, 0);
        LEVEL_TARGET_NONE = r0;
        LevelTargetType r1 = new LevelTargetType("LEVEL_TARGET_FM_COVER", 1, 1);
        LEVEL_TARGET_FM_COVER = r1;
        LevelTargetType r3 = new LevelTargetType("LEVEL_TARGET_FM_KIND", 2, 2);
        LEVEL_TARGET_FM_KIND = r3;
        LevelTargetType r5 = new LevelTargetType("LEVEL_TARGET_FM_ZONE", 3, 3);
        LEVEL_TARGET_FM_ZONE = r5;
        LevelTargetType r7 = new LevelTargetType("LEVEL_TARGET_FM_MEMBER_COUNT", 4, 4);
        LEVEL_TARGET_FM_MEMBER_COUNT = r7;
        LevelTargetType r9 = new LevelTargetType("LEVEL_TARGET_FM_ACT_DAYS", 5, 5);
        LEVEL_TARGET_FM_ACT_DAYS = r9;
        LevelTargetType r11 = new LevelTargetType("LEVEL_TARGET_FM_ROOM_ACT", 6, 6);
        LEVEL_TARGET_FM_ROOM_ACT = r11;
        LevelTargetType r13 = new LevelTargetType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new LevelTargetType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(LevelTargetType.class);
    }

    private LevelTargetType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static LevelTargetType fromValue(int r0) {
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
        return LEVEL_TARGET_FM_ROOM_ACT;
    L8:
        return LEVEL_TARGET_FM_ACT_DAYS;
    L10:
        return LEVEL_TARGET_FM_MEMBER_COUNT;
    L12:
        return LEVEL_TARGET_FM_ZONE;
    L14:
        return LEVEL_TARGET_FM_KIND;
    L16:
        return LEVEL_TARGET_FM_COVER;
    L18:
        return LEVEL_TARGET_NONE;
    }

    public static LevelTargetType valueOf(String r1) {
        return (LevelTargetType) Enum.valueOf(LevelTargetType.class, r1);
    }

    public static LevelTargetType[] values() {
        return (LevelTargetType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
