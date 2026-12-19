package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes12.dex */
public interface e<F, T> {

    public static abstract class a {
        public a() {
        }

        @Nullable
        public e<?, RequestBody> a(Type r1, Annotation[] r2, Annotation[] r3, q r4) {
            return null;
        }

        @Nullable
        public e<ResponseBody, ?> b(Type r1, Annotation[] r2, q r3) {
            return null;
        }

        @Nullable
        public e<?, String> c(Type r1, Annotation[] r2, q r3) {
            return null;
        }
    }

    T convert(F r1) throws IOException;
}
