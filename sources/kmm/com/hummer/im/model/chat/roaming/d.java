package kmm.com.hummer.im.model.chat.roaming;

import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {

    @Nullable
    private Set<Integer> a;

    @Nullable
    private kmm.com.hummer.im.model.chat.c b;

    @Nullable
    private a c;

    @Nullable
    private Direction d;
    private int e;

    @Nullable
    private Long f;

    @Nullable
    private Long g;

    public d() {
    }

    @Nullable
    public final kmm.com.hummer.im.model.chat.c a() {
        return this.b;
    }

    @Nullable
    public final Long b() {
        return this.f;
    }

    @Nullable
    public final Long c() {
        return this.g;
    }

    public final int d() {
        return this.e;
    }

    @Nullable
    public final a e() {
        return this.c;
    }

    @Deprecated
    @NotNull
    public final d f(@Nullable kmm.com.hummer.im.model.chat.c r1) {
        this.b = r1;
        return this;
    }

    @NotNull
    public final d g(int r1) {
        this.e = r1;
        return this;
    }

    @NotNull
    public String toString() {
        return "RoamingFetchingParams(msgTypes=" + this.a + ", anchor=" + this.b + ", roamingAnchor=" + this.c + ", direction=" + this.d + ", limit=" + this.e + ", beginTimeStamp=" + this.f + ", endTimeStamp=" + this.g + ')';
    }
}
