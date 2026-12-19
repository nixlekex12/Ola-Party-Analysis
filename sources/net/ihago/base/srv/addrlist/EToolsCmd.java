package net.ihago.base.srv.addrlist;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EToolsCmd extends Enum<EToolsCmd> implements WireEnum {
    private static final /* synthetic */ EToolsCmd[] $VALUES = null;
    public static final ProtoAdapter<EToolsCmd> ADAPTER = null;
    public static final EToolsCmd UNRECOGNIZED = null;
    public static final EToolsCmd kETCmdAddFbBind = null;
    public static final EToolsCmd kETCmdAddPhoneBind = null;
    public static final EToolsCmd kETCmdAddZaloBind = null;
    public static final EToolsCmd kETCmdDelFbBind = null;
    public static final EToolsCmd kETCmdDelFbList = null;
    public static final EToolsCmd kETCmdDelPhoneBind = null;
    public static final EToolsCmd kETCmdDelPhoneList = null;
    public static final EToolsCmd kETCmdDelZaloBind = null;
    public static final EToolsCmd kETCmdDelZaloList = null;
    public static final EToolsCmd kETCmdGet = null;
    public static final EToolsCmd kETCmdPushRedPoint = null;
    public static final EToolsCmd kETCmdPushSystem = null;
    private final int value;

    static {
        EToolsCmd r0 = new EToolsCmd("kETCmdAddPhoneBind", 0, 0);
        kETCmdAddPhoneBind = r0;
        EToolsCmd r1 = new EToolsCmd("kETCmdDelPhoneBind", 1, 1);
        kETCmdDelPhoneBind = r1;
        EToolsCmd r3 = new EToolsCmd("kETCmdDelPhoneList", 2, 2);
        kETCmdDelPhoneList = r3;
        EToolsCmd r5 = new EToolsCmd("kETCmdAddFbBind", 3, 5);
        kETCmdAddFbBind = r5;
        EToolsCmd r7 = new EToolsCmd("kETCmdDelFbBind", 4, 6);
        kETCmdDelFbBind = r7;
        EToolsCmd r10 = new EToolsCmd("kETCmdDelFbList", 5, 7);
        kETCmdDelFbList = r10;
        EToolsCmd r13 = new EToolsCmd("kETCmdAddZaloBind", 6, 10);
        kETCmdAddZaloBind = r13;
        EToolsCmd r15 = new EToolsCmd("kETCmdDelZaloBind", 7, 11);
        kETCmdDelZaloBind = r15;
        EToolsCmd r12 = new EToolsCmd("kETCmdDelZaloList", 8, 12);
        kETCmdDelZaloList = r12;
        EToolsCmd r14 = new EToolsCmd("kETCmdGet", 9, 20);
        kETCmdGet = r14;
        EToolsCmd r2 = new EToolsCmd("kETCmdPushRedPoint", 10, 21);
        kETCmdPushRedPoint = r2;
        EToolsCmd r4 = new EToolsCmd("kETCmdPushSystem", 11, 22);
        kETCmdPushSystem = r4;
        EToolsCmd r8 = new EToolsCmd("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r8;
        $VALUES = new EToolsCmd[]{r0, r1, r3, r5, r7, r10, r13, r15, r12, r14, r2, r4, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(EToolsCmd.class);
    }

    private EToolsCmd(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EToolsCmd fromValue(int r1) {
        if (r1 == 0) goto L40;
        if (r1 == 1) goto L38;
        if (r1 == 2) goto L36;
        if (r1 == 5) goto L34;
        if (r1 == 6) goto L32;
        if (r1 == 7) goto L30;
        switch(r1) {
            case 10: goto L28;
            case 11: goto L26;
            case 12: goto L24;
            default: goto L14;
        };
    L14:
        switch(r1) {
            case 20: goto L22;
            case 21: goto L20;
            case 22: goto L18;
            default: goto L16;
        };
    L16:
        return UNRECOGNIZED;
    L18:
        return kETCmdPushSystem;
    L20:
        return kETCmdPushRedPoint;
    L22:
        return kETCmdGet;
    L24:
        return kETCmdDelZaloList;
    L26:
        return kETCmdDelZaloBind;
    L28:
        return kETCmdAddZaloBind;
    L30:
        return kETCmdDelFbList;
    L32:
        return kETCmdDelFbBind;
    L34:
        return kETCmdAddFbBind;
    L36:
        return kETCmdDelPhoneList;
    L38:
        return kETCmdDelPhoneBind;
    L40:
        return kETCmdAddPhoneBind;
    }

    public static EToolsCmd valueOf(String r1) {
        return (EToolsCmd) Enum.valueOf(EToolsCmd.class, r1);
    }

    public static EToolsCmd[] values() {
        return (EToolsCmd[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
