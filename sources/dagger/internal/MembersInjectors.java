package dagger.internal;

/* JADX INFO: loaded from: classes10.dex */
public final class MembersInjectors {

    private static final enum NoOpMembersInjector extends Enum<NoOpMembersInjector> {
        private static final /* synthetic */ NoOpMembersInjector[] $VALUES = null;
        public static final NoOpMembersInjector INSTANCE = null;

        static {
            NoOpMembersInjector r0 = new NoOpMembersInjector("INSTANCE", 0);
            INSTANCE = r0;
            $VALUES = new NoOpMembersInjector[]{r0};
        }

        private NoOpMembersInjector(String r1, int r2) {
            super(r1, r2);
        }

        public static NoOpMembersInjector valueOf(String r1) {
            return (NoOpMembersInjector) Enum.valueOf(NoOpMembersInjector.class, r1);
        }

        public static NoOpMembersInjector[] values() {
            return (NoOpMembersInjector[]) $VALUES.clone();
        }

        public void injectMembers(Object r1) {
            MembersInjectors.a(r1);
        }
    }

    public static void a(Object r1) {
        d.b(r1, "Cannot inject members into a null reference");
    }
}
