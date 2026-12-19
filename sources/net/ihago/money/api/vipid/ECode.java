package net.ihago.money.api.vipid;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ECodeOk = null;
    public static final ECode ECodeSameVersion = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("ECodeOk", 0, 0);
        ECodeOk = r0;
        ECode r1 = new ECode("ECodeSameVersion", 1, 1001);
        ECodeSameVersion = r1;
        ECode r3 = new ECode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ECode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1001) goto L8;
        return UNRECOGNIZED;
    L8:
        return ECodeSameVersion;
    L10:
        return ECodeOk;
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
