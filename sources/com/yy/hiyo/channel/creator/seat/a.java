package com.yy.hiyo.channel.creator.seat;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.creator.seat.chat.d;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a implements com.yy.hiyo.channel.creator.service.a {

    @NotNull
    public static final C1386a c = null;

    @Nullable
    private d a;

    @Nullable
    private com.yy.hiyo.channel.creator.seat.celebrate.d b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.seat.a$a, reason: collision with other inner class name */
    public static final class C1386a {
        private C1386a() {
        }

        public /* synthetic */ C1386a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C1386a(null);
    }

    public a() {
    }

    @Override // com.yy.hiyo.channel.creator.service.a
    public void Rk(@NotNull Context r2, int r3, @Nullable com.yy.hiyo.channel.creator.service.d r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (this.b != null) goto L5;
        this.b = new com.yy.hiyo.channel.creator.seat.celebrate.d(r2);
    L5:
        AbstractWindow r5 = ((h) ServiceManagerProxy.getService(h.class)).mN().k2().f();
        if ((r5 instanceof DefaultWindow) == false) goto L11;
        com.yy.hiyo.channel.creator.seat.celebrate.d r0 = this.b;
        if (r0 == null) goto L12;
        r0.c0((DefaultWindow) r5, r3, r4);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.creator.service.a
    public void j() {
        d r0 = this.a;
        if (r0 == null) goto L5;
        r0.X();
    L5:
        this.a = null;
        com.yy.hiyo.channel.creator.seat.celebrate.d r1 = this.b;
        if (r1 == null) goto L8;
        r1.b0();
    L8:
        this.b = null;
    }

    @Override // com.yy.hiyo.channel.creator.service.a
    public void pE(@NotNull Context r2, @NotNull List<Integer> r3, int r4, @Nullable com.yy.hiyo.channel.creator.service.d r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "supportList");
        if (this.a != null) goto L5;
        this.a = new d(r2);
    L5:
        AbstractWindow r6 = ((h) ServiceManagerProxy.getService(h.class)).mN().k2().f();
        if ((r6 instanceof DefaultWindow) == false) goto L11;
        d r0 = this.a;
        if (r0 == null) goto L12;
        r0.Y((DefaultWindow) r6, r3, r4, r5);
        return;
    L12:
        return;
    }
}
