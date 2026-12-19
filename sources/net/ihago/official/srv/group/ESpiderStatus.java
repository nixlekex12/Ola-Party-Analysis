package net.ihago.official.srv.group;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ESpiderStatus extends Enum<ESpiderStatus> implements WireEnum {
    private static final /* synthetic */ ESpiderStatus[] $VALUES = null;
    public static final ProtoAdapter<ESpiderStatus> ADAPTER = null;
    public static final ESpiderStatus ESS_NORMAL = null;
    public static final ESpiderStatus ESS_SEND = null;
    public static final ESpiderStatus UNRECOGNIZED = null;
    private final int value;

    static {
        ESpiderStatus r0 = new ESpiderStatus("ESS_NORMAL", 0, 0);
        ESS_NORMAL = r0;
        ESpiderStatus r1 = new ESpiderStatus("ESS_SEND", 1, 1);
        ESS_SEND = r1;
        ESpiderStatus r3 = new ESpiderStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ESpiderStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESpiderStatus.class);
    }

    private ESpiderStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESpiderStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ESS_SEND;
    L10:
        return ESS_NORMAL;
    }

    public static ESpiderStatus valueOf(String r1) {
        return (ESpiderStatus) Enum.valueOf(ESpiderStatus.class, r1);
    }

    public static ESpiderStatus[] values() {
        return (ESpiderStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
