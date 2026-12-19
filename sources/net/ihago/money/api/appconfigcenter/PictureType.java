package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PictureType extends Enum<PictureType> implements WireEnum {
    private static final /* synthetic */ PictureType[] $VALUES = null;
    public static final ProtoAdapter<PictureType> ADAPTER = null;
    public static final PictureType DynamicPic = null;
    public static final PictureType EmbedH5 = null;
    public static final PictureType StaticPic = null;
    public static final PictureType UNRECOGNIZED = null;
    private final int value;

    static {
        PictureType r0 = new PictureType("StaticPic", 0, 0);
        StaticPic = r0;
        PictureType r1 = new PictureType("DynamicPic", 1, 1);
        DynamicPic = r1;
        PictureType r3 = new PictureType("EmbedH5", 2, 2);
        EmbedH5 = r3;
        PictureType r5 = new PictureType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PictureType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PictureType.class);
    }

    private PictureType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PictureType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EmbedH5;
    L12:
        return DynamicPic;
    L14:
        return StaticPic;
    }

    public static PictureType valueOf(String r1) {
        return (PictureType) Enum.valueOf(PictureType.class, r1);
    }

    public static PictureType[] values() {
        return (PictureType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
