package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum BossRcdType extends Enum<BossRcdType> implements WireEnum {
    private static final /* synthetic */ BossRcdType[] $VALUES = null;
    public static final ProtoAdapter<BossRcdType> ADAPTER = null;
    public static final BossRcdType BOSS_RCD_TYPE_CHANNEL = null;
    public static final BossRcdType BOSS_RCD_TYPE_NONE = null;
    public static final BossRcdType BOSS_RCD_TYPE_TAG = null;
    public static final BossRcdType BOSS_RCD_TYPE_TOPIC = null;
    public static final BossRcdType UNRECOGNIZED = null;
    private final int value;

    static {
        BossRcdType r0 = new BossRcdType("BOSS_RCD_TYPE_NONE", 0, 0);
        BOSS_RCD_TYPE_NONE = r0;
        BossRcdType r1 = new BossRcdType("BOSS_RCD_TYPE_TOPIC", 1, 1);
        BOSS_RCD_TYPE_TOPIC = r1;
        BossRcdType r3 = new BossRcdType("BOSS_RCD_TYPE_TAG", 2, 2);
        BOSS_RCD_TYPE_TAG = r3;
        BossRcdType r5 = new BossRcdType("BOSS_RCD_TYPE_CHANNEL", 3, 3);
        BOSS_RCD_TYPE_CHANNEL = r5;
        BossRcdType r7 = new BossRcdType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new BossRcdType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(BossRcdType.class);
    }

    private BossRcdType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BossRcdType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return BOSS_RCD_TYPE_CHANNEL;
    L14:
        return BOSS_RCD_TYPE_TAG;
    L16:
        return BOSS_RCD_TYPE_TOPIC;
    L18:
        return BOSS_RCD_TYPE_NONE;
    }

    public static BossRcdType valueOf(String r1) {
        return (BossRcdType) Enum.valueOf(BossRcdType.class, r1);
    }

    public static BossRcdType[] values() {
        return (BossRcdType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
