package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface n1 {

    @NotNull
    public static final a a = null;

    public static final class a {
        static final /* synthetic */ a a = null;

        @NotNull
        private static final n1 b = null;

        @NotNull
        private static final n1 c = null;

        static {
            a = new a();
            b = new o1();
            c = new StartedLazily();
        }

        private a() {
        }

        @NotNull
        public final n1 a() {
            return b;
        }

        @NotNull
        public final n1 b() {
            return c;
        }
    }

    static {
        a = a.a;
    }

    @NotNull
    d<SharingCommand> a(@NotNull q1<Integer> r1);
}
