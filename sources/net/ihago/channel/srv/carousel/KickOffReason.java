package net.ihago.channel.srv.carousel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum KickOffReason extends Enum<KickOffReason> implements WireEnum {
    private static final /* synthetic */ KickOffReason[] $VALUES = null;
    public static final ProtoAdapter<KickOffReason> ADAPTER = null;
    public static final KickOffReason EKOR_AUTO_SHOW = null;
    public static final KickOffReason EKOR_NONE = null;
    public static final KickOffReason UNRECOGNIZED = null;
    private final int value;

    static {
        KickOffReason r0 = new KickOffReason("EKOR_NONE", 0, 0);
        EKOR_NONE = r0;
        KickOffReason r1 = new KickOffReason("EKOR_AUTO_SHOW", 1, 1);
        EKOR_AUTO_SHOW = r1;
        KickOffReason r3 = new KickOffReason("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new KickOffReason[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(KickOffReason.class);
    }

    private KickOffReason(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static KickOffReason fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return EKOR_AUTO_SHOW;
    L10:
        return EKOR_NONE;
    }

    public static KickOffReason valueOf(String r1) {
        return (KickOffReason) Enum.valueOf(KickOffReason.class, r1);
    }

    public static KickOffReason[] values() {
        return (KickOffReason[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
