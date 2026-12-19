package net.ihago.act.api.luckygift;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum NotifyType extends Enum<NotifyType> implements WireEnum {
    private static final /* synthetic */ NotifyType[] $VALUES = null;
    public static final ProtoAdapter<NotifyType> ADAPTER = null;
    public static final NotifyType Instant = null;
    public static final NotifyType Period = null;
    public static final NotifyType UNRECOGNIZED = null;
    private final int value;

    static {
        NotifyType r0 = new NotifyType("Instant", 0, 0);
        Instant = r0;
        NotifyType r1 = new NotifyType("Period", 1, 1);
        Period = r1;
        NotifyType r3 = new NotifyType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new NotifyType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyType.class);
    }

    private NotifyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Period;
    L10:
        return Instant;
    }

    public static NotifyType valueOf(String r1) {
        return (NotifyType) Enum.valueOf(NotifyType.class, r1);
    }

    public static NotifyType[] values() {
        return (NotifyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
