package net.ihago.base.srv.addrlist;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EFriendTypes extends Enum<EFriendTypes> implements WireEnum {
    private static final /* synthetic */ EFriendTypes[] $VALUES = null;
    public static final ProtoAdapter<EFriendTypes> ADAPTER = null;
    public static final EFriendTypes UNRECOGNIZED = null;
    public static final EFriendTypes kFriendTypeFb = null;
    public static final EFriendTypes kFriendTypeInvalid = null;
    public static final EFriendTypes kFriendTypePhone = null;
    public static final EFriendTypes kFriendTypeZalo = null;
    private final int value;

    static {
        EFriendTypes r0 = new EFriendTypes("kFriendTypeInvalid", 0, 0);
        kFriendTypeInvalid = r0;
        EFriendTypes r1 = new EFriendTypes("kFriendTypePhone", 1, 1);
        kFriendTypePhone = r1;
        EFriendTypes r3 = new EFriendTypes("kFriendTypeFb", 2, 2);
        kFriendTypeFb = r3;
        EFriendTypes r5 = new EFriendTypes("kFriendTypeZalo", 3, 3);
        kFriendTypeZalo = r5;
        EFriendTypes r7 = new EFriendTypes("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EFriendTypes[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EFriendTypes.class);
    }

    private EFriendTypes(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EFriendTypes fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kFriendTypeZalo;
    L14:
        return kFriendTypeFb;
    L16:
        return kFriendTypePhone;
    L18:
        return kFriendTypeInvalid;
    }

    public static EFriendTypes valueOf(String r1) {
        return (EFriendTypes) Enum.valueOf(EFriendTypes.class, r1);
    }

    public static EFriendTypes[] values() {
        return (EFriendTypes[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
