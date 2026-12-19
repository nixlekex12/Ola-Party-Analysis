package net.ihago.gangup.api.mission;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode E_DRAW_LIMIT_TIME = null;
    public static final ECode E_DUP_INVITE = null;
    public static final ECode E_OK = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("E_OK", 0, 0);
        E_OK = r0;
        ECode r1 = new ECode("E_DUP_INVITE", 1, 1000);
        E_DUP_INVITE = r1;
        ECode r3 = new ECode("E_DRAW_LIMIT_TIME", 2, 1100);
        E_DRAW_LIMIT_TIME = r3;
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
        if (r1 == 1000) goto L12;
        if (r1 == 1100) goto L10;
        return UNRECOGNIZED;
    L10:
        return E_DRAW_LIMIT_TIME;
    L12:
        return E_DUP_INVITE;
    L14:
        return E_OK;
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
