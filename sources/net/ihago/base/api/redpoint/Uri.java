package net.ihago.base.api.redpoint;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriBBSNewPost = null;
    public static final Uri UriBBSNewReply = null;
    public static final Uri UriBBSPostDelete = null;
    public static final Uri UriBBSReplyDelete = null;
    public static final Uri UriNone = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriBBSNewPost", 1, 1);
        UriBBSNewPost = r1;
        Uri r3 = new Uri("UriBBSNewReply", 2, 2);
        UriBBSNewReply = r3;
        Uri r5 = new Uri("UriBBSPostDelete", 3, 3);
        UriBBSPostDelete = r5;
        Uri r7 = new Uri("UriBBSReplyDelete", 4, 4);
        UriBBSReplyDelete = r7;
        Uri r9 = new Uri("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return UriBBSReplyDelete;
    L16:
        return UriBBSPostDelete;
    L18:
        return UriBBSNewReply;
    L20:
        return UriBBSNewPost;
    L22:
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
