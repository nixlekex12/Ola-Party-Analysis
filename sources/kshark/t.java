package kshark;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface t {

    @NotNull
    public static final a a = null;

    @Metadata
    public static final class a {
        static final /* synthetic */ a a = null;

        static {
            a = new a();
        }

        private a() {
        }
    }

    static {
        a = a.a;
    }

    void a(@NotNull HprofRecordTag r1, long r2, @NotNull n r4);
}
