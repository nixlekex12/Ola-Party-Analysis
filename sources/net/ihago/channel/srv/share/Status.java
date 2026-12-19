package net.ihago.channel.srv.share;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Status extends Enum<Status> implements WireEnum {
    private static final /* synthetic */ Status[] $VALUES = null;
    public static final ProtoAdapter<Status> ADAPTER = null;
    public static final Status S_NONE = null;
    public static final Status S_NOT_IN_SHARE = null;
    public static final Status S_PAUSE = null;
    public static final Status S_SHARING = null;
    public static final Status UNRECOGNIZED = null;
    private final int value;

    static {
        Status r0 = new Status("S_NONE", 0, 0);
        S_NONE = r0;
        Status r1 = new Status("S_SHARING", 1, 1);
        S_SHARING = r1;
        Status r3 = new Status("S_PAUSE", 2, 2);
        S_PAUSE = r3;
        Status r5 = new Status("S_NOT_IN_SHARE", 3, 3);
        S_NOT_IN_SHARE = r5;
        Status r7 = new Status("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new Status[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(Status.class);
    }

    private Status(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Status fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return S_NOT_IN_SHARE;
    L14:
        return S_PAUSE;
    L16:
        return S_SHARING;
    L18:
        return S_NONE;
    }

    public static Status valueOf(String r1) {
        return (Status) Enum.valueOf(Status.class, r1);
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
