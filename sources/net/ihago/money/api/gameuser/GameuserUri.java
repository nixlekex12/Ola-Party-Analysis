package net.ihago.money.api.gameuser;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameuserUri extends Enum<GameuserUri> implements WireEnum {
    private static final /* synthetic */ GameuserUri[] $VALUES = null;
    public static final ProtoAdapter<GameuserUri> ADAPTER = null;
    public static final GameuserUri UNRECOGNIZED = null;
    public static final GameuserUri kUriNone = null;
    public static final GameuserUri kUriPlayEnd = null;
    public static final GameuserUri kUriPlayStart = null;
    public static final GameuserUri kUriToast = null;
    private final int value;

    static {
        GameuserUri r0 = new GameuserUri("kUriNone", 0, 0);
        kUriNone = r0;
        GameuserUri r1 = new GameuserUri("kUriToast", 1, 1);
        kUriToast = r1;
        GameuserUri r3 = new GameuserUri("kUriPlayStart", 2, 2);
        kUriPlayStart = r3;
        GameuserUri r5 = new GameuserUri("kUriPlayEnd", 3, 3);
        kUriPlayEnd = r5;
        GameuserUri r7 = new GameuserUri("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GameuserUri[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameuserUri.class);
    }

    private GameuserUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameuserUri fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kUriPlayEnd;
    L14:
        return kUriPlayStart;
    L16:
        return kUriToast;
    L18:
        return kUriNone;
    }

    public static GameuserUri valueOf(String r1) {
        return (GameuserUri) Enum.valueOf(GameuserUri.class, r1);
    }

    public static GameuserUri[] values() {
        return (GameuserUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
