package tv.athena.live.component.business.broadcasting;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class d implements tv.athena.live.base.arch.d {
    public static final a b = null;

    @Nullable
    private e a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public d() {
    }

    @Nullable
    public final e a() {
        return this.a;
    }

    public final void b(@NotNull BroadcastComponent r2) {
        Intrinsics.g(r2, "component");
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    public final void c() {
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    }

    public final void d() {
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.onLeave();
        return;
    }

    public final void e(@NotNull BroadcastComponent r4) {
        Intrinsics.g(r4, "component");
        tv.athena.live.base.manager.d r0 = r4.c();
        if (r0 == null) goto L6;
        tv.athena.live.utils.a.f("BroadcastViewModel", "BroadcastViewModel (liveRoomBzMode : " + r0 + ')');
        c r1 = new c();
        this.a = r1;
        r1.b(r4);
        return;
    }
}
