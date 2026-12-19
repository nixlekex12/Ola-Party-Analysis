package com.hiyo.grace.components.dispatcher;

import com.hago.kmmbase.g;
import com.hiyo.grace.a0;
import com.hiyo.grace.components.DefaultNetworkDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a implements com.hiyo.grace.dispatcher.network.b {

    @NotNull
    public static final C0486a d = null;

    @NotNull
    private final a0 a;

    @NotNull
    private final DefaultNetworkDispatcher.b b;
    private final int c;

    /* JADX INFO: renamed from: com.hiyo.grace.components.dispatcher.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0486a {
        private C0486a() {
        }

        public /* synthetic */ C0486a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C0486a(null);
    }

    public a(@NotNull a0 r2, @NotNull DefaultNetworkDispatcher.b r3) {
        Intrinsics.checkNotNullParameter(r2, "graceContext");
        Intrinsics.checkNotNullParameter(r3, "configProvider");
        this.a = r2;
        this.b = r3;
        this.c = com.hiyo.grace.common.b.a.a("key_random_percent_for_netlib");
        g r4 = r2.logger();
        if (r4 == null) goto L6;
        r4.i("NetLibDispatcherFactory", "new instance");
        return;
    }

    @Override // com.hiyo.grace.dispatcher.network.b
    @Nullable
    public com.hiyo.grace.dispatcher.network.a a(@NotNull Object r5) {
        Intrinsics.checkNotNullParameter(r5, "dispatcherGroupId");
        if ((r5 instanceof DispatchType) == false) goto L5;
        NetLibDispatcherItem r0 = new NetLibDispatcherItem(this.c, (DispatchType) r5, this.b, this.a);
        r0.a();
        return r0;
    L5:
        return null;
    }
}
