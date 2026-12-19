package net.ihago.money.api.adsleaderboard;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EScoreRecordType extends Enum<EScoreRecordType> implements WireEnum {
    private static final /* synthetic */ EScoreRecordType[] $VALUES = null;
    public static final ProtoAdapter<EScoreRecordType> ADAPTER = null;
    public static final EScoreRecordType SCORE_RECORD_TYPE_ADD = null;
    public static final EScoreRecordType SCORE_RECORD_TYPE_EXCHANGE = null;
    public static final EScoreRecordType SCORE_RECORD_TYPE_EXPIRE = null;
    public static final EScoreRecordType SCORE_RECORD_TYPE_NONE = null;
    public static final EScoreRecordType UNRECOGNIZED = null;
    private final int value;

    static {
        EScoreRecordType r0 = new EScoreRecordType("SCORE_RECORD_TYPE_NONE", 0, 0);
        SCORE_RECORD_TYPE_NONE = r0;
        EScoreRecordType r1 = new EScoreRecordType("SCORE_RECORD_TYPE_ADD", 1, 1);
        SCORE_RECORD_TYPE_ADD = r1;
        EScoreRecordType r3 = new EScoreRecordType("SCORE_RECORD_TYPE_EXCHANGE", 2, 2);
        SCORE_RECORD_TYPE_EXCHANGE = r3;
        EScoreRecordType r5 = new EScoreRecordType("SCORE_RECORD_TYPE_EXPIRE", 3, 3);
        SCORE_RECORD_TYPE_EXPIRE = r5;
        EScoreRecordType r7 = new EScoreRecordType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EScoreRecordType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EScoreRecordType.class);
    }

    private EScoreRecordType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EScoreRecordType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return SCORE_RECORD_TYPE_EXPIRE;
    L14:
        return SCORE_RECORD_TYPE_EXCHANGE;
    L16:
        return SCORE_RECORD_TYPE_ADD;
    L18:
        return SCORE_RECORD_TYPE_NONE;
    }

    public static EScoreRecordType valueOf(String r1) {
        return (EScoreRecordType) Enum.valueOf(EScoreRecordType.class, r1);
    }

    public static EScoreRecordType[] values() {
        return (EScoreRecordType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
