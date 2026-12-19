package net.ihago.gangup.api.mission;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EEntryType extends Enum<EEntryType> implements WireEnum {
    private static final /* synthetic */ EEntryType[] $VALUES = null;
    public static final ProtoAdapter<EEntryType> ADAPTER = null;
    public static final EEntryType E_ET_None = null;
    public static final EEntryType E_ET_Popup = null;
    public static final EEntryType E_ET_Top_Right = null;
    public static final EEntryType UNRECOGNIZED = null;
    private final int value;

    static {
        EEntryType r0 = new EEntryType("E_ET_None", 0, 0);
        E_ET_None = r0;
        EEntryType r1 = new EEntryType("E_ET_Top_Right", 1, 1);
        E_ET_Top_Right = r1;
        EEntryType r3 = new EEntryType("E_ET_Popup", 2, 2);
        E_ET_Popup = r3;
        EEntryType r5 = new EEntryType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EEntryType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EEntryType.class);
    }

    private EEntryType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EEntryType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return E_ET_Popup;
    L12:
        return E_ET_Top_Right;
    L14:
        return E_ET_None;
    }

    public static EEntryType valueOf(String r1) {
        return (EEntryType) Enum.valueOf(EEntryType.class, r1);
    }

    public static EEntryType[] values() {
        return (EEntryType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
