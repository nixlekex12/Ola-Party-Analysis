package net.ihago.inform.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EUserActOpr extends Enum<EUserActOpr> implements WireEnum {
    private static final /* synthetic */ EUserActOpr[] $VALUES = null;
    public static final ProtoAdapter<EUserActOpr> ADAPTER = null;
    public static final EUserActOpr E_ILL_AC_ADD = null;
    public static final EUserActOpr E_ILL_AC_NONE = null;
    public static final EUserActOpr E_ILL_AC_REMOVE = null;
    public static final EUserActOpr UNRECOGNIZED = null;
    private final int value;

    static {
        EUserActOpr r0 = new EUserActOpr("E_ILL_AC_NONE", 0, 0);
        E_ILL_AC_NONE = r0;
        EUserActOpr r1 = new EUserActOpr("E_ILL_AC_ADD", 1, 1);
        E_ILL_AC_ADD = r1;
        EUserActOpr r3 = new EUserActOpr("E_ILL_AC_REMOVE", 2, 10);
        E_ILL_AC_REMOVE = r3;
        EUserActOpr r5 = new EUserActOpr("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EUserActOpr[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUserActOpr.class);
    }

    private EUserActOpr(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUserActOpr fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 10) goto L10;
        return UNRECOGNIZED;
    L10:
        return E_ILL_AC_REMOVE;
    L12:
        return E_ILL_AC_ADD;
    L14:
        return E_ILL_AC_NONE;
    }

    public static EUserActOpr valueOf(String r1) {
        return (EUserActOpr) Enum.valueOf(EUserActOpr.class, r1);
    }

    public static EUserActOpr[] values() {
        return (EUserActOpr[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
