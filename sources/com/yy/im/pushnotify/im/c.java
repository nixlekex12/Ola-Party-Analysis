package com.yy.im.pushnotify.im;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.x0;
import com.yy.im.databinding.o;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends BaseVH<com.yy.im.pushnotify.im.a> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final o d;

    @Nullable
    private Function1<? super com.yy.im.pushnotify.im.a, Unit> f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.pushnotify.im.c$a$a, reason: collision with other inner class name */
        public static final class C2628a extends BaseItemBinder<com.yy.im.pushnotify.im.a, c> {
            final /* synthetic */ Function1<com.yy.im.pushnotify.im.a, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C2628a(Function1<? super com.yy.im.pushnotify.im.a, Unit> r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected c q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                o r4 = o.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                c r5 = new c(r4);
                c.x(r5, this.b);
                return r5;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.pushnotify.im.a, c> a(@Nullable Function1<? super com.yy.im.pushnotify.im.a, Unit> r2) {
            return new C2628a(r2);
        }
    }

    public static final class b implements t {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            UserInfoKS r6 = (UserInfoKS) r.j0(r5);
            if (r6 == null) goto L6;
            c r0 = this.a;
            com.yy.base.imageloader.g.C(r0.y().d, r6.avatar, 50, 50);
            r0.y().g.setText(r6.nick);
            return;
        }
    }

    static {
        g = new a(null);
    }

    public c(@NotNull o r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYLinearLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
    }

    private static final void A(c r0, com.yy.im.pushnotify.im.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        Function1<? super com.yy.im.pushnotify.im.a, Unit> r3 = r0.f;
        if (r3 == null) goto L6;
        r3.invoke(r1);
        return;
    }

    public static /* synthetic */ void w(c r0, com.yy.im.pushnotify.im.a r1, View r2) {
        A(r0, r1, r2);
    }

    public static final /* synthetic */ void x(c r0, Function1 r1) {
        r0.f = r1;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.im.pushnotify.im.a) r1);
    }

    @NotNull
    public final o y() {
        return this.d;
    }

    public void z(@NotNull final com.yy.im.pushnotify.im.a r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r7.b(), new b(this));
        this.d.c.setText(x0.l(R.string.tips_im_float_msg_block_time, new Object[]{com.yy.base.utils.d.a.a(r7.a(), "yyyyMMdd")}));
        this.d.b.setOnClickListener(new com.yy.im.pushnotify.im.b(this, r7));
    }
}
