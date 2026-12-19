package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EFrontpageTab extends Enum<EFrontpageTab> implements WireEnum {
    private static final /* synthetic */ EFrontpageTab[] $VALUES = null;
    public static final ProtoAdapter<EFrontpageTab> ADAPTER = null;
    public static final EFrontpageTab EBanner = null;
    public static final EFrontpageTab ECharmRank = null;
    public static final EFrontpageTab EFollow = null;
    public static final EFrontpageTab EGangup = null;
    public static final EFrontpageTab ENone = null;
    public static final EFrontpageTab EQuitJoin = null;
    public static final EFrontpageTab ERoomKTV = null;
    public static final EFrontpageTab ERoomList = null;
    public static final EFrontpageTab ERoomNearby = null;
    public static final EFrontpageTab ERoomOperate = null;
    public static final EFrontpageTab UNRECOGNIZED = null;
    private final int value;

    static {
        EFrontpageTab r0 = new EFrontpageTab("ENone", 0, 0);
        ENone = r0;
        EFrontpageTab r1 = new EFrontpageTab("EFollow", 1, 1);
        EFollow = r1;
        EFrontpageTab r3 = new EFrontpageTab("EBanner", 2, 2);
        EBanner = r3;
        EFrontpageTab r5 = new EFrontpageTab("EQuitJoin", 3, 3);
        EQuitJoin = r5;
        EFrontpageTab r7 = new EFrontpageTab("ERoomList", 4, 4);
        ERoomList = r7;
        EFrontpageTab r9 = new EFrontpageTab("ERoomNearby", 5, 5);
        ERoomNearby = r9;
        EFrontpageTab r11 = new EFrontpageTab("ERoomOperate", 6, 6);
        ERoomOperate = r11;
        EFrontpageTab r13 = new EFrontpageTab("ERoomKTV", 7, 7);
        ERoomKTV = r13;
        EFrontpageTab r15 = new EFrontpageTab("ECharmRank", 8, 8);
        ECharmRank = r15;
        EFrontpageTab r14 = new EFrontpageTab("EGangup", 9, 9);
        EGangup = r14;
        EFrontpageTab r12 = new EFrontpageTab("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r12;
        $VALUES = new EFrontpageTab[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(EFrontpageTab.class);
    }

    private EFrontpageTab(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EFrontpageTab fromValue(int r0) {
        switch(r0) {
            case 0: goto L24;
            case 1: goto L22;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L16;
            case 5: goto L14;
            case 6: goto L12;
            case 7: goto L10;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return EGangup;
    L8:
        return ECharmRank;
    L10:
        return ERoomKTV;
    L12:
        return ERoomOperate;
    L14:
        return ERoomNearby;
    L16:
        return ERoomList;
    L18:
        return EQuitJoin;
    L20:
        return EBanner;
    L22:
        return EFollow;
    L24:
        return ENone;
    }

    public static EFrontpageTab valueOf(String r1) {
        return (EFrontpageTab) Enum.valueOf(EFrontpageTab.class, r1);
    }

    public static EFrontpageTab[] values() {
        return (EFrontpageTab[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
