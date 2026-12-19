package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EActivityMsg extends Enum<EActivityMsg> implements WireEnum {
    private static final /* synthetic */ EActivityMsg[] $VALUES = null;
    public static final ProtoAdapter<EActivityMsg> ADAPTER = null;
    public static final EActivityMsg Type0 = null;
    public static final EActivityMsg Type1 = null;
    public static final EActivityMsg Type2 = null;
    public static final EActivityMsg Type3 = null;
    public static final EActivityMsg UNRECOGNIZED = null;
    private final int value;

    static {
        EActivityMsg r0 = new EActivityMsg("Type0", 0, 0);
        Type0 = r0;
        EActivityMsg r1 = new EActivityMsg("Type1", 1, 1);
        Type1 = r1;
        EActivityMsg r3 = new EActivityMsg("Type2", 2, 2);
        Type2 = r3;
        EActivityMsg r5 = new EActivityMsg("Type3", 3, 3);
        Type3 = r5;
        EActivityMsg r7 = new EActivityMsg("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EActivityMsg[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EActivityMsg.class);
    }

    private EActivityMsg(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EActivityMsg fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return Type3;
    L14:
        return Type2;
    L16:
        return Type1;
    L18:
        return Type0;
    }

    public static EActivityMsg valueOf(String r1) {
        return (EActivityMsg) Enum.valueOf(EActivityMsg.class, r1);
    }

    public static EActivityMsg[] values() {
        return (EActivityMsg[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
