package com.duowan.hiyo.virtualscene;

import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d0;
import androidx.lifecycle.o;
import com.duowan.hiyo.virtualscene.core.BaseVirtualScenePresent;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.m;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.mvp.base.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public abstract class a implements com.duowan.hiyo.virtualscene.base.b {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final b c;

    @NotNull
    private VirtualSceneMvpContext d;

    @NotNull
    private final c e;

    @NotNull
    private final com.duowan.hiyo.virtualscene.core.b f;

    @NotNull
    private final List<d> g;

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.a$a, reason: collision with other inner class name */
    public static final class C0282a implements VirtualSceneMvpContext.a {
        final /* synthetic */ a a;

        C0282a(a r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext.a
        public void a(@NotNull BaseVirtualScenePresent r2) {
            Intrinsics.checkNotNullParameter(r2, "presenter");
            r2.Ye(this.a.l().getEnv());
            r2.Ze(a.j(this.a));
        }
    }

    public interface b {
        @NotNull
        m getEnv();
    }

    public static final class c implements i {

        @NotNull
        private final o a;

        public c() {
            this.a = new q(this);
        }

        @Override // com.yy.hiyo.mvp.base.i
        public void E0(@NotNull Lifecycle.Event r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            this.a.h(r2);
        }

        @Override // androidx.lifecycle.n
        @NotNull
        public Lifecycle getLifecycle() {
            return this.a;
        }
    }

    public a(@NotNull String r3, @NotNull String r4, @NotNull b r5) {
        Intrinsics.checkNotNullParameter(r3, "scenedId");
        Intrinsics.checkNotNullParameter(r4, "gId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        c r0 = new c();
        this.e = r0;
        this.f = new com.duowan.hiyo.virtualscene.core.b(r3, r4);
        this.g = new ArrayList();
        Context r6 = r5.getEnv().getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "callback.getEnv().context");
        VirtualSceneMvpContext r7 = new VirtualSceneMvpContext(r6, new C0282a(this));
        r7.a(r0);
        this.d = r7;
        r7.of(k());
    }

    public static final /* synthetic */ com.duowan.hiyo.virtualscene.core.b j(a r0) {
        return r0.f;
    }

    @Override // com.duowan.hiyo.virtualscene.base.b
    public void b(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "virtualSceneLife");
        this.g.add(r2);
    }

    @Override // com.duowan.hiyo.virtualscene.base.b
    @NotNull
    public String f() {
        return this.a;
    }

    @Override // com.duowan.hiyo.virtualscene.base.b
    @NotNull
    public String getSessionId() {
        return this.f.d();
    }

    @Override // com.duowan.hiyo.virtualscene.base.b
    @CallSuper
    public void h(@NotNull com.duowan.hiyo.virtualscene.base.bean.b r2, @Nullable com.duowan.hiyo.virtualscene.base.a r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        this.f.g(r2.h());
        com.duowan.hiyo.virtualscene.core.b r4 = this.f;
        String r5 = r2.a();
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        r4.f(r5);
    }

    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.h();
    }

    @NotNull
    public final b l() {
        return this.c;
    }

    @NotNull
    protected final String m() {
        return this.b;
    }

    @NotNull
    public final List<d> n() {
        return this.g;
    }

    @NotNull
    public final VirtualSceneMvpContext o() {
        return this.d;
    }

    @NotNull
    public final com.duowan.hiyo.virtualscene.core.b p() {
        return this.f;
    }
}
