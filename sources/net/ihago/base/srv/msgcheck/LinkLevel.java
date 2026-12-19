package net.ihago.base.srv.msgcheck;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum LinkLevel extends Enum<LinkLevel> implements WireEnum {
    private static final /* synthetic */ LinkLevel[] $VALUES = null;
    public static final ProtoAdapter<LinkLevel> ADAPTER = null;
    public static final LinkLevel LinkLevel_Safe = null;
    public static final LinkLevel LinkLevel_Unknown = null;
    public static final LinkLevel LinkLevel_Unsafe = null;
    public static final LinkLevel UNRECOGNIZED = null;
    private final int value;

    static {
        LinkLevel r0 = new LinkLevel("LinkLevel_Unknown", 0, 0);
        LinkLevel_Unknown = r0;
        LinkLevel r1 = new LinkLevel("LinkLevel_Safe", 1, 1);
        LinkLevel_Safe = r1;
        LinkLevel r3 = new LinkLevel("LinkLevel_Unsafe", 2, 2);
        LinkLevel_Unsafe = r3;
        LinkLevel r5 = new LinkLevel("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new LinkLevel[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(LinkLevel.class);
    }

    private LinkLevel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static LinkLevel fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return LinkLevel_Unsafe;
    L12:
        return LinkLevel_Safe;
    L14:
        return LinkLevel_Unknown;
    }

    public static LinkLevel valueOf(String r1) {
        return (LinkLevel) Enum.valueOf(LinkLevel.class, r1);
    }

    public static LinkLevel[] values() {
        return (LinkLevel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
