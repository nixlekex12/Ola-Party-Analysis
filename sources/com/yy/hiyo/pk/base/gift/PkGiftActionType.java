package com.yy.hiyo.pk.base.gift;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes8.dex */
public final enum PkGiftActionType extends Enum<PkGiftActionType> implements WireEnum {
    private static final /* synthetic */ PkGiftActionType[] $VALUES = null;
    public static final PkGiftActionType ACTION_TYPE_BONUS = null;
    public static final PkGiftActionType ACTION_TYPE_FREEZE = null;
    public static final PkGiftActionType ACTION_TYPE_NONE = null;
    public static final PkGiftActionType ACTION_TYPE_REDUCTION = null;
    public static final PkGiftActionType ACTION_TYPE_THAW = null;
    public static final ProtoAdapter<PkGiftActionType> ADAPTER = null;
    public static final PkGiftActionType UNRECOGNIZED = null;
    private final int value;

    static {
        PkGiftActionType r0 = new PkGiftActionType("ACTION_TYPE_NONE", 0, 0);
        ACTION_TYPE_NONE = r0;
        PkGiftActionType r1 = new PkGiftActionType("ACTION_TYPE_BONUS", 1, 1);
        ACTION_TYPE_BONUS = r1;
        PkGiftActionType r3 = new PkGiftActionType("ACTION_TYPE_FREEZE", 2, 2);
        ACTION_TYPE_FREEZE = r3;
        PkGiftActionType r5 = new PkGiftActionType("ACTION_TYPE_THAW", 3, 3);
        ACTION_TYPE_THAW = r5;
        PkGiftActionType r7 = new PkGiftActionType("ACTION_TYPE_REDUCTION", 4, 4);
        ACTION_TYPE_REDUCTION = r7;
        PkGiftActionType r9 = new PkGiftActionType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new PkGiftActionType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(PkGiftActionType.class);
    }

    private PkGiftActionType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PkGiftActionType fromValue(int r1) {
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

    public static PkGiftActionType valueOf(String r1) {
        return (PkGiftActionType) Enum.valueOf(PkGiftActionType.class, r1);
    }

    public static PkGiftActionType[] values() {
        return (PkGiftActionType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
