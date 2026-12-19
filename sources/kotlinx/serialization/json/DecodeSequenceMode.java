package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlinx.serialization.ExperimentalSerializationApi;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public final enum DecodeSequenceMode extends Enum<DecodeSequenceMode> {
    private static final /* synthetic */ DecodeSequenceMode[] $VALUES = null;
    public static final DecodeSequenceMode ARRAY_WRAPPED = null;
    public static final DecodeSequenceMode AUTO_DETECT = null;
    public static final DecodeSequenceMode WHITESPACE_SEPARATED = null;

    private static final /* synthetic */ DecodeSequenceMode[] $values() {
        return new DecodeSequenceMode[]{WHITESPACE_SEPARATED, ARRAY_WRAPPED, AUTO_DETECT};
    }

    static {
        WHITESPACE_SEPARATED = new DecodeSequenceMode("WHITESPACE_SEPARATED", 0);
        ARRAY_WRAPPED = new DecodeSequenceMode("ARRAY_WRAPPED", 1);
        AUTO_DETECT = new DecodeSequenceMode("AUTO_DETECT", 2);
        $VALUES = $values();
    }

    private DecodeSequenceMode(String r1, int r2) {
        super(r1, r2);
    }

    public static DecodeSequenceMode valueOf(String r1) {
        return (DecodeSequenceMode) Enum.valueOf(DecodeSequenceMode.class, r1);
    }

    public static DecodeSequenceMode[] values() {
        return (DecodeSequenceMode[]) $VALUES.clone();
    }
}
