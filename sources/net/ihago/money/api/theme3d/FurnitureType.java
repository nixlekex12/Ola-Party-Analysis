package net.ihago.money.api.theme3d;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FurnitureType extends Enum<FurnitureType> implements WireEnum {
    private static final /* synthetic */ FurnitureType[] $VALUES = null;
    public static final ProtoAdapter<FurnitureType> ADAPTER = null;
    public static final FurnitureType FURNITURE_BACKGROUND = null;
    public static final FurnitureType FURNITURE_BONFIRE = null;
    public static final FurnitureType FURNITURE_CABINET = null;
    public static final FurnitureType FURNITURE_CARPET = null;
    public static final FurnitureType FURNITURE_CHAIR = null;
    public static final FurnitureType FURNITURE_FLOOR = null;
    public static final FurnitureType FURNITURE_LAMP = null;
    public static final FurnitureType FURNITURE_NONE = null;
    public static final FurnitureType FURNITURE_SOFA = null;
    public static final FurnitureType FURNITURE_STAGE = null;
    public static final FurnitureType FURNITURE_TEATABLE = null;
    public static final FurnitureType FURNITURE_TENT = null;
    public static final FurnitureType FURNITURE_TEST = null;
    public static final FurnitureType FURNITURE_VOICE_BOX = null;
    public static final FurnitureType FURNITURE_WALL = null;
    public static final FurnitureType UNRECOGNIZED = null;
    private final int value;

    static {
        FurnitureType r0 = new FurnitureType("FURNITURE_NONE", 0, 0);
        FURNITURE_NONE = r0;
        FurnitureType r1 = new FurnitureType("FURNITURE_WALL", 1, 1);
        FURNITURE_WALL = r1;
        FurnitureType r3 = new FurnitureType("FURNITURE_FLOOR", 2, 2);
        FURNITURE_FLOOR = r3;
        FurnitureType r5 = new FurnitureType("FURNITURE_TEATABLE", 3, 3);
        FURNITURE_TEATABLE = r5;
        FurnitureType r7 = new FurnitureType("FURNITURE_CABINET", 4, 4);
        FURNITURE_CABINET = r7;
        FurnitureType r9 = new FurnitureType("FURNITURE_SOFA", 5, 5);
        FURNITURE_SOFA = r9;
        FurnitureType r11 = new FurnitureType("FURNITURE_STAGE", 6, 20);
        FURNITURE_STAGE = r11;
        FurnitureType r13 = new FurnitureType("FURNITURE_BACKGROUND", 7, 21);
        FURNITURE_BACKGROUND = r13;
        FurnitureType r12 = new FurnitureType("FURNITURE_VOICE_BOX", 8, 22);
        FURNITURE_VOICE_BOX = r12;
        FurnitureType r10 = new FurnitureType("FURNITURE_CHAIR", 9, 30);
        FURNITURE_CHAIR = r10;
        FurnitureType r8 = new FurnitureType("FURNITURE_BONFIRE", 10, 31);
        FURNITURE_BONFIRE = r8;
        FurnitureType r6 = new FurnitureType("FURNITURE_CARPET", 11, 32);
        FURNITURE_CARPET = r6;
        FurnitureType r4 = new FurnitureType("FURNITURE_LAMP", 12, 33);
        FURNITURE_LAMP = r4;
        FurnitureType r2 = new FurnitureType("FURNITURE_TENT", 13, 34);
        FURNITURE_TENT = r2;
        FurnitureType r14 = new FurnitureType("FURNITURE_TEST", 14, 100);
        FURNITURE_TEST = r14;
        FurnitureType r15 = new FurnitureType("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r15;
        $VALUES = new FurnitureType[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(FurnitureType.class);
    }

    private FurnitureType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FurnitureType fromValue(int r1) {
        if (r1 == 0) goto L48;
        if (r1 == 1) goto L46;
        if (r1 == 2) goto L44;
        if (r1 == 3) goto L42;
        if (r1 == 4) goto L40;
        if (r1 == 5) goto L38;
        if (r1 == 100) goto L36;
        switch(r1) {
            case 20: goto L34;
            case 21: goto L32;
            case 22: goto L30;
            default: goto L16;
        };
    L16:
        switch(r1) {
            case 30: goto L28;
            case 31: goto L26;
            case 32: goto L24;
            case 33: goto L22;
            case 34: goto L20;
            default: goto L18;
        };
    L18:
        return UNRECOGNIZED;
    L20:
        return FURNITURE_TENT;
    L22:
        return FURNITURE_LAMP;
    L24:
        return FURNITURE_CARPET;
    L26:
        return FURNITURE_BONFIRE;
    L28:
        return FURNITURE_CHAIR;
    L30:
        return FURNITURE_VOICE_BOX;
    L32:
        return FURNITURE_BACKGROUND;
    L34:
        return FURNITURE_STAGE;
    L36:
        return FURNITURE_TEST;
    L38:
        return FURNITURE_SOFA;
    L40:
        return FURNITURE_CABINET;
    L42:
        return FURNITURE_TEATABLE;
    L44:
        return FURNITURE_FLOOR;
    L46:
        return FURNITURE_WALL;
    L48:
        return FURNITURE_NONE;
    }

    public static FurnitureType valueOf(String r1) {
        return (FurnitureType) Enum.valueOf(FurnitureType.class, r1);
    }

    public static FurnitureType[] values() {
        return (FurnitureType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
