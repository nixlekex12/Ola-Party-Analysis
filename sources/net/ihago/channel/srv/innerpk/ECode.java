package net.ihago.channel.srv.innerpk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ERR_NOT_IN_PKING = null;
    public static final ECode ERR_PKING = null;
    public static final ECode ERR_SENSITIVE = null;
    public static final ECode OK = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("ERR_PKING", 1, 1000);
        ERR_PKING = r1;
        ECode r3 = new ECode("ERR_NOT_IN_PKING", 2, 1002);
        ERR_NOT_IN_PKING = r3;
        ECode r5 = new ECode("ERR_SENSITIVE", 3, 1003);
        ERR_SENSITIVE = r5;
        ECode r7 = new ECode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1000) goto L16;
        if (r1 == 1002) goto L14;
        if (r1 == 1003) goto L12;
        return UNRECOGNIZED;
    L12:
        return ERR_SENSITIVE;
    L14:
        return ERR_NOT_IN_PKING;
    L16:
        return ERR_PKING;
    L18:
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
