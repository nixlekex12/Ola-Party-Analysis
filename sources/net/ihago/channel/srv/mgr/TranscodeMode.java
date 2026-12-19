package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TranscodeMode extends Enum<TranscodeMode> implements WireEnum {
    private static final /* synthetic */ TranscodeMode[] $VALUES = null;
    public static final ProtoAdapter<TranscodeMode> ADAPTER = null;
    public static final TranscodeMode TRANSCODE_MODE_HD = null;
    public static final TranscodeMode TRANSCODE_MODE_LD = null;
    public static final TranscodeMode TRANSCODE_MODE_SD = null;
    public static final TranscodeMode UNRECOGNIZED = null;
    private final int value;

    static {
        TranscodeMode r0 = new TranscodeMode("TRANSCODE_MODE_LD", 0, 0);
        TRANSCODE_MODE_LD = r0;
        TranscodeMode r1 = new TranscodeMode("TRANSCODE_MODE_SD", 1, 1);
        TRANSCODE_MODE_SD = r1;
        TranscodeMode r3 = new TranscodeMode("TRANSCODE_MODE_HD", 2, 2);
        TRANSCODE_MODE_HD = r3;
        TranscodeMode r5 = new TranscodeMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TranscodeMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TranscodeMode.class);
    }

    private TranscodeMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TranscodeMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return TRANSCODE_MODE_HD;
    L12:
        return TRANSCODE_MODE_SD;
    L14:
        return TRANSCODE_MODE_LD;
    }

    public static TranscodeMode valueOf(String r1) {
        return (TranscodeMode) Enum.valueOf(TranscodeMode.class, r1);
    }

    public static TranscodeMode[] values() {
        return (TranscodeMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
