package net.ihago.money.api.privilegemall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EGoodsListScene extends Enum<EGoodsListScene> implements WireEnum {
    private static final /* synthetic */ EGoodsListScene[] $VALUES = null;
    public static final ProtoAdapter<EGoodsListScene> ADAPTER = null;
    public static final EGoodsListScene EGoodsListMALL = null;
    public static final EGoodsListScene EGoodsListRECHAREGPOINT = null;
    public static final EGoodsListScene EGoodsListROOMBACKGROUND = null;
    public static final EGoodsListScene UNRECOGNIZED = null;
    private final int value;

    static {
        EGoodsListScene r0 = new EGoodsListScene("EGoodsListMALL", 0, 0);
        EGoodsListMALL = r0;
        EGoodsListScene r1 = new EGoodsListScene("EGoodsListRECHAREGPOINT", 1, 1);
        EGoodsListRECHAREGPOINT = r1;
        EGoodsListScene r3 = new EGoodsListScene("EGoodsListROOMBACKGROUND", 2, 2);
        EGoodsListROOMBACKGROUND = r3;
        EGoodsListScene r5 = new EGoodsListScene("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EGoodsListScene[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EGoodsListScene.class);
    }

    private EGoodsListScene(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EGoodsListScene fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EGoodsListROOMBACKGROUND;
    L12:
        return EGoodsListRECHAREGPOINT;
    L14:
        return EGoodsListMALL;
    }

    public static EGoodsListScene valueOf(String r1) {
        return (EGoodsListScene) Enum.valueOf(EGoodsListScene.class, r1);
    }

    public static EGoodsListScene[] values() {
        return (EGoodsListScene[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
