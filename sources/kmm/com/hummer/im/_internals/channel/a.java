package kmm.com.hummer.im._internals.channel;

import co.touchlab.stately.collections.IsoMutableList;
import kmm.com.hummer.im._internals.bridge.k;
import kmm.com.hummer.im._internals.shared.h;
import kmm.com.hummer.im.model.completion.f;
import kmm.com.hummer.im.service.ChannelStateService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.reflect.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a implements ChannelStateService, h, kmm.com.hummer.im.service.a.d {

    @NotNull
    public static final C2749a c = null;

    @NotNull
    private ChannelStateService.ChannelState a;

    @NotNull
    private final IsoMutableList<Object> b;

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.channel.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2749a {
        private C2749a() {
        }

        public /* synthetic */ C2749a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C2749a(null);
    }

    public a() {
        this.a = ChannelStateService.ChannelState.Disconnected;
        this.b = new IsoMutableList(null, null, 3, null);
    }

    @Override // kmm.com.hummer.im.service.a.d
    public void a() {
    }

    @Override // kmm.com.hummer.im.service.a.d
    public void b() {
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public c<? extends Object>[] d() {
        return null;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void f() {
        kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r0 == null) goto L6;
        r0.j(this);
        return;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public c<? extends Object>[] g() {
        return new c[]{z.b(kmm.com.hummer.im.service.a.class)};
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void h() {
    }

    @Override // kmm.com.hummer.im.service.a.d
    public void onChannelDisconnected() {
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void s(@NotNull f r3) {
        Intrinsics.checkNotNullParameter(r3, "completion");
        kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r0 == null) goto L5;
        r0.q(this);
    L5:
        kmm.com.hummer.im.model.completion.a.d(r3);
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public c<? extends Object>[] v() {
        return null;
    }
}
