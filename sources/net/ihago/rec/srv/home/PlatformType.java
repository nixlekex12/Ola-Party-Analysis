package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PlatformType extends Enum<PlatformType> implements WireEnum {
    private static final /* synthetic */ PlatformType[] $VALUES = null;
    public static final ProtoAdapter<PlatformType> ADAPTER = null;
    public static final PlatformType PlatformTypeAndroid = null;
    public static final PlatformType PlatformTypeIos = null;
    public static final PlatformType PlatformTypeNone = null;
    public static final PlatformType UNRECOGNIZED = null;
    private final int value;

    static {
        PlatformType r0 = new PlatformType("PlatformTypeNone", 0, 0);
        PlatformTypeNone = r0;
        PlatformType r1 = new PlatformType("PlatformTypeAndroid", 1, 1);
        PlatformTypeAndroid = r1;
        PlatformType r3 = new PlatformType("PlatformTypeIos", 2, 2);
        PlatformTypeIos = r3;
        PlatformType r5 = new PlatformType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PlatformType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PlatformType.class);
    }

    private PlatformType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PlatformType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PlatformTypeIos;
    L12:
        return PlatformTypeAndroid;
    L14:
        return PlatformTypeNone;
    }

    public static PlatformType valueOf(String r1) {
        return (PlatformType) Enum.valueOf(PlatformType.class, r1);
    }

    public static PlatformType[] values() {
        return (PlatformType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
