package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum FType extends Enum<FType> implements WireEnum {
    private static final /* synthetic */ FType[] $VALUES = null;
    public static final ProtoAdapter<FType> ADAPTER = null;
    public static final FType UNRECOGNIZED = null;
    public static final FType kFTypeAddrlist = null;
    public static final FType kFTypeFacebook = null;
    public static final FType kFTypeInvite = null;
    public static final FType kFTypeUNKNOWN = null;
    public static final FType kFTypeZalo = null;
    private final int value;

    static {
        FType r0 = new FType("kFTypeUNKNOWN", 0, 0);
        kFTypeUNKNOWN = r0;
        FType r1 = new FType("kFTypeAddrlist", 1, 1);
        kFTypeAddrlist = r1;
        FType r3 = new FType("kFTypeFacebook", 2, 2);
        kFTypeFacebook = r3;
        FType r5 = new FType("kFTypeInvite", 3, 3);
        kFTypeInvite = r5;
        FType r7 = new FType("kFTypeZalo", 4, 4);
        kFTypeZalo = r7;
        FType r9 = new FType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new FType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(FType.class);
    }

    private FType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kFTypeZalo;
    L16:
        return kFTypeInvite;
    L18:
        return kFTypeFacebook;
    L20:
        return kFTypeAddrlist;
    L22:
        return kFTypeUNKNOWN;
    }

    public static FType valueOf(String r1) {
        return (FType) Enum.valueOf(FType.class, r1);
    }

    public static FType[] values() {
        return (FType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
