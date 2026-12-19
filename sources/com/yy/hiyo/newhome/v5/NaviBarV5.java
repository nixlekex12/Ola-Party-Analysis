package com.yy.hiyo.newhome.v5;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NaviBarV5 extends FrameLayout {

    @NotNull
    private final com.yy.hiyo.newhome.databinding.c a;

    @NotNull
    private final kotlin.j b;
    public Function1<? super NaviItemV5, Unit> c;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.newhome.v5.NaviBarV5$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2199a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2199a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(d.class, new C2199a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ NaviBarV5 a;

        public b(NaviBarV5 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final NaviData r0 = ((c) ServiceManagerProxy.getService(c.class)).ns();
            String r1 = r0.d();
            boolean r3 = false;
            com.yy.base.logger.m.l("HomeV5.NaviBarV5Ola", "updateBackgroundAndCreateIcon bgUrl " + r1 + ", createIcon " + r0.e(), new Object[0]);
            if (r1.length() <= 0) goto L5;
            r3 = true;
        L5:
            if (r3 == false) goto L7;
            RecycleImageView r2 = NaviBarV5.d(this.a).g;
            Intrinsics.checkNotNullExpressionValue(r2, "binding.naviBg");
            com.yy.weight.extensions.k.q(r2, r1, CommonExtensionsKt.q(Integer.valueOf(w0.i())).intValue(), 50);
        L7:
            final NaviBarV5 r4 = this.a;
            com.yy.weight.extensions.k.w(r4, new NaviBarV5$updateBackgroundAndCreateIcon$1$1(r0, r4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public NaviBarV5(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public NaviBarV5(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.newhome.databinding.c r7 = com.yy.hiyo.newhome.databinding.c.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, NaviBarV5OlaBinding::inflate)");
        this.a = r7;
        this.b = kotlin.k.b(new NaviBarV5$kvoBinder$2(this));
        ServiceManagerProxy.b(new a(new AnonymousClass1(this)));
        r7.h.setOnClickListener(new f());
        g();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.newhome.databinding.c.b(r8, this);
        goto L7
    }

    public /* synthetic */ NaviBarV5(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(NaviBarV5 r0, NaviItemV5 r1, View r2) {
        f(r0, r1, r2);
    }

    public static /* synthetic */ void b(View r0) {
        c(r0);
    }

    private static final void c(View r0) {
        ((com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class)).vD();
    }

    public static final /* synthetic */ com.yy.hiyo.newhome.databinding.c d(NaviBarV5 r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a e(NaviBarV5 r0) {
        return r0.getKvoBinder();
    }

    private static final void f(NaviBarV5 r0, NaviItemV5 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$itemData");
        r0.getOnItemClick().invoke(r1);
    }

    private final void g() {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this), 0, r0.a());
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.b.getValue();
    }

    @KvoMethodAnnotation(name = "naviItems", sourceClass = HomeData.class, thread = 1)
    private final void onItemChanged(com.yy.base.event.kvo.b r5) {
        Map r0 = j0.k(new Pair[]{kotlin.o.a(HomeNaviType.CHANNEL, this.a.i), kotlin.o.a(HomeNaviType.DISCOVER, this.a.c), kotlin.o.a(HomeNaviType.ME, this.a.f), kotlin.o.a(HomeNaviType.CHAT, this.a.b)});
        List r6 = (List) r5.o();
        if (r6 != null) goto L5;
        r6 = r.m();
    L5:
        Iterator r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L12;
        final NaviItemV5 r1 = (NaviItemV5) r7.next();
        NaviItemViewV5 r2 = (NaviItemViewV5) r0.get(r1.getType());
        if (r2 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue(r2, "itemViews[itemData.type] ?: return@forEach");
        r2.setData(r1);
        r2.setOnClickListener(new g(this, r1));
        goto L7
    }

    @NotNull
    public final Function1<NaviItemV5, Unit> getOnItemClick() {
        Function1 r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onItemClick");
        return null;
    }

    public final void setOnItemClick(@NotNull Function1<? super NaviItemV5, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
