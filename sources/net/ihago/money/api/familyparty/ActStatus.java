package net.ihago.money.api.familyparty;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ActStatus extends Enum<ActStatus> implements WireEnum {
    private static final /* synthetic */ ActStatus[] $VALUES = null;
    public static final ProtoAdapter<ActStatus> ADAPTER = null;
    public static final ActStatus Beginning = null;
    public static final ActStatus Cancel = null;
    public static final ActStatus End = null;
    public static final ActStatus Planning = null;
    public static final ActStatus UNRECOGNIZED = null;
    private final int value;

    static {
        ActStatus r0 = new ActStatus("Planning", 0, 0);
        Planning = r0;
        ActStatus r1 = new ActStatus("Beginning", 1, 1);
        Beginning = r1;
        ActStatus r3 = new ActStatus("Cancel", 2, 2);
        Cancel = r3;
        ActStatus r5 = new ActStatus("End", 3, 3);
        End = r5;
        ActStatus r7 = new ActStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ActStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ActStatus.class);
    }

    private ActStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return End;
    L14:
        return Cancel;
    L16:
        return Beginning;
    L18:
        return Planning;
    }

    public static ActStatus valueOf(String r1) {
        return (ActStatus) Enum.valueOf(ActStatus.class, r1);
    }

    public static ActStatus[] values() {
        return (ActStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
