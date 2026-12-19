package kmm.com.hummer.im.model.chat;

import kmm.com.hummer.im._internals.shared.k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {

    @Nullable
    private final String a;

    @Nullable
    private final String b;

    @Nullable
    private final byte[] c;

    @Nullable
    private final String d;

    public d(@Nullable String r1, @Nullable String r2, @Nullable byte[] r3, @Nullable String r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Nullable
    public final String a() {
        return this.b;
    }

    @Nullable
    public final String b() {
        return this.d;
    }

    @Nullable
    public final byte[] c() {
        return this.c;
    }

    @Nullable
    public final String d() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "PushContent{" + new k().b("title", this.a).b("cont", this.b).b("iconUrl", this.d) + '}';
    }
}
