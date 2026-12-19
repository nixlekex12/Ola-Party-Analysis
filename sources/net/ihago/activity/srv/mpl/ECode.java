package net.ihago.activity.srv.mpl;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode EEnergyNoEnoughErr = null;
    public static final ECode ELubiNoEnoughErr = null;
    public static final ECode EOK = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("EOK", 0, 0);
        EOK = r0;
        ECode r1 = new ECode("EEnergyNoEnoughErr", 1, 10001);
        EEnergyNoEnoughErr = r1;
        ECode r3 = new ECode("ELubiNoEnoughErr", 2, 10002);
        ELubiNoEnoughErr = r3;
        ECode r5 = new ECode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ECode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 10001) goto L12;
        if (r1 == 10002) goto L10;
        return UNRECOGNIZED;
    L10:
        return ELubiNoEnoughErr;
    L12:
        return EEnergyNoEnoughErr;
    L14:
        return EOK;
    }

    public static ECode valueOf(String r1) {
        return (ECode) Enum.valueOf(ECode.class, r1);
    }

    public static ECode[] values() {
        return (ECode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
