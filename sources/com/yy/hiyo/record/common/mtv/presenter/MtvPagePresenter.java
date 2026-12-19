package com.yy.hiyo.record.common.mtv.presenter;

import com.live.party.R;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.i0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.record.frame.FrameMainPresenter;
import com.yy.hiyo.record.record.page.RecordPagePresenter;
import com.yy.hiyo.record.record.viewmodel.RecordPresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class MtvPagePresenter extends BasePresenter<h> {

    @NotNull
    public static final a c = null;
    private boolean a;
    private boolean b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ MtvPagePresenter a;

        b(MtvPagePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            ((RecordPresenter) this.a.getMvpContext().getPresenter(RecordPresenter.class)).B1();
            if (com.yy.hiyo.record.model.a.a.e() == false) goto L5;
            v.r().b(com.yy.appbase.a.I, 1000);
            return;
        L5:
            ((RecordPagePresenter) this.a.getMvpContext().getPresenter(RecordPagePresenter.class)).lf();
        }
    }

    static {
        c = new a(null);
    }

    public MtvPagePresenter() {
    }

    private final void af() {
        i0 r0 = new i0.d().f(x0.k(R.string.record_exit_confirm)).g(x0.k(R.string.record_exit_cancel)).j(x0.k(R.string.record_exit_confirm_tips)).i(1).d(new b(this)).a();
        new com.yy.framework.core.ui.dialog.frame.h(getMvpContext().getContext()).x(r0);
    }

    public final void Xe() {
        m.l("MtvPagePresenter", "dispatchMtvPageByEntryMTVMode==== " + this.b, new Object[0]);
        if (this.b == false) goto L5;
        return;
    L5:
        com.yy.hiyo.record.model.a r2 = com.yy.hiyo.record.model.a.a;
        if (r2.f() == false) goto L8;
        this.b = true;
    L8:
        MusicInfo r5 = r2.g();
        m.l("MtvPagePresenter", "dispatchMtvPageByEntryMTVMode==== " + r5, new Object[0]);
        if (r5 != null) goto L12;
    L10:
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).lf();
        return;
    L12:
        if (g.N(com.yy.base.g.b) == true) goto L16;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).lf();
        r2.h();
        return;
    L16:
        if (r.e(r5.getSongId()) == true) goto L21;
        if (r.e(r5.getLocalPath()) == false) goto L21;
        MtvMusiclPresenter r0 = (MtvMusiclPresenter) getMvpContext().getPresenter(MtvMusiclPresenter.class);
        String r3 = r5.getSongId();
        Intrinsics.e(r3);
        r0.yf(r3);
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).kf();
    L23:
        r2.h();
        return;
    L21:
        if (r.e(r5.getLocalPath()) == true) goto L10;
        this.a = true;
        ((MtvMusiclPresenter) getMvpContext().getPresenter(MtvMusiclPresenter.class)).zf(r5);
        goto L23
    }

    public final boolean Ye() {
        long r1 = ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).cf();
        long r3 = ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).df();
        m.l("MtvPagePresenter", "handleBackKeyEvent=== " + r1 + "  " + r3, new Object[0]);
        if (r1 == 8) goto L5;
    L27:
        return false;
    L5:
        if (r3 != 1) goto L12;
        if (com.yy.hiyo.record.model.a.a.f() == false) goto L9;
        v.r().b(com.yy.appbase.a.I, 1000);
    L10:
        return true;
    L9:
        ((FrameMainPresenter) getMvpContext().getPresenter(FrameMainPresenter.class)).ef().n(4L);
        goto L10
    L12:
        if (r3 != 2) goto L16;
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).lf();
        ((MtvMusiclPresenter) getMvpContext().getPresenter(MtvMusiclPresenter.class)).m794if();
        return true;
    L16:
        if (r3 != 3) goto L27;
        int r2 = ((RecordPresenter) getMvpContext().getPresenter(RecordPresenter.class)).D0();
        m.l("MtvPagePresenter", "back=== " + r2, new Object[0]);
        if (r2 != 1) goto L20;
    L25:
        af();
    L26:
        return true;
    L20:
        if (r2 == 4) goto L25;
        if (com.yy.hiyo.record.model.a.a.e() == false) goto L24;
        v.r().b(com.yy.appbase.a.I, 1000);
        goto L26
    L24:
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).lf();
        goto L26
    }

    public final boolean Ze() {
        return this.a;
    }
}
