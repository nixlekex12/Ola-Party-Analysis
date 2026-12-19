package kmm.com.hummer.im.model.chat.roaming;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {

    @NotNull
    public static final a c = null;

    @Nullable
    private kmm.com.hummer.im.model.id.d a;
    private long b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public b() {
    }

    public final long a() {
        return this.b;
    }

    @Nullable
    public final kmm.com.hummer.im.model.id.d b() {
        return this.a;
    }

    @NotNull
    public final b c(long r1) {
        this.b = r1;
        return this;
    }

    @NotNull
    public final b d(@Nullable kmm.com.hummer.im.model.id.d r1) {
        this.a = r1;
        return this;
    }
}
