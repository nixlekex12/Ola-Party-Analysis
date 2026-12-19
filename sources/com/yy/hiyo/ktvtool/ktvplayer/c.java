package com.yy.hiyo.ktvtool.ktvplayer;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.audioplay.f;
import com.yy.appbase.service.audioplay.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.KTVPlayerInfo;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.ktvtool.model.record.RecordCompleteDialog;
import downloader.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends l implements com.yy.hiyo.ktvtool.ktvplayer.a, f {

    @NotNull
    public static final a g = null;

    @Nullable
    private KTVPlayerWindow a;

    @Nullable
    private KTVPlayerInfo b;

    @Nullable
    private RecordCompleteDialog c;

    @Nullable
    private Runnable d;
    private int f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements e {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(@Nullable downloader.c r1) {
        }

        @Override // downloader.e
        public void c(@Nullable downloader.c r1, long r2, long r4) {
        }

        @Override // downloader.e
        public void d(@Nullable downloader.c r1, int r2, @Nullable String r3) {
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(@Nullable downloader.c r2) {
            KTVPlayerWindow r0 = c.uO(this.a);
            if (r0 == null) goto L13;
            d r1 = r0.getPage();
            if (r1 == null) goto L14;
            if (r2 == null) goto L8;
            String r3 = r2.d();
        L9:
            if (r3 != null) goto L11;
            r3 = "";
        L11:
            r1.v3(r3);
            return;
        L8:
            r3 = null;
            goto L9
        L14:
            return;
        }
    }

    static {
        g = new a(null);
    }

    public c(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void initView() {
        KTVPlayerWindow r0 = this.a;
        if (r0 == null) goto L19;
        d r1 = r0.getPage();
        if (r1 == null) goto L19;
        KTVPlayerInfo r2 = this.b;
        if (r2 == null) goto L9;
        String r3 = r2.getSongName();
    L10:
        KTVPlayerInfo r4 = this.b;
        if (r4 == null) goto L13;
        String r5 = r4.getSinger();
    L14:
        KTVPlayerInfo r6 = this.b;
        if (r6 == null) goto L17;
        String r7 = r6.getSongCover();
    L18:
        r1.w3(r3, r5, r7);
        goto L19
    L17:
        r7 = null;
        goto L18
    L13:
        r5 = null;
        goto L14
    L9:
        r3 = null;
    L19:
        KTVPlayerWindow r8 = this.a;
        if (r8 == null) goto L24;
        d r9 = r8.getPage();
        if (r9 == null) goto L24;
        r9.B3();
    L24:
        KTVPlayerInfo r10 = this.b;
        if (r10 == null) goto L27;
        String r11 = r10.getSongUrl();
    L29:
        if (r.e(r11) == true) goto L43;
        g r12 = wO();
        if (r12 == null) goto L33;
        r12.S8(this);
    L33:
        g r13 = wO();
        if (r13 == null) goto L40;
        KTVPlayerInfo r14 = this.b;
        if (r14 == null) goto L38;
        String r15 = r14.getSongUrl();
    L39:
        r13.play(r15);
        goto L40
    L38:
        r15 = null;
    L40:
        g r16 = wO();
        if (r16 == null) goto L43;
        r16.CA();
    L43:
        KTVPlayerInfo r17 = this.b;
        if (r17 == null) goto L46;
        String r18 = r17.getLyricUrl();
    L48:
        if (r.e(r18) == true) goto L50;
        vO();
    L50:
        this.d = null;
        return;
    L46:
        r18 = null;
        goto L48
    L27:
        r11 = null;
        goto L29
    }

    private final void n() {
        KTVPlayerWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    private final void showWindow() {
        KTVPlayerWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        KTVPlayerWindow r2 = new KTVPlayerWindow(r1, this);
        this.a = r2;
        this.mWindowMgr.r(r2, true);
    }

    public static /* synthetic */ void tO(c r0) {
        xO(r0);
    }

    public static final /* synthetic */ KTVPlayerWindow uO(c r0) {
        return r0.a;
    }

    private final void vO() {
        com.yy.hiyo.ktvtool.model.downloader.a r0 = com.yy.hiyo.ktvtool.model.downloader.a.a;
        String r1 = r0.e();
        KTVPlayerInfo r2 = this.b;
        if (r2 == null) goto L6;
        String r3 = r2.getSongId();
        if (r3 == null) goto L6;
    L7:
        String r4 = r0.j(r3);
        KTVPlayerInfo r5 = this.b;
        if (r5 == null) goto L10;
        String r6 = r5.getLyricUrl();
    L11:
        downloader.c.a r7 = new downloader.c.a(r6, r1, r4);
        r7.j(100);
        r7.m(true);
        r7.n(DownloadBussinessGroup.i);
        r7.q("lyric");
        r7.f(new b(this));
        downloader.c r8 = r7.a();
        Intrinsics.checkNotNullExpressionValue(r8, "builder.build()");
        r8.k();
        return;
    L10:
        r6 = null;
    L6:
        r3 = String.valueOf(System.currentTimeMillis());
        goto L7
    }

    private final g wO() {
        return (g) ServiceManagerProxy.getService(g.class);
    }

    private static final void xO(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.initView();
    }

    @Override // com.yy.hiyo.ktvtool.ktvplayer.a
    public void f() {
        n();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r5);
        if (r5.what != com.yy.hiyo.channel.b.d) goto L24;
        Bundle r0 = r5.getData();
        if (r0 == null) goto L25;
        Serializable r1 = r0.getSerializable("KTVPlayerInfo");
        Serializable r2 = r0.getSerializable("RecordCompleteDialog");
        if ((r1 instanceof KTVPlayerInfo) == false) goto L26;
        this.b = (KTVPlayerInfo) r1;
        int r6 = r5.arg1;
        this.f = r6;
        RecordCompleteDialog r3 = null;
        if (r6 == 1) goto L19;
        com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        if (r7 == null) goto L15;
        j r8 = r7.T0();
        if (r8 == null) goto L15;
        String r9 = r8.e();
    L17:
        if (r.e(r9) == true) goto L19;
        sendMessage(com.yy.appbase.a.d.g, -1, -1, r9);
    L15:
        r9 = null;
    L19:
        com.yy.base.logger.m.l("KTVPlayerController", "KTVPlayerInfo: " + this.b, new Object[0]);
        showWindow();
        if ((r2 instanceof RecordCompleteDialog) == false) goto L22;
        r3 = (RecordCompleteDialog) r2;
    L22:
        this.c = r3;
        this.d = new com.yy.hiyo.ktvtool.ktvplayer.b(this);
        return;
    L26:
        return;
    L25:
        return;
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onDataCapture(@Nullable byte[] r2) {
        KTVPlayerWindow r0 = this.a;
        if (r0 == null) goto L8;
        d r1 = r0.getPage();
        if (r1 == null) goto L9;
        r1.setMusicBarData(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onDurationChanged(int r2) {
        KTVPlayerWindow r0 = this.a;
        if (r0 == null) goto L8;
        d r1 = r0.getPage();
        if (r1 == null) goto L9;
        r1.setTotalTime(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onPlayComplete() {
        KTVPlayerWindow r0 = this.a;
        if (r0 == null) goto L8;
        d r1 = r0.getPage();
        if (r1 == null) goto L9;
        r1.B3();
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onProgressChanged(int r2) {
        KTVPlayerWindow r0 = this.a;
        if (r0 == null) goto L8;
        d r1 = r0.getPage();
        if (r1 == null) goto L9;
        r1.H3(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onStateChanged(int r7) {
        boolean r0 = true;
        g r4 = wO();
        if (r7 != 3) goto L11;
        if (r4 == null) goto L6;
        FragmentActivity r5 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r5, "activity");
        r4.m8(true, r5);
    L6:
        KTVPlayerWindow r1 = this.a;
        if (r1 == null) goto L18;
        d r2 = r1.getPage();
        if (r2 == null) goto L18;
        r2.C3();
    L18:
        KTVPlayerWindow r3 = this.a;
        if (r3 == null) goto L33;
        d r6 = r3.getPage();
        if (r6 != null) goto L23;
        return;
    L23:
        if (r7 == 2) goto L31;
        if (r7 == 3) goto L31;
        if (r7 == 4) goto L31;
        if (r7 == 5) goto L31;
        r0 = false;
    L31:
        r6.setSeekBarEnable(r0);
        return;
    L33:
        return;
    L11:
        if (r4 == null) goto L13;
        FragmentActivity r8 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r8, "activity");
        r4.m8(false, r8);
    L13:
        KTVPlayerWindow r9 = this.a;
        if (r9 == null) goto L18;
        d r10 = r9.getPage();
        if (r10 == null) goto L18;
        r10.t3();
        goto L18
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r1) {
        super.onWindowAttach(r1);
        KTVPlayerWindow r2 = this.a;
        if (r2 == null) goto L8;
        d r3 = r2.getPage();
        if (r3 == null) goto L9;
        r3.J3();
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        g r0 = wO();
        if (r0 == null) goto L5;
        r0.release();
    L5:
        KTVPlayerWindow r1 = this.a;
        if (r1 == null) goto L11;
        d r3 = r1.getPage();
        if (r3 == null) goto L11;
        r3.K3();
    L11:
        if (Intrinsics.c(r2, this.a) == false) goto L18;
        this.a = null;
        if (this.f != 1) goto L19;
        RecordCompleteDialog r4 = this.c;
        if (r4 == null) goto L20;
        Intrinsics.e(r4);
        r4.show();
        return;
    L20:
        return;
    L19:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        Runnable r2 = this.d;
        if (r2 == null) goto L6;
        u.W(r2);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.ktvplayer.a
    public void pause() {
        KTVPlayerWindow r0 = this.a;
        if (r0 == null) goto L7;
        d r1 = r0.getPage();
        if (r1 == null) goto L7;
        r1.B3();
    L7:
        g r2 = wO();
        if (r2 == null) goto L11;
        r2.pause();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.ktvplayer.a
    public void resume() {
        KTVPlayerWindow r0 = this.a;
        if (r0 == null) goto L7;
        d r1 = r0.getPage();
        if (r1 == null) goto L7;
        r1.C3();
    L7:
        g r2 = wO();
        if (r2 == null) goto L11;
        r2.resume();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.ktvplayer.a
    public void seekTo(int r2) {
        g r0 = wO();
        if (r0 == null) goto L5;
        r0.seekTo(r2);
    L5:
        g r3 = wO();
        if (r3 == null) goto L9;
        r3.resume();
        return;
    }
}
