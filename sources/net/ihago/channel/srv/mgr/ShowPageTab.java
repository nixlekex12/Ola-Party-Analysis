package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ShowPageTab extends Enum<ShowPageTab> implements WireEnum {
    private static final /* synthetic */ ShowPageTab[] $VALUES = null;
    public static final ProtoAdapter<ShowPageTab> ADAPTER = null;
    public static final ShowPageTab SPT_3D_PARTY = null;
    public static final ShowPageTab SPT_LIVE = null;
    public static final ShowPageTab SPT_MULTI_VIDEO = null;
    public static final ShowPageTab SPT_NONE = null;
    public static final ShowPageTab SPT_PAID_SHOW = null;
    public static final ShowPageTab SPT_VOICE = null;
    public static final ShowPageTab UNRECOGNIZED = null;
    private final int value;

    static {
        ShowPageTab r0 = new ShowPageTab("SPT_NONE", 0, 0);
        SPT_NONE = r0;
        ShowPageTab r1 = new ShowPageTab("SPT_VOICE", 1, 1);
        SPT_VOICE = r1;
        ShowPageTab r3 = new ShowPageTab("SPT_3D_PARTY", 2, 2);
        SPT_3D_PARTY = r3;
        ShowPageTab r5 = new ShowPageTab("SPT_LIVE", 3, 3);
        SPT_LIVE = r5;
        ShowPageTab r7 = new ShowPageTab("SPT_MULTI_VIDEO", 4, 4);
        SPT_MULTI_VIDEO = r7;
        ShowPageTab r9 = new ShowPageTab("SPT_PAID_SHOW", 5, 5);
        SPT_PAID_SHOW = r9;
        ShowPageTab r11 = new ShowPageTab("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ShowPageTab[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ShowPageTab.class);
    }

    private ShowPageTab(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShowPageTab fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return SPT_PAID_SHOW;
    L18:
        return SPT_MULTI_VIDEO;
    L20:
        return SPT_LIVE;
    L22:
        return SPT_3D_PARTY;
    L24:
        return SPT_VOICE;
    L26:
        return SPT_NONE;
    }

    public static ShowPageTab valueOf(String r1) {
        return (ShowPageTab) Enum.valueOf(ShowPageTab.class, r1);
    }

    public static ShowPageTab[] values() {
        return (ShowPageTab[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
