package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CallEffectStyle extends Enum<CallEffectStyle> implements WireEnum {
    private static final /* synthetic */ CallEffectStyle[] $VALUES = null;
    public static final ProtoAdapter<CallEffectStyle> ADAPTER = null;
    public static final CallEffectStyle CALL_EFFECT_STYLE_BIG = null;
    public static final CallEffectStyle CALL_EFFECT_STYLE_MIDDLE = null;
    public static final CallEffectStyle CALL_EFFECT_STYLE_SMALL = null;
    public static final CallEffectStyle UNRECOGNIZED = null;
    private final int value;

    static {
        CallEffectStyle r0 = new CallEffectStyle("CALL_EFFECT_STYLE_SMALL", 0, 0);
        CALL_EFFECT_STYLE_SMALL = r0;
        CallEffectStyle r1 = new CallEffectStyle("CALL_EFFECT_STYLE_MIDDLE", 1, 1);
        CALL_EFFECT_STYLE_MIDDLE = r1;
        CallEffectStyle r3 = new CallEffectStyle("CALL_EFFECT_STYLE_BIG", 2, 2);
        CALL_EFFECT_STYLE_BIG = r3;
        CallEffectStyle r5 = new CallEffectStyle("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new CallEffectStyle[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(CallEffectStyle.class);
    }

    private CallEffectStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CallEffectStyle fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CALL_EFFECT_STYLE_BIG;
    L12:
        return CALL_EFFECT_STYLE_MIDDLE;
    L14:
        return CALL_EFFECT_STYLE_SMALL;
    }

    public static CallEffectStyle valueOf(String r1) {
        return (CallEffectStyle) Enum.valueOf(CallEffectStyle.class, r1);
    }

    public static CallEffectStyle[] values() {
        return (CallEffectStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
