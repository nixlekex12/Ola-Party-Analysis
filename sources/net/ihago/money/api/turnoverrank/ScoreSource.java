package net.ihago.money.api.turnoverrank;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ScoreSource extends Enum<ScoreSource> implements WireEnum {
    private static final /* synthetic */ ScoreSource[] $VALUES = null;
    public static final ProtoAdapter<ScoreSource> ADAPTER = null;
    public static final ScoreSource SourceDressupGift = null;
    public static final ScoreSource SourceDressupPurchase = null;
    public static final ScoreSource SourceExchangeGameCoin = null;
    public static final ScoreSource SourceNone = null;
    public static final ScoreSource SourceSendProp = null;
    public static final ScoreSource SourceThemeBuyTheme = null;
    public static final ScoreSource SourceThemeBuyTicket = null;
    public static final ScoreSource SourceThemeUpgradeFur = null;
    public static final ScoreSource UNRECOGNIZED = null;
    private final int value;

    static {
        ScoreSource r0 = new ScoreSource("SourceNone", 0, 0);
        SourceNone = r0;
        ScoreSource r1 = new ScoreSource("SourceSendProp", 1, 1);
        SourceSendProp = r1;
        ScoreSource r3 = new ScoreSource("SourceDressupPurchase", 2, 11);
        SourceDressupPurchase = r3;
        ScoreSource r5 = new ScoreSource("SourceDressupGift", 3, 12);
        SourceDressupGift = r5;
        ScoreSource r7 = new ScoreSource("SourceThemeBuyTicket", 4, 21);
        SourceThemeBuyTicket = r7;
        ScoreSource r9 = new ScoreSource("SourceThemeUpgradeFur", 5, 22);
        SourceThemeUpgradeFur = r9;
        ScoreSource r11 = new ScoreSource("SourceThemeBuyTheme", 6, 23);
        SourceThemeBuyTheme = r11;
        ScoreSource r13 = new ScoreSource("SourceExchangeGameCoin", 7, 31);
        SourceExchangeGameCoin = r13;
        ScoreSource r12 = new ScoreSource("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r12;
        $VALUES = new ScoreSource[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(ScoreSource.class);
    }

    private ScoreSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ScoreSource fromValue(int r1) {
        if (r1 == 0) goto L29;
        if (r1 == 1) goto L27;
        if (r1 == 11) goto L25;
        if (r1 == 12) goto L23;
        if (r1 == 31) goto L21;
        switch(r1) {
            case 21: goto L19;
            case 22: goto L17;
            case 23: goto L15;
            default: goto L13;
        };
    L13:
        return UNRECOGNIZED;
    L15:
        return SourceThemeBuyTheme;
    L17:
        return SourceThemeUpgradeFur;
    L19:
        return SourceThemeBuyTicket;
    L21:
        return SourceExchangeGameCoin;
    L23:
        return SourceDressupGift;
    L25:
        return SourceDressupPurchase;
    L27:
        return SourceSendProp;
    L29:
        return SourceNone;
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
