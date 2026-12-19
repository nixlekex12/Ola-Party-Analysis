package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FeedbackFlag extends Enum<FeedbackFlag> implements WireEnum {
    private static final /* synthetic */ FeedbackFlag[] $VALUES = null;
    public static final ProtoAdapter<FeedbackFlag> ADAPTER = null;
    public static final FeedbackFlag FF_EXPIRE = null;
    public static final FeedbackFlag FF_HAD_FEEDBACK = null;
    public static final FeedbackFlag FF_NONE = null;
    public static final FeedbackFlag FF_OK = null;
    public static final FeedbackFlag UNRECOGNIZED = null;
    private final int value;

    static {
        FeedbackFlag r0 = new FeedbackFlag("FF_NONE", 0, 0);
        FF_NONE = r0;
        FeedbackFlag r1 = new FeedbackFlag("FF_OK", 1, 1);
        FF_OK = r1;
        FeedbackFlag r3 = new FeedbackFlag("FF_HAD_FEEDBACK", 2, 2);
        FF_HAD_FEEDBACK = r3;
        FeedbackFlag r5 = new FeedbackFlag("FF_EXPIRE", 3, 3);
        FF_EXPIRE = r5;
        FeedbackFlag r7 = new FeedbackFlag("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new FeedbackFlag[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(FeedbackFlag.class);
    }

    private FeedbackFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FeedbackFlag fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return FF_EXPIRE;
    L14:
        return FF_HAD_FEEDBACK;
    L16:
        return FF_OK;
    L18:
        return FF_NONE;
    }

    public static FeedbackFlag valueOf(String r1) {
        return (FeedbackFlag) Enum.valueOf(FeedbackFlag.class, r1);
    }

    public static FeedbackFlag[] values() {
        return (FeedbackFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
