package com.duowan.hiyo.dress.innner.business.diy.upload;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends com.yy.framework.core.ui.dialog.frame.b<com.duowan.hiyo.dress.databinding.c> {

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<f, com.duowan.hiyo.dress.databinding.c> {

        @NotNull
        private final Context l;

        @NotNull
        private final com.duowan.hiyo.dress.base.diy.bean.c m;

        @NotNull
        private final b n;

        @NotNull
        private final com.yy.base.event.kvo.helper.a o;

        @NotNull
        private final me.drakeet.multitype.f p;

        /* JADX INFO: renamed from: com.duowan.hiyo.dress.innner.business.diy.upload.f$a$a, reason: collision with other inner class name */
        public final class C0274a extends BaseItemBinder<String, com.duowan.hiyo.dress.innner.business.diy.upload.a> {
            final /* synthetic */ a b;

            public C0274a(a r1) {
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
            protected com.duowan.hiyo.dress.innner.business.diy.upload.a q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                return new com.duowan.hiyo.dress.innner.business.diy.upload.a(r4, null, 2, null);
            }
        }

        public a(@NotNull Context r2, @NotNull com.duowan.hiyo.dress.base.diy.bean.c r3, @NotNull b r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "callback");
            super(r2);
            this.l = r2;
            this.m = r3;
            this.n = r4;
            this.o = new com.yy.base.event.kvo.helper.a(this);
            this.p = new me.drakeet.multitype.f();
        }

        public static /* synthetic */ void l(com.duowan.hiyo.dress.databinding.c r0, a r1, View r2) {
            r(r0, r1, r2);
        }

        public static /* synthetic */ Class m(a r0, int r1, String r2) {
            return q(r0, r1, r2);
        }

        public static /* synthetic */ void n(com.duowan.hiyo.dress.databinding.c r0, a r1, View r2) {
            s(r0, r1, r2);
        }

        private static final Class q(a r0, int r1, String r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r2, "t");
            new C0274a(r0);
            return C0274a.class;
        }

        private static final void r(com.duowan.hiyo.dress.databinding.c r1, a r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "$layout");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            r1.d.setEnabled(false);
            r1.f.setEnabled(false);
            r2.n.b();
        }

        private static final void s(com.duowan.hiyo.dress.databinding.c r1, a r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "$layout");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            r1.d.setEnabled(false);
            r1.f.setEnabled(false);
            r2.n.a();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ f a() {
            return o();
        }

        @NotNull
        public f o() {
            f r0 = new f();
            f(CommonExtensionsKt.d(310).intValue());
            e(CommonExtensionsKt.d(456).intValue());
            j(R.style.normal_yydialog);
            d(17);
            com.duowan.hiyo.dress.databinding.c r1 = com.duowan.hiyo.dress.databinding.c.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …, false\n                )");
            p(r0, r1);
            return r0;
        }

        protected void p(@NotNull f r5, @NotNull final com.duowan.hiyo.dress.databinding.c r6) {
            Intrinsics.checkNotNullParameter(r5, "dialog");
            Intrinsics.checkNotNullParameter(r6, "layout");
            super.b(r5, r6);
            this.p.v(String.class).c(new me.drakeet.multitype.d[]{new C0274a(this)}).b(new c(this));
            YYTextView r7 = r6.h;
            Intrinsics.checkNotNullExpressionValue(r7, "layout.titleTv");
            k.D(r7, FontUtils.FontType.ROBOTO_BOLD);
            r6.g.setLayoutManager(new LinearLayoutManager(r6.b().getContext(), 1, false));
            r6.g.setAdapter(this.p);
            this.p.y(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData().getPublicRules());
            float r1 = 80;
            g.C(r6.c, this.m.b(), w0.d(r1), w0.d(r1));
            r6.d.setOnClickListener(new d(r6, this));
            r6.f.setOnClickListener(new e(r6, this));
        }
    }

    public interface b {
        void a();

        void b();
    }

    public f() {
        super(com.yy.framework.core.ui.dialog.frame.g.P1);
    }

    public static /* synthetic */ void w(Dialog r0, View r1) {
        x(r0, r1);
    }

    private static final void x(Dialog r0, View r1) {
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        super.init(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        com.duowan.hiyo.dress.databinding.c r0 = h();
        if (r0 == null) goto L8;
        r0.b.setOnClickListener(new com.duowan.hiyo.dress.innner.business.diy.upload.b(r3));
    L8:
        r3.setCanceledOnTouchOutside(false);
        r3.setCancelable(false);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
