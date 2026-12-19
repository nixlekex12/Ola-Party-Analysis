package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum JoinMicStatus extends Enum<JoinMicStatus> implements WireEnum {
    private static final /* synthetic */ JoinMicStatus[] $VALUES = null;
    public static final ProtoAdapter<JoinMicStatus> ADAPTER = null;
    public static final JoinMicStatus JOIN_MIC_GOING = null;
    public static final JoinMicStatus JOIN_MIC_STATUS_NONE = null;
    public static final JoinMicStatus UNRECOGNIZED = null;
    private final int value;

    static {
        JoinMicStatus r0 = new JoinMicStatus("JOIN_MIC_STATUS_NONE", 0, 0);
        JOIN_MIC_STATUS_NONE = r0;
        JoinMicStatus r1 = new JoinMicStatus("JOIN_MIC_GOING", 1, 1);
        JOIN_MIC_GOING = r1;
        JoinMicStatus r3 = new JoinMicStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new JoinMicStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(JoinMicStatus.class);
    }

    private JoinMicStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static JoinMicStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return JOIN_MIC_GOING;
    L10:
        return JOIN_MIC_STATUS_NONE;
    }

    public static JoinMicStatus valueOf(String r1) {
        return (JoinMicStatus) Enum.valueOf(JoinMicStatus.class, r1);
    }

    public static JoinMicStatus[] values() {
        return (JoinMicStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
