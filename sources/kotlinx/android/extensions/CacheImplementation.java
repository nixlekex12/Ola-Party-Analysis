package kotlinx.android.extensions;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final enum CacheImplementation extends Enum<CacheImplementation> {
    private static final /* synthetic */ CacheImplementation[] $VALUES = null;

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final CacheImplementation DEFAULT = null;
    public static final CacheImplementation HASH_MAP = null;
    public static final CacheImplementation NO_CACHE = null;
    public static final CacheImplementation SPARSE_ARRAY = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final /* synthetic */ CacheImplementation[] $values() {
        return new CacheImplementation[]{SPARSE_ARRAY, HASH_MAP, NO_CACHE};
    }

    static {
        SPARSE_ARRAY = new CacheImplementation("SPARSE_ARRAY", 0);
        CacheImplementation r0 = new CacheImplementation("HASH_MAP", 1);
        HASH_MAP = r0;
        NO_CACHE = new CacheImplementation("NO_CACHE", 2);
        $VALUES = $values();
        Companion = new a(null);
        DEFAULT = r0;
    }

    private CacheImplementation(String r1, int r2) {
        super(r1, r2);
    }

    public static final /* synthetic */ CacheImplementation access$getDEFAULT$cp() {
        return DEFAULT;
    }

    public static CacheImplementation valueOf(String r1) {
        return (CacheImplementation) Enum.valueOf(CacheImplementation.class, r1);
    }

    public static CacheImplementation[] values() {
        return (CacheImplementation[]) $VALUES.clone();
    }
}
