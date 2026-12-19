package net.ihago.uinfo.api.uinfo;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERet extends Enum<ERet> implements WireEnum {
    private static final /* synthetic */ ERet[] $VALUES = null;
    public static final ProtoAdapter<ERet> ADAPTER = null;
    public static final ERet KRetBindVipDuplicate = null;
    public static final ERet KRetUinfoAvatarLimit = null;
    public static final ERet KRetUinfoWordLimit = null;
    public static final ERet KRetUnBindVip = null;
    public static final ERet UNRECOGNIZED = null;
    public static final ERet kRetErrParameter = null;
    public static final ERet kRetErrSystem = null;
    public static final ERet kRetSuccess = null;
    public static final ERet kRetUserInfoInvalid = null;
    private final int value;

    static {
        ERet r0 = new ERet("kRetSuccess", 0, 0);
        kRetSuccess = r0;
        ERet r1 = new ERet("kRetErrParameter", 1, 1);
        kRetErrParameter = r1;
        ERet r3 = new ERet("kRetErrSystem", 2, 999);
        kRetErrSystem = r3;
        ERet r5 = new ERet("kRetUserInfoInvalid", 3, 361);
        kRetUserInfoInvalid = r5;
        ERet r7 = new ERet("KRetUinfoWordLimit", 4, 362);
        KRetUinfoWordLimit = r7;
        ERet r9 = new ERet("KRetUinfoAvatarLimit", 5, 363);
        KRetUinfoAvatarLimit = r9;
        ERet r11 = new ERet("KRetBindVipDuplicate", 6, 364);
        KRetBindVipDuplicate = r11;
        ERet r13 = new ERet("KRetUnBindVip", 7, 365);
        KRetUnBindVip = r13;
        ERet r12 = new ERet("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r12;
        $VALUES = new ERet[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERet.class);
    }

    private ERet(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERet fromValue(int r1) {
        if (r1 == 0) goto L25;
        if (r1 == 1) goto L23;
        if (r1 == 999) goto L21;
        switch(r1) {
            case 361: goto L19;
            case 362: goto L17;
            case 363: goto L15;
            case 364: goto L13;
            case 365: goto L11;
            default: goto L9;
        };
    L9:
        return UNRECOGNIZED;
    L11:
        return KRetUnBindVip;
    L13:
        return KRetBindVipDuplicate;
    L15:
        return KRetUinfoAvatarLimit;
    L17:
        return KRetUinfoWordLimit;
    L19:
        return kRetUserInfoInvalid;
    L21:
        return kRetErrSystem;
    L23:
        return kRetErrParameter;
    L25:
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
