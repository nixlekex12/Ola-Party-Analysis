package net.ihago.room.srv.follow;

import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriChannelOnPlayNotify = null;
    public static final Uri UriFollowNewPostNotify = null;
    public static final Uri UriFollowNewTagPostNotify = null;
    public static final Uri UriFollowNotify = null;
    public static final Uri UriInnerFollowNotify = null;
    public static final Uri UriNone = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriFollowNotify", 1, 100);
        UriFollowNotify = r1;
        Uri r3 = new Uri("UriFollowNewPostNotify", 2, 101);
        UriFollowNewPostNotify = r3;
        Uri r5 = new Uri("UriInnerFollowNotify", 3, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        UriInnerFollowNotify = r5;
        Uri r7 = new Uri("UriFollowNewTagPostNotify", 4, 103);
        UriFollowNewTagPostNotify = r7;
        Uri r9 = new Uri("UriChannelOnPlayNotify", 5, LocationRequest.PRIORITY_LOW_POWER);
        UriChannelOnPlayNotify = r9;
        Uri r11 = new Uri("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L17;
        switch(r0) {
            case 100: goto L15;
            case 101: goto L13;
            case 102: goto L11;
            case 103: goto L9;
            case 104: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return UriChannelOnPlayNotify;
    L9:
        return UriFollowNewTagPostNotify;
    L11:
        return UriInnerFollowNotify;
    L13:
        return UriFollowNewPostNotify;
    L15:
        return UriFollowNotify;
    L17:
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
