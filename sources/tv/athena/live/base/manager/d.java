package tv.athena.live.base.manager;

import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.base.LiveRoomBzMode;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class d {

    @Nullable
    private FragmentActivity a;

    @Nullable
    private g b;

    @Nullable
    private a c;

    @Nullable
    private tv.athena.live.basesdk.thunderblotwrapper.d d;

    @Nullable
    private LiveRoomBzMode e;

    public d() {
    }

    @Nullable
    public final FragmentActivity a() {
        return this.a;
    }

    @Nullable
    public final a b() {
        return this.c;
    }

    @Nullable
    public final g c() {
        return this.b;
    }

    @Nullable
    public final LiveRoomBzMode d() {
        return this.e;
    }

    @Nullable
    public final tv.athena.live.basesdk.thunderblotwrapper.d e() {
        return this.d;
    }

    public final void f(@Nullable FragmentActivity r1) {
        this.a = r1;
    }

    public final void g(@Nullable a r1) {
        this.c = r1;
    }

    public final void h(@Nullable g r1) {
        this.b = r1;
    }

    public final void i(@Nullable LiveRoomBzMode r1) {
        this.e = r1;
    }

    public final void j(@Nullable tv.athena.live.basesdk.thunderblotwrapper.d r1) {
        this.d = r1;
    }
}
