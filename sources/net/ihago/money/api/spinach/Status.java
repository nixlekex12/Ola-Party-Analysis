package net.ihago.money.api.spinach;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Status extends Enum<Status> implements WireEnum {
    private static final /* synthetic */ Status[] $VALUES = null;
    public static final ProtoAdapter<Status> ADAPTER = null;
    public static final Status AUTO_START = null;
    public static final Status CLOSE = null;
    public static final Status NONE = null;
    public static final Status OPEN = null;
    public static final Status RESULT = null;
    public static final Status UNRECOGNIZED = null;
    private final int value;

    static {
        Status r0 = new Status("NONE", 0, 0);
        NONE = r0;
        Status r1 = new Status("OPEN", 1, 1);
        OPEN = r1;
        Status r3 = new Status("CLOSE", 2, 2);
        CLOSE = r3;
        Status r5 = new Status("RESULT", 3, 3);
        RESULT = r5;
        Status r7 = new Status("AUTO_START", 4, 4);
        AUTO_START = r7;
        Status r9 = new Status("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new Status[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(Status.class);
    }

    private Status(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Status fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return AUTO_START;
    L16:
        return RESULT;
    L18:
        return CLOSE;
    L20:
        return OPEN;
    L22:
        return NONE;
    }

    public static Status valueOf(String r1) {
        return (Status) Enum.valueOf(Status.class, r1);
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
