package net.ihago.money.api.throwthunder;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Reason extends Enum<Reason> implements WireEnum {
    private static final /* synthetic */ Reason[] $VALUES = null;
    public static final ProtoAdapter<Reason> ADAPTER = null;
    public static final Reason CalculateFail = null;
    public static final Reason RNone = null;
    public static final Reason ReduceMic = null;
    public static final Reason SwitchMod = null;
    public static final Reason UNRECOGNIZED = null;
    public static final Reason UserNotEnough = null;
    private final int value;

    static {
        Reason r0 = new Reason("RNone", 0, 0);
        RNone = r0;
        Reason r1 = new Reason("SwitchMod", 1, 1);
        SwitchMod = r1;
        Reason r3 = new Reason("ReduceMic", 2, 2);
        ReduceMic = r3;
        Reason r5 = new Reason("CalculateFail", 3, 3);
        CalculateFail = r5;
        Reason r7 = new Reason("UserNotEnough", 4, 4);
        UserNotEnough = r7;
        Reason r9 = new Reason("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new Reason[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(Reason.class);
    }

    private Reason(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Reason fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return UserNotEnough;
    L16:
        return CalculateFail;
    L18:
        return ReduceMic;
    L20:
        return SwitchMod;
    L22:
        return RNone;
    }

    public static Reason valueOf(String r1) {
        return (Reason) Enum.valueOf(Reason.class, r1);
    }

    public static Reason[] values() {
        return (Reason[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
