package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EBottomMessage extends Enum<EBottomMessage> implements WireEnum {
    private static final /* synthetic */ EBottomMessage[] $VALUES = null;
    public static final ProtoAdapter<EBottomMessage> ADAPTER = null;
    public static final EBottomMessage Distance = null;
    public static final EBottomMessage PlayNum = null;
    public static final EBottomMessage UNRECOGNIZED = null;
    private final int value;

    static {
        EBottomMessage r0 = new EBottomMessage("PlayNum", 0, 0);
        PlayNum = r0;
        EBottomMessage r1 = new EBottomMessage("Distance", 1, 1);
        Distance = r1;
        EBottomMessage r3 = new EBottomMessage("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EBottomMessage[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EBottomMessage.class);
    }

    private EBottomMessage(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EBottomMessage fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Distance;
    L10:
        return PlayNum;
    }

    public static EBottomMessage valueOf(String r1) {
        return (EBottomMessage) Enum.valueOf(EBottomMessage.class, r1);
    }

    public static EBottomMessage[] values() {
        return (EBottomMessage[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
