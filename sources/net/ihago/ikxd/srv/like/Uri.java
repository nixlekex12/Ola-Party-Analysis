package net.ihago.ikxd.srv.like;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriGetLikeNumReq = null;
    public static final Uri kUriGetLikeNumRes = null;
    public static final Uri kUriIncrLikeNumReq = null;
    public static final Uri kUriIncrLikeNumRes = null;
    public static final Uri kUriInvalidProtocol = null;
    public static final Uri kUriLikeOneReq = null;
    public static final Uri kUriLikeOneRes = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriInvalidProtocol", 0, 0);
        kUriInvalidProtocol = r0;
        Uri r1 = new Uri("kUriGetLikeNumReq", 1, 1);
        kUriGetLikeNumReq = r1;
        Uri r3 = new Uri("kUriGetLikeNumRes", 2, 2);
        kUriGetLikeNumRes = r3;
        Uri r5 = new Uri("kUriLikeOneReq", 3, 3);
        kUriLikeOneReq = r5;
        Uri r7 = new Uri("kUriLikeOneRes", 4, 4);
        kUriLikeOneRes = r7;
        Uri r9 = new Uri("kUriIncrLikeNumReq", 5, 5);
        kUriIncrLikeNumReq = r9;
        Uri r11 = new Uri("kUriIncrLikeNumRes", 6, 6);
        kUriIncrLikeNumRes = r11;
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
        return kUriIncrLikeNumRes;
    L8:
        return kUriIncrLikeNumReq;
    L10:
        return kUriLikeOneRes;
    L12:
        return kUriLikeOneReq;
    L14:
        return kUriGetLikeNumRes;
    L16:
        return kUriGetLikeNumReq;
    L18:
        return kUriInvalidProtocol;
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
