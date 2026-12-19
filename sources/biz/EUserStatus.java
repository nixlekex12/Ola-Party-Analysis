package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum EUserStatus extends Enum<EUserStatus> implements WireEnum {
    private static final /* synthetic */ EUserStatus[] $VALUES = null;
    public static final ProtoAdapter<EUserStatus> ADAPTER = null;
    public static final EUserStatus EUSDelete = null;
    public static final EUserStatus EUSNormal = null;
    public static final EUserStatus UNRECOGNIZED = null;
    private final int value;

    static {
        EUserStatus r0 = new EUserStatus("EUSNormal", 0, 0);
        EUSNormal = r0;
        EUserStatus r1 = new EUserStatus("EUSDelete", 1, 1);
        EUSDelete = r1;
        EUserStatus r3 = new EUserStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EUserStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUserStatus.class);
    }

    private EUserStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUserStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return EUSDelete;
    L10:
        return EUSNormal;
    }

    public static EUserStatus valueOf(String r1) {
        return (EUserStatus) Enum.valueOf(EUserStatus.class, r1);
    }

    public static EUserStatus[] values() {
        return (EUserStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
