package ikxd.informAgainst;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum AgainstSource extends Enum<AgainstSource> implements WireEnum {
    private static final /* synthetic */ AgainstSource[] $VALUES = null;
    public static final ProtoAdapter<AgainstSource> ADAPTER = null;
    public static final AgainstSource AS_AUDIO_ROOM = null;
    public static final AgainstSource AS_BBS = null;
    public static final AgainstSource AS_GROUP_ROOM = null;
    public static final AgainstSource AS_IM = null;
    public static final AgainstSource AS_LIVE_ROOM = null;
    public static final AgainstSource AS_MULTI_VIDEO_ROOM = null;
    public static final AgainstSource AS_NONE = null;
    public static final AgainstSource AS_USER_INFO = null;
    public static final AgainstSource UNRECOGNIZED = null;
    private final int value;

    static {
        AgainstSource r0 = new AgainstSource("AS_NONE", 0, 0);
        AS_NONE = r0;
        AgainstSource r1 = new AgainstSource("AS_AUDIO_ROOM", 1, 1);
        AS_AUDIO_ROOM = r1;
        AgainstSource r3 = new AgainstSource("AS_LIVE_ROOM", 2, 2);
        AS_LIVE_ROOM = r3;
        AgainstSource r5 = new AgainstSource("AS_GROUP_ROOM", 3, 3);
        AS_GROUP_ROOM = r5;
        AgainstSource r7 = new AgainstSource("AS_MULTI_VIDEO_ROOM", 4, 4);
        AS_MULTI_VIDEO_ROOM = r7;
        AgainstSource r9 = new AgainstSource("AS_IM", 5, 5);
        AS_IM = r9;
        AgainstSource r11 = new AgainstSource("AS_USER_INFO", 6, 6);
        AS_USER_INFO = r11;
        AgainstSource r13 = new AgainstSource("AS_BBS", 7, 7);
        AS_BBS = r13;
        AgainstSource r15 = new AgainstSource("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new AgainstSource[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(AgainstSource.class);
    }

    private AgainstSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AgainstSource fromValue(int r0) {
        switch(r0) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return AS_BBS;
    L8:
        return AS_USER_INFO;
    L10:
        return AS_IM;
    L12:
        return AS_MULTI_VIDEO_ROOM;
    L14:
        return AS_GROUP_ROOM;
    L16:
        return AS_LIVE_ROOM;
    L18:
        return AS_AUDIO_ROOM;
    L20:
        return AS_NONE;
    }

    public static AgainstSource valueOf(String r1) {
        return (AgainstSource) Enum.valueOf(AgainstSource.class, r1);
    }

    public static AgainstSource[] values() {
        return (AgainstSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
