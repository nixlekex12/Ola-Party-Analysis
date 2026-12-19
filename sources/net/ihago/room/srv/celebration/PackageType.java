package net.ihago.room.srv.celebration;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PackageType extends Enum<PackageType> implements WireEnum {
    private static final /* synthetic */ PackageType[] $VALUES = null;
    public static final ProtoAdapter<PackageType> ADAPTER = null;
    public static final PackageType PackageTypeCustomizedBackground = null;
    public static final PackageType PackageTypeNone = null;
    public static final PackageType UNRECOGNIZED = null;
    private final int value;

    static {
        PackageType r0 = new PackageType("PackageTypeNone", 0, 0);
        PackageTypeNone = r0;
        PackageType r1 = new PackageType("PackageTypeCustomizedBackground", 1, 1);
        PackageTypeCustomizedBackground = r1;
        PackageType r3 = new PackageType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new PackageType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(PackageType.class);
    }

    private PackageType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PackageType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return PackageTypeCustomizedBackground;
    L10:
        return PackageTypeNone;
    }

    public static PackageType valueOf(String r1) {
        return (PackageType) Enum.valueOf(PackageType.class, r1);
    }

    public static PackageType[] values() {
        return (PackageType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
