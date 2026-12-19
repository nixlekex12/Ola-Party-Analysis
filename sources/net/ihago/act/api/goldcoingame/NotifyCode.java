package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum NotifyCode extends Enum<NotifyCode> implements WireEnum {
    private static final /* synthetic */ NotifyCode[] $VALUES = null;
    public static final ProtoAdapter<NotifyCode> ADAPTER = null;
    public static final NotifyCode UNRECOGNIZED = null;
    public static final NotifyCode kNotEnoughPerson = null;
    public static final NotifyCode kNotifyCodeOk = null;
    public static final NotifyCode kTimeout = null;
    private final int value;

    static {
        NotifyCode r0 = new NotifyCode("kNotifyCodeOk", 0, 0);
        kNotifyCodeOk = r0;
        NotifyCode r1 = new NotifyCode("kNotEnoughPerson", 1, 1);
        kNotEnoughPerson = r1;
        NotifyCode r3 = new NotifyCode("kTimeout", 2, 2);
        kTimeout = r3;
        NotifyCode r5 = new NotifyCode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new NotifyCode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyCode.class);
    }

    private NotifyCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyCode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kTimeout;
    L12:
        return kNotEnoughPerson;
    L14:
        return kNotifyCodeOk;
    }

    public static NotifyCode valueOf(String r1) {
        return (NotifyCode) Enum.valueOf(NotifyCode.class, r1);
    }

    public static NotifyCode[] values() {
        return (NotifyCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
