package kotlinx.serialization.descriptors;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public abstract class h {

    @Metadata
    @ExperimentalSerializationApi
    public static final class a extends h {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
            super(null);
        }
    }

    @Metadata
    @ExperimentalSerializationApi
    public static final class b extends h {

        @NotNull
        public static final b a = null;

        static {
            a = new b();
        }

        private b() {
            super(null);
        }
    }

    private h() {
    }

    public /* synthetic */ h(DefaultConstructorMarker r1) {
        this();
    }

    public int hashCode() {
        return toString().hashCode();
    }

    @NotNull
    public String toString() {
        String r0 = z.b(getClass()).f();
        Intrinsics.e(r0);
        return r0;
    }
}
