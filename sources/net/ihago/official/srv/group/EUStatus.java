package net.ihago.official.srv.group;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EUStatus extends Enum<EUStatus> implements WireEnum {
    private static final /* synthetic */ EUStatus[] $VALUES = null;
    public static final ProtoAdapter<EUStatus> ADAPTER = null;
    public static final EUStatus EU_DEL = null;
    public static final EUStatus EU_NORMAL = null;
    public static final EUStatus UNRECOGNIZED = null;
    private final int value;

    static {
        EUStatus r0 = new EUStatus("EU_NORMAL", 0, 0);
        EU_NORMAL = r0;
        EUStatus r1 = new EUStatus("EU_DEL", 1, 1);
        EU_DEL = r1;
        EUStatus r3 = new EUStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EUStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUStatus.class);
    }

    private EUStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return EU_DEL;
    L10:
        return EU_NORMAL;
    }

    public static EUStatus valueOf(String r1) {
        return (EUStatus) Enum.valueOf(EUStatus.class, r1);
    }

    public static EUStatus[] values() {
        return (EUStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
