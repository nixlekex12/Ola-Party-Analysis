package net.ihago.money.api.inshow;

import com.inmobi.unification.sdk.InitializationStatus;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode NotExist = null;
    public static final ErrCode Success = null;
    public static final ErrCode SvrErr = null;
    public static final ErrCode TokenIllegal = null;
    public static final ErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode(InitializationStatus.SUCCESS, 0, 0);
        Success = r0;
        ErrCode r1 = new ErrCode("TokenIllegal", 1, 401);
        TokenIllegal = r1;
        ErrCode r3 = new ErrCode("NotExist", 2, 404);
        NotExist = r3;
        ErrCode r5 = new ErrCode("SvrErr", 3, 500);
        SvrErr = r5;
        ErrCode r7 = new ErrCode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 401) goto L16;
        if (r1 == 404) goto L14;
        if (r1 == 500) goto L12;
        return UNRECOGNIZED;
    L12:
        return SvrErr;
    L14:
        return NotExist;
    L16:
        return TokenIllegal;
    L18:
        return Success;
    }

    public static ErrCode valueOf(String r1) {
        return (ErrCode) Enum.valueOf(ErrCode.class, r1);
    }

    public static ErrCode[] values() {
        return (ErrCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
