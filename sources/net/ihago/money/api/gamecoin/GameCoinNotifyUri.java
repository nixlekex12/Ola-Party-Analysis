package net.ihago.money.api.gamecoin;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameCoinNotifyUri extends Enum<GameCoinNotifyUri> implements WireEnum {
    private static final /* synthetic */ GameCoinNotifyUri[] $VALUES = null;
    public static final ProtoAdapter<GameCoinNotifyUri> ADAPTER = null;
    public static final GameCoinNotifyUri UNRECOGNIZED = null;
    public static final GameCoinNotifyUri kUriChangeCoin = null;
    public static final GameCoinNotifyUri kUriGiveCoin = null;
    public static final GameCoinNotifyUri kUriJoinCoin = null;
    public static final GameCoinNotifyUri kUriNone = null;
    private final int value;

    static {
        GameCoinNotifyUri r0 = new GameCoinNotifyUri("kUriNone", 0, 0);
        kUriNone = r0;
        GameCoinNotifyUri r1 = new GameCoinNotifyUri("kUriJoinCoin", 1, 1);
        kUriJoinCoin = r1;
        GameCoinNotifyUri r3 = new GameCoinNotifyUri("kUriGiveCoin", 2, 2);
        kUriGiveCoin = r3;
        GameCoinNotifyUri r5 = new GameCoinNotifyUri("kUriChangeCoin", 3, 3);
        kUriChangeCoin = r5;
        GameCoinNotifyUri r7 = new GameCoinNotifyUri("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GameCoinNotifyUri[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameCoinNotifyUri.class);
    }

    private GameCoinNotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameCoinNotifyUri fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kUriChangeCoin;
    L14:
        return kUriGiveCoin;
    L16:
        return kUriJoinCoin;
    L18:
        return kUriNone;
    }

    public static GameCoinNotifyUri valueOf(String r1) {
        return (GameCoinNotifyUri) Enum.valueOf(GameCoinNotifyUri.class, r1);
    }

    public static GameCoinNotifyUri[] values() {
        return (GameCoinNotifyUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
