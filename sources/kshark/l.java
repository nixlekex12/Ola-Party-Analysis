package kshark;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kshark.internal.HprofInMemoryIndex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class l {

    @NotNull
    public static final a d = null;

    @NotNull
    private final x a;

    @NotNull
    private final k b;

    @NotNull
    private final HprofInMemoryIndex c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final l a(@NotNull b r3, @NotNull k r4, @Nullable u r5, @NotNull Set<? extends HprofRecordTag> r6) {
            Intrinsics.checkNotNullParameter(r3, "hprofSourceProvider");
            Intrinsics.checkNotNullParameter(r4, "hprofHeader");
            Intrinsics.checkNotNullParameter(r6, "indexedGcRootTags");
            a0 r0 = a0.c.a(r3, r4);
            return new l(r3, r4, HprofInMemoryIndex.p.c(r0, r4, r5, r6), null);
        }
    }

    static {
        d = new a(null);
    }

    private l(x r1, k r2, HprofInMemoryIndex r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ l(x r1, k r2, HprofInMemoryIndex r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    @NotNull
    public final kshark.a a() {
        v r0 = v.d.a(this.a, this.b);
        return new HprofHeapGraph(this.b, r0, this.c);
    }
}
