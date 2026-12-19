package net.ihago.room.srv.micup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DataType extends Enum<DataType> implements WireEnum {
    private static final /* synthetic */ DataType[] $VALUES = null;
    public static final ProtoAdapter<DataType> ADAPTER = null;
    public static final DataType Audio = null;
    public static final DataType FingerPrint = null;
    public static final DataType UNRECOGNIZED = null;
    public static final DataType UnknownData = null;
    private final int value;

    static {
        DataType r0 = new DataType("UnknownData", 0, 0);
        UnknownData = r0;
        DataType r1 = new DataType("Audio", 1, 1);
        Audio = r1;
        DataType r3 = new DataType("FingerPrint", 2, 2);
        FingerPrint = r3;
        DataType r5 = new DataType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new DataType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(DataType.class);
    }

    private DataType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DataType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return FingerPrint;
    L12:
        return Audio;
    L14:
        return UnknownData;
    }

    public static DataType valueOf(String r1) {
        return (DataType) Enum.valueOf(DataType.class, r1);
    }

    public static DataType[] values() {
        return (DataType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
