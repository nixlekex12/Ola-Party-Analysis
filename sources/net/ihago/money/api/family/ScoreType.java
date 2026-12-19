package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ScoreType extends Enum<ScoreType> implements WireEnum {
    private static final /* synthetic */ ScoreType[] $VALUES = null;
    public static final ProtoAdapter<ScoreType> ADAPTER = null;
    public static final ScoreType SCORE_TYPE_ACC_CONTRIBUTE = null;
    public static final ScoreType SCORE_TYPE_ACC_GIFT = null;
    public static final ScoreType SCORE_TYPE_ACC_SIGNIN = null;
    public static final ScoreType SCORE_TYPE_CONTRIBUTE = null;
    public static final ScoreType SCORE_TYPE_NONE = null;
    public static final ScoreType UNRECOGNIZED = null;
    private final int value;

    static {
        ScoreType r0 = new ScoreType("SCORE_TYPE_NONE", 0, 0);
        SCORE_TYPE_NONE = r0;
        ScoreType r1 = new ScoreType("SCORE_TYPE_CONTRIBUTE", 1, 1);
        SCORE_TYPE_CONTRIBUTE = r1;
        ScoreType r3 = new ScoreType("SCORE_TYPE_ACC_CONTRIBUTE", 2, 2);
        SCORE_TYPE_ACC_CONTRIBUTE = r3;
        ScoreType r5 = new ScoreType("SCORE_TYPE_ACC_GIFT", 3, 3);
        SCORE_TYPE_ACC_GIFT = r5;
        ScoreType r7 = new ScoreType("SCORE_TYPE_ACC_SIGNIN", 4, 4);
        SCORE_TYPE_ACC_SIGNIN = r7;
        ScoreType r9 = new ScoreType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ScoreType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ScoreType.class);
    }

    private ScoreType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ScoreType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return SCORE_TYPE_ACC_SIGNIN;
    L16:
        return SCORE_TYPE_ACC_GIFT;
    L18:
        return SCORE_TYPE_ACC_CONTRIBUTE;
    L20:
        return SCORE_TYPE_CONTRIBUTE;
    L22:
        return SCORE_TYPE_NONE;
    }

    public static ScoreType valueOf(String r1) {
        return (ScoreType) Enum.valueOf(ScoreType.class, r1);
    }

    public static ScoreType[] values() {
        return (ScoreType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
