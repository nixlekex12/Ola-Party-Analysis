package net.ihago.room.api.relationchainrrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ELabelType extends Enum<ELabelType> implements WireEnum {
    private static final /* synthetic */ ELabelType[] $VALUES = null;
    public static final ProtoAdapter<ELabelType> ADAPTER = null;
    public static final ELabelType ELT_ACTIVE_LABEL = null;
    public static final ELabelType ELT_NONE = null;
    public static final ELabelType UNRECOGNIZED = null;
    private final int value;

    static {
        ELabelType r0 = new ELabelType("ELT_NONE", 0, 0);
        ELT_NONE = r0;
        ELabelType r1 = new ELabelType("ELT_ACTIVE_LABEL", 1, 1);
        ELT_ACTIVE_LABEL = r1;
        ELabelType r3 = new ELabelType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ELabelType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ELabelType.class);
    }

    private ELabelType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ELabelType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ELT_ACTIVE_LABEL;
    L10:
        return ELT_NONE;
    }

    public static ELabelType valueOf(String r1) {
        return (ELabelType) Enum.valueOf(ELabelType.class, r1);
    }

    public static ELabelType[] values() {
        return (ELabelType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
