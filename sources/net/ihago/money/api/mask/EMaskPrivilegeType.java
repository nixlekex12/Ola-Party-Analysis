package net.ihago.money.api.mask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EMaskPrivilegeType extends Enum<EMaskPrivilegeType> implements WireEnum {
    private static final /* synthetic */ EMaskPrivilegeType[] $VALUES = null;
    public static final ProtoAdapter<EMaskPrivilegeType> ADAPTER = null;
    public static final EMaskPrivilegeType PrivilegeAdvance = null;
    public static final EMaskPrivilegeType PrivilegeDefault = null;
    public static final EMaskPrivilegeType PrivilegeNormal = null;
    public static final EMaskPrivilegeType UNRECOGNIZED = null;
    private final int value;

    static {
        EMaskPrivilegeType r0 = new EMaskPrivilegeType("PrivilegeDefault", 0, 0);
        PrivilegeDefault = r0;
        EMaskPrivilegeType r1 = new EMaskPrivilegeType("PrivilegeNormal", 1, 1);
        PrivilegeNormal = r1;
        EMaskPrivilegeType r3 = new EMaskPrivilegeType("PrivilegeAdvance", 2, 2);
        PrivilegeAdvance = r3;
        EMaskPrivilegeType r5 = new EMaskPrivilegeType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EMaskPrivilegeType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EMaskPrivilegeType.class);
    }

    private EMaskPrivilegeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EMaskPrivilegeType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PrivilegeAdvance;
    L12:
        return PrivilegeNormal;
    L14:
        return PrivilegeDefault;
    }

    public static EMaskPrivilegeType valueOf(String r1) {
        return (EMaskPrivilegeType) Enum.valueOf(EMaskPrivilegeType.class, r1);
    }

    public static EMaskPrivilegeType[] values() {
        return (EMaskPrivilegeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
