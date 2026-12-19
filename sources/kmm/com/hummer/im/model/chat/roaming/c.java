package kmm.com.hummer.im.model.chat.roaming;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @Nullable
    private kmm.com.hummer.im.model.id.d a;

    @Nullable
    private kmm.com.hummer.im.model.chat.c b;
    private int c;

    public c() {
    }

    @Nullable
    public final kmm.com.hummer.im.model.chat.c a() {
        return this.b;
    }

    @Nullable
    public final kmm.com.hummer.im.model.id.d b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }

    @NotNull
    public final c d(@Nullable kmm.com.hummer.im.model.chat.c r1) {
        this.b = r1;
        return this;
    }

    @NotNull
    public final c e(@Nullable kmm.com.hummer.im.model.id.d r1) {
        this.a = r1;
        return this;
    }

    @NotNull
    public final c f(int r1) {
        this.c = r1;
        return this;
    }
}
