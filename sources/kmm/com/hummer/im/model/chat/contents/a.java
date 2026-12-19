package kmm.com.hummer.im.model.chat.contents;

import kmm.com.hummer.im.model.chat.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a implements b {

    @Nullable
    private final byte[] b;

    public a(@Nullable byte[] r1) {
        this.b = r1;
    }

    @Override // kmm.com.hummer.im.model.chat.b
    public int a() {
        return Integer.MAX_VALUE;
    }

    @Nullable
    public final byte[] b() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "Notification{" + this.b + '}';
    }
}
