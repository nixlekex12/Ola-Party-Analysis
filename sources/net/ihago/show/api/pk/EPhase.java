package net.ihago.show.api.pk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EPhase extends Enum<EPhase> implements WireEnum {
    private static final /* synthetic */ EPhase[] $VALUES = null;
    public static final ProtoAdapter<EPhase> ADAPTER = null;
    public static final EPhase EPHASE_PKING = null;
    public static final EPhase EPHASE_PK_NONE = null;
    public static final EPhase EPHASE_PK_NOSTART = null;
    public static final EPhase EPHASE_PK_PUNISH = null;
    public static final EPhase EPHASE_PK_READY = null;
    public static final EPhase EPHASE_PK_SHOWRESULT = null;
    public static final EPhase UNRECOGNIZED = null;
    private final int value;

    static {
        EPhase r0 = new EPhase("EPHASE_PK_NONE", 0, 0);
        EPHASE_PK_NONE = r0;
        EPhase r1 = new EPhase("EPHASE_PK_NOSTART", 1, 1);
        EPHASE_PK_NOSTART = r1;
        EPhase r3 = new EPhase("EPHASE_PK_READY", 2, 2);
        EPHASE_PK_READY = r3;
        EPhase r5 = new EPhase("EPHASE_PKING", 3, 3);
        EPHASE_PKING = r5;
        EPhase r7 = new EPhase("EPHASE_PK_SHOWRESULT", 4, 4);
        EPHASE_PK_SHOWRESULT = r7;
        EPhase r9 = new EPhase("EPHASE_PK_PUNISH", 5, 5);
        EPHASE_PK_PUNISH = r9;
        EPhase r11 = new EPhase("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new EPhase[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPhase.class);
    }

    private EPhase(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPhase fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return EPHASE_PK_PUNISH;
    L18:
        return EPHASE_PK_SHOWRESULT;
    L20:
        return EPHASE_PKING;
    L22:
        return EPHASE_PK_READY;
    L24:
        return EPHASE_PK_NOSTART;
    L26:
        return EPHASE_PK_NONE;
    }

    public static EPhase valueOf(String r1) {
        return (EPhase) Enum.valueOf(EPhase.class, r1);
    }

    public static EPhase[] values() {
        return (EPhase[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
