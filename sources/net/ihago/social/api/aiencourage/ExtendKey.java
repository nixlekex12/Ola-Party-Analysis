package net.ihago.social.api.aiencourage;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ExtendKey extends Enum<ExtendKey> implements WireEnum {
    private static final /* synthetic */ ExtendKey[] $VALUES = null;
    public static final ProtoAdapter<ExtendKey> ADAPTER = null;
    public static final ExtendKey ExperimentGame = null;
    public static final ExtendKey ExtendKeyNotUse = null;
    public static final ExtendKey ForwardIMMsg = null;
    public static final ExtendKey GameId = null;
    public static final ExtendKey GameResult = null;
    public static final ExtendKey OpenAppIn30Seconds = null;
    public static final ExtendKey UNRECOGNIZED = null;
    private final int value;

    static {
        ExtendKey r0 = new ExtendKey("ExtendKeyNotUse", 0, 0);
        ExtendKeyNotUse = r0;
        ExtendKey r1 = new ExtendKey("GameResult", 1, 1);
        GameResult = r1;
        ExtendKey r3 = new ExtendKey("GameId", 2, 2);
        GameId = r3;
        ExtendKey r5 = new ExtendKey("OpenAppIn30Seconds", 3, 3);
        OpenAppIn30Seconds = r5;
        ExtendKey r7 = new ExtendKey("ForwardIMMsg", 4, 4);
        ForwardIMMsg = r7;
        ExtendKey r9 = new ExtendKey("ExperimentGame", 5, 5);
        ExperimentGame = r9;
        ExtendKey r11 = new ExtendKey("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ExtendKey[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ExtendKey.class);
    }

    private ExtendKey(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ExtendKey fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return ExperimentGame;
    L18:
        return ForwardIMMsg;
    L20:
        return OpenAppIn30Seconds;
    L22:
        return GameId;
    L24:
        return GameResult;
    L26:
        return ExtendKeyNotUse;
    }

    public static ExtendKey valueOf(String r1) {
        return (ExtendKey) Enum.valueOf(ExtendKey.class, r1);
    }

    public static ExtendKey[] values() {
        return (ExtendKey[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
