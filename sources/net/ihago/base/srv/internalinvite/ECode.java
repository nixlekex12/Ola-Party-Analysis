package net.ihago.base.srv.internalinvite;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode EOK = null;
    public static final ECode E_CODE_INVITE_CODE_NOT_EXIST = null;
    public static final ECode E_CODE_INVITE_CODE_USED = null;
    public static final ECode E_CODE_INVITE_OPERATION_FREQUENCY = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("EOK", 0, 0);
        EOK = r0;
        ECode r1 = new ECode("E_CODE_INVITE_OPERATION_FREQUENCY", 1, 1001);
        E_CODE_INVITE_OPERATION_FREQUENCY = r1;
        ECode r3 = new ECode("E_CODE_INVITE_CODE_NOT_EXIST", 2, 10001);
        E_CODE_INVITE_CODE_NOT_EXIST = r3;
        ECode r5 = new ECode("E_CODE_INVITE_CODE_USED", 3, 10002);
        E_CODE_INVITE_CODE_USED = r5;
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
        if (r1 == 1001) goto L16;
        if (r1 == 10001) goto L14;
        if (r1 == 10002) goto L12;
        return UNRECOGNIZED;
    L12:
        return E_CODE_INVITE_CODE_USED;
    L14:
        return E_CODE_INVITE_CODE_NOT_EXIST;
    L16:
        return E_CODE_INVITE_OPERATION_FREQUENCY;
    L18:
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
