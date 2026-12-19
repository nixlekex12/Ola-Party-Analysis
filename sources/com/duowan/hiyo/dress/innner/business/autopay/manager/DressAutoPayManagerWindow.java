package com.duowan.hiyo.dress.innner.business.autopay.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.databinding.c0;
import com.duowan.hiyo.dress.innner.business.autopay.manager.viewholder.DressAutoPayMallVH;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressAutoPayManagerWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final c0 a;

    @NotNull
    private final f b;

    @NotNull
    private final List<com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a> c;

    @NotNull
    private b d;

    @NotNull
    private c f;

    public static final class a extends BaseItemBinder<com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a, DressAutoPayMallVH> {
        final /* synthetic */ DressAutoPayManagerWindow b;

        a(DressAutoPayManagerWindow r1) {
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
        protected DressAutoPayMallVH q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
            Intrinsics.checkNotNullParameter(r7, "inflater");
            Intrinsics.checkNotNullParameter(r8, "parent");
            return new DressAutoPayMallVH(r8, DressAutoPayManagerWindow.Ac(this.b), null, 4, null);
        }
    }

    public static final class b implements com.duowan.hiyo.dress.innner.business.autopay.manager.c {
        final /* synthetic */ DressAutoPayManagerWindow a;

        b(DressAutoPayManagerWindow r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.autopay.manager.c
        public boolean a(int r4) {
            if (DressAutoPayManagerWindow.xc(this.a).isEmpty() == false) goto L5;
            return false;
        L5:
            if (r4 < DressAutoPayManagerWindow.xc(this.a).size()) goto L8;
            return false;
        L8:
            if (r4 != 0) goto L11;
            return true;
        L11:
            return !Intrinsics.c(((com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a) DressAutoPayManagerWindow.xc(this.a).get(r4 - 1)).c(), ((com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a) DressAutoPayManagerWindow.xc(this.a).get(r4)).c());
        }

        @Override // com.duowan.hiyo.dress.innner.business.autopay.manager.c
        @NotNull
        public String b(int r2) {
            if (r2 >= 0) goto L4;
            return "";
        L4:
            if (r2 < DressAutoPayManagerWindow.xc(this.a).size()) goto L7;
            return "";
        L7:
            return ((com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a) DressAutoPayManagerWindow.xc(this.a).get(r2)).c();
        }
    }

    public static final class c implements com.duowan.hiyo.dress.innner.business.autopay.manager.viewholder.a {
        final /* synthetic */ DressAutoPayManagerWindow a;

        public static final class a implements x {
            final /* synthetic */ Function1<Boolean, Unit> a;
            final /* synthetic */ DressAutoPayManagerWindow b;
            final /* synthetic */ com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a c;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function1<? super Boolean, Unit> r1, DressAutoPayManagerWindow r2, com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.ui.dialog.x
            public void a() {
                this.a.invoke(Boolean.TRUE);
                DressAutoPayManagerWindow.uc(this.b, this.c);
                com.duowan.hiyo.dress.innner.business.hiido.b.a.b(this.c.a().getIdKey().b(), this.c.e());
            }

            @Override // com.yy.appbase.ui.dialog.x
            public void cancel() {
                this.a.invoke(Boolean.FALSE);
                com.duowan.hiyo.dress.innner.business.hiido.b.a.a(this.c.a().getIdKey().b(), this.c.e());
            }
        }

        c(DressAutoPayManagerWindow r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.autopay.manager.viewholder.a
        public void a(boolean r5, @NotNull com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a r6, @NotNull Function1<? super Boolean, Unit> r7) {
            Intrinsics.checkNotNullParameter(r6, "mall");
            Intrinsics.checkNotNullParameter(r7, "callback");
            e0 r0 = new e0();
            r0.p(false);
            r0.u(false);
            if (r5 == false) goto L6;
            DressAutoPayManagerWindow.Bc(this.a, r6);
            r7.invoke(Boolean.TRUE);
            return;
        L6:
            String r8 = x0.l(R.string.dress_auto_pay_change_tips, new Object[]{x0.k(R.string.dress_auto_pay_change_tips_close)});
            Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.dress…to_pay_change_tips, text)");
            r0.q(r8);
            r0.n(new a(r7, this.a, r6));
            this.a.getDialogLinkManager().x(r0);
            com.duowan.hiyo.dress.innner.business.hiido.b.a.h(r6.a().getIdKey().b(), r6.e());
        }
    }

    public DressAutoPayManagerWindow(@Nullable Context r14, @NotNull final com.duowan.hiyo.dress.innner.business.autopay.manager.b r15) {
        Intrinsics.checkNotNullParameter(r15, "callBacks");
        super(r14, r15, "DressAutoPayWindow");
        ViewGroup r16 = getBaseLayer();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        boolean r2 = true;
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L9
        if (r16 == null) goto L6;
        boolean r5 = true;
    L7:
        c0 r17 = c0.c(r4, r16, r5);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r17, "bindingInflate(baseLayer…yManagerBinding::inflate)");
        this.a = r17;
        this.b = new f();
        this.c = new ArrayList();
        this.d = new b(this);
        this.f = new c(this);
        k.k(r17.b, 0, new AnonymousClass1(r15), 1, null);
        k.k(r17.c, 0, new AnonymousClass2(this), 1, null);
        Ec();
        Fc();
        return;
    L6:
        r5 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r3 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        if (r16 != null) goto L14;
        r2 = false;
    L14:
        r17 = c0.c(r3, r16, r2);
        goto L15
    }

    public static final /* synthetic */ c Ac(DressAutoPayManagerWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ void Bc(DressAutoPayManagerWindow r0, com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a r1) {
        r0.Ic(r1);
    }

    private final void Cc(final com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a r4) {
        ((com.duowan.hiyo.dress.innner.business.autopay.a) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.autopay.a.class)).nN(r4.f(), new DressAutoPayManagerWindow$closeMgrRenew$1(r4));
    }

    private final void Ec() {
        f r0 = this.b;
        r0.w(com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a.class, new a(this));
        r0.y(this.c);
        YYRecyclerView r1 = this.a.d;
        r1.setAdapter(this.b);
        r1.addItemDecoration(new d(this.d));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void Fc() {
        this.a.f.showLoading();
        ((com.duowan.hiyo.dress.innner.business.autopay.a) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.autopay.a.class)).le(new DressAutoPayManagerWindow$loadData$1(this));
    }

    private final void Ic(final com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a r4) {
        ((com.duowan.hiyo.dress.innner.business.autopay.a) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.autopay.a.class)).aj(r4.f(), new DressAutoPayManagerWindow$openMgrRenew$1(r4));
    }

    public static final /* synthetic */ void uc(DressAutoPayManagerWindow r0, com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a r1) {
        r0.Cc(r1);
    }

    public static final /* synthetic */ f wc(DressAutoPayManagerWindow r0) {
        return r0.b;
    }

    public static final /* synthetic */ List xc(DressAutoPayManagerWindow r0) {
        return r0.c;
    }

    @NotNull
    public final c0 getVb() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
