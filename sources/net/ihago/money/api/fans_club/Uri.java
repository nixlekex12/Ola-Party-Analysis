package net.ihago.money.api.fans_club;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriChannelInvitation = null;
    public static final Uri UriCommonFloatingMsg = null;
    public static final Uri UriCommonFullFloatingMsg = null;
    public static final Uri UriFansClubCreate = null;
    public static final Uri UriFansClubInvitationFloatingMsg = null;
    public static final Uri UriFansClubJoin = null;
    public static final Uri UriFansClubQuit = null;
    public static final Uri UriLevelUp = null;
    public static final Uri UriNone = null;
    public static final Uri UriStarLevelUp = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriFansClubJoin", 1, 1);
        UriFansClubJoin = r1;
        Uri r3 = new Uri("UriFansClubQuit", 2, 2);
        UriFansClubQuit = r3;
        Uri r5 = new Uri("UriChannelInvitation", 3, 3);
        UriChannelInvitation = r5;
        Uri r7 = new Uri("UriLevelUp", 4, 4);
        UriLevelUp = r7;
        Uri r9 = new Uri("UriFansClubCreate", 5, 5);
        UriFansClubCreate = r9;
        Uri r11 = new Uri("UriCommonFloatingMsg", 6, 6);
        UriCommonFloatingMsg = r11;
        Uri r13 = new Uri("UriCommonFullFloatingMsg", 7, 7);
        UriCommonFullFloatingMsg = r13;
        Uri r15 = new Uri("UriFansClubInvitationFloatingMsg", 8, 8);
        UriFansClubInvitationFloatingMsg = r15;
        Uri r14 = new Uri("UriStarLevelUp", 9, 9);
        UriStarLevelUp = r14;
        Uri r12 = new Uri("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r12;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        switch(r0) {
            case 0: goto L24;
            case 1: goto L22;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L16;
            case 5: goto L14;
            case 6: goto L12;
            case 7: goto L10;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return UriStarLevelUp;
    L8:
        return UriFansClubInvitationFloatingMsg;
    L10:
        return UriCommonFullFloatingMsg;
    L12:
        return UriCommonFloatingMsg;
    L14:
        return UriFansClubCreate;
    L16:
        return UriLevelUp;
    L18:
        return UriChannelInvitation;
    L20:
        return UriFansClubQuit;
    L22:
        return UriFansClubJoin;
    L24:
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
