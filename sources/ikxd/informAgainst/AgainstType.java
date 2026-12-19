package ikxd.informAgainst;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum AgainstType extends Enum<AgainstType> implements WireEnum {
    private static final /* synthetic */ AgainstType[] $VALUES = null;
    public static final ProtoAdapter<AgainstType> ADAPTER = null;
    public static final AgainstType AT_NONE = null;
    public static final AgainstType AT_POLITIC = null;
    public static final AgainstType AT_PORN_AD = null;
    public static final AgainstType AT_PORN_CONTENT = null;
    public static final AgainstType UNRECOGNIZED = null;
    private final int value;

    static {
        AgainstType r0 = new AgainstType("AT_NONE", 0, 0);
        AT_NONE = r0;
        AgainstType r1 = new AgainstType("AT_PORN_AD", 1, 1);
        AT_PORN_AD = r1;
        AgainstType r3 = new AgainstType("AT_PORN_CONTENT", 2, 2);
        AT_PORN_CONTENT = r3;
        AgainstType r5 = new AgainstType("AT_POLITIC", 3, 3);
        AT_POLITIC = r5;
        AgainstType r7 = new AgainstType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new AgainstType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(AgainstType.class);
    }

    private AgainstType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AgainstType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return AT_POLITIC;
    L14:
        return AT_PORN_CONTENT;
    L16:
        return AT_PORN_AD;
    L18:
        return AT_NONE;
    }

    public static AgainstType valueOf(String r1) {
        return (AgainstType) Enum.valueOf(AgainstType.class, r1);
    }

    public static AgainstType[] values() {
        return (AgainstType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
