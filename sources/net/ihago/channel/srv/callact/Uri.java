package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriActBook = null;
    public static final Uri UriActCancel = null;
    public static final Uri UriActCreate = null;
    public static final Uri UriActEnd = null;
    public static final Uri UriActPrepare = null;
    public static final Uri UriActStart = null;
    public static final Uri UriAwardSettle = null;
    public static final Uri UriFeedback = null;
    public static final Uri UriNone = null;
    public static final Uri UriSensitive = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriActCreate", 1, 1);
        UriActCreate = r1;
        Uri r3 = new Uri("UriActCancel", 2, 2);
        UriActCancel = r3;
        Uri r5 = new Uri("UriActStart", 3, 3);
        UriActStart = r5;
        Uri r7 = new Uri("UriActEnd", 4, 4);
        UriActEnd = r7;
        Uri r9 = new Uri("UriActPrepare", 5, 5);
        UriActPrepare = r9;
        Uri r11 = new Uri("UriSensitive", 6, 6);
        UriSensitive = r11;
        Uri r13 = new Uri("UriActBook", 7, 7);
        UriActBook = r13;
        Uri r15 = new Uri("UriFeedback", 8, 8);
        UriFeedback = r15;
        Uri r14 = new Uri("UriAwardSettle", 9, 9);
        UriAwardSettle = r14;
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
        return UriAwardSettle;
    L8:
        return UriFeedback;
    L10:
        return UriActBook;
    L12:
        return UriSensitive;
    L14:
        return UriActPrepare;
    L16:
        return UriActEnd;
    L18:
        return UriActStart;
    L20:
        return UriActCancel;
    L22:
        return UriActCreate;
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
