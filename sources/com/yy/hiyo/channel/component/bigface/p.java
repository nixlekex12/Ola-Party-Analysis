package com.yy.hiyo.channel.component.bigface;

import android.content.Context;
import android.view.View;
import com.yy.appbase.data.FaceDbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements com.yy.hiyo.channel.base.service.e {

    @NotNull
    private final String a;

    @Nullable
    private h b;

    @Nullable
    private c c;
    private boolean d;

    public static final class a implements r<FaceDbBean> {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.base.callback.bigface.b b;
        final /* synthetic */ p c;

        a(String r1, com.yy.hiyo.channel.base.callback.bigface.b r2, p r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.component.bigface.r
        public void a() {
            this.b.onError(-2, " id empty " + this.a);
        }

        public void b(@Nullable FaceDbBean r4) {
            if (r4 == null) goto L4;
            o.l().n(r4, this.a + ".svga", this.b);
            return;
        L4:
            com.yy.base.logger.m.d(p.b(this.c), "can not found id: %s", new Object[]{this.a});
            this.b.onError(-2, " id empty " + this.a);
        }

        @Override // com.yy.hiyo.channel.component.bigface.r
        public /* bridge */ /* synthetic */ void onSuccess(FaceDbBean r1) {
            b(r1);
        }
    }

    public static final class b implements q<List<? extends FaceDbBean>> {
        final /* synthetic */ p a;

        b(p r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bigface.q
        public void a() {
        }

        public void b(@Nullable List<? extends FaceDbBean> r2) {
            p.c(this.a, true);
        }

        @Override // com.yy.hiyo.channel.component.bigface.q
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends FaceDbBean> r1) {
            b(r1);
        }
    }

    public p() {
        this.a = "FaceService";
    }

    public static final /* synthetic */ String b(p r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(p r0, boolean r1) {
        r0.d = r1;
    }

    private final c d() {
        if (this.c != null) goto L5;
        this.c = new c();
    L5:
        c r0 = this.c;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.e
    public void BL(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        if (this.d == true) goto L6;
        d().b(r3, new b(this));
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.e
    @NotNull
    public View RA(@NotNull Context r2, @NotNull String r3, @NotNull com.yy.hiyo.channel.base.callback.bigface.d r4, @Nullable com.yy.hiyo.channel.base.callback.bigface.a r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r4, "lister");
        if (this.b != null) goto L5;
        this.b = new h(r2, r4);
    L5:
        h r6 = this.b;
        Intrinsics.e(r6);
        r6.setChannelId(r3);
        h r7 = this.b;
        Intrinsics.e(r7);
        r7.setBigFaceFilter(r5);
        h r8 = this.b;
        Intrinsics.e(r8);
        return r8;
    }

    @Override // com.yy.hiyo.channel.base.service.e
    public void destroy() {
        h r0 = this.b;
        if (r0 == null) goto L5;
        r0.Fc();
    L5:
        this.b = null;
    }

    @Override // com.yy.hiyo.channel.base.service.e
    public void zk(@NotNull String r3, @NotNull com.yy.hiyo.channel.base.callback.bigface.b r4) {
        Intrinsics.checkNotNullParameter(r3, "id");
        Intrinsics.checkNotNullParameter(r4, "callback");
        d().e(r3, new a(r3, r4, this));
    }
}
