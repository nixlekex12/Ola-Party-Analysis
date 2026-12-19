package net.ihago.channel.srv.follow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EFollowPath extends Enum<EFollowPath> implements WireEnum {
    private static final /* synthetic */ EFollowPath[] $VALUES = null;
    public static final ProtoAdapter<EFollowPath> ADAPTER = null;
    public static final EFollowPath PATH_NONE = null;
    public static final EFollowPath PATH_SHOW_CAROUSEL = null;
    public static final EFollowPath UNRECOGNIZED = null;
    private final int value;

    static {
        EFollowPath r0 = new EFollowPath("PATH_NONE", 0, 0);
        PATH_NONE = r0;
        EFollowPath r1 = new EFollowPath("PATH_SHOW_CAROUSEL", 1, 1);
        PATH_SHOW_CAROUSEL = r1;
        EFollowPath r3 = new EFollowPath("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EFollowPath[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EFollowPath.class);
    }

    private EFollowPath(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EFollowPath fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return PATH_SHOW_CAROUSEL;
    L10:
        return PATH_NONE;
    }

    public static EFollowPath valueOf(String r1) {
        return (EFollowPath) Enum.valueOf(EFollowPath.class, r1);
    }

    public static EFollowPath[] values() {
        return (EFollowPath[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
