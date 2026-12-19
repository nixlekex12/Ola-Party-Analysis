package net.ihago.money.api.truthordare;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EGameNotifyURI extends Enum<EGameNotifyURI> implements WireEnum {
    private static final /* synthetic */ EGameNotifyURI[] $VALUES = null;
    public static final ProtoAdapter<EGameNotifyURI> ADAPTER = null;
    public static final EGameNotifyURI UNRECOGNIZED = null;
    public static final EGameNotifyURI URI_GAME_CLOSE = null;
    public static final EGameNotifyURI URI_GAME_RESULT = null;
    public static final EGameNotifyURI URI_GAME_START = null;
    public static final EGameNotifyURI URI_NONE = null;
    public static final EGameNotifyURI URI_PROMPT_PLAY_GAME = null;
    private final int value;

    static {
        EGameNotifyURI r0 = new EGameNotifyURI("URI_NONE", 0, 0);
        URI_NONE = r0;
        EGameNotifyURI r1 = new EGameNotifyURI("URI_GAME_START", 1, 1);
        URI_GAME_START = r1;
        EGameNotifyURI r3 = new EGameNotifyURI("URI_GAME_CLOSE", 2, 2);
        URI_GAME_CLOSE = r3;
        EGameNotifyURI r5 = new EGameNotifyURI("URI_GAME_RESULT", 3, 3);
        URI_GAME_RESULT = r5;
        EGameNotifyURI r7 = new EGameNotifyURI("URI_PROMPT_PLAY_GAME", 4, 4);
        URI_PROMPT_PLAY_GAME = r7;
        EGameNotifyURI r9 = new EGameNotifyURI("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new EGameNotifyURI[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(EGameNotifyURI.class);
    }

    private EGameNotifyURI(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EGameNotifyURI fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return URI_PROMPT_PLAY_GAME;
    L16:
        return URI_GAME_RESULT;
    L18:
        return URI_GAME_CLOSE;
    L20:
        return URI_GAME_START;
    L22:
        return URI_NONE;
    }

    public static EGameNotifyURI valueOf(String r1) {
        return (EGameNotifyURI) Enum.valueOf(EGameNotifyURI.class, r1);
    }

    public static EGameNotifyURI[] values() {
        return (EGameNotifyURI[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
