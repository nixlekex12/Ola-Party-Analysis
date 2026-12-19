package kmm.com.hummer.im.model.chat.store;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {
    private boolean a;

    public a() {
    }

    public final boolean a() {
        return this.a;
    }

    @NotNull
    public final a b(boolean r1) {
        this.a = r1;
        return this;
    }

    @NotNull
    public String toString() {
        return "MessageStoreStrategy{isRemoteHistoryMessage=" + this.a + '}';
    }
}
