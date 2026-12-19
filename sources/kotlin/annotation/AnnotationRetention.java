package kotlin.annotation;

/* JADX INFO: loaded from: classes10.dex */
public final enum AnnotationRetention extends Enum<AnnotationRetention> {
    private static final /* synthetic */ AnnotationRetention[] $VALUES = null;
    public static final AnnotationRetention BINARY = null;
    public static final AnnotationRetention RUNTIME = null;
    public static final AnnotationRetention SOURCE = null;

    private static final /* synthetic */ AnnotationRetention[] $values() {
        return new AnnotationRetention[]{SOURCE, BINARY, RUNTIME};
    }

    static {
        SOURCE = new AnnotationRetention("SOURCE", 0);
        BINARY = new AnnotationRetention("BINARY", 1);
        RUNTIME = new AnnotationRetention("RUNTIME", 2);
        $VALUES = $values();
    }

    private AnnotationRetention(String r1, int r2) {
        super(r1, r2);
    }

    public static AnnotationRetention valueOf(String r1) {
        return (AnnotationRetention) Enum.valueOf(AnnotationRetention.class, r1);
    }

    public static AnnotationRetention[] values() {
        return (AnnotationRetention[]) $VALUES.clone();
    }
}
