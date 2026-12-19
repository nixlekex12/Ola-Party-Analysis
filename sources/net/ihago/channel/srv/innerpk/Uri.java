package net.ihago.channel.srv.innerpk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriContriShort = null;
    public static final Uri UriFinish = null;
    public static final Uri UriNone = null;
    public static final Uri UriPunish = null;
    public static final Uri UriReady = null;
    public static final Uri UriResult = null;
    public static final Uri UriScore = null;
    public static final Uri UriStart = null;
    public static final Uri UriStateAdjust = null;
    public static final Uri UriTeams = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriTeams", 1, 10);
        UriTeams = r1;
        Uri r3 = new Uri("UriScore", 2, 11);
        UriScore = r3;
        Uri r6 = new Uri("UriContriShort", 3, 12);
        UriContriShort = r6;
        Uri r9 = new Uri("UriStateAdjust", 4, 13);
        UriStateAdjust = r9;
        Uri r11 = new Uri("UriReady", 5, 20);
        UriReady = r11;
        Uri r13 = new Uri("UriStart", 6, 21);
        UriStart = r13;
        Uri r12 = new Uri("UriResult", 7, 22);
        UriResult = r12;
        Uri r10 = new Uri("UriPunish", 8, 23);
        UriPunish = r10;
        Uri r7 = new Uri("UriFinish", 9, 24);
        UriFinish = r7;
        Uri r4 = new Uri("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r4;
        $VALUES = new Uri[]{r0, r1, r3, r6, r9, r11, r13, r12, r10, r7, r4};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L26;
        switch(r0) {
            case 10: goto L24;
            case 11: goto L22;
            case 12: goto L20;
            case 13: goto L18;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 20: goto L16;
            case 21: goto L14;
            case 22: goto L12;
            case 23: goto L10;
            case 24: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return UriFinish;
    L10:
        return UriPunish;
    L12:
        return UriResult;
    L14:
        return UriStart;
    L16:
        return UriReady;
    L18:
        return UriStateAdjust;
    L20:
        return UriContriShort;
    L22:
        return UriScore;
    L24:
        return UriTeams;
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
