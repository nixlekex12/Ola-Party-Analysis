package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PopupTargetGender extends Enum<PopupTargetGender> implements WireEnum {
    private static final /* synthetic */ PopupTargetGender[] $VALUES = null;
    public static final ProtoAdapter<PopupTargetGender> ADAPTER = null;
    public static final PopupTargetGender EPTG_FEMALE = null;
    public static final PopupTargetGender EPTG_MALE = null;
    public static final PopupTargetGender EPTG_NONE = null;
    public static final PopupTargetGender UNRECOGNIZED = null;
    private final int value;

    static {
        PopupTargetGender r0 = new PopupTargetGender("EPTG_NONE", 0, 0);
        EPTG_NONE = r0;
        PopupTargetGender r1 = new PopupTargetGender("EPTG_MALE", 1, 1);
        EPTG_MALE = r1;
        PopupTargetGender r3 = new PopupTargetGender("EPTG_FEMALE", 2, 2);
        EPTG_FEMALE = r3;
        PopupTargetGender r5 = new PopupTargetGender("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PopupTargetGender[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PopupTargetGender.class);
    }

    private PopupTargetGender(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PopupTargetGender fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EPTG_FEMALE;
    L12:
        return EPTG_MALE;
    L14:
        return EPTG_NONE;
    }

    public static PopupTargetGender valueOf(String r1) {
        return (PopupTargetGender) Enum.valueOf(PopupTargetGender.class, r1);
    }

    public static PopupTargetGender[] values() {
        return (PopupTargetGender[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
