package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Gender extends Enum<Gender> implements WireEnum {
    private static final /* synthetic */ Gender[] $VALUES = null;
    public static final ProtoAdapter<Gender> ADAPTER = null;
    public static final Gender All = null;
    public static final Gender Female = null;
    public static final Gender Male = null;
    public static final Gender UNRECOGNIZED = null;
    private final int value;

    static {
        Gender r0 = new Gender("All", 0, 0);
        All = r0;
        Gender r1 = new Gender("Female", 1, 1);
        Female = r1;
        Gender r3 = new Gender("Male", 2, 2);
        Male = r3;
        Gender r5 = new Gender("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new Gender[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(Gender.class);
    }

    private Gender(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Gender fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return Male;
    L12:
        return Female;
    L14:
        return All;
    }

    public static Gender valueOf(String r1) {
        return (Gender) Enum.valueOf(Gender.class, r1);
    }

    public static Gender[] values() {
        return (Gender[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
