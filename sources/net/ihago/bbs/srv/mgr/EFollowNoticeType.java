package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EFollowNoticeType extends Enum<EFollowNoticeType> implements WireEnum {
    private static final /* synthetic */ EFollowNoticeType[] $VALUES = null;
    public static final ProtoAdapter<EFollowNoticeType> ADAPTER = null;
    public static final EFollowNoticeType ChannelFollow = null;
    public static final EFollowNoticeType TodayOnline = null;
    public static final EFollowNoticeType UNRECOGNIZED = null;
    public static final EFollowNoticeType User = null;
    public static final EFollowNoticeType UserChannelFollow = null;
    private final int value;

    static {
        EFollowNoticeType r0 = new EFollowNoticeType("User", 0, 0);
        User = r0;
        EFollowNoticeType r1 = new EFollowNoticeType("ChannelFollow", 1, 1);
        ChannelFollow = r1;
        EFollowNoticeType r3 = new EFollowNoticeType("UserChannelFollow", 2, 2);
        UserChannelFollow = r3;
        EFollowNoticeType r5 = new EFollowNoticeType("TodayOnline", 3, 3);
        TodayOnline = r5;
        EFollowNoticeType r7 = new EFollowNoticeType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EFollowNoticeType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EFollowNoticeType.class);
    }

    private EFollowNoticeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EFollowNoticeType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return TodayOnline;
    L14:
        return UserChannelFollow;
    L16:
        return ChannelFollow;
    L18:
        return User;
    }

    public static EFollowNoticeType valueOf(String r1) {
        return (EFollowNoticeType) Enum.valueOf(EFollowNoticeType.class, r1);
    }

    public static EFollowNoticeType[] values() {
        return (EFollowNoticeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
