package kmm.com.hummer.im.model.chat.states;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c extends kmm.com.hummer.im.model.chat.c.a {

    @NotNull
    private final kmm.com.hummer.im.f a;

    public c(@NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        this.a = r2;
    }

    @NotNull
    public String toString() {
        return "[Failed: " + this.a + ']';
    }
}
