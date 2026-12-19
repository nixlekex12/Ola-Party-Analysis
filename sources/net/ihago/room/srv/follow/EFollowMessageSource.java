package net.ihago.room.srv.follow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EFollowMessageSource extends Enum<EFollowMessageSource> implements WireEnum {
    private static final /* synthetic */ EFollowMessageSource[] $VALUES = null;
    public static final ProtoAdapter<EFollowMessageSource> ADAPTER = null;
    public static final EFollowMessageSource MessageSourceFollow = null;
    public static final EFollowMessageSource MessageSourceNone = null;
    public static final EFollowMessageSource MessageSourceRepair = null;
    public static final EFollowMessageSource UNRECOGNIZED = null;
    private final int value;

    static {
        EFollowMessageSource r0 = new EFollowMessageSource("MessageSourceNone", 0, 0);
        MessageSourceNone = r0;
        EFollowMessageSource r1 = new EFollowMessageSource("MessageSourceFollow", 1, 1);
        MessageSourceFollow = r1;
        EFollowMessageSource r3 = new EFollowMessageSource("MessageSourceRepair", 2, 2);
        MessageSourceRepair = r3;
        EFollowMessageSource r5 = new EFollowMessageSource("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EFollowMessageSource[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EFollowMessageSource.class);
    }

    private EFollowMessageSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EFollowMessageSource fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return MessageSourceRepair;
    L12:
        return MessageSourceFollow;
    L14:
        return MessageSourceNone;
    }

    public static EFollowMessageSource valueOf(String r1) {
        return (EFollowMessageSource) Enum.valueOf(EFollowMessageSource.class, r1);
    }

    public static EFollowMessageSource[] values() {
        return (EFollowMessageSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
