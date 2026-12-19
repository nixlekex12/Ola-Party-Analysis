package net.ihago.im.srv.emoji;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Source extends Enum<Source> implements WireEnum {
    private static final /* synthetic */ Source[] $VALUES = null;
    public static final ProtoAdapter<Source> ADAPTER = null;
    public static final Source SOURCE_NONE = null;
    public static final Source S_ALBUM = null;
    public static final Source S_IM_MSG = null;
    public static final Source S_TENOR = null;
    public static final Source UNRECOGNIZED = null;
    private final int value;

    static {
        Source r0 = new Source("SOURCE_NONE", 0, 0);
        SOURCE_NONE = r0;
        Source r1 = new Source("S_ALBUM", 1, 1);
        S_ALBUM = r1;
        Source r3 = new Source("S_TENOR", 2, 2);
        S_TENOR = r3;
        Source r5 = new Source("S_IM_MSG", 3, 3);
        S_IM_MSG = r5;
        Source r7 = new Source("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new Source[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(Source.class);
    }

    private Source(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Source fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return S_IM_MSG;
    L14:
        return S_TENOR;
    L16:
        return S_ALBUM;
    L18:
        return SOURCE_NONE;
    }

    public static Source valueOf(String r1) {
        return (Source) Enum.valueOf(Source.class, r1);
    }

    public static Source[] values() {
        return (Source[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
