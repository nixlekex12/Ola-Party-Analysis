package kmm.com.hummer.im.model.chat.roaming;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @Nullable
    private List<kmm.com.hummer.im.model.chat.c> a;
    private boolean b;
    private boolean c;

    public e() {
    }

    public final boolean a() {
        return this.b;
    }

    @Nullable
    public final List<kmm.com.hummer.im.model.chat.c> b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final void d(boolean r1) {
        this.b = r1;
    }

    public final void e(@Nullable List<kmm.com.hummer.im.model.chat.c> r1) {
        this.a = r1;
    }

    public final void f(boolean r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "RoamingFetchingResult{messages=" + this.a + ", hasMore=" + this.b + ", nextFromColdData=" + this.c + '}';
    }
}
