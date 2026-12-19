package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum MemberMsgRecvMode extends Enum<MemberMsgRecvMode> implements WireEnum {
    private static final /* synthetic */ MemberMsgRecvMode[] $VALUES = null;
    public static final ProtoAdapter<MemberMsgRecvMode> ADAPTER = null;
    public static final MemberMsgRecvMode CMMR_All = null;
    public static final MemberMsgRecvMode CMMR_DND = null;
    public static final MemberMsgRecvMode CMMR_NONE = null;
    public static final MemberMsgRecvMode UNRECOGNIZED = null;
    private final int value;

    static {
        MemberMsgRecvMode r0 = new MemberMsgRecvMode("CMMR_NONE", 0, 0);
        CMMR_NONE = r0;
        MemberMsgRecvMode r1 = new MemberMsgRecvMode("CMMR_All", 1, 1);
        CMMR_All = r1;
        MemberMsgRecvMode r3 = new MemberMsgRecvMode("CMMR_DND", 2, 2);
        CMMR_DND = r3;
        MemberMsgRecvMode r5 = new MemberMsgRecvMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MemberMsgRecvMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MemberMsgRecvMode.class);
    }

    private MemberMsgRecvMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MemberMsgRecvMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CMMR_DND;
    L12:
        return CMMR_All;
    L14:
        return CMMR_NONE;
    }

    public static MemberMsgRecvMode valueOf(String r1) {
        return (MemberMsgRecvMode) Enum.valueOf(MemberMsgRecvMode.class, r1);
    }

    public static MemberMsgRecvMode[] values() {
        return (MemberMsgRecvMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
