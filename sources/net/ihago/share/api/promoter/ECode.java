package net.ihago.share.api.promoter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode EC_ACT_END = null;
    public static final ECode EC_CODE_TIME_OUT = null;
    public static final ECode OK = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("EC_ACT_END", 1, 10001);
        EC_ACT_END = r1;
        ECode r3 = new ECode("EC_CODE_TIME_OUT", 2, 20001);
        EC_CODE_TIME_OUT = r3;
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
        if (r1 == 20001) goto L10;
        return UNRECOGNIZED;
    L10:
        return EC_CODE_TIME_OUT;
    L12:
        return EC_ACT_END;
    L14:
        return OK;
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
