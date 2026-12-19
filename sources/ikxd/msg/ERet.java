package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ERet extends Enum<ERet> implements WireEnum {
    private static final /* synthetic */ ERet[] $VALUES = null;
    public static final ProtoAdapter<ERet> ADAPTER = null;
    public static final ERet UNRECOGNIZED = null;
    public static final ERet kRetAIChatLimit = null;
    public static final ERet kRetAIIllegalImage = null;
    public static final ERet kRetDenySendAudioNotFriend = null;
    public static final ERet kRetDenySendImgNotFriend = null;
    public static final ERet kRetDenySendMsgNotFriend = null;
    public static final ERet kRetDenySendTextNotFriend = null;
    public static final ERet kRetLimitSendMsg = null;
    public static final ERet kRetLimitSendSys = null;
    public static final ERet kRetNoReplySendCountLimit = null;
    public static final ERet kRetSensitiveWord = null;
    public static final ERet kRetSensitiveWordNoWarn = null;
    public static final ERet kRetSessionExpired = null;
    public static final ERet kRetSuccess = null;
    public static final ERet kRetUnableCrossAppChat = null;
    public static final ERet kRetUnableCrossRegion = null;
    private final int value;

    static {
        ERet r0 = new ERet("kRetSuccess", 0, 0);
        kRetSuccess = r0;
        ERet r1 = new ERet("kRetSensitiveWord", 1, 10901);
        kRetSensitiveWord = r1;
        ERet r3 = new ERet("kRetLimitSendMsg", 2, 10902);
        kRetLimitSendMsg = r3;
        ERet r5 = new ERet("kRetLimitSendSys", 3, 10903);
        kRetLimitSendSys = r5;
        ERet r7 = new ERet("kRetAIIllegalImage", 4, 10904);
        kRetAIIllegalImage = r7;
        ERet r9 = new ERet("kRetUnableCrossRegion", 5, 10905);
        kRetUnableCrossRegion = r9;
        ERet r11 = new ERet("kRetUnableCrossAppChat", 6, 10906);
        kRetUnableCrossAppChat = r11;
        ERet r13 = new ERet("kRetDenySendMsgNotFriend", 7, 10910);
        kRetDenySendMsgNotFriend = r13;
        ERet r12 = new ERet("kRetDenySendImgNotFriend", 8, 10911);
        kRetDenySendImgNotFriend = r12;
        ERet r10 = new ERet("kRetDenySendAudioNotFriend", 9, 10912);
        kRetDenySendAudioNotFriend = r10;
        ERet r8 = new ERet("kRetDenySendTextNotFriend", 10, 10913);
        kRetDenySendTextNotFriend = r8;
        ERet r6 = new ERet("kRetSensitiveWordNoWarn", 11, 10914);
        kRetSensitiveWordNoWarn = r6;
        ERet r4 = new ERet("kRetNoReplySendCountLimit", 12, 10915);
        kRetNoReplySendCountLimit = r4;
        ERet r2 = new ERet("kRetAIChatLimit", 13, 10916);
        kRetAIChatLimit = r2;
        ERet r14 = new ERet("kRetSessionExpired", 14, 10917);
        kRetSessionExpired = r14;
        ERet r15 = new ERet("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r15;
        $VALUES = new ERet[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERet.class);
    }

    private ERet(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERet fromValue(int r0) {
        if (r0 == 0) goto L36;
        switch(r0) {
            case 10901: goto L34;
            case 10902: goto L32;
            case 10903: goto L30;
            case 10904: goto L28;
            case 10905: goto L26;
            case 10906: goto L24;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 10910: goto L22;
            case 10911: goto L20;
            case 10912: goto L18;
            case 10913: goto L16;
            case 10914: goto L14;
            case 10915: goto L12;
            case 10916: goto L10;
            case 10917: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return kRetSessionExpired;
    L10:
        return kRetAIChatLimit;
    L12:
        return kRetNoReplySendCountLimit;
    L14:
        return kRetSensitiveWordNoWarn;
    L16:
        return kRetDenySendTextNotFriend;
    L18:
        return kRetDenySendAudioNotFriend;
    L20:
        return kRetDenySendImgNotFriend;
    L22:
        return kRetDenySendMsgNotFriend;
    L24:
        return kRetUnableCrossAppChat;
    L26:
        return kRetUnableCrossRegion;
    L28:
        return kRetAIIllegalImage;
    L30:
        return kRetLimitSendSys;
    L32:
        return kRetLimitSendMsg;
    L34:
        return kRetSensitiveWord;
    L36:
        return kRetSuccess;
    }

    public static ERet valueOf(String r1) {
        return (ERet) Enum.valueOf(ERet.class, r1);
    }

    public static ERet[] values() {
        return (ERet[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
