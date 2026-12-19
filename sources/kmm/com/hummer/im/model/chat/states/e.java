package kmm.com.hummer.im.model.chat.states;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e extends kmm.com.hummer.im.model.chat.c.a {

    @Nullable
    private a a;

    @Metadata
    public interface a {
    }

    public e(@Nullable a r1) {
        this.a = r1;
    }

    public /* synthetic */ e(a r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        this(r1);
    }

    @NotNull
    public String toString() {
        if (this.a != null) goto L6;
        return "[Preparing]";
    L6:
        return "[Preparing: " + this.a + ']';
    }
}
