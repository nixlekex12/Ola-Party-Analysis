package com.yy.hiyo.channel.creator.share;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.share.base.c;
import com.yy.hiyo.share.base.dataprovider.b;
import com.yy.hiyo.share.base.n;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class RoomCreatorShareHelper {

    @NotNull
    private final Context a;

    @NotNull
    private final j b;

    @Nullable
    private h c;
    private long d;

    public static final class a implements b {
        final /* synthetic */ RoomCreatorShareHelper a;

        a(RoomCreatorShareHelper r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void a() {
            RoomCreatorShareHelper.b(this.a);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void onStart() {
            RoomCreatorShareHelper.c(this.a);
        }
    }

    public RoomCreatorShareHelper(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = k.b(RoomCreatorShareHelper$shareDataProvider$2.INSTANCE);
    }

    public static /* synthetic */ void a(RoomCreatorShareHelper r0, int r1, n r2) {
        h(r0, r1, r2);
    }

    public static final /* synthetic */ void b(RoomCreatorShareHelper r0) {
        r0.f();
    }

    public static final /* synthetic */ void c(RoomCreatorShareHelper r0) {
        r0.j();
    }

    private final h d() {
        if (this.c != null) goto L6;
        this.c = new h(this.a);
    L6:
        return this.c;
    }

    private final com.yy.hiyo.channel.base.share.a e() {
        return (com.yy.hiyo.channel.base.share.a) this.b.getValue();
    }

    private final void f() {
        h r0 = this.c;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        r0.a();
        return;
    }

    private static final void h(RoomCreatorShareHelper r1, int r2, n r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i(r2, r3);
    }

    private final void i(int r3, n r4) {
        if (r4 == null) goto L5;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((c) r0.U(c.class)).VE(r3, r4);
        return;
    }

    private final void j() {
        h r0 = d();
        Intrinsics.e(r0);
        r0.x(new m0());
    }

    public final void g(final int r6, @NotNull com.yy.hiyo.channel.base.bean.invite.c r7) {
        Intrinsics.checkNotNullParameter(r7, "shareData");
        if ((System.currentTimeMillis() - this.d) >= 2000) goto L6;
        m.d("FTVoiceRoom", "share too frequent", new Object[0]);
        return;
    L6:
        this.d = System.currentTimeMillis();
        e().V(r7);
        e().b(new a(this));
        e().d(new com.yy.hiyo.channel.creator.share.a(this, r6));
    }
}
