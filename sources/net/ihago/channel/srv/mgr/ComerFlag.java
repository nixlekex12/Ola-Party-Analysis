package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ComerFlag extends Enum<ComerFlag> implements WireEnum {
    private static final /* synthetic */ ComerFlag[] $VALUES = null;
    public static final ProtoAdapter<ComerFlag> ADAPTER = null;
    public static final ComerFlag CF_FIRST_RECHARGE = null;
    public static final ComerFlag CF_NEW = null;
    public static final ComerFlag CF_NONE = null;
    public static final ComerFlag UNRECOGNIZED = null;
    private final int value;

    static {
        ComerFlag r0 = new ComerFlag("CF_NONE", 0, 0);
        CF_NONE = r0;
        ComerFlag r1 = new ComerFlag("CF_NEW", 1, 1);
        CF_NEW = r1;
        ComerFlag r3 = new ComerFlag("CF_FIRST_RECHARGE", 2, 2);
        CF_FIRST_RECHARGE = r3;
        ComerFlag r5 = new ComerFlag("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ComerFlag[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ComerFlag.class);
    }

    private ComerFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ComerFlag fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CF_FIRST_RECHARGE;
    L12:
        return CF_NEW;
    L14:
        return CF_NONE;
    }

    public static ComerFlag valueOf(String r1) {
        return (ComerFlag) Enum.valueOf(ComerFlag.class, r1);
    }

    public static ComerFlag[] values() {
        return (ComerFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
