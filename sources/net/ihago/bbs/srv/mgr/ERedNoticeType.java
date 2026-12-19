package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ERedNoticeType extends Enum<ERedNoticeType> implements WireEnum {
    private static final /* synthetic */ ERedNoticeType[] $VALUES = null;
    public static final ProtoAdapter<ERedNoticeType> ADAPTER = null;
    public static final ERedNoticeType E_RED_NOTICE_FOLLOW = null;
    public static final ERedNoticeType E_RED_NOTICE_NONE = null;
    public static final ERedNoticeType E_RED_NOTICE_ON_MIC = null;
    public static final ERedNoticeType E_RED_NOTICE_TAG = null;
    public static final ERedNoticeType UNRECOGNIZED = null;
    private final int value;

    static {
        ERedNoticeType r0 = new ERedNoticeType("E_RED_NOTICE_NONE", 0, 0);
        E_RED_NOTICE_NONE = r0;
        ERedNoticeType r1 = new ERedNoticeType("E_RED_NOTICE_ON_MIC", 1, 1);
        E_RED_NOTICE_ON_MIC = r1;
        ERedNoticeType r3 = new ERedNoticeType("E_RED_NOTICE_FOLLOW", 2, 2);
        E_RED_NOTICE_FOLLOW = r3;
        ERedNoticeType r5 = new ERedNoticeType("E_RED_NOTICE_TAG", 3, 3);
        E_RED_NOTICE_TAG = r5;
        ERedNoticeType r7 = new ERedNoticeType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ERedNoticeType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERedNoticeType.class);
    }

    private ERedNoticeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERedNoticeType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return E_RED_NOTICE_TAG;
    L14:
        return E_RED_NOTICE_FOLLOW;
    L16:
        return E_RED_NOTICE_ON_MIC;
    L18:
        return E_RED_NOTICE_NONE;
    }

    public static ERedNoticeType valueOf(String r1) {
        return (ERedNoticeType) Enum.valueOf(ERedNoticeType.class, r1);
    }

    public static ERedNoticeType[] values() {
        return (ERedNoticeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
