package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EUGCTagPass extends Enum<EUGCTagPass> implements WireEnum {
    private static final /* synthetic */ EUGCTagPass[] $VALUES = null;
    public static final ProtoAdapter<EUGCTagPass> ADAPTER = null;
    public static final EUGCTagPass E_UGC_TAG_PASS_NO = null;
    public static final EUGCTagPass E_UGC_TAG_PASS_NONE = null;
    public static final EUGCTagPass E_UGC_TAG_PASS_OK = null;
    public static final EUGCTagPass UNRECOGNIZED = null;
    private final int value;

    static {
        EUGCTagPass r0 = new EUGCTagPass("E_UGC_TAG_PASS_NONE", 0, 0);
        E_UGC_TAG_PASS_NONE = r0;
        EUGCTagPass r1 = new EUGCTagPass("E_UGC_TAG_PASS_OK", 1, 1);
        E_UGC_TAG_PASS_OK = r1;
        EUGCTagPass r3 = new EUGCTagPass("E_UGC_TAG_PASS_NO", 2, 2);
        E_UGC_TAG_PASS_NO = r3;
        EUGCTagPass r5 = new EUGCTagPass("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EUGCTagPass[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUGCTagPass.class);
    }

    private EUGCTagPass(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUGCTagPass fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return E_UGC_TAG_PASS_NO;
    L12:
        return E_UGC_TAG_PASS_OK;
    L14:
        return E_UGC_TAG_PASS_NONE;
    }

    public static EUGCTagPass valueOf(String r1) {
        return (EUGCTagPass) Enum.valueOf(EUGCTagPass.class, r1);
    }

    public static EUGCTagPass[] values() {
        return (EUGCTagPass[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
