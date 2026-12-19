package net.ihago.base.api.entry;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EPopupType extends Enum<EPopupType> implements WireEnum {
    private static final /* synthetic */ EPopupType[] $VALUES = null;
    public static final ProtoAdapter<EPopupType> ADAPTER = null;
    public static final EPopupType EPT_H5 = null;
    public static final EPopupType EPT_NATIVE = null;
    public static final EPopupType EPT_NONE = null;
    public static final EPopupType UNRECOGNIZED = null;
    private final int value;

    static {
        EPopupType r0 = new EPopupType("EPT_NONE", 0, 0);
        EPT_NONE = r0;
        EPopupType r1 = new EPopupType("EPT_H5", 1, 1);
        EPT_H5 = r1;
        EPopupType r3 = new EPopupType("EPT_NATIVE", 2, 2);
        EPT_NATIVE = r3;
        EPopupType r5 = new EPopupType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EPopupType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPopupType.class);
    }

    private EPopupType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPopupType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EPT_NATIVE;
    L12:
        return EPT_H5;
    L14:
        return EPT_NONE;
    }

    public static EPopupType valueOf(String r1) {
        return (EPopupType) Enum.valueOf(EPopupType.class, r1);
    }

    public static EPopupType[] values() {
        return (EPopupType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
