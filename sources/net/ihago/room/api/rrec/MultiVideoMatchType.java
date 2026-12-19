package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MultiVideoMatchType extends Enum<MultiVideoMatchType> implements WireEnum {
    private static final /* synthetic */ MultiVideoMatchType[] $VALUES = null;
    public static final ProtoAdapter<MultiVideoMatchType> ADAPTER = null;
    public static final MultiVideoMatchType MULTI_VIDEO_MATCH_GIRLS = null;
    public static final MultiVideoMatchType MULTI_VIDEO_MATCH_HOT = null;
    public static final MultiVideoMatchType MULTI_VIDEO_MATCH_NEARBY = null;
    public static final MultiVideoMatchType MULTI_VIDEO_MATCH_UNSPECIFIED = null;
    public static final MultiVideoMatchType UNRECOGNIZED = null;
    private final int value;

    static {
        MultiVideoMatchType r0 = new MultiVideoMatchType("MULTI_VIDEO_MATCH_UNSPECIFIED", 0, 0);
        MULTI_VIDEO_MATCH_UNSPECIFIED = r0;
        MultiVideoMatchType r1 = new MultiVideoMatchType("MULTI_VIDEO_MATCH_HOT", 1, 1);
        MULTI_VIDEO_MATCH_HOT = r1;
        MultiVideoMatchType r3 = new MultiVideoMatchType("MULTI_VIDEO_MATCH_GIRLS", 2, 2);
        MULTI_VIDEO_MATCH_GIRLS = r3;
        MultiVideoMatchType r5 = new MultiVideoMatchType("MULTI_VIDEO_MATCH_NEARBY", 3, 3);
        MULTI_VIDEO_MATCH_NEARBY = r5;
        MultiVideoMatchType r7 = new MultiVideoMatchType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new MultiVideoMatchType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(MultiVideoMatchType.class);
    }

    private MultiVideoMatchType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MultiVideoMatchType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return MULTI_VIDEO_MATCH_NEARBY;
    L14:
        return MULTI_VIDEO_MATCH_GIRLS;
    L16:
        return MULTI_VIDEO_MATCH_HOT;
    L18:
        return MULTI_VIDEO_MATCH_UNSPECIFIED;
    }

    public static MultiVideoMatchType valueOf(String r1) {
        return (MultiVideoMatchType) Enum.valueOf(MultiVideoMatchType.class, r1);
    }

    public static MultiVideoMatchType[] values() {
        return (MultiVideoMatchType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
