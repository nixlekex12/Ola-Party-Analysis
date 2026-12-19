package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum YoutuShareType extends Enum<YoutuShareType> implements WireEnum {
    private static final /* synthetic */ YoutuShareType[] $VALUES = null;
    public static final ProtoAdapter<YoutuShareType> ADAPTER = null;
    public static final YoutuShareType Image = null;
    public static final YoutuShareType UNRECOGNIZED = null;
    public static final YoutuShareType Video = null;
    private final int value;

    static {
        YoutuShareType r0 = new YoutuShareType("Video", 0, 0);
        Video = r0;
        YoutuShareType r1 = new YoutuShareType("Image", 1, 1);
        Image = r1;
        YoutuShareType r3 = new YoutuShareType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new YoutuShareType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(YoutuShareType.class);
    }

    private YoutuShareType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static YoutuShareType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Image;
    L10:
        return Video;
    }

    public static YoutuShareType valueOf(String r1) {
        return (YoutuShareType) Enum.valueOf(YoutuShareType.class, r1);
    }

    public static YoutuShareType[] values() {
        return (YoutuShareType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
