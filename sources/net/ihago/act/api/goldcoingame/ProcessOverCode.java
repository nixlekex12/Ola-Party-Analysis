package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ProcessOverCode extends Enum<ProcessOverCode> implements WireEnum {
    private static final /* synthetic */ ProcessOverCode[] $VALUES = null;
    public static final ProtoAdapter<ProcessOverCode> ADAPTER = null;
    public static final ProcessOverCode UNRECOGNIZED = null;
    public static final ProcessOverCode kOverNormal = null;
    public static final ProcessOverCode kOverSomeOneNotDouble = null;
    public static final ProcessOverCode kOverSomeOneNotEnough = null;
    private final int value;

    static {
        ProcessOverCode r0 = new ProcessOverCode("kOverNormal", 0, 0);
        kOverNormal = r0;
        ProcessOverCode r1 = new ProcessOverCode("kOverSomeOneNotEnough", 1, 1);
        kOverSomeOneNotEnough = r1;
        ProcessOverCode r3 = new ProcessOverCode("kOverSomeOneNotDouble", 2, 2);
        kOverSomeOneNotDouble = r3;
        ProcessOverCode r5 = new ProcessOverCode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ProcessOverCode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ProcessOverCode.class);
    }

    private ProcessOverCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ProcessOverCode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kOverSomeOneNotDouble;
    L12:
        return kOverSomeOneNotEnough;
    L14:
        return kOverNormal;
    }

    public static ProcessOverCode valueOf(String r1) {
        return (ProcessOverCode) Enum.valueOf(ProcessOverCode.class, r1);
    }

    public static ProcessOverCode[] values() {
        return (ProcessOverCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
