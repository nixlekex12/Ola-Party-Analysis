package net.ihago.show.api.pk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MediaStatus extends Enum<MediaStatus> implements WireEnum {
    private static final /* synthetic */ MediaStatus[] $VALUES = null;
    public static final ProtoAdapter<MediaStatus> ADAPTER = null;
    public static final MediaStatus MS_All = null;
    public static final MediaStatus MS_Radio = null;
    public static final MediaStatus MS_Video = null;
    public static final MediaStatus UNRECOGNIZED = null;
    private final int value;

    static {
        MediaStatus r0 = new MediaStatus("MS_All", 0, 0);
        MS_All = r0;
        MediaStatus r1 = new MediaStatus("MS_Radio", 1, 1);
        MS_Radio = r1;
        MediaStatus r3 = new MediaStatus("MS_Video", 2, 2);
        MS_Video = r3;
        MediaStatus r5 = new MediaStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MediaStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MediaStatus.class);
    }

    private MediaStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MediaStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return MS_Video;
    L12:
        return MS_Radio;
    L14:
        return MS_All;
    }

    public static MediaStatus valueOf(String r1) {
        return (MediaStatus) Enum.valueOf(MediaStatus.class, r1);
    }

    public static MediaStatus[] values() {
        return (MediaStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
