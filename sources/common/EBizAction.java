package common;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EBizAction extends Enum<EBizAction> implements WireEnum {
    private static final /* synthetic */ EBizAction[] $VALUES = null;
    public static final ProtoAdapter<EBizAction> ADAPTER = null;
    public static final EBizAction BizActionAdd = null;
    public static final EBizAction BizActionDel = null;
    public static final EBizAction BizActionNone = null;
    public static final EBizAction UNRECOGNIZED = null;
    private final int value;

    static {
        EBizAction r0 = new EBizAction("BizActionNone", 0, 0);
        BizActionNone = r0;
        EBizAction r1 = new EBizAction("BizActionAdd", 1, 1);
        BizActionAdd = r1;
        EBizAction r3 = new EBizAction("BizActionDel", 2, 2);
        BizActionDel = r3;
        EBizAction r5 = new EBizAction("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EBizAction[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EBizAction.class);
    }

    private EBizAction(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EBizAction fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return BizActionDel;
    L12:
        return BizActionAdd;
    L14:
        return BizActionNone;
    }

    public static EBizAction valueOf(String r1) {
        return (EBizAction) Enum.valueOf(EBizAction.class, r1);
    }

    public static EBizAction[] values() {
        return (EBizAction[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
