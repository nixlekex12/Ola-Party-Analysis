package net.ihago.official.srv.group;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EStatus extends Enum<EStatus> implements WireEnum {
    private static final /* synthetic */ EStatus[] $VALUES = null;
    public static final ProtoAdapter<EStatus> ADAPTER = null;
    public static final EStatus E_DEL = null;
    public static final EStatus E_NORMAL = null;
    public static final EStatus UNRECOGNIZED = null;
    private final int value;

    static {
        EStatus r0 = new EStatus("E_NORMAL", 0, 0);
        E_NORMAL = r0;
        EStatus r1 = new EStatus("E_DEL", 1, 1);
        E_DEL = r1;
        EStatus r3 = new EStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EStatus.class);
    }

    private EStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return E_DEL;
    L10:
        return E_NORMAL;
    }

    public static EStatus valueOf(String r1) {
        return (EStatus) Enum.valueOf(EStatus.class, r1);
    }

    public static EStatus[] values() {
        return (EStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
