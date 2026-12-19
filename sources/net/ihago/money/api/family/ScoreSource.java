package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ScoreSource extends Enum<ScoreSource> implements WireEnum {
    private static final /* synthetic */ ScoreSource[] $VALUES = null;
    public static final ProtoAdapter<ScoreSource> ADAPTER = null;
    public static final ScoreSource SCORE_SOURCE_ACTIVITY = null;
    public static final ScoreSource SCORE_SOURCE_NONE = null;
    public static final ScoreSource SCORE_SOURCE_RECEIVE_GIFT = null;
    public static final ScoreSource SCORE_SOURCE_SEND_GIFT = null;
    public static final ScoreSource UNRECOGNIZED = null;
    private final int value;

    static {
        ScoreSource r0 = new ScoreSource("SCORE_SOURCE_NONE", 0, 0);
        SCORE_SOURCE_NONE = r0;
        ScoreSource r1 = new ScoreSource("SCORE_SOURCE_SEND_GIFT", 1, 1);
        SCORE_SOURCE_SEND_GIFT = r1;
        ScoreSource r3 = new ScoreSource("SCORE_SOURCE_RECEIVE_GIFT", 2, 2);
        SCORE_SOURCE_RECEIVE_GIFT = r3;
        ScoreSource r5 = new ScoreSource("SCORE_SOURCE_ACTIVITY", 3, 3);
        SCORE_SOURCE_ACTIVITY = r5;
        ScoreSource r7 = new ScoreSource("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ScoreSource[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ScoreSource.class);
    }

    private ScoreSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ScoreSource fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return SCORE_SOURCE_ACTIVITY;
    L14:
        return SCORE_SOURCE_RECEIVE_GIFT;
    L16:
        return SCORE_SOURCE_SEND_GIFT;
    L18:
        return SCORE_SOURCE_NONE;
    }

    public static ScoreSource valueOf(String r1) {
        return (ScoreSource) Enum.valueOf(ScoreSource.class, r1);
    }

    public static ScoreSource[] values() {
        return (ScoreSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
