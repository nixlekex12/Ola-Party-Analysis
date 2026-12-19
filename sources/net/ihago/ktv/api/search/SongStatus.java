package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SongStatus extends Enum<SongStatus> implements WireEnum {
    private static final /* synthetic */ SongStatus[] $VALUES = null;
    public static final ProtoAdapter<SongStatus> ADAPTER = null;
    public static final SongStatus UNRECOGNIZED = null;
    public static final SongStatus kStatusDiscontinued = null;
    public static final SongStatus kStatusNormal = null;
    private final int value;

    static {
        SongStatus r0 = new SongStatus("kStatusNormal", 0, 0);
        kStatusNormal = r0;
        SongStatus r1 = new SongStatus("kStatusDiscontinued", 1, 1);
        kStatusDiscontinued = r1;
        SongStatus r3 = new SongStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new SongStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(SongStatus.class);
    }

    private SongStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SongStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kStatusDiscontinued;
    L10:
        return kStatusNormal;
    }

    public static SongStatus valueOf(String r1) {
        return (SongStatus) Enum.valueOf(SongStatus.class, r1);
    }

    public static SongStatus[] values() {
        return (SongStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
