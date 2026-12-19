package net.ihago.room.api.bigemoji;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriBCInfo = null;
    public static final Uri UriEmojiChangeNotify = null;
    public static final Uri UriGotEmojiPopNotify = null;
    public static final Uri UriNone = null;
    public static final Uri UriRouletteNotify = null;
    public static final Uri UriRoundPannelNotify = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriBCInfo", 1, 1);
        UriBCInfo = r1;
        Uri r3 = new Uri("UriRouletteNotify", 2, 12);
        UriRouletteNotify = r3;
        Uri r5 = new Uri("UriRoundPannelNotify", 3, 13);
        UriRoundPannelNotify = r5;
        Uri r7 = new Uri("UriEmojiChangeNotify", 4, 20);
        UriEmojiChangeNotify = r7;
        Uri r9 = new Uri("UriGotEmojiPopNotify", 5, 21);
        UriGotEmojiPopNotify = r9;
        Uri r11 = new Uri("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 12) goto L22;
        if (r1 == 13) goto L20;
        if (r1 == 20) goto L18;
        if (r1 == 21) goto L16;
        return UNRECOGNIZED;
    L16:
        return UriGotEmojiPopNotify;
    L18:
        return UriEmojiChangeNotify;
    L20:
        return UriRoundPannelNotify;
    L22:
        return UriRouletteNotify;
    L24:
        return UriBCInfo;
    L26:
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
