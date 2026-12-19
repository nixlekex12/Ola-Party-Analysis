package net.ihago.user.api.recall;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ECode ACTIVITY_END = null;
    public static final ECode ACTIVITY_NOT_START = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode BLACKLIST_USER = null;
    public static final ECode NOT_SMOKE_USER = null;
    public static final ECode SUCCESS = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("SUCCESS", 0, 0);
        SUCCESS = r0;
        ECode r1 = new ECode("ACTIVITY_NOT_START", 1, 1007);
        ACTIVITY_NOT_START = r1;
        ECode r3 = new ECode("ACTIVITY_END", 2, 1008);
        ACTIVITY_END = r3;
        ECode r5 = new ECode("BLACKLIST_USER", 3, AdError.SERVER_ERROR_CODE);
        BLACKLIST_USER = r5;
        ECode r7 = new ECode("NOT_SMOKE_USER", 4, AdError.INTERNAL_ERROR_CODE);
        NOT_SMOKE_USER = r7;
        ECode r9 = new ECode("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1007) goto L20;
        if (r1 == 1008) goto L18;
        if (r1 == 2000) goto L16;
        if (r1 == 2001) goto L14;
        return UNRECOGNIZED;
    L14:
        return NOT_SMOKE_USER;
    L16:
        return BLACKLIST_USER;
    L18:
        return ACTIVITY_END;
    L20:
        return ACTIVITY_NOT_START;
    L22:
        return SUCCESS;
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
