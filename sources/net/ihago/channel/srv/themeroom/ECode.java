package net.ihago.channel.srv.themeroom;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.common.internal.RequestManager;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode E_CODE_ALREADY_EXIST = null;
    public static final ECode E_CODE_NEED_APPROVAL = null;
    public static final ECode E_CODE_NONE = null;
    public static final ECode E_CODE_NOT_EXIST = null;
    public static final ECode E_CODE_NOT_IN_ACT_COUNTRY = null;
    public static final ECode E_CODE_NOT_PERMITTED = null;
    public static final ECode E_CODE_NO_COUNT = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("E_CODE_NONE", 0, 0);
        E_CODE_NONE = r0;
        ECode r1 = new ECode("E_CODE_NOT_IN_ACT_COUNTRY", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        E_CODE_NOT_IN_ACT_COUNTRY = r1;
        ECode r3 = new ECode("E_CODE_NOT_PERMITTED", 2, 10001);
        E_CODE_NOT_PERMITTED = r3;
        ECode r5 = new ECode("E_CODE_NO_COUNT", 3, 10002);
        E_CODE_NO_COUNT = r5;
        ECode r7 = new ECode("E_CODE_ALREADY_EXIST", 4, 10003);
        E_CODE_ALREADY_EXIST = r7;
        ECode r9 = new ECode("E_CODE_NOT_EXIST", 5, 10004);
        E_CODE_NOT_EXIST = r9;
        ECode r11 = new ECode("E_CODE_NEED_APPROVAL", 6, RequestManager.NOTIFY_CONNECT_SUCCESS);
        E_CODE_NEED_APPROVAL = r11;
        ECode r13 = new ECode("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L21;
        if (r1 == 10011) goto L19;
        switch(r1) {
            case 10000: goto L17;
            case 10001: goto L15;
            case 10002: goto L13;
            case 10003: goto L11;
            case 10004: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return E_CODE_NOT_EXIST;
    L11:
        return E_CODE_ALREADY_EXIST;
    L13:
        return E_CODE_NO_COUNT;
    L15:
        return E_CODE_NOT_PERMITTED;
    L17:
        return E_CODE_NOT_IN_ACT_COUNTRY;
    L19:
        return E_CODE_NEED_APPROVAL;
    L21:
        return E_CODE_NONE;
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
