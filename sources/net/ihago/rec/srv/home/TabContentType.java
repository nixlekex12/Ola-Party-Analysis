package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TabContentType extends Enum<TabContentType> implements WireEnum {
    private static final /* synthetic */ TabContentType[] $VALUES = null;
    public static final ProtoAdapter<TabContentType> ADAPTER = null;
    public static final TabContentType TabContentTypeActGame = null;
    public static final TabContentType TabContentTypeGoldCoinGame = null;
    public static final TabContentType TabContentTypeGrayGame = null;
    public static final TabContentType TabContentTypeHandsMovement = null;
    public static final TabContentType TabContentTypeHiidoGameAgeRec = null;
    public static final TabContentType TabContentTypeHiidoGameSexAgeNewRec = null;
    public static final TabContentType TabContentTypeHiidoGameSexRec = null;
    public static final TabContentType TabContentTypeHiidoGameUIDRec = null;
    public static final TabContentType TabContentTypeHiidoH5Data = null;
    public static final TabContentType TabContentTypeManualAndAlgo = null;
    public static final TabContentType TabContentTypeQuickJoin = null;
    public static final TabContentType TabContentTypeTrendsGame = null;
    public static final TabContentType TabContentTypeUplineGame = null;
    public static final TabContentType UNRECOGNIZED = null;
    private final int value;

    static {
        TabContentType r0 = new TabContentType("TabContentTypeHandsMovement", 0, 0);
        TabContentTypeHandsMovement = r0;
        TabContentType r1 = new TabContentType("TabContentTypeActGame", 1, 1);
        TabContentTypeActGame = r1;
        TabContentType r3 = new TabContentType("TabContentTypeGoldCoinGame", 2, 2);
        TabContentTypeGoldCoinGame = r3;
        TabContentType r5 = new TabContentType("TabContentTypeGrayGame", 3, 3);
        TabContentTypeGrayGame = r5;
        TabContentType r7 = new TabContentType("TabContentTypeUplineGame", 4, 4);
        TabContentTypeUplineGame = r7;
        TabContentType r9 = new TabContentType("TabContentTypeTrendsGame", 5, 5);
        TabContentTypeTrendsGame = r9;
        TabContentType r11 = new TabContentType("TabContentTypeHiidoGameUIDRec", 6, 6);
        TabContentTypeHiidoGameUIDRec = r11;
        TabContentType r13 = new TabContentType("TabContentTypeHiidoGameSexRec", 7, 7);
        TabContentTypeHiidoGameSexRec = r13;
        TabContentType r15 = new TabContentType("TabContentTypeHiidoGameAgeRec", 8, 8);
        TabContentTypeHiidoGameAgeRec = r15;
        TabContentType r14 = new TabContentType("TabContentTypeHiidoGameSexAgeNewRec", 9, 9);
        TabContentTypeHiidoGameSexAgeNewRec = r14;
        TabContentType r12 = new TabContentType("TabContentTypeHiidoH5Data", 10, 10);
        TabContentTypeHiidoH5Data = r12;
        TabContentType r10 = new TabContentType("TabContentTypeQuickJoin", 11, 11);
        TabContentTypeQuickJoin = r10;
        TabContentType r8 = new TabContentType("TabContentTypeManualAndAlgo", 12, 12);
        TabContentTypeManualAndAlgo = r8;
        TabContentType r6 = new TabContentType("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r6;
        $VALUES = new TabContentType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(TabContentType.class);
    }

    private TabContentType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TabContentType fromValue(int r0) {
        switch(r0) {
            case 0: goto L30;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L12;
            case 10: goto L10;
            case 11: goto L8;
            case 12: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return TabContentTypeManualAndAlgo;
    L8:
        return TabContentTypeQuickJoin;
    L10:
        return TabContentTypeHiidoH5Data;
    L12:
        return TabContentTypeHiidoGameSexAgeNewRec;
    L14:
        return TabContentTypeHiidoGameAgeRec;
    L16:
        return TabContentTypeHiidoGameSexRec;
    L18:
        return TabContentTypeHiidoGameUIDRec;
    L20:
        return TabContentTypeTrendsGame;
    L22:
        return TabContentTypeUplineGame;
    L24:
        return TabContentTypeGrayGame;
    L26:
        return TabContentTypeGoldCoinGame;
    L28:
        return TabContentTypeActGame;
    L30:
        return TabContentTypeHandsMovement;
    }

    public static TabContentType valueOf(String r1) {
        return (TabContentType) Enum.valueOf(TabContentType.class, r1);
    }

    public static TabContentType[] values() {
        return (TabContentType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
