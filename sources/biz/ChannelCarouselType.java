package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelCarouselType extends Enum<ChannelCarouselType> implements WireEnum {
    private static final /* synthetic */ ChannelCarouselType[] $VALUES = null;
    public static final ProtoAdapter<ChannelCarouselType> ADAPTER = null;
    public static final ChannelCarouselType CCT_NONE = null;
    public static final ChannelCarouselType CCT_OFFICIAL = null;
    public static final ChannelCarouselType CCT_UNION = null;
    public static final ChannelCarouselType UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelCarouselType r0 = new ChannelCarouselType("CCT_NONE", 0, 0);
        CCT_NONE = r0;
        ChannelCarouselType r1 = new ChannelCarouselType("CCT_OFFICIAL", 1, 1);
        CCT_OFFICIAL = r1;
        ChannelCarouselType r3 = new ChannelCarouselType("CCT_UNION", 2, 2);
        CCT_UNION = r3;
        ChannelCarouselType r5 = new ChannelCarouselType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ChannelCarouselType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelCarouselType.class);
    }

    private ChannelCarouselType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelCarouselType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CCT_UNION;
    L12:
        return CCT_OFFICIAL;
    L14:
        return CCT_NONE;
    }

    public static ChannelCarouselType valueOf(String r1) {
        return (ChannelCarouselType) Enum.valueOf(ChannelCarouselType.class, r1);
    }

    public static ChannelCarouselType[] values() {
        return (ChannelCarouselType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
