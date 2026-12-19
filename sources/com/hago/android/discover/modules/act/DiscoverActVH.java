package com.hago.android.discover.modules.act;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.hago.android.discover.databinding.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.extension.c;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.cactivity.base.service.d;
import com.yy.hiyo.cactivity.base.service.h;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverActVH extends BaseItemBinder.ViewHolder<com.hago.android.discover.data.a> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final b b;

    @NotNull
    private final d c;

    @NotNull
    private final h d;

    public static final class a {

        /* JADX INFO: renamed from: com.hago.android.discover.modules.act.DiscoverActVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0390a extends BaseItemBinder<com.hago.android.discover.data.a, DiscoverActVH> {
            C0390a() {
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
            protected DiscoverActVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                b r8 = b.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…rItemActBinding::inflate)");
                return new DiscoverActVH(r8);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = b.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.hago.android.discover.data.a, DiscoverActVH> a() {
            return new C0390a();
        }
    }

    static {
        f = new a(null);
    }

    public DiscoverActVH(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b());
        this.b = r3;
        this.c = (d) ServiceManagerProxy.getService(d.class);
        this.d = ((d) ServiceManagerProxy.getService(d.class)).VG();
        r3.b().setOnClickListener(new com.hago.android.discover.modules.act.a(this));
        YYTextView r4 = r3.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvBookNum");
        k.H(r4);
    }

    public static /* synthetic */ void s(DiscoverActVH r0, View r1) {
        t(r0, r1);
    }

    private static final void t(DiscoverActVH r10, View r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        r10.d.b(r10.getData().a().a(), ActItemSource.Discover.getValue());
        com.yy.hiyo.cactivity.base.report.a.l(com.yy.hiyo.cactivity.base.report.a.a, "discover_activity_click", null, r10.getData().a().a(), 0, com.yy.hiyo.cactivity.base.bean.b.b(r10.getData().a()), 8, null);
    }

    public static final /* synthetic */ d u(DiscoverActVH r0) {
        return r0.c;
    }

    public static final /* synthetic */ b v(DiscoverActVH r0) {
        return r0.b;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        com.yy.hiyo.cactivity.base.report.a.l(com.yy.hiyo.cactivity.base.report.a.a, "discover_activity_show", null, getData().a().a(), 0, com.yy.hiyo.cactivity.base.bean.b.b(getData().a()), 8, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.hago.android.discover.data.a r1) {
        w(r1);
    }

    public void w(@NotNull final com.hago.android.discover.data.a r7) {
        Intrinsics.checkNotNullParameter(r7, "itemData");
        super.setData(r7);
        com.yy.hiyo.cactivity.base.bean.a r0 = r7.a();
        this.b.j.setText(r0.n());
        g.C(this.b.f, r0.e(), 160, 89);
        this.c.Q().a(r0.m(), new AnonymousClass1(this, r7));
        this.b.g.r3(r0.l(), r0.k());
        ArrayList r8 = new ArrayList();
        Iterator<T> r1 = r0.c().iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L12;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        UserInfo r5 = (UserInfo) r3;
        if (r2 >= 4) goto L11;
        String r6 = r5.avatar;
        Intrinsics.checkNotNullExpressionValue(r6, "userInfo.avatar");
        r8.add(r6);
    L11:
        r2 = r4;
        goto L4
    L12:
        this.b.c.h(r8, "", 1);
        this.b.i.setText(String.valueOf(r0.b()));
    }
}
