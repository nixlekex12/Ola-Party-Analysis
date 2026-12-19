package com.yy.hiyo.channel.listentogether;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.channel.base.databinding.w;
import com.yy.hiyo.newchannellist.TabType;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.SongChannel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ListenTogetherWindow extends LifecycleWindow2 {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.hiyo.mvp.base.h f;
    private final ListenTogetherVM g;

    @NotNull
    private final Adapter h;

    @NotNull
    private final w i;

    @SourceDebugExtension
    private final class Adapter extends RecyclerView.Adapter<c> {

        @NotNull
        private final List<SongChannel> i;
        final /* synthetic */ ListenTogetherWindow j;

        public Adapter(ListenTogetherWindow r1) {
            this.j = r1;
            this.i = new ArrayList();
        }

        @NotNull
        public final List<SongChannel> getData() {
            return this.i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.i.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            r((c) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NotNull c r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            r2.u(r3, this.i.get(r3));
        }

        @NotNull
        public c s(@NotNull ViewGroup r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "parent");
            Context r0 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            com.yy.hiyo.channel.base.databinding.f r7 = com.yy.hiyo.channel.base.databinding.f.c(r2, r5, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(parent.co…TogetherBinding::inflate)");
            c r8 = new c(r7);
            r8.w(new ListenTogetherWindow$Adapter$onCreateViewHolder$1$1(this));
            return r8;
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r0, e);
            LayoutInflater r1 = LayoutInflater.from(r0);
            Intrinsics.checkNotNullExpressionValue(r1, "from(context)");
            r7 = com.yy.hiyo.channel.base.databinding.f.c(r1, r5, false);
            goto L7
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static abstract class b {

        public static final class a extends b {

            @NotNull
            private final List<SongChannel> a;

            public a(@NotNull List<SongChannel> r2) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                super(null);
                this.a = r2;
            }

            @NotNull
            public final List<SongChannel> a() {
                return this.a;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.listentogether.ListenTogetherWindow$b$b, reason: collision with other inner class name */
        public static final class C1393b extends b {

            @NotNull
            public static final C1393b a = null;

            static {
                a = new C1393b();
            }

            private C1393b() {
                super(null);
            }
        }

        public static final class c extends b {

            @NotNull
            public static final c a = null;

            static {
                a = new c();
            }

            private c() {
                super(null);
            }
        }

        public static final class d extends b {

            @NotNull
            public static final d a = null;

            static {
                a = new d();
            }

            private d() {
                super(null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public ListenTogetherWindow(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull com.yy.hiyo.channel.listentogether.a r7) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "controller");
        super(r6, r7, "ListenTogetherWindow");
        this.f = r6;
        this.g = (ListenTogetherVM) wc(ListenTogetherVM.class);
        this.h = new Adapter(this);
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r4 = true;
    L7:
        w r10 = w.c(r3, r8, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…TogetherBinding::inflate)");
        this.i = r10;
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r11 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        if (r8 != null) goto L14;
        r1 = false;
    L14:
        r10 = w.c(r11, r8, r1);
        goto L15
    }

    public static /* synthetic */ void Ac(Function1 r0, Object r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void Bc(ListenTogetherWindow r0, int r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Cc(ListenTogetherWindow r0) {
        Mc(r0);
    }

    public static /* synthetic */ void Ec(ListenTogetherWindow r0, i r1) {
        Oc(r0, r1);
    }

    public static final /* synthetic */ w Fc(ListenTogetherWindow r0) {
        return r0.i;
    }

    public static final /* synthetic */ Adapter Ic(ListenTogetherWindow r0) {
        return r0.h;
    }

    private static final void Jc(ListenTogetherWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Activity r4 = k.n(r2);
        if (r4 == null) goto L6;
        r4.onBackPressed();
    L6:
        if (r2.f.yr().containsValue("main") == false) goto L9;
        com.yy.hiyo.newhome.v5.d.a.b((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), TabType.HOT, null, 2, null);
        return;
    }

    private static final void Kc(ListenTogetherWindow r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L6;
        r1.g.Ze();
        return;
    }

    private static final void Mc(ListenTogetherWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g.Ze();
    }

    private static final void Nc(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void Oc(ListenTogetherWindow r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.g.Ze();
    }

    public static /* synthetic */ void xc(ListenTogetherWindow r0, View r1) {
        Jc(r0, r1);
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        this.i.f.setNavOnClickListener(new d(this));
        this.i.d.showLoadingWithBG(-1);
        this.i.d.setRequestCallback(new e(this));
        this.i.d.setNoDataCallback(new f(this));
        t<b> r0 = this.g.Ye();
        final Function1<b, Unit> r1 = new AnonymousClass4(this);
        r0.j(this, new g(r1));
        GridLayoutManager r2 = new GridLayoutManager(getContext(), 2);
        YYRecyclerView r3 = this.i.b;
        r3.setAdapter(this.h);
        r3.setLayoutManager(r2);
        this.i.c.T(new h(this));
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        if (this.f.yr().containsValue("main") == false) goto L5;
        String r0 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_listen_together_list_show").p("click_source", r0));
        return;
    L5:
        r0 = "2";
        goto L6
    }
}
