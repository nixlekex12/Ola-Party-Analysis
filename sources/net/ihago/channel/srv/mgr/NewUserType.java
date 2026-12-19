package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NewUserType extends Enum<NewUserType> implements WireEnum {
    private static final /* synthetic */ NewUserType[] $VALUES = null;
    public static final ProtoAdapter<NewUserType> ADAPTER = null;
    public static final NewUserType NUT_CONTRAST = null;
    public static final NewUserType NUT_EXPERIMENT = null;
    public static final NewUserType NUT_NONE = null;
    public static final NewUserType UNRECOGNIZED = null;
    private final int value;

    static {
        NewUserType r0 = new NewUserType("NUT_NONE", 0, 0);
        NUT_NONE = r0;
        NewUserType r1 = new NewUserType("NUT_EXPERIMENT", 1, 1);
        NUT_EXPERIMENT = r1;
        NewUserType r3 = new NewUserType("NUT_CONTRAST", 2, 2);
        NUT_CONTRAST = r3;
        NewUserType r5 = new NewUserType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new NewUserType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(NewUserType.class);
    }

    private NewUserType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NewUserType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return NUT_CONTRAST;
    L12:
        return NUT_EXPERIMENT;
    L14:
        return NUT_NONE;
    }

    public static NewUserType valueOf(String r1) {
        return (NewUserType) Enum.valueOf(NewUserType.class, r1);
    }

    public static NewUserType[] values() {
        return (NewUserType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
