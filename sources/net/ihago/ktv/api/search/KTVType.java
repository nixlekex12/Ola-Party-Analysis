package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum KTVType extends Enum<KTVType> implements WireEnum {
    private static final /* synthetic */ KTVType[] $VALUES = null;
    public static final ProtoAdapter<KTVType> ADAPTER = null;
    public static final KTVType KTV_2D = null;
    public static final KTVType KTV_3D = null;
    public static final KTVType KTV_3D_ALI = null;
    public static final KTVType UNRECOGNIZED = null;
    private final int value;

    static {
        KTVType r0 = new KTVType("KTV_2D", 0, 0);
        KTV_2D = r0;
        KTVType r1 = new KTVType("KTV_3D", 1, 1);
        KTV_3D = r1;
        KTVType r3 = new KTVType("KTV_3D_ALI", 2, 12);
        KTV_3D_ALI = r3;
        KTVType r5 = new KTVType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new KTVType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(KTVType.class);
    }

    private KTVType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static KTVType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 12) goto L10;
        return UNRECOGNIZED;
    L10:
        return KTV_3D_ALI;
    L12:
        return KTV_3D;
    L14:
        return KTV_2D;
    }

    public static KTVType valueOf(String r1) {
        return (KTVType) Enum.valueOf(KTVType.class, r1);
    }

    public static KTVType[] values() {
        return (KTVType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
