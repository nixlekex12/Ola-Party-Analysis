package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum IssueStrategyType extends Enum<IssueStrategyType> implements WireEnum {
    private static final /* synthetic */ IssueStrategyType[] $VALUES = null;
    public static final ProtoAdapter<IssueStrategyType> ADAPTER = null;
    public static final IssueStrategyType IssueStrategyTypeAccumulate = null;
    public static final IssueStrategyType IssueStrategyTypeCreate = null;
    public static final IssueStrategyType IssueStrategyTypeNone = null;
    public static final IssueStrategyType IssueStrategyTypeOverride = null;
    public static final IssueStrategyType UNRECOGNIZED = null;
    private final int value;

    static {
        IssueStrategyType r0 = new IssueStrategyType("IssueStrategyTypeNone", 0, 0);
        IssueStrategyTypeNone = r0;
        IssueStrategyType r1 = new IssueStrategyType("IssueStrategyTypeAccumulate", 1, 1);
        IssueStrategyTypeAccumulate = r1;
        IssueStrategyType r3 = new IssueStrategyType("IssueStrategyTypeOverride", 2, 2);
        IssueStrategyTypeOverride = r3;
        IssueStrategyType r5 = new IssueStrategyType("IssueStrategyTypeCreate", 3, 3);
        IssueStrategyTypeCreate = r5;
        IssueStrategyType r7 = new IssueStrategyType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new IssueStrategyType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(IssueStrategyType.class);
    }

    private IssueStrategyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static IssueStrategyType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return IssueStrategyTypeCreate;
    L14:
        return IssueStrategyTypeOverride;
    L16:
        return IssueStrategyTypeAccumulate;
    L18:
        return IssueStrategyTypeNone;
    }

    public static IssueStrategyType valueOf(String r1) {
        return (IssueStrategyType) Enum.valueOf(IssueStrategyType.class, r1);
    }

    public static IssueStrategyType[] values() {
        return (IssueStrategyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
