package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum LoadPluginReason extends Enum<LoadPluginReason> implements WireEnum {
    private static final /* synthetic */ LoadPluginReason[] $VALUES = null;
    public static final ProtoAdapter<LoadPluginReason> ADAPTER = null;
    public static final LoadPluginReason LPR_GID_EXPIRE = null;
    public static final LoadPluginReason LPR_NONE = null;
    public static final LoadPluginReason UNRECOGNIZED = null;
    private final int value;

    static {
        LoadPluginReason r0 = new LoadPluginReason("LPR_NONE", 0, 0);
        LPR_NONE = r0;
        LoadPluginReason r1 = new LoadPluginReason("LPR_GID_EXPIRE", 1, 1);
        LPR_GID_EXPIRE = r1;
        LoadPluginReason r3 = new LoadPluginReason("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new LoadPluginReason[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(LoadPluginReason.class);
    }

    private LoadPluginReason(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static LoadPluginReason fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return LPR_GID_EXPIRE;
    L10:
        return LPR_NONE;
    }

    public static LoadPluginReason valueOf(String r1) {
        return (LoadPluginReason) Enum.valueOf(LoadPluginReason.class, r1);
    }

    public static LoadPluginReason[] values() {
        return (LoadPluginReason[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
