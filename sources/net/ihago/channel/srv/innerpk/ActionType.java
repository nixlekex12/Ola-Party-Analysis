package net.ihago.channel.srv.innerpk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ActionType extends Enum<ActionType> implements WireEnum {
    private static final /* synthetic */ ActionType[] $VALUES = null;
    public static final ActionType ACTION_TYPE_BONUS = null;
    public static final ActionType ACTION_TYPE_FREEZE = null;
    public static final ActionType ACTION_TYPE_NONE = null;
    public static final ActionType ACTION_TYPE_REDUCTION = null;
    public static final ActionType ACTION_TYPE_THAW = null;
    public static final ProtoAdapter<ActionType> ADAPTER = null;
    public static final ActionType UNRECOGNIZED = null;
    private final int value;

    static {
        ActionType r0 = new ActionType("ACTION_TYPE_NONE", 0, 0);
        ACTION_TYPE_NONE = r0;
        ActionType r1 = new ActionType("ACTION_TYPE_BONUS", 1, 1);
        ACTION_TYPE_BONUS = r1;
        ActionType r3 = new ActionType("ACTION_TYPE_FREEZE", 2, 2);
        ACTION_TYPE_FREEZE = r3;
        ActionType r5 = new ActionType("ACTION_TYPE_THAW", 3, 3);
        ACTION_TYPE_THAW = r5;
        ActionType r7 = new ActionType("ACTION_TYPE_REDUCTION", 4, 4);
        ACTION_TYPE_REDUCTION = r7;
        ActionType r9 = new ActionType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ActionType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ActionType.class);
    }

    private ActionType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActionType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return ACTION_TYPE_REDUCTION;
    L16:
        return ACTION_TYPE_THAW;
    L18:
        return ACTION_TYPE_FREEZE;
    L20:
        return ACTION_TYPE_BONUS;
    L22:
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
