package net.ihago.act.api.luckygift;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriNone = null;
    public static final Uri UriPropLevelNotify = null;
    public static final Uri UriRoomNotify = null;
    public static final Uri UriWinToastNotify = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriWinToastNotify", 1, 1);
        UriWinToastNotify = r1;
        Uri r3 = new Uri("UriRoomNotify", 2, 2);
        UriRoomNotify = r3;
        Uri r5 = new Uri("UriPropLevelNotify", 3, 3);
        UriPropLevelNotify = r5;
        Uri r7 = new Uri("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return UriPropLevelNotify;
    L14:
        return UriRoomNotify;
    L16:
        return UriWinToastNotify;
    L18:
        return UriNone;
    }

    public static Uri valueOf(String r1) {
        return (Uri) Enum.valueOf(Uri.class, r1);
    }

    public static Uri[] values() {
        return (Uri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
