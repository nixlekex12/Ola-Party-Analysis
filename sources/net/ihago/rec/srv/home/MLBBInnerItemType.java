package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MLBBInnerItemType extends Enum<MLBBInnerItemType> implements WireEnum {
    private static final /* synthetic */ MLBBInnerItemType[] $VALUES = null;
    public static final ProtoAdapter<MLBBInnerItemType> ADAPTER = null;
    public static final MLBBInnerItemType MLBB_BACKGROUND = null;
    public static final MLBBInnerItemType MLBB_CHANNELLIST = null;
    public static final MLBBInnerItemType MLBB_CHANNELROOM = null;
    public static final MLBBInnerItemType MLBB_NONE = null;
    public static final MLBBInnerItemType UNRECOGNIZED = null;
    private final int value;

    static {
        MLBBInnerItemType r0 = new MLBBInnerItemType("MLBB_NONE", 0, 0);
        MLBB_NONE = r0;
        MLBBInnerItemType r1 = new MLBBInnerItemType("MLBB_BACKGROUND", 1, 1);
        MLBB_BACKGROUND = r1;
        MLBBInnerItemType r3 = new MLBBInnerItemType("MLBB_CHANNELROOM", 2, 2);
        MLBB_CHANNELROOM = r3;
        MLBBInnerItemType r5 = new MLBBInnerItemType("MLBB_CHANNELLIST", 3, 3);
        MLBB_CHANNELLIST = r5;
        MLBBInnerItemType r7 = new MLBBInnerItemType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new MLBBInnerItemType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(MLBBInnerItemType.class);
    }

    private MLBBInnerItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MLBBInnerItemType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return MLBB_CHANNELLIST;
    L14:
        return MLBB_CHANNELROOM;
    L16:
        return MLBB_BACKGROUND;
    L18:
        return MLBB_NONE;
    }

    public static MLBBInnerItemType valueOf(String r1) {
        return (MLBBInnerItemType) Enum.valueOf(MLBBInnerItemType.class, r1);
    }

    public static MLBBInnerItemType[] values() {
        return (MLBBInnerItemType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
