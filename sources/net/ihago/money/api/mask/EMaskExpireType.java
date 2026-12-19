package net.ihago.money.api.mask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EMaskExpireType extends Enum<EMaskExpireType> implements WireEnum {
    private static final /* synthetic */ EMaskExpireType[] $VALUES = null;
    public static final ProtoAdapter<EMaskExpireType> ADAPTER = null;
    public static final EMaskExpireType ExpireAcc = null;
    public static final EMaskExpireType ExpireDefault = null;
    public static final EMaskExpireType ExpireGeneral = null;
    public static final EMaskExpireType ExpirePass = null;
    public static final EMaskExpireType ExpireReplace = null;
    public static final EMaskExpireType UNRECOGNIZED = null;
    private final int value;

    static {
        EMaskExpireType r0 = new EMaskExpireType("ExpireDefault", 0, 0);
        ExpireDefault = r0;
        EMaskExpireType r1 = new EMaskExpireType("ExpireGeneral", 1, 1);
        ExpireGeneral = r1;
        EMaskExpireType r3 = new EMaskExpireType("ExpireReplace", 2, 2);
        ExpireReplace = r3;
        EMaskExpireType r5 = new EMaskExpireType("ExpireAcc", 3, 3);
        ExpireAcc = r5;
        EMaskExpireType r7 = new EMaskExpireType("ExpirePass", 4, 4);
        ExpirePass = r7;
        EMaskExpireType r9 = new EMaskExpireType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new EMaskExpireType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(EMaskExpireType.class);
    }

    private EMaskExpireType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EMaskExpireType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return ExpirePass;
    L16:
        return ExpireAcc;
    L18:
        return ExpireReplace;
    L20:
        return ExpireGeneral;
    L22:
        return ExpireDefault;
    }

    public static EMaskExpireType valueOf(String r1) {
        return (EMaskExpireType) Enum.valueOf(EMaskExpireType.class, r1);
    }

    public static EMaskExpireType[] values() {
        return (EMaskExpireType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
