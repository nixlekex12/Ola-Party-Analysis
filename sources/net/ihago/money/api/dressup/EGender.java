package net.ihago.money.api.dressup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EGender extends Enum<EGender> implements WireEnum {
    private static final /* synthetic */ EGender[] $VALUES = null;
    public static final ProtoAdapter<EGender> ADAPTER = null;
    public static final EGender GENDER_MAN = null;
    public static final EGender GENDER_NONE = null;
    public static final EGender GENDER_WOMEN = null;
    public static final EGender UNRECOGNIZED = null;
    private final int value;

    static {
        EGender r0 = new EGender("GENDER_NONE", 0, 0);
        GENDER_NONE = r0;
        EGender r1 = new EGender("GENDER_MAN", 1, 1);
        GENDER_MAN = r1;
        EGender r3 = new EGender("GENDER_WOMEN", 2, 2);
        GENDER_WOMEN = r3;
        EGender r5 = new EGender("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EGender[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EGender.class);
    }

    private EGender(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EGender fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return GENDER_WOMEN;
    L12:
        return GENDER_MAN;
    L14:
        return GENDER_NONE;
    }

    public static EGender valueOf(String r1) {
        return (EGender) Enum.valueOf(EGender.class, r1);
    }

    public static EGender[] values() {
        return (EGender[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
