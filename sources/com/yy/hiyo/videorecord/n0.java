package com.yy.hiyo.videorecord;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.videorecord.view.BasicVideoRecordWindow;
import java.io.File;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class n0 extends com.yy.framework.core.k implements m, j {

    @Nullable
    private BasicVideoRecordWindow a;
    private int b;
    private int c;
    private int d;
    private boolean f;
    private boolean g;
    private int h;

    public static final class a implements com.yy.appbase.service.w.a {
        final /* synthetic */ n0 a;

        a(n0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.w.a
        public void a(int r2) {
            n0.wO(this.a, r2);
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ n0 a;

        b(n0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            n0.xO(this.a);
        }
    }

    public static final class c implements o {
        final /* synthetic */ n0 a;

        c(n0 r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(String r0, n0 r1) {
            b(r0, r1);
        }

        private static final void b(String r4, n0 r5) {
            Intrinsics.checkNotNullParameter(r4, "$path");
            Intrinsics.checkNotNullParameter(r5, "this$0");
            if (new File(r4).exists() == false) goto L6;
            com.yy.base.logger.m.l("VideoRecordController", "takePicture back path:" + r4, new Object[0]);
            Message r0 = Message.obtain();
            r0.what = com.yy.framework.core.f.c;
            Bundle r1 = new Bundle();
            Intent r2 = new Intent();
            r2.putExtra("key_image_path", r4);
            r1.putInt("requestCode", 3);
            r1.putInt("resultCode", -1);
            r1.putParcelable(RemoteMessageConst.DATA, r2);
            r0.setData(r1);
            r5.sendMessageSync(r0);
            n0.vO(r5);
            return;
        }

        @Override // com.yy.hiyo.videorecord.o
        public void H1(@NotNull final String r3) {
            Intrinsics.checkNotNullParameter(r3, "path");
            final n0 r0 = this.a;
            com.yy.base.taskexecutor.u.W(new o0(r3, r0));
        }
    }

    public n0(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.f = true;
        this.h = 60;
    }

    private static final void AO(int r3, String r4, String r5, n0 r6) {
        Intrinsics.checkNotNullParameter(r4, "$tempFilePath");
        Intrinsics.checkNotNullParameter(r5, "$coverPath");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.y;
        r0.arg1 = 1;
        r0.arg2 = r3;
        r0.obj = r.g(new String[]{r4, r5});
        r6.sendMessage(r0);
        BasicVideoRecordWindow r7 = r6.a;
        if (r7 == null) goto L5;
        r7.Kc();
    L5:
        r6.BO();
    }

    private final void BO() {
        Wo();
        sendMessage(com.yy.hiyo.camera.base.ablum_select.a.b);
    }

    private static final void CO(String r3, String r4, n0 r5) {
        Intrinsics.checkNotNullParameter(r3, "$filepath");
        Intrinsics.checkNotNullParameter(r4, "$coverPath");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.y;
        r0.obj = r.g(new String[]{r3, r4});
        r5.sendMessage(r0);
    }

    private final void DO() {
        r0.p.a().u();
    }

    private final void EO(ViewGroup r3) {
        r0.p.a().T(r3, this.c);
    }

    private final void FO() {
        r0.p.a().U(this);
    }

    private final void GO() {
        r0.p.a().W(new c(this));
    }

    private final void Xq() {
        this.b = 0;
        this.c = 0;
        this.f = true;
        this.g = false;
    }

    private final void showWindow() {
        zO();
        if (this.a != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new BasicVideoRecordWindow(r1, this, "BasicVideoRecordWindow");
    L5:
        BasicVideoRecordWindow r0 = this.a;
        if (r0 == null) goto L8;
        this.mWindowMgr.n(r0, false);
    L8:
        this.mWindowMgr.r(this.a, true);
        BasicVideoRecordWindow r2 = this.a;
        if (r2 == null) goto L12;
        r2.setMode(this.d);
        return;
    }

    public static /* synthetic */ void tO(String r0, String r1, n0 r2) {
        CO(r0, r1, r2);
    }

    public static /* synthetic */ void uO(int r0, String r1, String r2, n0 r3) {
        AO(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void vO(n0 r0) {
        r0.BO();
    }

    public static final /* synthetic */ void wO(n0 r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void xO(n0 r0) {
        r0.showWindow();
    }

    private final void yO() {
        String r0 = com.yy.base.env.l.z();
        Intrinsics.checkNotNullExpressionValue(r0, "getVoiceRoomId()");
        if (r0.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.d.g);
        return;
    L9:
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final void zO() {
        a r0 = new a(this);
        com.yy.appbase.service.w r1 = (com.yy.appbase.service.w) getServiceManager().U(com.yy.appbase.service.w.class);
        if (r1 == null) goto L6;
        r1.e7(r0);
        return;
    }

    @Override // com.yy.hiyo.videorecord.m
    public void Gc() {
        if (this.g == false) goto L5;
        r0.p.a().P();
        return;
    L5:
        BasicVideoRecordWindow r0 = this.a;
        if (r0 == null) goto L8;
        r0.Kc();
    L8:
        ToastUtils.l(this.mContext, R.string.publish_bbs_video_duration_limit);
    }

    @Override // com.yy.hiyo.videorecord.j
    public void M1(int r5) {
        int r0 = this.h;
        if (r5 <= r0) goto L5;
        return;
    L5:
        if (r5 < 3) goto L7;
        boolean r1 = true;
    L8:
        this.g = r1;
        BasicVideoRecordWindow r2 = this.a;
        if (r2 == null) goto L12;
        r2.ed((r5 * 100.0f) / r0, r5);
    L12:
        if (r5 != this.h) goto L18;
        TI();
        BasicVideoRecordWindow r6 = this.a;
        if (r6 == null) goto L19;
        r6.setShotState(2);
        return;
    L19:
        return;
    L18:
        return;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.yy.hiyo.videorecord.m
    public void Op(int r1, int r2) {
        this.b = r2;
    }

    @Override // com.yy.hiyo.videorecord.j
    public void S6(@NotNull final String r2, @NotNull final String r3, final int r4) {
        Intrinsics.checkNotNullParameter(r2, "tempFilePath");
        Intrinsics.checkNotNullParameter(r3, "coverPath");
        com.yy.base.taskexecutor.u.W(new l0(r4, r2, r3, this));
    }

    @Override // com.yy.hiyo.videorecord.m
    public void TI() {
        r0.p.a().v();
    }

    @Override // com.yy.hiyo.videorecord.m
    public void Ui() {
        if (this.c != 0) goto L5;
        int r0 = 1;
    L6:
        this.c = r0;
        r0.p.a().V();
        return;
    L5:
        r0 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.m
    public void Wo() {
        BasicVideoRecordWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.hiyo.videorecord.j
    public void Wv(@NotNull final String r3, @NotNull final String r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "filepath");
        Intrinsics.checkNotNullParameter(r4, "coverPath");
        com.yy.base.logger.m.l("VideoRecordController", "onRecordEnd filepath:" + r3, new Object[0]);
        com.yy.base.taskexecutor.u.W(new m0(r3, r4, this));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != com.yy.appbase.a.w) goto L11;
        yO();
        int r4 = r3.arg1;
        this.d = r4;
        if (r4 != 1) goto L8;
    L6:
        showWindow();
        return;
    L8:
        if (com.yy.appbase.permission.helper.e.z(getActivity()) == true) goto L6;
        com.yy.appbase.permission.helper.e.K(getActivity(), com.yy.base.utils.x0.k(R.string.publish_video_record_permission), new b(this));
        return;
    L11:
        if (r0 != com.yy.appbase.a.x) goto L21;
        BasicVideoRecordWindow r5 = this.a;
        if (r5 == null) goto L22;
        com.yy.framework.core.ui.f r1 = this.mWindowMgr;
        if (r1 == null) goto L17;
        r1.p(false, r5);
    L17:
        this.a = null;
        return;
    L22:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r1) {
        super.onWindowAttach(r1);
        BasicVideoRecordWindow r2 = this.a;
        if (r2 == null) goto L8;
        ViewGroup r3 = r2.getVideoContiner();
        if (r3 == null) goto L9;
        EO(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.a) == false) goto L6;
        this.a = null;
        DO();
        Xq();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r1) {
        super.onWindowHidden(r1);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
    }

    @Override // com.yy.hiyo.videorecord.j
    public void v1() {
    }

    @Override // com.yy.hiyo.videorecord.m
    public void wA() {
        if (this.b != 1) goto L5;
        this.f = true;
        FO();
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_pic_take_click");
        String r2 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("take_type", r2));
        return;
    L5:
        GO();
        r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_pic_take_click");
        r2 = "1";
        goto L6
    }
}
