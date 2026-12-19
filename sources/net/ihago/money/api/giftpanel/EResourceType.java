package net.ihago.money.api.giftpanel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EResourceType extends Enum<EResourceType> implements WireEnum {
    private static final /* synthetic */ EResourceType[] $VALUES = null;
    public static final ProtoAdapter<EResourceType> ADAPTER = null;
    public static final EResourceType RT_NONE = null;
    public static final EResourceType RT_PIC = null;
    public static final EResourceType RT_SVGA = null;
    public static final EResourceType UNRECOGNIZED = null;
    private final int value;

    static {
        EResourceType r0 = new EResourceType("RT_NONE", 0, 0);
        RT_NONE = r0;
        EResourceType r1 = new EResourceType("RT_PIC", 1, 1);
        RT_PIC = r1;
        EResourceType r3 = new EResourceType("RT_SVGA", 2, 2);
        RT_SVGA = r3;
        EResourceType r5 = new EResourceType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EResourceType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EResourceType.class);
    }

    private EResourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EResourceType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return RT_SVGA;
    L12:
        return RT_PIC;
    L14:
        return RT_NONE;
    }

    public static EResourceType valueOf(String r1) {
        return (EResourceType) Enum.valueOf(EResourceType.class, r1);
    }

    public static EResourceType[] values() {
        return (EResourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
