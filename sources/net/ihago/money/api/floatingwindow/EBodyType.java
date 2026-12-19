package net.ihago.money.api.floatingwindow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EBodyType extends Enum<EBodyType> implements WireEnum {
    private static final /* synthetic */ EBodyType[] $VALUES = null;
    public static final ProtoAdapter<EBodyType> ADAPTER = null;
    public static final EBodyType EBodyTypePic = null;
    public static final EBodyType EBodyTypeSvga = null;
    public static final EBodyType UNRECOGNIZED = null;
    private final int value;

    static {
        EBodyType r0 = new EBodyType("EBodyTypePic", 0, 0);
        EBodyTypePic = r0;
        EBodyType r1 = new EBodyType("EBodyTypeSvga", 1, 1);
        EBodyTypeSvga = r1;
        EBodyType r3 = new EBodyType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EBodyType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EBodyType.class);
    }

    private EBodyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EBodyType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return EBodyTypeSvga;
    L10:
        return EBodyTypePic;
    }

    public static EBodyType valueOf(String r1) {
        return (EBodyType) Enum.valueOf(EBodyType.class, r1);
    }

    public static EBodyType[] values() {
        return (EBodyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
