package net.ihago.rec.srv.usertag;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum UserTagType extends Enum<UserTagType> implements WireEnum {
    private static final /* synthetic */ UserTagType[] $VALUES = null;
    public static final ProtoAdapter<UserTagType> ADAPTER = null;
    public static final UserTagType TAGGAME = null;
    public static final UserTagType TAGNONE = null;
    public static final UserTagType UNRECOGNIZED = null;
    private final int value;

    static {
        UserTagType r0 = new UserTagType("TAGNONE", 0, 0);
        TAGNONE = r0;
        UserTagType r1 = new UserTagType("TAGGAME", 1, 1);
        TAGGAME = r1;
        UserTagType r3 = new UserTagType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new UserTagType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(UserTagType.class);
    }

    private UserTagType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UserTagType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return TAGGAME;
    L10:
        return TAGNONE;
    }

    public static UserTagType valueOf(String r1) {
        return (UserTagType) Enum.valueOf(UserTagType.class, r1);
    }

    public static UserTagType[] values() {
        return (UserTagType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
