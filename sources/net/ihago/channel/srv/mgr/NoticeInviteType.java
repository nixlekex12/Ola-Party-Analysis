package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NoticeInviteType extends Enum<NoticeInviteType> implements WireEnum {
    private static final /* synthetic */ NoticeInviteType[] $VALUES = null;
    public static final ProtoAdapter<NoticeInviteType> ADAPTER = null;
    public static final NoticeInviteType NIT_INVITED = null;
    public static final NoticeInviteType NIT_SELF_APPLY = null;
    public static final NoticeInviteType NOTICE_INVITE_TYPE_NONE = null;
    public static final NoticeInviteType UNRECOGNIZED = null;
    private final int value;

    static {
        NoticeInviteType r0 = new NoticeInviteType("NOTICE_INVITE_TYPE_NONE", 0, 0);
        NOTICE_INVITE_TYPE_NONE = r0;
        NoticeInviteType r1 = new NoticeInviteType("NIT_SELF_APPLY", 1, 1);
        NIT_SELF_APPLY = r1;
        NoticeInviteType r3 = new NoticeInviteType("NIT_INVITED", 2, 2);
        NIT_INVITED = r3;
        NoticeInviteType r5 = new NoticeInviteType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new NoticeInviteType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(NoticeInviteType.class);
    }

    private NoticeInviteType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NoticeInviteType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return NIT_INVITED;
    L12:
        return NIT_SELF_APPLY;
    L14:
        return NOTICE_INVITE_TYPE_NONE;
    }

    public static NoticeInviteType valueOf(String r1) {
        return (NoticeInviteType) Enum.valueOf(NoticeInviteType.class, r1);
    }

    public static NoticeInviteType[] values() {
        return (NoticeInviteType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
