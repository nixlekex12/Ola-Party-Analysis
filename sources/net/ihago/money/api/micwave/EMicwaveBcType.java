package net.ihago.money.api.micwave;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EMicwaveBcType extends Enum<EMicwaveBcType> implements WireEnum {
    private static final /* synthetic */ EMicwaveBcType[] $VALUES = null;
    public static final ProtoAdapter<EMicwaveBcType> ADAPTER = null;
    public static final EMicwaveBcType BC_NONE = null;
    public static final EMicwaveBcType SHOW_EFFECT = null;
    public static final EMicwaveBcType TAKE_OFF = null;
    public static final EMicwaveBcType UNRECOGNIZED = null;
    public static final EMicwaveBcType WEAR = null;
    private final int value;

    static {
        EMicwaveBcType r0 = new EMicwaveBcType("BC_NONE", 0, 0);
        BC_NONE = r0;
        EMicwaveBcType r1 = new EMicwaveBcType("WEAR", 1, 1);
        WEAR = r1;
        EMicwaveBcType r3 = new EMicwaveBcType("TAKE_OFF", 2, 2);
        TAKE_OFF = r3;
        EMicwaveBcType r5 = new EMicwaveBcType("SHOW_EFFECT", 3, 10);
        SHOW_EFFECT = r5;
        EMicwaveBcType r7 = new EMicwaveBcType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EMicwaveBcType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EMicwaveBcType.class);
    }

    private EMicwaveBcType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EMicwaveBcType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 10) goto L12;
        return UNRECOGNIZED;
    L12:
        return SHOW_EFFECT;
    L14:
        return TAKE_OFF;
    L16:
        return WEAR;
    L18:
        return BC_NONE;
    }

    public static EMicwaveBcType valueOf(String r1) {
        return (EMicwaveBcType) Enum.valueOf(EMicwaveBcType.class, r1);
    }

    public static EMicwaveBcType[] values() {
        return (EMicwaveBcType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
