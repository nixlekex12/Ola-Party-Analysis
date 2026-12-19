package net.ihago.official.srv.group;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EGStatus extends Enum<EGStatus> implements WireEnum {
    private static final /* synthetic */ EGStatus[] $VALUES = null;
    public static final ProtoAdapter<EGStatus> ADAPTER = null;
    public static final EGStatus EG_FULL = null;
    public static final EGStatus EG_NORMAL = null;
    public static final EGStatus UNRECOGNIZED = null;
    private final int value;

    static {
        EGStatus r0 = new EGStatus("EG_NORMAL", 0, 0);
        EG_NORMAL = r0;
        EGStatus r1 = new EGStatus("EG_FULL", 1, 1);
        EG_FULL = r1;
        EGStatus r3 = new EGStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EGStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EGStatus.class);
    }

    private EGStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EGStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return EG_FULL;
    L10:
        return EG_NORMAL;
    }

    public static EGStatus valueOf(String r1) {
        return (EGStatus) Enum.valueOf(EGStatus.class, r1);
    }

    public static EGStatus[] values() {
        return (EGStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
