package com.yy.im.pushnotify.im;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.g0;
import com.yy.im.databinding.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BlockWindow extends LifecycleWindow2 {

    @NotNull
    private final w f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final List<com.yy.im.pushnotify.im.a> h;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ BlockWindow a;

        public a(BlockWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BlockWindow.Kc(this.a);
        }
    }

    public BlockWindow(@Nullable Context r6, @Nullable g0 r7) {
        super(r6, r7, "BlockWindow");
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
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…sgWindowBinding::inflate)");
        this.f = r10;
        this.g = new me.drakeet.multitype.f();
        this.h = new ArrayList();
        r10.c.setRequestCallback(new d(this));
        Nc();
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

    public static /* synthetic */ void Ac(BlockWindow r0, int r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void Bc(Function1 r0, List r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void Cc(Function1 r0) {
        Sc(r0);
    }

    private static final void Ec(BlockWindow r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.refresh();
    }

    public static final /* synthetic */ me.drakeet.multitype.f Fc(BlockWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ w Ic(BlockWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ List Jc(BlockWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ void Kc(BlockWindow r0) {
        r0.refresh();
    }

    public static final /* synthetic */ void Mc(BlockWindow r0, com.yy.im.pushnotify.im.a r1) {
        r0.Uc(r1);
    }

    private final void Nc() {
        this.f.b.setAdapter(this.g);
        this.f.b.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.g.w(com.yy.im.pushnotify.im.a.class, c.g.a(new BlockWindow$initRecyclerView$1(this)));
        this.g.y(this.h);
    }

    private final void Oc(final Function1<? super List<com.yy.im.pushnotify.im.a>, Unit> r2) {
        u.q(new f(r2));
    }

    private static final void Sc(final Function1 r4) {
        Intrinsics.checkNotNullParameter(r4, "$callback");
        final List r0 = com.yy.base.utils.json.a.i(com.yy.base.utils.filestorage.b.l().t(true, "key_shield_im_float_msg_uid" + com.yy.appbase.account.b.n()), com.yy.im.pushnotify.im.a.class);
        u.W(new g(r4, r0));
    }

    private static final void Tc(Function1 r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullExpressionValue(r2, "uidList");
        r1.invoke(r2);
    }

    private final void Uc(com.yy.im.pushnotify.im.a r4) {
        int r0 = this.h.indexOf(r4);
        if (r0 == (-1)) goto L7;
        this.h.remove(r0);
        this.g.notifyItemRemoved(r0);
        Vc();
        if (this.h.isEmpty() == false) goto L7;
        this.f.c.showNoData();
    L7:
        h.a.a(r4.b());
    }

    private final void Vc() {
        u.q(new e(this));
    }

    private static final void Yc(BlockWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        String r5 = com.yy.base.utils.json.a.o(r4.h);
        com.yy.base.utils.filestorage.b.l().D(true, r5, "key_shield_im_float_msg_uid" + com.yy.appbase.account.b.n());
    }

    private final void refresh() {
        Oc(new AnonymousClass1(this));
    }

    public static /* synthetic */ void xc(BlockWindow r0) {
        Yc(r0);
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        super.onCreate();
        u.X(new a(this), 200);
    }
}
