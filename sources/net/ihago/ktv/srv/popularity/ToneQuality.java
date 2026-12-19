package net.ihago.ktv.srv.popularity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ToneQuality extends Enum<ToneQuality> implements WireEnum {
    private static final /* synthetic */ ToneQuality[] $VALUES = null;
    public static final ProtoAdapter<ToneQuality> ADAPTER = null;
    public static final ToneQuality TONE_QUALITY_HQ = null;
    public static final ToneQuality TONE_QUALITY_NONE = null;
    public static final ToneQuality TONE_QUALITY_NORMAL = null;
    public static final ToneQuality TONE_QUALITY_SQ = null;
    public static final ToneQuality UNRECOGNIZED = null;
    private final int value;

    static {
        ToneQuality r0 = new ToneQuality("TONE_QUALITY_NONE", 0, 0);
        TONE_QUALITY_NONE = r0;
        ToneQuality r1 = new ToneQuality("TONE_QUALITY_NORMAL", 1, 1);
        TONE_QUALITY_NORMAL = r1;
        ToneQuality r3 = new ToneQuality("TONE_QUALITY_HQ", 2, 2);
        TONE_QUALITY_HQ = r3;
        ToneQuality r5 = new ToneQuality("TONE_QUALITY_SQ", 3, 3);
        TONE_QUALITY_SQ = r5;
        ToneQuality r7 = new ToneQuality("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ToneQuality[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ToneQuality.class);
    }

    private ToneQuality(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ToneQuality fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return TONE_QUALITY_SQ;
    L14:
        return TONE_QUALITY_HQ;
    L16:
        return TONE_QUALITY_NORMAL;
    L18:
        return TONE_QUALITY_NONE;
    }

    public static ToneQuality valueOf(String r1) {
        return (ToneQuality) Enum.valueOf(ToneQuality.class, r1);
    }

    public static ToneQuality[] values() {
        return (ToneQuality[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
