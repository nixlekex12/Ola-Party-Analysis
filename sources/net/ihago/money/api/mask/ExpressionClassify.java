package net.ihago.money.api.mask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ExpressionClassify extends Enum<ExpressionClassify> implements WireEnum {
    private static final /* synthetic */ ExpressionClassify[] $VALUES = null;
    public static final ProtoAdapter<ExpressionClassify> ADAPTER = null;
    public static final ExpressionClassify ClassifyCommon = null;
    public static final ExpressionClassify ClassifyGame = null;
    public static final ExpressionClassify ClassifyMultiplayerVideo = null;
    public static final ExpressionClassify ClassifyNone = null;
    public static final ExpressionClassify UNRECOGNIZED = null;
    private final int value;

    static {
        ExpressionClassify r0 = new ExpressionClassify("ClassifyNone", 0, 0);
        ClassifyNone = r0;
        ExpressionClassify r1 = new ExpressionClassify("ClassifyGame", 1, 1);
        ClassifyGame = r1;
        ExpressionClassify r3 = new ExpressionClassify("ClassifyCommon", 2, 2);
        ClassifyCommon = r3;
        ExpressionClassify r5 = new ExpressionClassify("ClassifyMultiplayerVideo", 3, 3);
        ClassifyMultiplayerVideo = r5;
        ExpressionClassify r7 = new ExpressionClassify("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ExpressionClassify[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ExpressionClassify.class);
    }

    private ExpressionClassify(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ExpressionClassify fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ClassifyMultiplayerVideo;
    L14:
        return ClassifyCommon;
    L16:
        return ClassifyGame;
    L18:
        return ClassifyNone;
    }

    public static ExpressionClassify valueOf(String r1) {
        return (ExpressionClassify) Enum.valueOf(ExpressionClassify.class, r1);
    }

    public static ExpressionClassify[] values() {
        return (ExpressionClassify[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
