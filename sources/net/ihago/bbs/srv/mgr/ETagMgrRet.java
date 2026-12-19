package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ETagMgrRet extends Enum<ETagMgrRet> implements WireEnum {
    private static final /* synthetic */ ETagMgrRet[] $VALUES = null;
    public static final ProtoAdapter<ETagMgrRet> ADAPTER = null;
    public static final ETagMgrRet UNRECOGNIZED = null;
    public static final ETagMgrRet kRetMustAddOtherTopic = null;
    public static final ETagMgrRet kRetPartiaImportSuccess = null;
    public static final ETagMgrRet kRetSuccess = null;
    private final int value;

    static {
        ETagMgrRet r0 = new ETagMgrRet("kRetSuccess", 0, 0);
        kRetSuccess = r0;
        ETagMgrRet r1 = new ETagMgrRet("kRetMustAddOtherTopic", 1, 1234);
        kRetMustAddOtherTopic = r1;
        ETagMgrRet r3 = new ETagMgrRet("kRetPartiaImportSuccess", 2, 1235);
        kRetPartiaImportSuccess = r3;
        ETagMgrRet r5 = new ETagMgrRet("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ETagMgrRet[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETagMgrRet.class);
    }

    private ETagMgrRet(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETagMgrRet fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1234) goto L12;
        if (r1 == 1235) goto L10;
        return UNRECOGNIZED;
    L10:
        return kRetPartiaImportSuccess;
    L12:
        return kRetMustAddOtherTopic;
    L14:
        return kRetSuccess;
    }

    public static ETagMgrRet valueOf(String r1) {
        return (ETagMgrRet) Enum.valueOf(ETagMgrRet.class, r1);
    }

    public static ETagMgrRet[] values() {
        return (ETagMgrRet[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
