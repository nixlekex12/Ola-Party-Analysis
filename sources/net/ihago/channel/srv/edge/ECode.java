package net.ihago.channel.srv.edge;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode E_CODE_ALREADY_NOTICE = null;
    public static final ECode E_CODE_CRM_ACT_FOLLOW_COUNT_LIMIT = null;
    public static final ECode E_CODE_CRM_ACT_FOLLOW_DISTURB = null;
    public static final ECode E_CODE_CRM_ALREADY_FOLLOW = null;
    public static final ECode E_CODE_TEXT_SENSITIVE = null;
    public static final ECode OK = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("E_CODE_ALREADY_NOTICE", 1, 20001);
        E_CODE_ALREADY_NOTICE = r1;
        ECode r3 = new ECode("E_CODE_TEXT_SENSITIVE", 2, 20002);
        E_CODE_TEXT_SENSITIVE = r3;
        ECode r5 = new ECode("E_CODE_CRM_ACT_FOLLOW_COUNT_LIMIT", 3, 20003);
        E_CODE_CRM_ACT_FOLLOW_COUNT_LIMIT = r5;
        ECode r7 = new ECode("E_CODE_CRM_ACT_FOLLOW_DISTURB", 4, 20004);
        E_CODE_CRM_ACT_FOLLOW_DISTURB = r7;
        ECode r9 = new ECode("E_CODE_CRM_ALREADY_FOLLOW", 5, 20005);
        E_CODE_CRM_ALREADY_FOLLOW = r9;
        ECode r11 = new ECode("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L17;
        switch(r0) {
            case 20001: goto L15;
            case 20002: goto L13;
            case 20003: goto L11;
            case 20004: goto L9;
            case 20005: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return E_CODE_CRM_ALREADY_FOLLOW;
    L9:
        return E_CODE_CRM_ACT_FOLLOW_DISTURB;
    L11:
        return E_CODE_CRM_ACT_FOLLOW_COUNT_LIMIT;
    L13:
        return E_CODE_TEXT_SENSITIVE;
    L15:
        return E_CODE_ALREADY_NOTICE;
    L17:
        return OK;
    }

    public static ECode valueOf(String r1) {
        return (ECode) Enum.valueOf(ECode.class, r1);
    }

    public static ECode[] values() {
        return (ECode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
