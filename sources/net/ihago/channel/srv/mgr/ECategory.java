package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECategory extends Enum<ECategory> implements WireEnum {
    private static final /* synthetic */ ECategory[] $VALUES = null;
    public static final ProtoAdapter<ECategory> ADAPTER = null;
    public static final ECategory EBaijiale = null;
    public static final ECategory EBase = null;
    public static final ECategory EChat = null;
    public static final ECategory ECustom = null;
    public static final ECategory EDaYingJia = null;
    public static final ECategory EFriend = null;
    public static final ECategory EGame = null;
    public static final ECategory EKTV = null;
    public static final ECategory EMicup = null;
    public static final ECategory EMyOwnChannel = null;
    public static final ECategory ENearby = null;
    public static final ECategory ENiHuaWoCai = null;
    public static final ECategory ENonBase = null;
    public static final ECategory EPickMe = null;
    public static final ECategory ERadio = null;
    public static final ECategory ERecommend = null;
    public static final ECategory ESameCity = null;
    public static final ECategory EShuiShiWoDi = null;
    public static final ECategory UNRECOGNIZED = null;
    private final int value;

    static {
        ECategory r0 = new ECategory("ERecommend", 0, 0);
        ERecommend = r0;
        ECategory r1 = new ECategory("ECustom", 1, 1);
        ECustom = r1;
        ECategory r3 = new ECategory("EGame", 2, 2);
        EGame = r3;
        ECategory r5 = new ECategory("EKTV", 3, 3);
        EKTV = r5;
        ECategory r7 = new ECategory("EMicup", 4, 4);
        EMicup = r7;
        ECategory r9 = new ECategory("EShuiShiWoDi", 5, 5);
        EShuiShiWoDi = r9;
        ECategory r11 = new ECategory("ENiHuaWoCai", 6, 6);
        ENiHuaWoCai = r11;
        ECategory r13 = new ECategory("EDaYingJia", 7, 7);
        EDaYingJia = r13;
        ECategory r15 = new ECategory("EPickMe", 8, 8);
        EPickMe = r15;
        ECategory r14 = new ECategory("EBase", 9, 9);
        EBase = r14;
        ECategory r12 = new ECategory("ENonBase", 10, 10);
        ENonBase = r12;
        ECategory r10 = new ECategory("EChat", 11, 11);
        EChat = r10;
        ECategory r8 = new ECategory("EBaijiale", 12, 12);
        EBaijiale = r8;
        ECategory r6 = new ECategory("ERadio", 13, 13);
        ERadio = r6;
        ECategory r4 = new ECategory("ENearby", 14, 30);
        ENearby = r4;
        ECategory r2 = new ECategory("ESameCity", 15, 31);
        ESameCity = r2;
        ECategory r16 = new ECategory("EFriend", 16, 32);
        EFriend = r16;
        ECategory r17 = new ECategory("EMyOwnChannel", 17, 33);
        EMyOwnChannel = r17;
        ECategory r18 = new ECategory("UNRECOGNIZED", 18, -1);
        UNRECOGNIZED = r18;
        $VALUES = new ECategory[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECategory.class);
    }

    private ECategory(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECategory fromValue(int r0) {
        switch(r0) {
            case 0: goto L41;
            case 1: goto L39;
            case 2: goto L37;
            case 3: goto L35;
            case 4: goto L33;
            case 5: goto L31;
            case 6: goto L29;
            case 7: goto L27;
            case 8: goto L25;
            case 9: goto L23;
            case 10: goto L21;
            case 11: goto L19;
            case 12: goto L17;
            case 13: goto L15;
            default: goto L3;
        };
    L3:
        switch(r0) {
            case 30: goto L13;
            case 31: goto L11;
            case 32: goto L9;
            case 33: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return EMyOwnChannel;
    L9:
        return EFriend;
    L11:
        return ESameCity;
    L13:
        return ENearby;
    L15:
        return ERadio;
    L17:
        return EBaijiale;
    L19:
        return EChat;
    L21:
        return ENonBase;
    L23:
        return EBase;
    L25:
        return EPickMe;
    L27:
        return EDaYingJia;
    L29:
        return ENiHuaWoCai;
    L31:
        return EShuiShiWoDi;
    L33:
        return EMicup;
    L35:
        return EKTV;
    L37:
        return EGame;
    L39:
        return ECustom;
    L41:
        return ERecommend;
    }

    public static ECategory valueOf(String r1) {
        return (ECategory) Enum.valueOf(ECategory.class, r1);
    }

    public static ECategory[] values() {
        return (ECategory[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
