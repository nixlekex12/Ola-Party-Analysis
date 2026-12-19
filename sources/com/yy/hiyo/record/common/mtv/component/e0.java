package com.yy.hiyo.record.common.mtv.component;

import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.record.common.component.RecordUIComponentPresenter;
import com.yy.hiyo.record.common.mtv.presenter.MtvMusiclPresenter;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.record.page.RecordPagePresenter;
import com.yy.hiyo.record.view.MusicDownloadCircleProgress;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e0 extends com.yy.hiyo.record.common.mtv.component.a {

    @NotNull
    public static final a n = null;

    @Nullable
    private MtvMusiclPresenter k;

    @Nullable
    private MusicDownloadCircleProgress l;

    @Nullable
    private YYTextView m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new a(null);
    }

    public e0() {
    }

    public static /* synthetic */ void A(e0 r0) {
        M(r0);
    }

    public static /* synthetic */ void B(e0 r0, MusicInfo r1) {
        J(r0, r1);
    }

    public static /* synthetic */ void C(e0 r0, Ref$FloatRef r1, Ref$FloatRef r2) {
        H(r0, r1, r2);
    }

    public static /* synthetic */ void D(e0 r0, List r1) {
        I(r0, r1);
    }

    public static /* synthetic */ void E(e0 r0) {
        K(r0);
    }

    public static /* synthetic */ void F(e0 r0) {
        L(r0);
    }

    private final void G(List<MtvMusiclPresenter.b> r13) {
        MusicDownloadCircleProgress r0 = this.l;
        Intrinsics.e(r0);
        if (r0.getVisibility() == 0) goto L6;
        com.yy.base.logger.m.l("MtvTopFuntionComponent", "music download is invisisable", new Object[0]);
        return;
    L6:
        Iterator<T> r14 = r13.iterator();
        long r5 = 0;
        long r7 = 0;
    L8:
        if (r14.hasNext() == false) goto L21;
        MtvMusiclPresenter.b r1 = (MtvMusiclPresenter.b) r14.next();
        if (com.yy.base.utils.r.e(r1.d()) == true) goto L18;
        if (r1.f() <= 0) goto L15;
        r5 = r5 + r1.f();
    L15:
        if (r1.b() <= 0) goto L18;
        r7 = r7 + r1.b();
    L18:
        if (r1.c() == false) goto L8;
        com.yy.hiyo.mvp.base.h r15 = i();
        Intrinsics.e(r15);
        ((RecordPagePresenter) r15.getPresenter(RecordPagePresenter.class)).lf();
        return;
    L21:
        com.yy.base.logger.m.l("MtvTopFuntionComponent", " CALC PROGERSS  " + r5 + ' ' + r7, new Object[0]);
        if (r5 <= 0) goto L28;
        final Ref$FloatRef r16 = new Ref$FloatRef();
        float r2 = r7;
        float r3 = r5;
        r16.element = (r2 * 360.0f) / r3;
        final Ref$FloatRef r4 = new Ref$FloatRef();
        r4.element = (r2 * 100.0f) / r3;
        r16.element = Math.max(Math.min(360.0f, r16.element), 1.0f);
        com.yy.base.taskexecutor.u.W(new d0(this, r16, r4));
        return;
    }

    private static final void H(e0 r2, Ref$FloatRef r3, Ref$FloatRef r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$newProgress");
        Intrinsics.checkNotNullParameter(r4, "$perProgress");
        MusicDownloadCircleProgress r0 = r2.l;
        Intrinsics.e(r0);
        r0.setVisibility(0);
        MusicDownloadCircleProgress r1 = r2.l;
        Intrinsics.e(r1);
        r1.setSweepAngle(r3.element);
        YYTextView r5 = r2.m;
        Intrinsics.e(r5);
        r5.setVisibility(0);
        YYTextView r6 = r2.m;
        Intrinsics.e(r6);
        r6.setText(x0.l(R.string.short_tips_ktv_download, new Object[]{String.valueOf((int) r4.element)}));
    }

    private static final void I(e0 r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2.size() <= 0) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.G(r2);
        return;
    }

    private static final void J(e0 r2, MusicInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L6;
        com.yy.hiyo.mvp.base.h r0 = r2.i();
        Intrinsics.e(r0);
        ((RecordUIComponentPresenter) r0.getPresenter(RecordUIComponentPresenter.class)).setSelectMusicEntry(r3);
        com.yy.hiyo.mvp.base.h r4 = r2.i();
        Intrinsics.e(r4);
        ((RecordPagePresenter) r4.getPresenter(RecordPagePresenter.class)).m798if();
        com.yy.hiyo.videorecord.utils.a.a.f("MTV_preview_page_show");
        return;
    }

    private static final void K(e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        MusicDownloadCircleProgress r0 = r2.l;
        Intrinsics.e(r0);
        r0.setSweepAngle(0.0f);
        MusicDownloadCircleProgress r1 = r2.l;
        Intrinsics.e(r1);
        r1.setVisibility(4);
        YYTextView r3 = r2.m;
        Intrinsics.e(r3);
        r3.setVisibility(4);
        YYTextView r4 = r2.m;
        Intrinsics.e(r4);
        r4.setText("0%");
    }

    private static final void L(e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        MusicDownloadCircleProgress r0 = r2.l;
        Intrinsics.e(r0);
        r0.setSweepAngle(0.0f);
        MusicDownloadCircleProgress r1 = r2.l;
        Intrinsics.e(r1);
        r1.setVisibility(0);
        YYTextView r3 = r2.m;
        Intrinsics.e(r3);
        r3.setVisibility(4);
        YYTextView r4 = r2.m;
        Intrinsics.e(r4);
        r4.setText("0%");
    }

    private static final void M(e0 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        MusicDownloadCircleProgress r0 = r3.l;
        Intrinsics.e(r0);
        r0.setSweepAngle(0.0f);
        MusicDownloadCircleProgress r1 = r3.l;
        Intrinsics.e(r1);
        r1.setVisibility(4);
        YYTextView r2 = r3.m;
        Intrinsics.e(r2);
        r2.setVisibility(4);
        YYTextView r4 = r3.m;
        Intrinsics.e(r4);
        r4.setText(x0.l(R.string.short_tips_ktv_download, new Object[]{"0"}));
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void N9() {
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void b(long r1) {
    }

    @Override // com.yy.hiyo.record.common.component.a
    @NotNull
    public String f() {
        return "MtvTopFuntionComponent";
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void o() {
        ViewGroup r0 = h();
        Intrinsics.e(r0);
        this.l = (MusicDownloadCircleProgress) r0.findViewById(R.id.cyDownloadProgress);
        ViewGroup r1 = h();
        Intrinsics.e(r1);
        this.m = (YYTextView) r1.findViewById(R.id.mDownloadProTxt);
        MusicDownloadCircleProgress r2 = this.l;
        Intrinsics.e(r2);
        r2.setVisibility(4);
        YYTextView r3 = this.m;
        Intrinsics.e(r3);
        r3.setVisibility(4);
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void p() {
        com.yy.hiyo.mvp.base.h r0 = i();
        Intrinsics.e(r0);
        MtvMusiclPresenter r1 = (MtvMusiclPresenter) r0.getPresenter(MtvMusiclPresenter.class);
        this.k = r1;
        Intrinsics.e(r1);
        com.yy.appbase.safelivedata.a<List<MtvMusiclPresenter.b>> r2 = r1.rf();
        com.yy.hiyo.mvp.base.h r3 = i();
        Intrinsics.e(r3);
        r2.j(r3, new z(this));
        MtvMusiclPresenter r4 = this.k;
        Intrinsics.e(r4);
        com.yy.appbase.safelivedata.a<MusicInfo> r5 = r4.jf();
        com.yy.hiyo.mvp.base.h r6 = i();
        Intrinsics.e(r6);
        r5.j(r6, new a0(this));
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void t() {
        com.yy.base.taskexecutor.u.W(new b0(this));
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void v() {
        com.yy.base.taskexecutor.u.W(new y(this));
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void w() {
        com.yy.base.taskexecutor.u.W(new c0(this));
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void ya() {
    }
}
