package net.ihago.money.api.truthordare;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EGameStatus extends Enum<EGameStatus> implements WireEnum {
    private static final /* synthetic */ EGameStatus[] $VALUES = null;
    public static final ProtoAdapter<EGameStatus> ADAPTER = null;
    public static final EGameStatus GS_NOT_START = null;
    public static final EGameStatus GS_ONGOING = null;
    public static final EGameStatus UNRECOGNIZED = null;
    private final int value;

    static {
        EGameStatus r0 = new EGameStatus("GS_NOT_START", 0, 0);
        GS_NOT_START = r0;
        EGameStatus r1 = new EGameStatus("GS_ONGOING", 1, 1);
        GS_ONGOING = r1;
        EGameStatus r3 = new EGameStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EGameStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EGameStatus.class);
    }

    private EGameStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EGameStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return GS_ONGOING;
    L10:
        return GS_NOT_START;
    }

    public static EGameStatus valueOf(String r1) {
        return (EGameStatus) Enum.valueOf(EGameStatus.class, r1);
    }

    public static EGameStatus[] values() {
        return (EGameStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
