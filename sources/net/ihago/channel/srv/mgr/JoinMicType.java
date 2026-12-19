package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum JoinMicType extends Enum<JoinMicType> implements WireEnum {
    private static final /* synthetic */ JoinMicType[] $VALUES = null;
    public static final ProtoAdapter<JoinMicType> ADAPTER = null;
    public static final JoinMicType JAT_RADIO = null;
    public static final JoinMicType JAT_VIDEO = null;
    public static final JoinMicType JOIN_MIC_TYPE_NONE = null;
    public static final JoinMicType UNRECOGNIZED = null;
    private final int value;

    static {
        JoinMicType r0 = new JoinMicType("JOIN_MIC_TYPE_NONE", 0, 0);
        JOIN_MIC_TYPE_NONE = r0;
        JoinMicType r1 = new JoinMicType("JAT_RADIO", 1, 1);
        JAT_RADIO = r1;
        JoinMicType r3 = new JoinMicType("JAT_VIDEO", 2, 2);
        JAT_VIDEO = r3;
        JoinMicType r5 = new JoinMicType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new JoinMicType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(JoinMicType.class);
    }

    private JoinMicType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static JoinMicType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return JAT_VIDEO;
    L12:
        return JAT_RADIO;
    L14:
        return JOIN_MIC_TYPE_NONE;
    }

    public static JoinMicType valueOf(String r1) {
        return (JoinMicType) Enum.valueOf(JoinMicType.class, r1);
    }

    public static JoinMicType[] values() {
        return (JoinMicType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
