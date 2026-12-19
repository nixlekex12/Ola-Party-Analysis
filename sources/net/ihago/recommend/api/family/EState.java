package net.ihago.recommend.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EState extends Enum<EState> implements WireEnum {
    private static final /* synthetic */ EState[] $VALUES = null;
    public static final ProtoAdapter<EState> ADAPTER = null;
    public static final EState DELETED = null;
    public static final EState DISMISSED = null;
    public static final EState NORMAL = null;
    public static final EState UNRECOGNIZED = null;
    private final int value;

    static {
        EState r0 = new EState("NORMAL", 0, 0);
        NORMAL = r0;
        EState r1 = new EState("DELETED", 1, 1);
        DELETED = r1;
        EState r3 = new EState("DISMISSED", 2, 2);
        DISMISSED = r3;
        EState r5 = new EState("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EState[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EState.class);
    }

    private EState(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EState fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return DISMISSED;
    L12:
        return DELETED;
    L14:
        return NORMAL;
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
