package kmm.com.hummer.im.model.id;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class d {

    @NotNull
    public static final a b = null;
    private final long a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a(@Nullable d r6, @Nullable d r7) {
            if (r6 == null) goto L17;
            if (r7 != null) goto L7;
            return false;
        L7:
            if (r6 != r7) goto L10;
            return true;
        L10:
            if (z.b(r7.getClass()).d(r6) == true) goto L14;
            if (z.b(r6.getClass()).d(r7) == true) goto L14;
            return false;
        L14:
            if (r6.a() != r7.a()) goto L19;
            return true;
        L19:
            return false;
        L17:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public d(long r1) {
        this.a = r1;
    }

    public final long a() {
        return this.a;
    }
}
