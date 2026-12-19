package net.ihago.money.api.giftpanel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ActionType extends Enum<ActionType> implements WireEnum {
    private static final /* synthetic */ ActionType[] $VALUES = null;
    public static final ActionType ACTION_TYPE_NONE = null;
    public static final ActionType ACTION_TYPE_WEEKGIFT = null;
    public static final ProtoAdapter<ActionType> ADAPTER = null;
    public static final ActionType UNRECOGNIZED = null;
    private final int value;

    static {
        ActionType r0 = new ActionType("ACTION_TYPE_NONE", 0, 0);
        ACTION_TYPE_NONE = r0;
        ActionType r1 = new ActionType("ACTION_TYPE_WEEKGIFT", 1, 1);
        ACTION_TYPE_WEEKGIFT = r1;
        ActionType r3 = new ActionType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ActionType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ActionType.class);
    }

    private ActionType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActionType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ACTION_TYPE_WEEKGIFT;
    L10:
        return ACTION_TYPE_NONE;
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
