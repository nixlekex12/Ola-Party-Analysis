package net.ihago.room.srv.celebration;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ChangeReason extends Enum<ChangeReason> implements WireEnum {
    private static final /* synthetic */ ChangeReason[] $VALUES = null;
    public static final ProtoAdapter<ChangeReason> ADAPTER = null;
    public static final ChangeReason ChangeReasonNone = null;
    public static final ChangeReason ChangeReasonUserAudit = null;
    public static final ChangeReason ChangeReasonUserDelete = null;
    public static final ChangeReason UNRECOGNIZED = null;
    private final int value;

    static {
        ChangeReason r0 = new ChangeReason("ChangeReasonNone", 0, 0);
        ChangeReasonNone = r0;
        ChangeReason r1 = new ChangeReason("ChangeReasonUserDelete", 1, 1);
        ChangeReasonUserDelete = r1;
        ChangeReason r3 = new ChangeReason("ChangeReasonUserAudit", 2, 2);
        ChangeReasonUserAudit = r3;
        ChangeReason r5 = new ChangeReason("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ChangeReason[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChangeReason.class);
    }

    private ChangeReason(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChangeReason fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ChangeReasonUserAudit;
    L12:
        return ChangeReasonUserDelete;
    L14:
        return ChangeReasonNone;
    }

    public static ChangeReason valueOf(String r1) {
        return (ChangeReason) Enum.valueOf(ChangeReason.class, r1);
    }

    public static ChangeReason[] values() {
        return (ChangeReason[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
