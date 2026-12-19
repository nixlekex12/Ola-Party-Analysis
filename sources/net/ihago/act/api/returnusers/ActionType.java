package net.ihago.act.api.returnusers;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ActionType extends Enum<ActionType> implements WireEnum {
    private static final /* synthetic */ ActionType[] $VALUES = null;
    public static final ProtoAdapter<ActionType> ADAPTER = null;
    public static final ActionType UNRECOGNIZED = null;
    public static final ActionType kActionTypeChannel = null;
    public static final ActionType kActionTypeChannelDiamond = null;
    public static final ActionType kActionTypeGame = null;
    public static final ActionType kActionTypeGameCoin = null;
    public static final ActionType kActionTypeMall = null;
    public static final ActionType kActionTypeNone = null;
    private final int value;

    static {
        ActionType r0 = new ActionType("kActionTypeNone", 0, 0);
        kActionTypeNone = r0;
        ActionType r1 = new ActionType("kActionTypeMall", 1, 1);
        kActionTypeMall = r1;
        ActionType r3 = new ActionType("kActionTypeGame", 2, 2);
        kActionTypeGame = r3;
        ActionType r5 = new ActionType("kActionTypeGameCoin", 3, 3);
        kActionTypeGameCoin = r5;
        ActionType r7 = new ActionType("kActionTypeChannel", 4, 4);
        kActionTypeChannel = r7;
        ActionType r9 = new ActionType("kActionTypeChannelDiamond", 5, 5);
        kActionTypeChannelDiamond = r9;
        ActionType r11 = new ActionType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ActionType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ActionType.class);
    }

    private ActionType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActionType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return kActionTypeChannelDiamond;
    L18:
        return kActionTypeChannel;
    L20:
        return kActionTypeGameCoin;
    L22:
        return kActionTypeGame;
    L24:
        return kActionTypeMall;
    L26:
        return kActionTypeNone;
    }

    public static ActionType valueOf(String r1) {
        return (ActionType) Enum.valueOf(ActionType.class, r1);
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
