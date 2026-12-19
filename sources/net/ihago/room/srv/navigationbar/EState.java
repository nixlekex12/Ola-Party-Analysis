package net.ihago.room.srv.navigationbar;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EState extends Enum<EState> implements WireEnum {
    private static final /* synthetic */ EState[] $VALUES = null;
    public static final ProtoAdapter<EState> ADAPTER = null;
    public static final EState ES_NONE = null;
    public static final EState ES_OFFLINE = null;
    public static final EState ES_ONLINE = null;
    public static final EState ES_PREPARE = null;
    public static final EState UNRECOGNIZED = null;
    private final int value;

    static {
        EState r0 = new EState("ES_NONE", 0, 0);
        ES_NONE = r0;
        EState r1 = new EState("ES_ONLINE", 1, 1);
        ES_ONLINE = r1;
        EState r3 = new EState("ES_OFFLINE", 2, 2);
        ES_OFFLINE = r3;
        EState r5 = new EState("ES_PREPARE", 3, 3);
        ES_PREPARE = r5;
        EState r7 = new EState("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EState[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EState.class);
    }

    private EState(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EState fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ES_PREPARE;
    L14:
        return ES_OFFLINE;
    L16:
        return ES_ONLINE;
    L18:
        return ES_NONE;
    }

    public static EState valueOf(String r1) {
        return (EState) Enum.valueOf(EState.class, r1);
    }

    public static EState[] values() {
        return (EState[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
