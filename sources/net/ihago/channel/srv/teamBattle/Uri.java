package net.ihago.channel.srv.teamBattle;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriExitResultPageNotify = null;
    public static final Uri UriGameMatchNotify = null;
    public static final Uri UriLabelTipsNotify = null;
    public static final Uri UriNone = null;
    public static final Uri UriTeamListUpdateNotify = null;
    public static final Uri UriTeamNumNotify = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriGameMatchNotify", 1, 1);
        UriGameMatchNotify = r1;
        Uri r3 = new Uri("UriLabelTipsNotify", 2, 2);
        UriLabelTipsNotify = r3;
        Uri r5 = new Uri("UriTeamListUpdateNotify", 3, 3);
        UriTeamListUpdateNotify = r5;
        Uri r7 = new Uri("UriTeamNumNotify", 4, 4);
        UriTeamNumNotify = r7;
        Uri r9 = new Uri("UriExitResultPageNotify", 5, 5);
        UriExitResultPageNotify = r9;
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
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return UriExitResultPageNotify;
    L18:
        return UriTeamNumNotify;
    L20:
        return UriTeamListUpdateNotify;
    L22:
        return UriLabelTipsNotify;
    L24:
        return UriGameMatchNotify;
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
