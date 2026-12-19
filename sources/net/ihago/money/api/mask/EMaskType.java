package net.ihago.money.api.mask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EMaskType extends Enum<EMaskType> implements WireEnum {
    private static final /* synthetic */ EMaskType[] $VALUES = null;
    public static final ProtoAdapter<EMaskType> ADAPTER = null;
    public static final EMaskType MaskDance = null;
    public static final EMaskType MaskDecal = null;
    public static final EMaskType MaskDefault = null;
    public static final EMaskType MaskEffect = null;
    public static final EMaskType MaskExpression = null;
    public static final EMaskType MaskFilter = null;
    public static final EMaskType MaskPass = null;
    public static final EMaskType UNRECOGNIZED = null;
    private final int value;

    static {
        EMaskType r0 = new EMaskType("MaskDefault", 0, 0);
        MaskDefault = r0;
        EMaskType r1 = new EMaskType("MaskFilter", 1, 1);
        MaskFilter = r1;
        EMaskType r3 = new EMaskType("MaskEffect", 2, 2);
        MaskEffect = r3;
        EMaskType r5 = new EMaskType("MaskDance", 3, 3);
        MaskDance = r5;
        EMaskType r7 = new EMaskType("MaskExpression", 4, 4);
        MaskExpression = r7;
        EMaskType r9 = new EMaskType("MaskDecal", 5, 5);
        MaskDecal = r9;
        EMaskType r11 = new EMaskType("MaskPass", 6, 6);
        MaskPass = r11;
        EMaskType r13 = new EMaskType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new EMaskType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(EMaskType.class);
    }

    private EMaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EMaskType fromValue(int r0) {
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
        return MaskPass;
    L8:
        return MaskDecal;
    L10:
        return MaskExpression;
    L12:
        return MaskDance;
    L14:
        return MaskEffect;
    L16:
        return MaskFilter;
    L18:
        return MaskDefault;
    }

    public static EMaskType valueOf(String r1) {
        return (EMaskType) Enum.valueOf(EMaskType.class, r1);
    }

    public static EMaskType[] values() {
        return (EMaskType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
