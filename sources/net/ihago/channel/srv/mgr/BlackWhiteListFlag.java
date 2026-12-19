package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BlackWhiteListFlag extends Enum<BlackWhiteListFlag> implements WireEnum {
    private static final /* synthetic */ BlackWhiteListFlag[] $VALUES = null;
    public static final ProtoAdapter<BlackWhiteListFlag> ADAPTER = null;
    public static final BlackWhiteListFlag BWLF_IN_BLACKLIST = null;
    public static final BlackWhiteListFlag BWLF_IN_WHITELIST = null;
    public static final BlackWhiteListFlag BWLF_NONE = null;
    public static final BlackWhiteListFlag UNRECOGNIZED = null;
    private final int value;

    static {
        BlackWhiteListFlag r0 = new BlackWhiteListFlag("BWLF_NONE", 0, 0);
        BWLF_NONE = r0;
        BlackWhiteListFlag r1 = new BlackWhiteListFlag("BWLF_IN_BLACKLIST", 1, 1);
        BWLF_IN_BLACKLIST = r1;
        BlackWhiteListFlag r3 = new BlackWhiteListFlag("BWLF_IN_WHITELIST", 2, 2);
        BWLF_IN_WHITELIST = r3;
        BlackWhiteListFlag r5 = new BlackWhiteListFlag("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new BlackWhiteListFlag[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(BlackWhiteListFlag.class);
    }

    private BlackWhiteListFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BlackWhiteListFlag fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return BWLF_IN_WHITELIST;
    L12:
        return BWLF_IN_BLACKLIST;
    L14:
        return BWLF_NONE;
    }

    public static BlackWhiteListFlag valueOf(String r1) {
        return (BlackWhiteListFlag) Enum.valueOf(BlackWhiteListFlag.class, r1);
    }

    public static BlackWhiteListFlag[] values() {
        return (BlackWhiteListFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
