package net.ihago.omega.api.socialmedia;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BeautyLevelEnum extends Enum<BeautyLevelEnum> implements WireEnum {
    private static final /* synthetic */ BeautyLevelEnum[] $VALUES = null;
    public static final ProtoAdapter<BeautyLevelEnum> ADAPTER = null;
    public static final BeautyLevelEnum BEAUTY_HIGH = null;
    public static final BeautyLevelEnum BEAUTY_LOW = null;
    public static final BeautyLevelEnum BEAUTY_NORMAL = null;
    public static final BeautyLevelEnum UNRECOGNIZED = null;
    private final int value;

    static {
        BeautyLevelEnum r0 = new BeautyLevelEnum("BEAUTY_NORMAL", 0, 0);
        BEAUTY_NORMAL = r0;
        BeautyLevelEnum r1 = new BeautyLevelEnum("BEAUTY_LOW", 1, 1);
        BEAUTY_LOW = r1;
        BeautyLevelEnum r3 = new BeautyLevelEnum("BEAUTY_HIGH", 2, 2);
        BEAUTY_HIGH = r3;
        BeautyLevelEnum r5 = new BeautyLevelEnum("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new BeautyLevelEnum[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(BeautyLevelEnum.class);
    }

    private BeautyLevelEnum(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BeautyLevelEnum fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return BEAUTY_HIGH;
    L12:
        return BEAUTY_LOW;
    L14:
        return BEAUTY_NORMAL;
    }

    public static BeautyLevelEnum valueOf(String r1) {
        return (BeautyLevelEnum) Enum.valueOf(BeautyLevelEnum.class, r1);
    }

    public static BeautyLevelEnum[] values() {
        return (BeautyLevelEnum[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
