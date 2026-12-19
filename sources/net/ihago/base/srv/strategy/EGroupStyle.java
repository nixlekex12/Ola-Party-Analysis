package net.ihago.base.srv.strategy;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EGroupStyle extends Enum<EGroupStyle> implements WireEnum {
    private static final /* synthetic */ EGroupStyle[] $VALUES = null;
    public static final ProtoAdapter<EGroupStyle> ADAPTER = null;
    public static final EGroupStyle GroupStyleActivity = null;
    public static final EGroupStyle GroupStyleNone = null;
    public static final EGroupStyle GroupStyleParty = null;
    public static final EGroupStyle GroupStyleVoiceCall = null;
    public static final EGroupStyle UNRECOGNIZED = null;
    private final int value;

    static {
        EGroupStyle r0 = new EGroupStyle("GroupStyleNone", 0, 0);
        GroupStyleNone = r0;
        EGroupStyle r1 = new EGroupStyle("GroupStyleParty", 1, 1);
        GroupStyleParty = r1;
        EGroupStyle r3 = new EGroupStyle("GroupStyleVoiceCall", 2, 2);
        GroupStyleVoiceCall = r3;
        EGroupStyle r5 = new EGroupStyle("GroupStyleActivity", 3, 3);
        GroupStyleActivity = r5;
        EGroupStyle r7 = new EGroupStyle("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EGroupStyle[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EGroupStyle.class);
    }

    private EGroupStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EGroupStyle fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return GroupStyleActivity;
    L14:
        return GroupStyleVoiceCall;
    L16:
        return GroupStyleParty;
    L18:
        return GroupStyleNone;
    }

    public static EGroupStyle valueOf(String r1) {
        return (EGroupStyle) Enum.valueOf(EGroupStyle.class, r1);
    }

    public static EGroupStyle[] values() {
        return (EGroupStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
