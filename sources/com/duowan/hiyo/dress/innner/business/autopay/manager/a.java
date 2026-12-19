package com.duowan.hiyo.dress.innner.business.autopay.manager;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.b0;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.framework.core.ui.dialog.frame.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.yy.framework.core.ui.dialog.frame.b<b0> {

    /* JADX INFO: renamed from: com.duowan.hiyo.dress.innner.business.autopay.manager.a$a, reason: collision with other inner class name */
    public static final class C0268a extends com.yy.framework.core.ui.dialog.frame.b.a<a, b0> {

        @NotNull
        private final Context l;

        public C0268a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ a a() {
            return l();
        }

        @NotNull
        public a l() {
            a r0 = new a();
            f(CommonExtensionsKt.d(300).intValue());
            e(CommonExtensionsKt.d(288).intValue());
            j(R.style.normal_yydialog);
            d(17);
            b0 r1 = b0.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …, false\n                )");
            b(r0, r1);
            return r0;
        }
    }

    public a() {
        super(g.E1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r2) {
        super.init(r2);
        if (r2 != null) goto L5;
        return;
    L5:
        r2.setCanceledOnTouchOutside(true);
        r2.setCancelable(true);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
