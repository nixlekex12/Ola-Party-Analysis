package net.ihago.game.srv.result;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PushResultUri extends Enum<PushResultUri> implements WireEnum {
    private static final /* synthetic */ PushResultUri[] $VALUES = null;
    public static final ProtoAdapter<PushResultUri> ADAPTER = null;
    public static final PushResultUri UNRECOGNIZED = null;
    public static final PushResultUri kPKWinStreakPush = null;
    public static final PushResultUri kPushResultTypeUnknown = null;
    private final int value;

    static {
        PushResultUri r0 = new PushResultUri("kPushResultTypeUnknown", 0, 0);
        kPushResultTypeUnknown = r0;
        PushResultUri r1 = new PushResultUri("kPKWinStreakPush", 1, 1);
        kPKWinStreakPush = r1;
        PushResultUri r3 = new PushResultUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new PushResultUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(PushResultUri.class);
    }

    private PushResultUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PushResultUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kPKWinStreakPush;
    L10:
        return kPushResultTypeUnknown;
    }

    public static PushResultUri valueOf(String r1) {
        return (PushResultUri) Enum.valueOf(PushResultUri.class, r1);
    }

    public static PushResultUri[] values() {
        return (PushResultUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
