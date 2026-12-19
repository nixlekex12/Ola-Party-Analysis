package net.ihago.ymicro.srv.fmgrowup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DataBoardLatitudeType extends Enum<DataBoardLatitudeType> implements WireEnum {
    private static final /* synthetic */ DataBoardLatitudeType[] $VALUES = null;
    public static final ProtoAdapter<DataBoardLatitudeType> ADAPTER = null;
    public static final DataBoardLatitudeType LATITUDETYPE_NONE = null;
    public static final DataBoardLatitudeType LATITUDETYPE_SEVEN = null;
    public static final DataBoardLatitudeType LATITUDETYPE_THIRTY = null;
    public static final DataBoardLatitudeType LATITUDETYPE_YESTERDAY = null;
    public static final DataBoardLatitudeType UNRECOGNIZED = null;
    private final int value;

    static {
        DataBoardLatitudeType r0 = new DataBoardLatitudeType("LATITUDETYPE_NONE", 0, 0);
        LATITUDETYPE_NONE = r0;
        DataBoardLatitudeType r1 = new DataBoardLatitudeType("LATITUDETYPE_YESTERDAY", 1, 1);
        LATITUDETYPE_YESTERDAY = r1;
        DataBoardLatitudeType r3 = new DataBoardLatitudeType("LATITUDETYPE_SEVEN", 2, 2);
        LATITUDETYPE_SEVEN = r3;
        DataBoardLatitudeType r5 = new DataBoardLatitudeType("LATITUDETYPE_THIRTY", 3, 3);
        LATITUDETYPE_THIRTY = r5;
        DataBoardLatitudeType r7 = new DataBoardLatitudeType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new DataBoardLatitudeType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(DataBoardLatitudeType.class);
    }

    private DataBoardLatitudeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DataBoardLatitudeType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return LATITUDETYPE_THIRTY;
    L14:
        return LATITUDETYPE_SEVEN;
    L16:
        return LATITUDETYPE_YESTERDAY;
    L18:
        return LATITUDETYPE_NONE;
    }

    public static DataBoardLatitudeType valueOf(String r1) {
        return (DataBoardLatitudeType) Enum.valueOf(DataBoardLatitudeType.class, r1);
    }

    public static DataBoardLatitudeType[] values() {
        return (DataBoardLatitudeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
