package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CallEffectType extends Enum<CallEffectType> implements WireEnum {
    private static final /* synthetic */ CallEffectType[] $VALUES = null;
    public static final ProtoAdapter<CallEffectType> ADAPTER = null;
    public static final CallEffectType CALL_EFFECT_TYPE_GIFT = null;
    public static final CallEffectType CALL_EFFECT_TYPE_JOIN = null;
    public static final CallEffectType CALL_EFFECT_TYPE_NONE = null;
    public static final CallEffectType UNRECOGNIZED = null;
    private final int value;

    static {
        CallEffectType r0 = new CallEffectType("CALL_EFFECT_TYPE_NONE", 0, 0);
        CALL_EFFECT_TYPE_NONE = r0;
        CallEffectType r1 = new CallEffectType("CALL_EFFECT_TYPE_JOIN", 1, 1);
        CALL_EFFECT_TYPE_JOIN = r1;
        CallEffectType r3 = new CallEffectType("CALL_EFFECT_TYPE_GIFT", 2, 2);
        CALL_EFFECT_TYPE_GIFT = r3;
        CallEffectType r5 = new CallEffectType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new CallEffectType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(CallEffectType.class);
    }

    private CallEffectType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CallEffectType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CALL_EFFECT_TYPE_GIFT;
    L12:
        return CALL_EFFECT_TYPE_JOIN;
    L14:
        return CALL_EFFECT_TYPE_NONE;
    }

    public static CallEffectType valueOf(String r1) {
        return (CallEffectType) Enum.valueOf(CallEffectType.class, r1);
    }

    public static CallEffectType[] values() {
        return (CallEffectType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
