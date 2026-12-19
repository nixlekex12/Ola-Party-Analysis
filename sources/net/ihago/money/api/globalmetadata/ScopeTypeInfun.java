package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ScopeTypeInfun extends Enum<ScopeTypeInfun> implements WireEnum {
    private static final /* synthetic */ ScopeTypeInfun[] $VALUES = null;
    public static final ProtoAdapter<ScopeTypeInfun> ADAPTER = null;
    public static final ScopeTypeInfun ScopeTypeInfunCommon = null;
    public static final ScopeTypeInfun ScopeTypeInfunNone = null;
    public static final ScopeTypeInfun ScopeTypeInfunRoom = null;
    public static final ScopeTypeInfun UNRECOGNIZED = null;
    private final int value;

    static {
        ScopeTypeInfun r0 = new ScopeTypeInfun("ScopeTypeInfunNone", 0, 0);
        ScopeTypeInfunNone = r0;
        ScopeTypeInfun r1 = new ScopeTypeInfun("ScopeTypeInfunCommon", 1, 1);
        ScopeTypeInfunCommon = r1;
        ScopeTypeInfun r3 = new ScopeTypeInfun("ScopeTypeInfunRoom", 2, 2);
        ScopeTypeInfunRoom = r3;
        ScopeTypeInfun r5 = new ScopeTypeInfun("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ScopeTypeInfun[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ScopeTypeInfun.class);
    }

    private ScopeTypeInfun(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ScopeTypeInfun fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ScopeTypeInfunRoom;
    L12:
        return ScopeTypeInfunCommon;
    L14:
        return ScopeTypeInfunNone;
    }

    public static ScopeTypeInfun valueOf(String r1) {
        return (ScopeTypeInfun) Enum.valueOf(ScopeTypeInfun.class, r1);
    }

    public static ScopeTypeInfun[] values() {
        return (ScopeTypeInfun[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
