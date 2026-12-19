package net.ihago.show.api.pk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PkType extends Enum<PkType> implements WireEnum {
    private static final /* synthetic */ PkType[] $VALUES = null;
    public static final ProtoAdapter<PkType> ADAPTER = null;
    public static final PkType PkTypeInvite = null;
    public static final PkType PkTypeMatchInvite = null;
    public static final PkType PkTypeMatchPool = null;
    public static final PkType PkTypeMatchPoolNone = null;
    public static final PkType PkTypeTwice = null;
    public static final PkType PkTypeTwiceAfterMatch = null;
    public static final PkType UNRECOGNIZED = null;
    private final int value;

    static {
        PkType r0 = new PkType("PkTypeMatchPoolNone", 0, 0);
        PkTypeMatchPoolNone = r0;
        PkType r1 = new PkType("PkTypeMatchPool", 1, 1);
        PkTypeMatchPool = r1;
        PkType r3 = new PkType("PkTypeMatchInvite", 2, 2);
        PkTypeMatchInvite = r3;
        PkType r5 = new PkType("PkTypeInvite", 3, 3);
        PkTypeInvite = r5;
        PkType r7 = new PkType("PkTypeTwice", 4, 4);
        PkTypeTwice = r7;
        PkType r9 = new PkType("PkTypeTwiceAfterMatch", 5, 5);
        PkTypeTwiceAfterMatch = r9;
        PkType r11 = new PkType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new PkType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(PkType.class);
    }

    private PkType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PkType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return PkTypeTwiceAfterMatch;
    L18:
        return PkTypeTwice;
    L20:
        return PkTypeInvite;
    L22:
        return PkTypeMatchInvite;
    L24:
        return PkTypeMatchPool;
    L26:
        return PkTypeMatchPoolNone;
    }

    public static PkType valueOf(String r1) {
        return (PkType) Enum.valueOf(PkType.class, r1);
    }

    public static PkType[] values() {
        return (PkType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
