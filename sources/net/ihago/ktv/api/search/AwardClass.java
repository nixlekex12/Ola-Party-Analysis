package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AwardClass extends Enum<AwardClass> implements WireEnum {
    private static final /* synthetic */ AwardClass[] $VALUES = null;
    public static final ProtoAdapter<AwardClass> ADAPTER = null;
    public static final AwardClass UNRECOGNIZED = null;
    public static final AwardClass kAwardClassGlobal = null;
    public static final AwardClass kAwardClassOther = null;
    public static final AwardClass kAwardClassRegional = null;
    public static final AwardClass kAwardClassUnknown = null;
    private final int value;

    static {
        AwardClass r0 = new AwardClass("kAwardClassUnknown", 0, 0);
        kAwardClassUnknown = r0;
        AwardClass r1 = new AwardClass("kAwardClassGlobal", 1, 1);
        kAwardClassGlobal = r1;
        AwardClass r3 = new AwardClass("kAwardClassRegional", 2, 2);
        kAwardClassRegional = r3;
        AwardClass r5 = new AwardClass("kAwardClassOther", 3, 3);
        kAwardClassOther = r5;
        AwardClass r7 = new AwardClass("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new AwardClass[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(AwardClass.class);
    }

    private AwardClass(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AwardClass fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kAwardClassOther;
    L14:
        return kAwardClassRegional;
    L16:
        return kAwardClassGlobal;
    L18:
        return kAwardClassUnknown;
    }

    public static AwardClass valueOf(String r1) {
        return (AwardClass) Enum.valueOf(AwardClass.class, r1);
    }

    public static AwardClass[] values() {
        return (AwardClass[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
