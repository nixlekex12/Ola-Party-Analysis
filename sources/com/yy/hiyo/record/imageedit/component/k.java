package com.yy.hiyo.record.imageedit.component;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.record.imageedit.presenter.ImageExportPresenter;
import com.yy.hiyo.record.imageedit.presenter.NewImageEditPresenter;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class k extends com.yy.hiyo.record.imageedit.component.a {

    @NotNull
    public static final a i = null;
    private TextView g;

    @Nullable
    private m0 h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public k() {
    }

    public static /* synthetic */ void k(k r0, View r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void l(k r0, com.yy.hiyo.record.data.a r1) {
        o(r0, r1);
    }

    private final void m() {
        NewImageEditPresenter r0 = f();
        Intrinsics.e(r0);
        DefaultWindow r1 = r0.getWindow();
        if (r1 == null) goto L5;
        com.yy.framework.core.ui.dialog.frame.h r2 = r1.getDialogLinkManager();
    L6:
        if (r2 == null) goto L8;
        r2.a();
    L8:
        this.h = null;
        return;
    L5:
        r2 = null;
        goto L6
    }

    private static final void n(k r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.mvp.base.h r4 = r2.e();
        Intrinsics.e(r4);
        ImageExportPresenter r5 = (ImageExportPresenter) r4.getPresenter(ImageExportPresenter.class);
        NewImageEditPresenter r6 = r2.f();
        Intrinsics.e(r6);
        List<com.yy.hiyo.record.imageedit.model.b> r7 = r6.af().f();
        if (r7 != null) goto L8;
    L11:
        boolean r0 = true;
    L12:
        if (r0 == true) goto L14;
        r5.jf(r7);
    L14:
        com.yy.hiyo.videorecord.utils.a.a.f("next_click");
        return;
    L8:
        if (r7.isEmpty() == true) goto L11;
        r0 = false;
        goto L12
    }

    private static final void o(k r5, com.yy.hiyo.record.data.a r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.base.logger.m.l("ImageExportComponent", "exportStateLiveData " + r6.b(), new Object[0]);
        long r0 = r6.b();
        if (r0 != 6) goto L6;
        r5.p(r6.a());
        return;
    L6:
        if (r0 != 5) goto L11;
        r5.m();
        if (r6.c() <= 0) goto L16;
    L9:
        com.yy.hiyo.mvp.base.h r7 = r5.e();
        Intrinsics.e(r7);
        ToastUtils.l(r7.getContext(), r6.c());
        return;
    L16:
        return;
    L11:
        if (r0 != 4) goto L18;
        r5.m();
        if (r6.c() > 0) goto L9;
        return;
    }

    private final void p(int r5) {
        NewImageEditPresenter r0 = f();
        Intrinsics.e(r0);
        DefaultWindow r1 = r0.getWindow();
        if (r1 == null) goto L5;
        com.yy.framework.core.ui.dialog.frame.h r2 = r1.getDialogLinkManager();
    L6:
        if (r2 == null) goto L18;
        m0 r3 = this.h;
        boolean r4 = false;
        if (r3 != null) goto L10;
    L12:
        if (r4 == false) goto L18;
        m0 r6 = this.h;
        if (r6 == null) goto L23;
        r6.j(r5);
        return;
    L23:
        return;
    L10:
        if (r2.j() != r3.getId()) goto L12;
        r4 = true;
    L18:
        if (this.h != null) goto L24;
        m0 r7 = new m0();
        this.h = r7;
        if (r2 == null) goto L25;
        Intrinsics.e(r7);
        r2.x(r7);
        return;
    L25:
        return;
    L24:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    @NotNull
    public String c() {
        return "ImageExportComponent";
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    public void g() {
        ViewGroup r0 = d();
        Intrinsics.e(r0);
        View r1 = r0.findViewById(R.id.simple_title_right_txt);
        Intrinsics.checkNotNullExpressionValue(r1, "mRootView!!.findViewById…d.simple_title_right_txt)");
        TextView r2 = (TextView) r1;
        this.g = r2;
        if (r2 != null) goto L5;
        Intrinsics.x("mExportBtn");
        r2 = null;
    L5:
        r2.setOnClickListener(new i(this));
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    public void h() {
        com.yy.hiyo.mvp.base.h r0 = e();
        Intrinsics.e(r0);
        t<com.yy.hiyo.record.data.a> r1 = ((ImageExportPresenter) r0.getPresenter(ImageExportPresenter.class)).nf();
        com.yy.hiyo.mvp.base.h r2 = e();
        Intrinsics.e(r2);
        r1.j(r2, new j(this));
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    public void j() {
        super.j();
        this.h = null;
    }
}
