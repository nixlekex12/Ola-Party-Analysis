package com.yy.hiyo.plugintools.throwthunder.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.plugintools.databinding.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ThrowThunderResultDialog extends com.yy.framework.core.ui.dialog.frame.b<r> {

    @Nullable
    private UserInfo n;
    private boolean o;
    private boolean p;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<ThrowThunderResultDialog, r> {

        @NotNull
        private final Context l;

        @Nullable
        private UserInfo m;
        private boolean n;
        private boolean o;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ ThrowThunderResultDialog a() {
            return l();
        }

        @NotNull
        public ThrowThunderResultDialog l() {
            ThrowThunderResultDialog r0 = new ThrowThunderResultDialog();
            f(CommonExtensionsKt.d(300).intValue());
            e(CommonExtensionsKt.d(314).intValue());
            j(R.style.normal_yydialog);
            d(17);
            r r1 = r.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(LayoutInflater.from(context), null, false)");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull ThrowThunderResultDialog r3, @NotNull r r4) {
            Intrinsics.checkNotNullParameter(r3, "dialog");
            Intrinsics.checkNotNullParameter(r4, "layout");
            super.b(r3, r4);
            UserInfo r5 = this.m;
            if (r5 == null) goto L6;
            ThrowThunderResultDialog.x(r3, r5, this.n, this.o);
            return;
        }

        @NotNull
        public final a n(@NotNull UserInfo r2, boolean r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "user");
            this.m = r2;
            this.n = r3;
            this.o = r4;
            return this;
        }
    }

    public ThrowThunderResultDialog() {
        super(g.N);
    }

    public static /* synthetic */ void w(Dialog r0, View r1) {
        y(r0, r1);
    }

    public static final /* synthetic */ void x(ThrowThunderResultDialog r0, UserInfo r1, boolean r2, boolean r3) {
        r0.z(r1, r2, r3);
    }

    private static final void y(Dialog r0, View r1) {
        if (r0 == null) goto L5;
        r0.dismiss();
        return;
    }

    private final void z(UserInfo r1, boolean r2, boolean r3) {
        this.n = r1;
        this.o = r2;
        this.p = r3;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r8) {
        super.init(r8);
        final r r0 = h();
        if (r0 == null) goto L26;
        r0.c.setOnClickListener(new e(r8));
        UserInfo r9 = this.n;
        if (r9 == null) goto L24;
        r0.f.setText(r9.nick);
        if (((int) r9.sex.longValue()) != ESexType.ESTFemale.getValue()) goto L9;
        int r1 = R.drawable.icon_avatar_default_female;
    L10:
        com.yy.hiyo.plugintools.throwthunder.e r2 = com.yy.hiyo.plugintools.throwthunder.e.a;
        Long r3 = r9.uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.uid");
        r2.b(r3.longValue(), new ThrowThunderResultDialog$init$1$2$1(r0));
        float r4 = 90;
        com.yy.base.imageloader.g.F(r0.d.getCircleImageView(), r9.avatar, w0.d(r4), w0.d(r4), x0.e(r1));
        if (this.p == false) goto L15;
        r0.h.setText(x0.k(R.string.throw_thunder_result_fail_title));
        YYTextView r10 = r0.g;
        int r5 = R.string.throw_thunder_result_fail_content4;
    L13:
        r10.setText(x0.k(r5));
        goto L24
    L15:
        if (this.o == false) goto L23;
        Long r11 = r9.uid;
        long r6 = com.yy.appbase.account.b.n();
        if (r11 != null) goto L20;
    L22:
        r0.h.setText(x0.k(R.string.throw_thunder_result_fail_title2));
        r10 = r0.g;
        r5 = R.string.throw_thunder_result_fail_content2;
        goto L13
    L20:
        if (r11.longValue() != r6) goto L22;
        r0.h.setText(x0.k(R.string.throw_thunder_result_fail_title));
        r10 = r0.g;
        r5 = R.string.throw_thunder_result_fail_content1;
        goto L13
    L23:
        r0.h.setText(x0.k(R.string.throw_thunder_result_fail_title));
        r10 = r0.g;
        r5 = R.string.throw_thunder_result_fail_content3;
        goto L13
    L9:
        r1 = R.drawable.icon_avatar_default_male;
    L24:
        DyResLoader r12 = DyResLoader.a;
        RecycleImageView r7 = r0.b;
        com.yy.hiyo.dyres.inner.d r13 = com.yy.hiyo.plugintools.a.t;
        Intrinsics.checkNotNullExpressionValue(r13, "throw_thunder_result_bg");
        r12.f(r7, r13);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
