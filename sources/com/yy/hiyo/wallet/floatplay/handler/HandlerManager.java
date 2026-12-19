package com.yy.hiyo.wallet.floatplay.handler;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.floatplay.FromSource;
import com.yy.hiyo.wallet.base.floatplay.PlayState;
import com.yy.hiyo.wallet.base.floatplay.StartPlayResultCode;
import com.yy.hiyo.wallet.floatplay.game.GamePlayHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class HandlerManager implements g, e, t {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.wallet.floatplay.f a;

    @NotNull
    private final List<f> b;

    @NotNull
    private final List<com.yy.hiyo.wallet.base.floatplay.b> c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements c.b<com.yy.hiyo.wallet.base.floatplay.f> {
        final /* synthetic */ com.yy.base.callback.a<com.yy.hiyo.wallet.base.floatplay.f> a;
        final /* synthetic */ Ref$ObjectRef<f> b;
        final /* synthetic */ HandlerManager c;
        final /* synthetic */ com.yy.hiyo.wallet.base.floatplay.a d;

        b(com.yy.base.callback.a<com.yy.hiyo.wallet.base.floatplay.f> r1, Ref$ObjectRef<f> r2, HandlerManager r3, com.yy.hiyo.wallet.base.floatplay.a r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.wallet.floatplay.handler.c.b
        public /* bridge */ /* synthetic */ void a(com.yy.hiyo.wallet.base.floatplay.f r1) {
            b(r1);
        }

        public void b(@NotNull com.yy.hiyo.wallet.base.floatplay.f r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            this.a.onResponse(r2);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, com.yy.hiyo.wallet.floatplay.handler.f] */
        @Override // com.yy.hiyo.wallet.floatplay.handler.c.b
        public void z() {
            Ref$ObjectRef<f> r0 = this.b;
            r0.element = h.a.a(HandlerManager.c(this.c, this.d), this.d, this.c);
            List r1 = HandlerManager.e(this.c);
            f r2 = this.b.element;
            Intrinsics.e(r2);
            r1.add(r2);
            HandlerManager.d(this.c).b();
            this.a.onResponse(new com.yy.hiyo.wallet.base.floatplay.f(StartPlayResultCode.SUCCESS, "success"));
        }
    }

    static {
        g = new a(null);
    }

    public HandlerManager(@NotNull com.yy.hiyo.wallet.floatplay.f r2) {
        Intrinsics.checkNotNullParameter(r2, "controllerCallback");
        this.a = r2;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = k.b(HandlerManager$createPlayFilter$2.INSTANCE);
        this.f = k.b(new HandlerManager$gameFilter$2(this));
        z.i().p(com.yy.framework.core.e.r, this);
    }

    public static final /* synthetic */ ViewGroup c(HandlerManager r0, com.yy.hiyo.wallet.base.floatplay.a r1) {
        return r0.h(r1);
    }

    public static final /* synthetic */ d d(HandlerManager r0) {
        return r0.j();
    }

    public static final /* synthetic */ List e(HandlerManager r0) {
        return r0.b;
    }

    private final f g(String r4) {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((f) r1).c(), r4) == false) goto L4;
    L10:
        return (f) r1;
    L8:
        r1 = null;
        goto L10
    }

    private final ViewGroup h(com.yy.hiyo.wallet.base.floatplay.a r8) {
        FloatPlayLayer r6 = new FloatPlayLayer(this.a.getContext(), null, 0, 6, null);
        this.a.mI(r6, r8);
        return r6;
    }

    private final c i() {
        return (c) this.d.getValue();
    }

    private final d j() {
        return (d) this.f.getValue();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.e
    public boolean W0() {
        return !this.b.isEmpty();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.e
    public void a() {
        m.l("FloatPlayHandlerManager", "onCloseAllGame", new Object[0]);
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((f) r0.next()).a();
        goto L4
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.g
    public void b(@NotNull f r5) {
        Intrinsics.checkNotNullParameter(r5, "handler");
        m.l("FloatPlayHandlerManager", "onFinish handler: %s", new Object[]{r5});
        j().c();
        r5.destroy();
        this.b.remove(r5);
        if (this.b.isEmpty() == false) goto L5;
        m.l("FloatPlayHandlerManager", "onFinish playList is empty", new Object[0]);
    L5:
        Iterator<T> r0 = this.c.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        ((com.yy.hiyo.wallet.base.floatplay.b) r0.next()).c(r5.c(), r5.f());
        goto L7
    L9:
        this.a.ir(r5.getType());
    }

    public final void f(@NotNull com.yy.hiyo.wallet.base.floatplay.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.c.add(r2);
    }

    @NotNull
    public final PlayState k(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "playId");
        f r0 = g(r3);
        if (r0 != null) goto L5;
        m.l("FloatPlayHandlerManager", "getPlayState handler is null playId: %s", new Object[]{r3});
        return PlayState.NONE;
    L5:
        return r0.d();
    }

    public final boolean l() {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (((f) r0.next()).e() == false) goto L4;
        return true;
    L9:
        return false;
    }

    public final void m(@NotNull com.yy.hiyo.wallet.base.floatplay.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.c.remove(r2);
    }

    public final void n(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "playId");
        m.l("FloatPlayHandlerManager", "resumePlay playId: %s", new Object[]{r6});
        f r1 = g(r6);
        if (r1 == null) goto L5;
        r1.g();
    L6:
        Iterator<T> r0 = this.c.iterator();
    L8:
        if (r0.hasNext() == false) goto L14;
        com.yy.hiyo.wallet.base.floatplay.b r2 = (com.yy.hiyo.wallet.base.floatplay.b) r0.next();
        if (r1 == null) goto L12;
        FromSource r3 = r1.f();
    L13:
        r2.a(r6, r3);
        goto L8
    L12:
        r3 = null;
        goto L13
    L14:
        return;
    L5:
        m.l("FloatPlayHandlerManager", "resumePlay handler is null playId: %s", new Object[]{r6});
        goto L6
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.framework.core.e.r) goto L8;
        Iterator<T> r3 = this.b.iterator();
    L6:
        if (r3.hasNext() == false) goto L10;
        ((f) r3.next()).a();
        goto L6
    L10:
        return;
    }

    public final void o(@Nullable com.yy.hiyo.game.service.callback.t r4) {
        boolean r0 = true;
        Object[] r1 = new Object[1];
        if (r4 == null) goto L6;
        r0 = false;
    L6:
        r1[0] = Boolean.valueOf(r0);
        m.l("FloatPlayHandlerManager", "setRoomGameBridge bridge == null: %b", r1);
        Iterator<T> r2 = this.b.iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        f r3 = (f) r2.next();
        if ((r3 instanceof GamePlayHandler) == false) goto L8;
        ((GamePlayHandler) r3).a0(r4);
        goto L8
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, com.yy.hiyo.wallet.floatplay.handler.f] */
    public final void p(@NotNull com.yy.hiyo.wallet.base.floatplay.a r7, @NotNull com.yy.base.callback.a<com.yy.hiyo.wallet.base.floatplay.f> r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r8, "callback");
        m.l("FloatPlayHandlerManager", "startPlay playId: %s", new Object[]{r7.i()});
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        ?? r3 = g(r7.i());
        r0.element = r3;
        if (r3 == 0) goto L30;
        String r4 = "had started play: " + r0.element;
        if (r7.a() == false) goto L13;
        if (((f) r0.element).d() != PlayState.START) goto L9;
    L10:
        ((f) r0.element).a();
        r8.onResponse(new com.yy.hiyo.wallet.base.floatplay.f(StartPlayResultCode.CLOSE_SUCCESS, r4));
        return;
    L9:
        if (((f) r0.element).d() == PlayState.PAUSE) goto L10;
    L13:
        if (((f) r0.element).d() != PlayState.START) goto L21;
        if (r7.n() == false) goto L17;
        ((f) r0.element).b();
        com.yy.hiyo.wallet.base.floatplay.f r9 = new com.yy.hiyo.wallet.base.floatplay.f(StartPlayResultCode.RESUME, r4);
    L18:
        r8.onResponse(r9);
        return;
    L17:
        r9 = new com.yy.hiyo.wallet.base.floatplay.f(StartPlayResultCode.DO_NOTHING, r4);
        goto L18
    L21:
        if (((f) r0.element).d() != PlayState.PAUSE) goto L25;
        ((f) r0.element).g();
        r8.onResponse(new com.yy.hiyo.wallet.base.floatplay.f(StartPlayResultCode.RESUME, r4));
        return;
    L25:
        if (com.yy.base.g.f == true) goto L29;
        m.d("FloatPlayHandlerManager", r4, new Object[0]);
        r8.onResponse(new com.yy.hiyo.wallet.base.floatplay.f(StartPlayResultCode.ERROR, r4));
        return;
    L29:
        throw new IllegalStateException(r4);
    L30:
        i().a(this.b, r7, this.a.getContext(), new b(r8, r0, this, r7));
    }

    public final void q(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "playId");
        m.l("FloatPlayHandlerManager", "stopPlay playId: %s", new Object[]{r6});
        f r1 = g(r6);
        if (r1 == null) goto L5;
        r1.a();
    L6:
        Iterator<T> r0 = this.c.iterator();
    L8:
        if (r0.hasNext() == false) goto L14;
        com.yy.hiyo.wallet.base.floatplay.b r2 = (com.yy.hiyo.wallet.base.floatplay.b) r0.next();
        if (r1 == null) goto L12;
        FromSource r3 = r1.f();
    L13:
        r2.b(r6, r3);
        goto L8
    L12:
        r3 = null;
        goto L13
    L14:
        return;
    L5:
        m.l("FloatPlayHandlerManager", "stopPlay handler is null playId: %s", new Object[]{r6});
        goto L6
    }
}
