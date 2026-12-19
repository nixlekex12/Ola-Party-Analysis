package com.yy.hiyo.mvp.base;

import android.view.View;
import androidx.annotation.UiThread;
import androidx.lifecycle.Lifecycle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements i {

    @NotNull
    public static final a c = null;

    @NotNull
    private final String a;

    @NotNull
    private final q b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.mvp.base.x$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class ViewOnAttachStateChangeListenerC2179a implements View.OnAttachStateChangeListener {
            final /* synthetic */ x a;
            final /* synthetic */ View b;

            /* JADX INFO: renamed from: com.yy.hiyo.mvp.base.x$a$a$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC2180a implements Runnable {
                final /* synthetic */ x a;

                public RunnableC2180a(x r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.E0(Lifecycle.Event.ON_RESUME);
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.mvp.base.x$a$a$b */
            @SourceDebugExtension
            public static final class b implements Runnable {
                final /* synthetic */ x a;
                final /* synthetic */ View b;

                public b(x r1, View r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.E0(Lifecycle.Event.ON_DESTROY);
                    this.b.setTag(R.id.life_cycle_tag, null);
                }
            }

            ViewOnAttachStateChangeListenerC2179a(x r1, View r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NotNull View r4) {
                Intrinsics.checkNotNullParameter(r4, "v");
                com.yy.base.taskexecutor.u.X(new RunnableC2180a(this.a), 0);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NotNull View r5) {
                Intrinsics.checkNotNullParameter(r5, "v");
                this.b.removeOnAttachStateChangeListener(this);
                com.yy.base.taskexecutor.u.X(new b(this.a, this.b), 0);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @UiThread
        @NotNull
        public final x a(@NotNull View r5) {
            Intrinsics.checkNotNullParameter(r5, "target");
            Object r1 = r5.getTag(R.id.life_cycle_tag);
            String r3 = null;
            Object[] r4 = 0;
            if ((r1 instanceof x) == false) goto L5;
            x r2 = (x) r1;
        L6:
            if (r2 != null) goto L11;
            r2 = new x(r3, 1, r4 == true ? 1 : 0);
            r5.setTag(R.id.life_cycle_tag, r2);
            if (r5.getParent() == null) goto L10;
            r2.E0(Lifecycle.Event.ON_START);
            r2.E0(Lifecycle.Event.ON_RESUME);
        L10:
            r5.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC2179a(r2, r5));
        L11:
            return r2;
        L5:
            r2 = null;
            goto L6
        }
    }

    static {
        c = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public x() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public x(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        this.a = r2;
        this.b = new q(this);
        E0(Lifecycle.Event.ON_CREATE);
    }

    public /* synthetic */ x(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        this(r1);
    }

    @JvmStatic
    @UiThread
    @NotNull
    public static final x a(@NotNull View r1) {
        return c.a(r1);
    }

    @Override // com.yy.hiyo.mvp.base.i
    public void E0(@NotNull Lifecycle.Event r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (com.yy.base.env.l.E() == false) goto L5;
        com.yy.base.logger.m.l(this.a, " onEvent %s", new Object[]{r4});
    L5:
        this.b.h(r4);
    }

    @Override // androidx.lifecycle.n
    @NotNull
    public Lifecycle getLifecycle() {
        return this.b;
    }
}
