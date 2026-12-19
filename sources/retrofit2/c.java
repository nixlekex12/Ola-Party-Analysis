package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public interface c<R, T> {

    public static abstract class a {
        public a() {
        }

        protected static Class<?> b(Type r0) {
            return s.i(r0);
        }

        @Nullable
        public abstract c<?, ?> a(Type r1, Annotation[] r2, q r3);
    }

    Type a();

    T b(b<R> r1);
}
