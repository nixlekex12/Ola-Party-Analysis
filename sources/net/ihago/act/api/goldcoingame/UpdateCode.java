package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum UpdateCode extends Enum<UpdateCode> implements WireEnum {
    private static final /* synthetic */ UpdateCode[] $VALUES = null;
    public static final ProtoAdapter<UpdateCode> ADAPTER = null;
    public static final UpdateCode UNRECOGNIZED = null;
    public static final UpdateCode kUpdateDoubleProcessIsOver = null;
    public static final UpdateCode kUpdateGameIsOver = null;
    public static final UpdateCode kUpdateInvalidOper = null;
    public static final UpdateCode kUpdateOk = null;
    public static final UpdateCode kUpdateSomeOneNotEnough = null;
    private final int value;

    static {
        UpdateCode r0 = new UpdateCode("kUpdateOk", 0, 0);
        kUpdateOk = r0;
        UpdateCode r1 = new UpdateCode("kUpdateInvalidOper", 1, 1);
        kUpdateInvalidOper = r1;
        UpdateCode r3 = new UpdateCode("kUpdateDoubleProcessIsOver", 2, 2);
        kUpdateDoubleProcessIsOver = r3;
        UpdateCode r5 = new UpdateCode("kUpdateGameIsOver", 3, 3);
        kUpdateGameIsOver = r5;
        UpdateCode r7 = new UpdateCode("kUpdateSomeOneNotEnough", 4, 4);
        kUpdateSomeOneNotEnough = r7;
        UpdateCode r9 = new UpdateCode("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new UpdateCode[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(UpdateCode.class);
    }

    private UpdateCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UpdateCode fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kUpdateSomeOneNotEnough;
    L16:
        return kUpdateGameIsOver;
    L18:
        return kUpdateDoubleProcessIsOver;
    L20:
        return kUpdateInvalidOper;
    L22:
        return kUpdateOk;
    }

    public static UpdateCode valueOf(String r1) {
        return (UpdateCode) Enum.valueOf(UpdateCode.class, r1);
    }

    public static UpdateCode[] values() {
        return (UpdateCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
