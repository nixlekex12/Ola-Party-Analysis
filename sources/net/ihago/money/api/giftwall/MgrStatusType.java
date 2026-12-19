package net.ihago.money.api.giftwall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MgrStatusType extends Enum<MgrStatusType> implements WireEnum {
    private static final /* synthetic */ MgrStatusType[] $VALUES = null;
    public static final ProtoAdapter<MgrStatusType> ADAPTER = null;
    public static final MgrStatusType UNRECOGNIZED = null;
    public static final MgrStatusType kStatusTypeNoShow = null;
    public static final MgrStatusType kStatusTypeNone = null;
    public static final MgrStatusType kStatusTypeShow = null;
    public static final MgrStatusType kStatusTypeWhite = null;
    private final int value;

    static {
        MgrStatusType r0 = new MgrStatusType("kStatusTypeNone", 0, 0);
        kStatusTypeNone = r0;
        MgrStatusType r1 = new MgrStatusType("kStatusTypeShow", 1, 1);
        kStatusTypeShow = r1;
        MgrStatusType r3 = new MgrStatusType("kStatusTypeNoShow", 2, 2);
        kStatusTypeNoShow = r3;
        MgrStatusType r5 = new MgrStatusType("kStatusTypeWhite", 3, 3);
        kStatusTypeWhite = r5;
        MgrStatusType r7 = new MgrStatusType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new MgrStatusType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(MgrStatusType.class);
    }

    private MgrStatusType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MgrStatusType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kStatusTypeWhite;
    L14:
        return kStatusTypeNoShow;
    L16:
        return kStatusTypeShow;
    L18:
        return kStatusTypeNone;
    }

    public static MgrStatusType valueOf(String r1) {
        return (MgrStatusType) Enum.valueOf(MgrStatusType.class, r1);
    }

    public static MgrStatusType[] values() {
        return (MgrStatusType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
