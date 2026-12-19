package kotlin.reflect;

/* JADX INFO: loaded from: classes10.dex */
public interface KParameter extends a {

    public static final enum Kind extends Enum<Kind> {
        private static final /* synthetic */ Kind[] $VALUES = null;
        public static final Kind EXTENSION_RECEIVER = null;
        public static final Kind INSTANCE = null;
        public static final Kind VALUE = null;

        private static final /* synthetic */ Kind[] $values() {
            return new Kind[]{INSTANCE, EXTENSION_RECEIVER, VALUE};
        }

        static {
            INSTANCE = new Kind("INSTANCE", 0);
            EXTENSION_RECEIVER = new Kind("EXTENSION_RECEIVER", 1);
            VALUE = new Kind("VALUE", 2);
            $VALUES = $values();
        }

        private Kind(String r1, int r2) {
            super(r1, r2);
        }

        public static Kind valueOf(String r1) {
            return (Kind) Enum.valueOf(Kind.class, r1);
        }

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }
    }
}
