package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CommonItemProto extends Enum<CommonItemProto> implements WireEnum {
    private static final /* synthetic */ CommonItemProto[] $VALUES = null;
    public static final ProtoAdapter<CommonItemProto> ADAPTER = null;
    public static final CommonItemProto CommonItemProtoHTML = null;
    public static final CommonItemProto CommonItemProtoNone = null;
    public static final CommonItemProto UNRECOGNIZED = null;
    private final int value;

    static {
        CommonItemProto r0 = new CommonItemProto("CommonItemProtoNone", 0, 0);
        CommonItemProtoNone = r0;
        CommonItemProto r1 = new CommonItemProto("CommonItemProtoHTML", 1, 1);
        CommonItemProtoHTML = r1;
        CommonItemProto r3 = new CommonItemProto("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new CommonItemProto[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(CommonItemProto.class);
    }

    private CommonItemProto(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CommonItemProto fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return CommonItemProtoHTML;
    L10:
        return CommonItemProtoNone;
    }

    public static CommonItemProto valueOf(String r1) {
        return (CommonItemProto) Enum.valueOf(CommonItemProto.class, r1);
    }

    public static CommonItemProto[] values() {
        return (CommonItemProto[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
