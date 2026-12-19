package net.ihago.channel.srv.edge;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriNone = null;
    public static final Uri UriSceneExpireRemindNotify = null;
    public static final Uri UriScreenCaptureLimitNotify = null;
    public static final Uri UriTeamUpMicQueueNotify = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriTeamUpMicQueueNotify", 1, 10);
        UriTeamUpMicQueueNotify = r1;
        Uri r3 = new Uri("UriSceneExpireRemindNotify", 2, 11);
        UriSceneExpireRemindNotify = r3;
        Uri r5 = new Uri("UriScreenCaptureLimitNotify", 3, 12);
        UriScreenCaptureLimitNotify = r5;
        Uri r7 = new Uri("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L13;
        switch(r0) {
            case 10: goto L11;
            case 11: goto L9;
            case 12: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return UriScreenCaptureLimitNotify;
    L9:
        return UriSceneExpireRemindNotify;
    L11:
        return UriTeamUpMicQueueNotify;
    L13:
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
