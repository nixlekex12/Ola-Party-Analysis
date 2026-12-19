package net.ihago.room.srv.teamupmatch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ConveneStatus extends Enum<ConveneStatus> implements WireEnum {
    private static final /* synthetic */ ConveneStatus[] $VALUES = null;
    public static final ProtoAdapter<ConveneStatus> ADAPTER = null;
    public static final ConveneStatus ConveneStatusConvening = null;
    public static final ConveneStatus ConveneStatusNone = null;
    public static final ConveneStatus UNRECOGNIZED = null;
    private final int value;

    static {
        ConveneStatus r0 = new ConveneStatus("ConveneStatusNone", 0, 0);
        ConveneStatusNone = r0;
        ConveneStatus r1 = new ConveneStatus("ConveneStatusConvening", 1, 1);
        ConveneStatusConvening = r1;
        ConveneStatus r3 = new ConveneStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ConveneStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ConveneStatus.class);
    }

    private ConveneStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ConveneStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ConveneStatusConvening;
    L10:
        return ConveneStatusNone;
    }

    public static ConveneStatus valueOf(String r1) {
        return (ConveneStatus) Enum.valueOf(ConveneStatus.class, r1);
    }

    public static ConveneStatus[] values() {
        return (ConveneStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
