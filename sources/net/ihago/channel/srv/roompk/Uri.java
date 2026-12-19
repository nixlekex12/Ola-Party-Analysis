package net.ihago.channel.srv.roompk;

import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriAccept = null;
    public static final Uri UriAcceptSurrender = null;
    public static final Uri UriCancelInvite = null;
    public static final Uri UriCatchUp = null;
    public static final Uri UriCatchUpAdjust = null;
    public static final Uri UriCatchUpFail = null;
    public static final Uri UriCatchUpSuccess = null;
    public static final Uri UriContriShort = null;
    public static final Uri UriFinish = null;
    public static final Uri UriInvite = null;
    public static final Uri UriInviteStatus = null;
    public static final Uri UriNone = null;
    public static final Uri UriPunish = null;
    public static final Uri UriReady = null;
    public static final Uri UriReject = null;
    public static final Uri UriRejectSurrender = null;
    public static final Uri UriResult = null;
    public static final Uri UriScore = null;
    public static final Uri UriStart = null;
    public static final Uri UriStateAdjust = null;
    public static final Uri UriSurrender = null;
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
        Uri r12 = new Uri("UriCatchUpAdjust", 5, 14);
        UriCatchUpAdjust = r12;
        Uri r15 = new Uri("UriInviteStatus", 6, 15);
        UriInviteStatus = r15;
        Uri r13 = new Uri("UriReady", 7, 29);
        UriReady = r13;
        Uri r4 = new Uri("UriStart", 8, 30);
        UriStart = r4;
        Uri r7 = new Uri("UriCatchUp", 9, 31);
        UriCatchUp = r7;
        Uri r10 = new Uri("UriCatchUpFail", 10, 32);
        UriCatchUpFail = r10;
        Uri r2 = new Uri("UriCatchUpSuccess", 11, 33);
        UriCatchUpSuccess = r2;
        Uri r5 = new Uri("UriResult", 12, 61);
        UriResult = r5;
        Uri r8 = new Uri("UriPunish", 13, 60);
        UriPunish = r8;
        Uri r11 = new Uri("UriFinish", 14, 62);
        UriFinish = r11;
        Uri r14 = new Uri("UriInvite", 15, 80);
        UriInvite = r14;
        Uri r16 = new Uri("UriCancelInvite", 16, 81);
        UriCancelInvite = r16;
        Uri r17 = new Uri("UriAccept", 17, 82);
        UriAccept = r17;
        Uri r18 = new Uri("UriReject", 18, 83);
        UriReject = r18;
        Uri r19 = new Uri("UriSurrender", 19, 100);
        UriSurrender = r19;
        Uri r20 = new Uri("UriAcceptSurrender", 20, 101);
        UriAcceptSurrender = r20;
        Uri r21 = new Uri("UriRejectSurrender", 21, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        UriRejectSurrender = r21;
        Uri r22 = new Uri("UNRECOGNIZED", 22, -1);
        UNRECOGNIZED = r22;
        $VALUES = new Uri[]{r0, r1, r3, r6, r9, r12, r15, r13, r4, r7, r10, r2, r5, r8, r11, r14, r16, r17, r18, r19, r20, r21, r22};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L53;
        switch(r0) {
            case 10: goto L51;
            case 11: goto L49;
            case 12: goto L47;
            case 13: goto L45;
            case 14: goto L43;
            case 15: goto L41;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 29: goto L39;
            case 30: goto L37;
            case 31: goto L35;
            case 32: goto L33;
            case 33: goto L31;
            default: goto L5;
        };
    L5:
        switch(r0) {
            case 60: goto L29;
            case 61: goto L27;
            case 62: goto L25;
            default: goto L6;
        };
    L6:
        switch(r0) {
            case 80: goto L23;
            case 81: goto L21;
            case 82: goto L19;
            case 83: goto L17;
            default: goto L7;
        };
    L7:
        switch(r0) {
            case 100: goto L15;
            case 101: goto L13;
            case 102: goto L11;
            default: goto L9;
        };
    L9:
        return UNRECOGNIZED;
    L11:
        return UriRejectSurrender;
    L13:
        return UriAcceptSurrender;
    L15:
        return UriSurrender;
    L17:
        return UriReject;
    L19:
        return UriAccept;
    L21:
        return UriCancelInvite;
    L23:
        return UriInvite;
    L25:
        return UriFinish;
    L27:
        return UriResult;
    L29:
        return UriPunish;
    L31:
        return UriCatchUpSuccess;
    L33:
        return UriCatchUpFail;
    L35:
        return UriCatchUp;
    L37:
        return UriStart;
    L39:
        return UriReady;
    L41:
        return UriInviteStatus;
    L43:
        return UriCatchUpAdjust;
    L45:
        return UriStateAdjust;
    L47:
        return UriContriShort;
    L49:
        return UriScore;
    L51:
        return UriTeams;
    L53:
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
