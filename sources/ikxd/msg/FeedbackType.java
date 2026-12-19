package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum FeedbackType extends Enum<FeedbackType> implements WireEnum {
    private static final /* synthetic */ FeedbackType[] $VALUES = null;
    public static final ProtoAdapter<FeedbackType> ADAPTER = null;
    public static final FeedbackType ALL = null;
    public static final FeedbackType Advise = null;
    public static final FeedbackType Complain = null;
    public static final FeedbackType Exception = null;
    public static final FeedbackType LoginTrouble = null;
    public static final FeedbackType UNRECOGNIZED = null;
    private final int value;

    static {
        FeedbackType r0 = new FeedbackType("ALL", 0, 0);
        ALL = r0;
        FeedbackType r1 = new FeedbackType("Exception", 1, 1);
        Exception = r1;
        FeedbackType r3 = new FeedbackType("Advise", 2, 2);
        Advise = r3;
        FeedbackType r5 = new FeedbackType("Complain", 3, 3);
        Complain = r5;
        FeedbackType r7 = new FeedbackType("LoginTrouble", 4, 4);
        LoginTrouble = r7;
        FeedbackType r9 = new FeedbackType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new FeedbackType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(FeedbackType.class);
    }

    private FeedbackType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FeedbackType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return LoginTrouble;
    L16:
        return Complain;
    L18:
        return Advise;
    L20:
        return Exception;
    L22:
        return ALL;
    }

    public static FeedbackType valueOf(String r1) {
        return (FeedbackType) Enum.valueOf(FeedbackType.class, r1);
    }

    public static FeedbackType[] values() {
        return (FeedbackType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
