package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Wheat2DStatus extends Enum<Wheat2DStatus> implements WireEnum {
    private static final /* synthetic */ Wheat2DStatus[] $VALUES = null;
    public static final ProtoAdapter<Wheat2DStatus> ADAPTER = null;
    public static final Wheat2DStatus UNRECOGNIZED = null;
    public static final Wheat2DStatus Wheat2DStatusDeleted = null;
    public static final Wheat2DStatus Wheat2DStatusNone = null;
    public static final Wheat2DStatus Wheat2DStatusOffline = null;
    public static final Wheat2DStatus Wheat2DStatusUsing = null;
    private final int value;

    static {
        Wheat2DStatus r0 = new Wheat2DStatus("Wheat2DStatusNone", 0, 0);
        Wheat2DStatusNone = r0;
        Wheat2DStatus r1 = new Wheat2DStatus("Wheat2DStatusUsing", 1, 1);
        Wheat2DStatusUsing = r1;
        Wheat2DStatus r3 = new Wheat2DStatus("Wheat2DStatusOffline", 2, -1);
        Wheat2DStatusOffline = r3;
        Wheat2DStatus r5 = new Wheat2DStatus("Wheat2DStatusDeleted", 3, -2);
        Wheat2DStatusDeleted = r5;
        Wheat2DStatus r8 = new Wheat2DStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r8;
        $VALUES = new Wheat2DStatus[]{r0, r1, r3, r5, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(Wheat2DStatus.class);
    }

    private Wheat2DStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Wheat2DStatus fromValue(int r1) {
        if (r1 == (-2)) goto L18;
        if (r1 == (-1)) goto L16;
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        return UNRECOGNIZED;
    L12:
        return Wheat2DStatusUsing;
    L14:
        return Wheat2DStatusNone;
    L16:
        return Wheat2DStatusOffline;
    L18:
        return Wheat2DStatusDeleted;
    }

    public static Wheat2DStatus valueOf(String r1) {
        return (Wheat2DStatus) Enum.valueOf(Wheat2DStatus.class, r1);
    }

    public static Wheat2DStatus[] values() {
        return (Wheat2DStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
