package net.ihago.act.api.cointaskcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ETaskID extends Enum<ETaskID> implements WireEnum {
    private static final /* synthetic */ ETaskID[] $VALUES = null;
    public static final ProtoAdapter<ETaskID> ADAPTER = null;
    public static final ETaskID UNRECOGNIZED = null;
    public static final ETaskID kTaskLogin = null;
    public static final ETaskID kTaskMax = null;
    public static final ETaskID kTaskOfficalInstagram = null;
    private final int value;

    static {
        ETaskID r0 = new ETaskID("kTaskMax", 0, 0);
        kTaskMax = r0;
        ETaskID r1 = new ETaskID("kTaskLogin", 1, -1);
        kTaskLogin = r1;
        ETaskID r3 = new ETaskID("kTaskOfficalInstagram", 2, -2);
        kTaskOfficalInstagram = r3;
        ETaskID r6 = new ETaskID("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r6;
        $VALUES = new ETaskID[]{r0, r1, r3, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETaskID.class);
    }

    private ETaskID(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETaskID fromValue(int r1) {
        if (r1 == (-2)) goto L14;
        if (r1 == (-1)) goto L12;
        if (r1 == 0) goto L10;
        return UNRECOGNIZED;
    L10:
        return kTaskMax;
    L12:
        return kTaskLogin;
    L14:
        return kTaskOfficalInstagram;
    }

    public static ETaskID valueOf(String r1) {
        return (ETaskID) Enum.valueOf(ETaskID.class, r1);
    }

    public static ETaskID[] values() {
        return (ETaskID[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
