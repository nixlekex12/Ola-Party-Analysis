package com.yy.hiyo.record.record.page;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.record.common.component.RecordUIComponentPresenter;
import com.yy.hiyo.record.common.component.g0;
import com.yy.hiyo.record.common.component.i;
import com.yy.hiyo.record.common.component.j0;
import com.yy.hiyo.record.common.component.r0;
import com.yy.hiyo.record.common.component.x;
import com.yy.hiyo.record.common.mtv.component.e0;
import com.yy.hiyo.record.common.mtv.component.g;
import com.yy.hiyo.record.record.frame.FrameMainPresenter;
import com.yy.hiyo.record.record.viewmodel.RecordPresenter;
import com.yy.hiyo.videorecord.databinding.c;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends YYFrameLayout implements com.yy.hiyo.record.record.viewmodel.a {

    @NotNull
    public static final a h = null;

    @NotNull
    private final h a;

    @NotNull
    private RecordPagePresenter b;

    @NotNull
    private RecordPresenter c;

    @NotNull
    private FrameMainPresenter d;

    @NotNull
    private String f;

    @NotNull
    private final c g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public b(@NotNull h r5) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super(r5.getContext());
        this.a = r5;
        this.b = (RecordPagePresenter) r5.getPresenter(RecordPagePresenter.class);
        this.c = (RecordPresenter) r5.getPresenter(RecordPresenter.class);
        this.d = (FrameMainPresenter) r5.getPresenter(FrameMainPresenter.class);
        this.f = "0";
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        c r7 = c.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ewrecordBinding::inflate)");
        this.g = r7;
        hc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = c.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(b r0, Long r1) {
        lc(r0, r1);
    }

    private final void hc() {
        initView();
    }

    private final void initView() {
        YYFrameLayout r0 = this.g.l;
        if (r0 == null) goto L5;
        this.c.lf(r0, this);
    L5:
        jc();
        pc(false);
        Long r1 = this.d.ef().f();
        if (r1 != null) goto L8;
    L9:
        m.w("CameraRecordPage", "mode yi null please init first", new Object[0]);
        this.b.Ye(1);
    L10:
        this.d.ef().j(this.a, new com.yy.hiyo.record.record.page.a(this));
        mc();
        return;
    L8:
        if (((int) r1.longValue()) >= 1) goto L10;
        goto L9
    }

    private final void jc() {
        RecordPagePresenter r0 = this.b;
        YYConstraintLayout r1 = this.g.D;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mUILayoutContianer");
        r0.qf(r1);
        this.b.Xe(new r0());
        this.b.Xe(new i());
        this.b.Xe(new x());
        this.b.Xe(new g0());
        this.b.Xe(new j0());
        this.b.Xe(new com.yy.hiyo.record.common.mtv.component.x());
        this.b.Xe(new e0());
        this.b.Xe(new g());
    }

    private static final void lc(b r5, Long r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        if (r6.longValue() <= 0) goto L6;
        r5.b.Ye(r6.longValue());
        return;
    }

    private final void mc() {
        com.yy.hiyo.record.common.component.a r0 = this.b.af("TopFunctionComponent");
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.record.common.component.TopFunctionComponent");
        com.yy.hiyo.record.common.component.a r1 = this.b.af("RecordProgressComponent");
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.record.common.component.RecordProgressComponent");
        StatusBarManager r2 = StatusBarManager.INSTANCE;
        Context r3 = getContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
        r2.offsetView((Activity) r3, ((r0) r0).J());
        Context r4 = getContext();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.app.Activity");
        r2.offsetView((Activity) r4, ((j0) r1).E());
    }

    @Override // com.yy.hiyo.record.record.viewmodel.a
    public void G5(int r2) {
        this.b.G5(r2);
    }

    @Override // com.yy.hiyo.record.record.viewmodel.a
    public void H3(int r3, @NotNull String r4, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "filepath");
        Intrinsics.checkNotNullParameter(r5, "coverPath");
        if (l.E() == false) goto L5;
        ToastUtils.q(com.yy.base.g.b, "录制完成", 0);
    L5:
        RecordUIComponentPresenter r7 = (RecordUIComponentPresenter) this.a.getPresenter(RecordUIComponentPresenter.class);
        Bundle r0 = new Bundle();
        r0.putString("extra_video_path", r4);
        r0.putString("extra_video_cover_path", r5);
        r0.putSerializable("extra_music_info", r7.Ze().f());
        r0.putLong("extra_video_from", this.b.cf());
        r0.putString("extra_page_source", this.f);
        r0.putInt("extra_mask_id", r3);
        ((RecordPresenter) this.a.getPresenter(RecordPresenter.class)).onPause();
        this.b.mf();
        v.r().e(com.yy.appbase.a.H, r0);
    }

    @Override // com.yy.hiyo.record.record.viewmodel.a
    public void M1(int r2) {
        if (r2 < com.yy.hiyo.record.model.a.a.a()) goto L5;
        this.b.nf();
        this.c.stopRecord();
        return;
    L5:
        this.b.pf(r2);
    }

    @NotNull
    public final h getMvpContext() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.record.record.viewmodel.a
    public void i2(int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "filepath");
        if (w1.j0(r5) == true) goto L5;
        m.l("CameraRecordPage", "endTakePhoto Failed??", new Object[0]);
        return;
    L5:
        if (l.E() == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, "拍照成功", 0);
    L7:
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.N;
        r0.obj = r5;
        r0.arg1 = r4;
        Bundle r6 = new Bundle();
        r6.putString("extra_page_source", this.f);
        r0.setData(r6);
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.record.record.viewmodel.a
    public void kb() {
        this.b.N9();
    }

    public final void pc(boolean r5) {
        int r1 = 0;
        m.l("CameraRecordPage", "showSureViewBg shwo " + r5, new Object[0]);
        YYView r0 = this.g.y;
        if (r0 == null) goto L12;
        if (r5 == true) goto L6;
        r1 = 8;
        if (r0.getVisibility() == 8) goto L14;
    L10:
        r0.setVisibility(r1);
        return;
    L14:
        return;
    L6:
        if (r0.getVisibility() != 0) goto L10;
        return;
    }

    public final void setPageSource(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "source");
        this.f = r3;
        Map<String, com.yy.hiyo.record.common.component.a> r0 = this.b.bf();
        if (r.g(r0) == true) goto L8;
        Iterator<Map.Entry<String, com.yy.hiyo.record.common.component.a>> r1 = r0.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        r1.next().getValue().y(r3);
        goto L6
    L10:
        return;
    }

    @Override // com.yy.hiyo.record.record.viewmodel.a
    public void v1() {
    }
}
