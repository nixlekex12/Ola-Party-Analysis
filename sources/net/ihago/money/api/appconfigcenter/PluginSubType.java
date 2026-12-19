package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PluginSubType extends Enum<PluginSubType> implements WireEnum {
    private static final /* synthetic */ PluginSubType[] $VALUES = null;
    public static final ProtoAdapter<PluginSubType> ADAPTER = null;
    public static final PluginSubType PluginSubTypeAudio = null;
    public static final PluginSubType PluginSubTypePaidForLive = null;
    public static final PluginSubType PluginSubTypeUnknown = null;
    public static final PluginSubType PluginSubTypeVideo = null;
    public static final PluginSubType UNRECOGNIZED = null;
    private final int value;

    static {
        PluginSubType r0 = new PluginSubType("PluginSubTypeUnknown", 0, 0);
        PluginSubTypeUnknown = r0;
        PluginSubType r1 = new PluginSubType("PluginSubTypeAudio", 1, 1);
        PluginSubTypeAudio = r1;
        PluginSubType r3 = new PluginSubType("PluginSubTypeVideo", 2, 2);
        PluginSubTypeVideo = r3;
        PluginSubType r5 = new PluginSubType("PluginSubTypePaidForLive", 3, 3);
        PluginSubTypePaidForLive = r5;
        PluginSubType r7 = new PluginSubType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new PluginSubType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(PluginSubType.class);
    }

    private PluginSubType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PluginSubType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return PluginSubTypePaidForLive;
    L14:
        return PluginSubTypeVideo;
    L16:
        return PluginSubTypeAudio;
    L18:
        return PluginSubTypeUnknown;
    }

    public static PluginSubType valueOf(String r1) {
        return (PluginSubType) Enum.valueOf(PluginSubType.class, r1);
    }

    public static PluginSubType[] values() {
        return (PluginSubType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
