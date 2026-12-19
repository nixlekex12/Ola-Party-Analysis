package com.yy.hiyo.record.videoedit.component;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.record.videoedit.viewmodel.VideoEditPresenter;
import com.yy.hiyo.record.videoedit.viewmodel.VideoEditUIComponentPresenter;
import com.yy.hiyo.record.videoedit.viewmodel.VideoExportPresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class q extends com.yy.hiyo.record.videoedit.component.a {

    @NotNull
    public static final a j = null;
    private TextView f;

    @Nullable
    private m0 g;

    @NotNull
    private String h;
    private long i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public q() {
        this.h = "0";
        this.i = 4;
    }

    public static /* synthetic */ void h(q r0, View r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void i(q r0, com.yy.hiyo.record.data.a r1) {
        l(r0, r1);
    }

    private final void j() {
        com.yy.hiyo.mvp.base.h r0 = c();
        Intrinsics.e(r0);
        DefaultWindow r1 = ((VideoEditUIComponentPresenter) r0.getPresenter(VideoEditUIComponentPresenter.class)).getWindow();
        if (r1 == null) goto L5;
        com.yy.framework.core.ui.dialog.frame.h r2 = r1.getDialogLinkManager();
    L6:
        if (r2 == null) goto L8;
        r2.a();
    L8:
        this.g = null;
        return;
    L5:
        r2 = null;
        goto L6
    }

    private static final void k(q r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.hiyo.mvp.base.h r8 = r6.c();
        Intrinsics.e(r8);
        VideoExportPresenter r0 = (VideoExportPresenter) r8.getPresenter(VideoExportPresenter.class);
        com.yy.hiyo.mvp.base.h r9 = r6.c();
        Intrinsics.e(r9);
        VideoEditPresenter r10 = (VideoEditPresenter) r9.getPresenter(VideoEditPresenter.class);
        com.yy.hiyo.mvp.base.h r1 = r6.c();
        Intrinsics.e(r1);
        r0.ff(((VideoEditUIComponentPresenter) r1.getPresenter(VideoEditUIComponentPresenter.class)).getSelectMusicLiveData().f(), r10.ff(), r10.df(), r10.Ze(), r10.cf());
        if (Intrinsics.c(r6.h, "6") == false) goto L11;
        long r11 = r6.i;
        if (r11 != 4) goto L9;
        com.yy.hiyo.videorecord.utils.b r12 = com.yy.hiyo.videorecord.utils.b.a;
        String r13 = "group_video_editing_done_click";
    L7:
        r12.a(r13);
        return;
    L9:
        if (r11 != 8) goto L14;
        r12 = com.yy.hiyo.videorecord.utils.b.a;
        r13 = "group_caraoke_songs_record_send";
        goto L7
    L14:
        return;
    L11:
        com.yy.hiyo.videorecord.utils.a.a.f("video_editing_done_click");
    }

    private static final void l(q r5, com.yy.hiyo.record.data.a r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.base.logger.m.l("VideoEditPresenter", "exportStateLiveData " + r6.b(), new Object[0]);
        long r0 = r6.b();
        if (r0 != 6) goto L6;
        r5.o(r6.a());
        return;
    L6:
        if (r0 != 5) goto L11;
        r5.j();
        if (r6.c() <= 0) goto L20;
    L9:
        com.yy.hiyo.mvp.base.h r7 = r5.c();
        Intrinsics.e(r7);
        ToastUtils.l(r7.getContext(), r6.c());
        return;
    L20:
        return;
    L11:
        if (r0 != 4) goto L22;
        r5.j();
        if (r6.c() <= 0) goto L23;
        com.yy.hiyo.record.model.a r1 = com.yy.hiyo.record.model.a.a;
        if (r1.e() == false) goto L17;
        return;
    L17:
        if (r1.d() == false) goto L9;
        return;
    L23:
        return;
    }

    private final void o(int r5) {
        com.yy.hiyo.mvp.base.h r0 = c();
        Intrinsics.e(r0);
        DefaultWindow r1 = ((VideoEditUIComponentPresenter) r0.getPresenter(VideoEditUIComponentPresenter.class)).getWindow();
        if (r1 == null) goto L5;
        com.yy.framework.core.ui.dialog.frame.h r2 = r1.getDialogLinkManager();
    L6:
        if (r2 == null) goto L18;
        m0 r3 = this.g;
        boolean r4 = false;
        if (r3 != null) goto L10;
    L12:
        if (r4 == false) goto L18;
        m0 r6 = this.g;
        if (r6 == null) goto L23;
        r6.j(r5);
        return;
    L23:
        return;
    L10:
        if (r2.j() != r3.getId()) goto L12;
        r4 = true;
    L18:
        if (this.g != null) goto L24;
        m0 r7 = new m0();
        this.g = r7;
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

    @Override // com.yy.hiyo.record.videoedit.component.a
    @NotNull
    public String a() {
        return "VideoExportComponent";
    }

    @Override // com.yy.hiyo.record.videoedit.component.a
    public void e() {
        ViewGroup r0 = b();
        Intrinsics.e(r0);
        View r1 = r0.findViewById(R.id.mEditExportBtn);
        Intrinsics.checkNotNullExpressionValue(r1, "mRootView!!.findViewById(R.id.mEditExportBtn)");
        this.f = (TextView) r1;
        com.yy.hiyo.record.model.a r2 = com.yy.hiyo.record.model.a.a;
        TextView r3 = null;
        if (r2.e() == false) goto L10;
        TextView r4 = this.f;
        if (r4 != null) goto L7;
        Intrinsics.x("mExportBtn");
        r4 = null;
    L7:
        int r5 = R.string.export_and_share;
    L8:
        r4.setText(x0.k(r5));
    L15:
        TextView r6 = this.f;
        if (r6 != null) goto L18;
        Intrinsics.x("mExportBtn");
    L19:
        r3.setOnClickListener(new p(this));
        return;
    L18:
        r3 = r6;
        goto L19
    L10:
        if (r2.d() == false) goto L15;
        r4 = this.f;
        if (r4 != null) goto L14;
        Intrinsics.x("mExportBtn");
        r4 = null;
    L14:
        r5 = R.string.btn_group_video_send;
        goto L8
    }

    @Override // com.yy.hiyo.record.videoedit.component.a
    public void f() {
        com.yy.hiyo.mvp.base.h r0 = c();
        Intrinsics.e(r0);
        t<com.yy.hiyo.record.data.a> r1 = ((VideoExportPresenter) r0.getPresenter(VideoExportPresenter.class)).hf();
        com.yy.hiyo.mvp.base.h r2 = c();
        Intrinsics.e(r2);
        r1.j(r2, new o(this));
    }

    public final void m(long r1) {
        this.i = r1;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.h = r2;
    }
}
