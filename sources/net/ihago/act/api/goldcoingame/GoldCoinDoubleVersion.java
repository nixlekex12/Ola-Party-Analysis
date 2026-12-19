package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GoldCoinDoubleVersion extends Enum<GoldCoinDoubleVersion> implements WireEnum {
    private static final /* synthetic */ GoldCoinDoubleVersion[] $VALUES = null;
    public static final ProtoAdapter<GoldCoinDoubleVersion> ADAPTER = null;
    public static final GoldCoinDoubleVersion UNRECOGNIZED = null;
    public static final GoldCoinDoubleVersion k47 = null;
    public static final GoldCoinDoubleVersion kOrigin = null;
    private final int value;

    static {
        GoldCoinDoubleVersion r0 = new GoldCoinDoubleVersion("kOrigin", 0, 0);
        kOrigin = r0;
        GoldCoinDoubleVersion r1 = new GoldCoinDoubleVersion("k47", 1, 1);
        k47 = r1;
        GoldCoinDoubleVersion r3 = new GoldCoinDoubleVersion("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new GoldCoinDoubleVersion[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(GoldCoinDoubleVersion.class);
    }

    private GoldCoinDoubleVersion(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GoldCoinDoubleVersion fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return k47;
    L10:
        return kOrigin;
    }

    public static GoldCoinDoubleVersion valueOf(String r1) {
        return (GoldCoinDoubleVersion) Enum.valueOf(GoldCoinDoubleVersion.class, r1);
    }

    public static GoldCoinDoubleVersion[] values() {
        return (GoldCoinDoubleVersion[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
