package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SitdownApplyListChangeFlag extends Enum<SitdownApplyListChangeFlag> implements WireEnum {
    private static final /* synthetic */ SitdownApplyListChangeFlag[] $VALUES = null;
    public static final ProtoAdapter<SitdownApplyListChangeFlag> ADAPTER = null;
    public static final SitdownApplyListChangeFlag SALCF_ADD = null;
    public static final SitdownApplyListChangeFlag SALCF_NONE = null;
    public static final SitdownApplyListChangeFlag SALCF_REM = null;
    public static final SitdownApplyListChangeFlag UNRECOGNIZED = null;
    private final int value;

    static {
        SitdownApplyListChangeFlag r0 = new SitdownApplyListChangeFlag("SALCF_NONE", 0, 0);
        SALCF_NONE = r0;
        SitdownApplyListChangeFlag r1 = new SitdownApplyListChangeFlag("SALCF_ADD", 1, 1);
        SALCF_ADD = r1;
        SitdownApplyListChangeFlag r3 = new SitdownApplyListChangeFlag("SALCF_REM", 2, 2);
        SALCF_REM = r3;
        SitdownApplyListChangeFlag r5 = new SitdownApplyListChangeFlag("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SitdownApplyListChangeFlag[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SitdownApplyListChangeFlag.class);
    }

    private SitdownApplyListChangeFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SitdownApplyListChangeFlag fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return SALCF_REM;
    L12:
        return SALCF_ADD;
    L14:
        return SALCF_NONE;
    }

    public static SitdownApplyListChangeFlag valueOf(String r1) {
        return (SitdownApplyListChangeFlag) Enum.valueOf(SitdownApplyListChangeFlag.class, r1);
    }

    public static SitdownApplyListChangeFlag[] values() {
        return (SitdownApplyListChangeFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
