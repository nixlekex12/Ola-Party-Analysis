package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TranscodeMiddleground extends Enum<TranscodeMiddleground> implements WireEnum {
    private static final /* synthetic */ TranscodeMiddleground[] $VALUES = null;
    public static final ProtoAdapter<TranscodeMiddleground> ADAPTER = null;
    public static final TranscodeMiddleground TRANSCODE_MODE_0P = null;
    public static final TranscodeMiddleground TRANSCODE_MODE_360P = null;
    public static final TranscodeMiddleground TRANSCODE_MODE_544P = null;
    public static final TranscodeMiddleground TRANSCODE_MODE_720P = null;
    public static final TranscodeMiddleground UNRECOGNIZED = null;
    private final int value;

    static {
        TranscodeMiddleground r0 = new TranscodeMiddleground("TRANSCODE_MODE_0P", 0, 0);
        TRANSCODE_MODE_0P = r0;
        TranscodeMiddleground r1 = new TranscodeMiddleground("TRANSCODE_MODE_360P", 1, 3);
        TRANSCODE_MODE_360P = r1;
        TranscodeMiddleground r3 = new TranscodeMiddleground("TRANSCODE_MODE_544P", 2, 4);
        TRANSCODE_MODE_544P = r3;
        TranscodeMiddleground r6 = new TranscodeMiddleground("TRANSCODE_MODE_720P", 3, 5);
        TRANSCODE_MODE_720P = r6;
        TranscodeMiddleground r9 = new TranscodeMiddleground("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r9;
        $VALUES = new TranscodeMiddleground[]{r0, r1, r3, r6, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(TranscodeMiddleground.class);
    }

    private TranscodeMiddleground(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TranscodeMiddleground fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        if (r1 == 5) goto L12;
        return UNRECOGNIZED;
    L12:
        return TRANSCODE_MODE_720P;
    L14:
        return TRANSCODE_MODE_544P;
    L16:
        return TRANSCODE_MODE_360P;
    L18:
        return TRANSCODE_MODE_0P;
    }

    public static TranscodeMiddleground valueOf(String r1) {
        return (TranscodeMiddleground) Enum.valueOf(TranscodeMiddleground.class, r1);
    }

    public static TranscodeMiddleground[] values() {
        return (TranscodeMiddleground[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
