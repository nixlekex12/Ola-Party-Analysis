package net.ihago.room.srv.micup;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriActivityTaskFinish = null;
    public static final Uri kUriChooseSongLib = null;
    public static final Uri kUriDetermination = null;
    public static final Uri kUriGetTheChance = null;
    public static final Uri kUriNextRound = null;
    public static final Uri kUriNone = null;
    public static final Uri kUriRevival = null;
    public static final Uri kUriWaitDetermine = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNone", 0, 0);
        kUriNone = r0;
        Uri r1 = new Uri("kUriNextRound", 1, AdError.MEDIATION_ERROR_CODE);
        kUriNextRound = r1;
        Uri r3 = new Uri("kUriGetTheChance", 2, 3002);
        kUriGetTheChance = r3;
        Uri r5 = new Uri("kUriDetermination", 3, 3003);
        kUriDetermination = r5;
        Uri r7 = new Uri("kUriWaitDetermine", 4, 3004);
        kUriWaitDetermine = r7;
        Uri r9 = new Uri("kUriRevival", 5, 3005);
        kUriRevival = r9;
        Uri r11 = new Uri("kUriActivityTaskFinish", 6, 3006);
        kUriActivityTaskFinish = r11;
        Uri r13 = new Uri("kUriChooseSongLib", 7, 3007);
        kUriChooseSongLib = r13;
        Uri r12 = new Uri("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r12;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L21;
        switch(r0) {
            case 3001: goto L19;
            case 3002: goto L17;
            case 3003: goto L15;
            case 3004: goto L13;
            case 3005: goto L11;
            case 3006: goto L9;
            case 3007: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kUriChooseSongLib;
    L9:
        return kUriActivityTaskFinish;
    L11:
        return kUriRevival;
    L13:
        return kUriWaitDetermine;
    L15:
        return kUriDetermination;
    L17:
        return kUriGetTheChance;
    L19:
        return kUriNextRound;
    L21:
        return kUriNone;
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
