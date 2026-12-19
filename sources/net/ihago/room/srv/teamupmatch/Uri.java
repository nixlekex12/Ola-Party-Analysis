package net.ihago.room.srv.teamupmatch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriDismiss = null;
    public static final Uri UriFinish = null;
    public static final Uri UriJoin = null;
    public static final Uri UriLeave = null;
    public static final Uri UriNone = null;
    public static final Uri UriSummon = null;
    public static final Uri UriUpdate = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriSummon", 1, 1);
        UriSummon = r1;
        Uri r3 = new Uri("UriDismiss", 2, 2);
        UriDismiss = r3;
        Uri r5 = new Uri("UriJoin", 3, 3);
        UriJoin = r5;
        Uri r7 = new Uri("UriLeave", 4, 4);
        UriLeave = r7;
        Uri r9 = new Uri("UriFinish", 5, 5);
        UriFinish = r9;
        Uri r11 = new Uri("UriUpdate", 6, 6);
        UriUpdate = r11;
        Uri r13 = new Uri("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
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
        return UriUpdate;
    L8:
        return UriFinish;
    L10:
        return UriLeave;
    L12:
        return UriJoin;
    L14:
        return UriDismiss;
    L16:
        return UriSummon;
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
