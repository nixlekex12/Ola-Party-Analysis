package kmm.com.hummer.im.model.chat.replyInfo;

import kmm.com.hummer.im.model.chat.roaming.Direction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {

    @Nullable
    private MessageReference a;

    @Nullable
    private MessageReference b;

    @NotNull
    private Direction c;
    private int d;

    public b() {
        this.c = Direction.NEW;
    }

    @NotNull
    public final Direction a() {
        return this.c;
    }

    public final int b() {
        return this.d;
    }

    @Nullable
    public final MessageReference c() {
        return this.a;
    }

    @Nullable
    public final MessageReference d() {
        return this.b;
    }

    @NotNull
    public final b e(int r1) {
        this.d = r1;
        return this;
    }

    @NotNull
    public final b f(@Nullable MessageReference r1) {
        this.a = r1;
        return this;
    }

    @NotNull
    public final b g(@Nullable MessageReference r1) {
        this.b = r1;
        return this;
    }

    @NotNull
    public String toString() {
        return "ReplyInfoFetchingParams{reference=" + this.a + ", root=" + this.b + ", direction=" + this.c + ", limit=" + this.d + '}';
    }
}
