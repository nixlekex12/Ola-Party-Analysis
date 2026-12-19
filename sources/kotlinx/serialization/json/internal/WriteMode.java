package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum WriteMode extends Enum<WriteMode> {
    private static final /* synthetic */ WriteMode[] $VALUES = null;
    public static final WriteMode LIST = null;
    public static final WriteMode MAP = null;
    public static final WriteMode OBJ = null;
    public static final WriteMode POLY_OBJ = null;

    @JvmField
    public final char begin;

    @JvmField
    public final char end;

    private static final /* synthetic */ WriteMode[] $values() {
        return new WriteMode[]{OBJ, LIST, MAP, POLY_OBJ};
    }

    static {
        OBJ = new WriteMode("OBJ", 0, '{', '}');
        LIST = new WriteMode("LIST", 1, '[', ']');
        MAP = new WriteMode("MAP", 2, '{', '}');
        POLY_OBJ = new WriteMode("POLY_OBJ", 3, '[', ']');
        $VALUES = $values();
    }

    private WriteMode(String r1, int r2, char r3, char r4) {
        super(r1, r2);
        this.begin = r3;
        this.end = r4;
    }

    public static WriteMode valueOf(String r1) {
        return (WriteMode) Enum.valueOf(WriteMode.class, r1);
    }

    public static WriteMode[] values() {
        return (WriteMode[]) $VALUES.clone();
    }
}
