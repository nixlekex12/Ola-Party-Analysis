package net.ihago.channel.srv.edge;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SayHiOperation extends Enum<SayHiOperation> implements WireEnum {
    private static final /* synthetic */ SayHiOperation[] $VALUES = null;
    public static final ProtoAdapter<SayHiOperation> ADAPTER = null;
    public static final SayHiOperation OperationFollow = null;
    public static final SayHiOperation OperationNone = null;
    public static final SayHiOperation OperationSayHi = null;
    public static final SayHiOperation UNRECOGNIZED = null;
    private final int value;

    static {
        SayHiOperation r0 = new SayHiOperation("OperationNone", 0, 0);
        OperationNone = r0;
        SayHiOperation r1 = new SayHiOperation("OperationFollow", 1, 1);
        OperationFollow = r1;
        SayHiOperation r3 = new SayHiOperation("OperationSayHi", 2, 2);
        OperationSayHi = r3;
        SayHiOperation r5 = new SayHiOperation("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SayHiOperation[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SayHiOperation.class);
    }

    private SayHiOperation(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SayHiOperation fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return OperationSayHi;
    L12:
        return OperationFollow;
    L14:
        return OperationNone;
    }

    public static SayHiOperation valueOf(String r1) {
        return (SayHiOperation) Enum.valueOf(SayHiOperation.class, r1);
    }

    public static SayHiOperation[] values() {
        return (SayHiOperation[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
