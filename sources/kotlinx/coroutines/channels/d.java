package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface d<E> extends o<E>, ReceiveChannel<E> {

    @NotNull
    public static final a e8 = null;

    public static final class a {
        static final /* synthetic */ a a = null;
        private static final int b = 0;

        static {
            a = new a();
            b = e0.b("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);
        }

        private a() {
        }

        public final int a() {
            return b;
        }
    }

    static {
        e8 = a.a;
    }
}
