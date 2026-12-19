package moneycom.yy.hiyo.proto;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum RewardSubScene extends Enum<RewardSubScene> implements WireEnum {
    private static final /* synthetic */ RewardSubScene[] $VALUES = null;
    public static final ProtoAdapter<RewardSubScene> ADAPTER = null;
    public static final RewardSubScene CUMULATIVE_RECHARGE = null;
    public static final RewardSubScene ChargeAgent = null;
    public static final RewardSubScene ChargeAppPurchase = null;
    public static final RewardSubScene ChargeGoldBeanExchange = null;
    public static final RewardSubScene DIRECT_AWARD = null;
    public static final RewardSubScene EXCHANGE_LOTTERY = null;
    public static final RewardSubScene GAME_CONSUME = null;
    public static final RewardSubScene GIFTBAG_BUY = null;
    public static final RewardSubScene LotteryActivity = null;
    public static final RewardSubScene LotteryBet = null;
    public static final RewardSubScene PolicyPrizePolicy = null;
    public static final RewardSubScene RevenueReceiveGift = null;
    public static final RewardSubScene RevenueRoomOwner = null;
    public static final RewardSubScene SEND_GIFT = null;
    public static final RewardSubScene SUBSCENE_NONE = null;
    public static final RewardSubScene SubSceneActivityPrize = null;
    public static final RewardSubScene UNRECOGNIZED = null;
    private final int value;

    static {
        RewardSubScene r0 = new RewardSubScene("SUBSCENE_NONE", 0, 0);
        SUBSCENE_NONE = r0;
        RewardSubScene r1 = new RewardSubScene("ChargeAppPurchase", 1, 10);
        ChargeAppPurchase = r1;
        RewardSubScene r3 = new RewardSubScene("ChargeAgent", 2, 11);
        ChargeAgent = r3;
        RewardSubScene r6 = new RewardSubScene("ChargeGoldBeanExchange", 3, 12);
        ChargeGoldBeanExchange = r6;
        RewardSubScene r9 = new RewardSubScene("RevenueReceiveGift", 4, 13);
        RevenueReceiveGift = r9;
        RewardSubScene r12 = new RewardSubScene("RevenueRoomOwner", 5, 14);
        RevenueRoomOwner = r12;
        RewardSubScene r15 = new RewardSubScene("LotteryBet", 6, 15);
        LotteryBet = r15;
        RewardSubScene r2 = new RewardSubScene("LotteryActivity", 7, 16);
        LotteryActivity = r2;
        RewardSubScene r13 = new RewardSubScene("SubSceneActivityPrize", 8, 17);
        SubSceneActivityPrize = r13;
        RewardSubScene r14 = new RewardSubScene("PolicyPrizePolicy", 9, 18);
        PolicyPrizePolicy = r14;
        RewardSubScene r7 = new RewardSubScene("GIFTBAG_BUY", 10, 1);
        GIFTBAG_BUY = r7;
        RewardSubScene r10 = new RewardSubScene("CUMULATIVE_RECHARGE", 11, 2);
        CUMULATIVE_RECHARGE = r10;
        RewardSubScene r5 = new RewardSubScene("EXCHANGE_LOTTERY", 12, 3);
        EXCHANGE_LOTTERY = r5;
        RewardSubScene r4 = new RewardSubScene("SEND_GIFT", 13, 4);
        SEND_GIFT = r4;
        RewardSubScene r8 = new RewardSubScene("GAME_CONSUME", 14, 5);
        GAME_CONSUME = r8;
        RewardSubScene r11 = new RewardSubScene("DIRECT_AWARD", 15, 6);
        DIRECT_AWARD = r11;
        RewardSubScene r16 = new RewardSubScene("UNRECOGNIZED", 16, -1);
        UNRECOGNIZED = r16;
        $VALUES = new RewardSubScene[]{r0, r1, r3, r6, r9, r12, r15, r2, r13, r14, r7, r10, r5, r4, r8, r11, r16};
        ADAPTER = ProtoAdapter.newEnumAdapter(RewardSubScene.class);
    }

    private RewardSubScene(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RewardSubScene fromValue(int r0) {
        switch(r0) {
            case 0: goto L36;
            case 1: goto L34;
            case 2: goto L32;
            case 3: goto L30;
            case 4: goto L28;
            case 5: goto L26;
            case 6: goto L24;
            case 7: goto L4;
            case 8: goto L4;
            case 9: goto L4;
            case 10: goto L22;
            case 11: goto L20;
            case 12: goto L18;
            case 13: goto L16;
            case 14: goto L14;
            case 15: goto L12;
            case 16: goto L10;
            case 17: goto L8;
            case 18: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return PolicyPrizePolicy;
    L8:
        return SubSceneActivityPrize;
    L10:
        return LotteryActivity;
    L12:
        return LotteryBet;
    L14:
        return RevenueRoomOwner;
    L16:
        return RevenueReceiveGift;
    L18:
        return ChargeGoldBeanExchange;
    L20:
        return ChargeAgent;
    L22:
        return ChargeAppPurchase;
    L24:
        return DIRECT_AWARD;
    L26:
        return GAME_CONSUME;
    L28:
        return SEND_GIFT;
    L30:
        return EXCHANGE_LOTTERY;
    L32:
        return CUMULATIVE_RECHARGE;
    L34:
        return GIFTBAG_BUY;
    L36:
        return SUBSCENE_NONE;
    }

    public static RewardSubScene valueOf(String r1) {
        return (RewardSubScene) Enum.valueOf(RewardSubScene.class, r1);
    }

    public static RewardSubScene[] values() {
        return (RewardSubScene[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
