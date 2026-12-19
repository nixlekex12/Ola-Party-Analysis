package ikxd.informAgainst;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum AgainstMediaType extends Enum<AgainstMediaType> implements WireEnum {
    private static final /* synthetic */ AgainstMediaType[] $VALUES = null;
    public static final ProtoAdapter<AgainstMediaType> ADAPTER = null;
    public static final AgainstMediaType AMT_AUDIO = null;
    public static final AgainstMediaType AMT_IMG = null;
    public static final AgainstMediaType AMT_LIVE = null;
    public static final AgainstMediaType AMT_NONE = null;
    public static final AgainstMediaType AMT_RICH_MEDIA = null;
    public static final AgainstMediaType AMT_TEXT = null;
    public static final AgainstMediaType AMT_VIDEO = null;
    public static final AgainstMediaType UNRECOGNIZED = null;
    private final int value;

    static {
        AgainstMediaType r0 = new AgainstMediaType("AMT_NONE", 0, 0);
        AMT_NONE = r0;
        AgainstMediaType r1 = new AgainstMediaType("AMT_TEXT", 1, 1);
        AMT_TEXT = r1;
        AgainstMediaType r3 = new AgainstMediaType("AMT_LIVE", 2, 2);
        AMT_LIVE = r3;
        AgainstMediaType r5 = new AgainstMediaType("AMT_IMG", 3, 3);
        AMT_IMG = r5;
        AgainstMediaType r7 = new AgainstMediaType("AMT_VIDEO", 4, 4);
        AMT_VIDEO = r7;
        AgainstMediaType r9 = new AgainstMediaType("AMT_AUDIO", 5, 5);
        AMT_AUDIO = r9;
        AgainstMediaType r11 = new AgainstMediaType("AMT_RICH_MEDIA", 6, 6);
        AMT_RICH_MEDIA = r11;
        AgainstMediaType r13 = new AgainstMediaType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new AgainstMediaType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(AgainstMediaType.class);
    }

    private AgainstMediaType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AgainstMediaType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return AMT_RICH_MEDIA;
    L8:
        return AMT_AUDIO;
    L10:
        return AMT_VIDEO;
    L12:
        return AMT_IMG;
    L14:
        return AMT_LIVE;
    L16:
        return AMT_TEXT;
    L18:
        return AMT_NONE;
    }

    public static AgainstMediaType valueOf(String r1) {
        return (AgainstMediaType) Enum.valueOf(AgainstMediaType.class, r1);
    }

    public static AgainstMediaType[] values() {
        return (AgainstMediaType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
