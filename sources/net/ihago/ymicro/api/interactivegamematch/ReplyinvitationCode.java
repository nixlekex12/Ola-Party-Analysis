package net.ihago.ymicro.api.interactivegamematch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ReplyinvitationCode extends Enum<ReplyinvitationCode> implements WireEnum {
    private static final /* synthetic */ ReplyinvitationCode[] $VALUES = null;
    public static final ProtoAdapter<ReplyinvitationCode> ADAPTER = null;
    public static final ReplyinvitationCode ERIC_AGREE = null;
    public static final ReplyinvitationCode ERIC_EXCEED_INVITE_LIMIT = null;
    public static final ReplyinvitationCode ERIC_NONE = null;
    public static final ReplyinvitationCode ERIC_REFUSE_BY_SYSTEM = null;
    public static final ReplyinvitationCode ERIC_REFUSE_BY_TIMEOUT = null;
    public static final ReplyinvitationCode ERIC_REFUSE_BY_USER = null;
    public static final ReplyinvitationCode ERIC_USER_IS_IN_SHOWROOM = null;
    public static final ReplyinvitationCode ERIC_USER_IS_PLAYING_GAME = null;
    public static final ReplyinvitationCode UNRECOGNIZED = null;
    private final int value;

    static {
        ReplyinvitationCode r0 = new ReplyinvitationCode("ERIC_NONE", 0, 0);
        ERIC_NONE = r0;
        ReplyinvitationCode r1 = new ReplyinvitationCode("ERIC_AGREE", 1, 1);
        ERIC_AGREE = r1;
        ReplyinvitationCode r3 = new ReplyinvitationCode("ERIC_REFUSE_BY_USER", 2, 2);
        ERIC_REFUSE_BY_USER = r3;
        ReplyinvitationCode r5 = new ReplyinvitationCode("ERIC_REFUSE_BY_SYSTEM", 3, 3);
        ERIC_REFUSE_BY_SYSTEM = r5;
        ReplyinvitationCode r7 = new ReplyinvitationCode("ERIC_REFUSE_BY_TIMEOUT", 4, 4);
        ERIC_REFUSE_BY_TIMEOUT = r7;
        ReplyinvitationCode r9 = new ReplyinvitationCode("ERIC_USER_IS_IN_SHOWROOM", 5, 5);
        ERIC_USER_IS_IN_SHOWROOM = r9;
        ReplyinvitationCode r11 = new ReplyinvitationCode("ERIC_USER_IS_PLAYING_GAME", 6, 6);
        ERIC_USER_IS_PLAYING_GAME = r11;
        ReplyinvitationCode r13 = new ReplyinvitationCode("ERIC_EXCEED_INVITE_LIMIT", 7, 100);
        ERIC_EXCEED_INVITE_LIMIT = r13;
        ReplyinvitationCode r12 = new ReplyinvitationCode("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r12;
        $VALUES = new ReplyinvitationCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(ReplyinvitationCode.class);
    }

    private ReplyinvitationCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ReplyinvitationCode fromValue(int r1) {
        if (r1 == 100) goto L22;
        switch(r1) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return ERIC_USER_IS_PLAYING_GAME;
    L10:
        return ERIC_USER_IS_IN_SHOWROOM;
    L12:
        return ERIC_REFUSE_BY_TIMEOUT;
    L14:
        return ERIC_REFUSE_BY_SYSTEM;
    L16:
        return ERIC_REFUSE_BY_USER;
    L18:
        return ERIC_AGREE;
    L20:
        return ERIC_NONE;
    L22:
        return ERIC_EXCEED_INVITE_LIMIT;
    }

    public static ReplyinvitationCode valueOf(String r1) {
        return (ReplyinvitationCode) Enum.valueOf(ReplyinvitationCode.class, r1);
    }

    public static ReplyinvitationCode[] values() {
        return (ReplyinvitationCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
