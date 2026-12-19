package net.ihago.channel.srv.roompk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SurrenderStatus extends Enum<SurrenderStatus> implements WireEnum {
    private static final /* synthetic */ SurrenderStatus[] $VALUES = null;
    public static final ProtoAdapter<SurrenderStatus> ADAPTER = null;
    public static final SurrenderStatus SURRENDER_STATUS_ACCEPT = null;
    public static final SurrenderStatus SURRENDER_STATUS_NONE = null;
    public static final SurrenderStatus SURRENDER_STATUS_REJECT = null;
    public static final SurrenderStatus SURRENDER_STATUS_THINKING = null;
    public static final SurrenderStatus UNRECOGNIZED = null;
    private final int value;

    static {
        SurrenderStatus r0 = new SurrenderStatus("SURRENDER_STATUS_NONE", 0, 0);
        SURRENDER_STATUS_NONE = r0;
        SurrenderStatus r1 = new SurrenderStatus("SURRENDER_STATUS_ACCEPT", 1, 1);
        SURRENDER_STATUS_ACCEPT = r1;
        SurrenderStatus r3 = new SurrenderStatus("SURRENDER_STATUS_THINKING", 2, 2);
        SURRENDER_STATUS_THINKING = r3;
        SurrenderStatus r5 = new SurrenderStatus("SURRENDER_STATUS_REJECT", 3, 3);
        SURRENDER_STATUS_REJECT = r5;
        SurrenderStatus r7 = new SurrenderStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new SurrenderStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(SurrenderStatus.class);
    }

    private SurrenderStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SurrenderStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return SURRENDER_STATUS_REJECT;
    L14:
        return SURRENDER_STATUS_THINKING;
    L16:
        return SURRENDER_STATUS_ACCEPT;
    L18:
        return SURRENDER_STATUS_NONE;
    }

    public static SurrenderStatus valueOf(String r1) {
        return (SurrenderStatus) Enum.valueOf(SurrenderStatus.class, r1);
    }

    public static SurrenderStatus[] values() {
        return (SurrenderStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
