package com.yy.hiyo.videorecord.video.editvideoplayer;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.MainThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ycloud.api.common.BaseVideoView;
import com.ycloud.gpuimagefilter.filter.j0;
import com.ycloud.mediaprocess.k;
import com.ycloud.player.widget.MediaPlayerListener;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.videorecord.bean.EffectConfig;
import com.yy.hiyo.videorecord.e;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class d implements e {

    @Nullable
    private WeakReference<BaseVideoView> a;

    @NotNull
    private final String b;
    private final j c;

    @NotNull
    private final b d;

    @NotNull
    private final c e;
    private boolean f;

    public static final class a implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ d a;
        final /* synthetic */ e.a b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: com.yy.hiyo.videorecord.video.editvideoplayer.d$a$a, reason: collision with other inner class name */
        public static final class C2434a implements com.yy.hiyo.sticker.b {
            final /* synthetic */ e.a a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ d d;

            C2434a(e.a r1, String r2, String r3, d r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.yy.hiyo.sticker.b
            public void a() {
                this.a.onError();
            }

            @Override // com.yy.hiyo.sticker.b
            public void success(@Nullable String r7) {
                if (r7 == null) goto L5;
                String r0 = this.b;
                String r1 = this.c;
                d r2 = this.d;
                e.a r3 = this.a;
                EffectConfig r4 = new EffectConfig();
                r4.l(0);
                r4.n(1);
                r4.p(2);
                r4.m(r7);
                r4.k(r0);
                r4.j(r1);
                r2.i(r4);
                r3.onSuccess();
                return;
            }
        }

        a(d r1, e.a r2, String r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, "filePath");
            com.yy.hiyo.sticker.a r0 = (com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class);
            m.l(d.h(this.a), "onSucceed,[filePath:" + r7 + "] ", new Object[0]);
            r0.sb(r7, new C2434a(this.b, this.c, this.d, this.a));
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            m.l(d.h(this.a), "downLoadVenusFile onFailed,[msg:" + r4 + "] ", new Object[0]);
            this.b.onError();
        }
    }

    public static final class b implements View.OnClickListener {

        @Nullable
        private View.OnClickListener a;

        b() {
        }

        public final void a(@Nullable View.OnClickListener r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r2) {
            View.OnClickListener r0 = this.a;
            if (r0 == null) goto L6;
            r0.onClick(r2);
            return;
        }
    }

    public static final class c implements MediaPlayerListener {

        @Nullable
        private e.c a;

        @Nullable
        private e.b b;
        final /* synthetic */ d c;

        c(d r1) {
            this.c = r1;
        }

        public final void a(@Nullable e.c r1) {
            this.a = r1;
        }

        public final void b(@Nullable e.b r1) {
            this.b = r1;
        }

        @Override // com.ycloud.player.widget.MediaPlayerListener
        public void notify(@Nullable Message r5) {
            if (r5 == null) goto L4;
            Integer r6 = Integer.valueOf(r5.what);
        L6:
            if (r6 == null) goto L14;
            if (r6.intValue() != 1) goto L14;
            m.l(d.h(this.c), "PLAY_BUFFERING_START", new Object[0]);
            e.c r7 = this.a;
            if (r7 == null) goto L53;
            r7.onStart();
            return;
        L53:
            return;
        L14:
            if (r6 == null) goto L22;
            if (r6.intValue() != 4) goto L22;
            m.l(d.h(this.c), "PLAY_COMPLETED", new Object[0]);
            e.c r8 = this.a;
            if (r8 == null) goto L55;
            r8.onComplete();
            return;
        L55:
            return;
        L22:
            if (r6 == null) goto L28;
            if (r6.intValue() != 2) goto L28;
            m.l(d.h(this.c), "PLAY_BUFFERING_END", new Object[0]);
            return;
        L28:
            if (r6 == null) goto L36;
            if (r6.intValue() != (-1)) goto L36;
            m.l(d.h(this.c), "PLAY_ERROR", new Object[0]);
            e.c r9 = this.a;
            if (r9 == null) goto L58;
            r9.onError();
            return;
        L58:
            return;
        L36:
            if (r6 == null) goto L47;
            if (r6.intValue() != 3) goto L47;
            if (this.c.l() == true) goto L60;
            this.c.n(true);
            e.b r10 = this.b;
            if (r10 == null) goto L45;
            r10.onPrepared();
        L45:
            m.l(d.h(this.c), "PLAY_PREPARED", new Object[0]);
            return;
        L60:
            return;
        L47:
            if (r6 != null) goto L50;
            return;
        L50:
            if (r6.intValue() != 5) goto L62;
            m.l(d.h(this.c), "PLAY_BUFFERING_UPDATE", new Object[0]);
            return;
        L62:
            return;
        L4:
            r6 = null;
            goto L6
        }
    }

    public d() {
        this.b = "EditVideoPlayerSlot";
        this.c = u.k();
        this.d = new b();
        this.e = new c(this);
    }

    public static /* synthetic */ void e(d r0, String r1, String r2, e.a r3) {
        j(r0, r1, r2, r3);
    }

    public static /* synthetic */ void f(d r0) {
        k(r0);
    }

    public static /* synthetic */ void g(d r0, e.c r1) {
        m(r0, r1);
    }

    public static final /* synthetic */ String h(d r0) {
        return r0.b;
    }

    private static final void j(d r3, String r4, String r5, e.a r6) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$combinePath");
        Intrinsics.checkNotNullParameter(r5, "$backgroundPath");
        Intrinsics.checkNotNullParameter(r6, "$callback");
        m.l(r3.b, "combineVideo path=" + r4 + ", background=" + r5, new Object[0]);
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.videorecord.a.a;
        Intrinsics.checkNotNullExpressionValue(r1, "combine2");
        r0.c(r1, new a(r3, r6, r4, r5));
    }

    private static final void k(d r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        WeakReference<BaseVideoView> r0 = r3.a;
        if (r0 == null) goto L7;
        BaseVideoView r1 = r0.get();
        if (r1 == null) goto L7;
        r1.stopPlayback();
    L7:
        WeakReference<BaseVideoView> r2 = r3.a;
        if (r2 == null) goto L22;
        BaseVideoView r4 = r2.get();
        if (r4 == null) goto L22;
        if (r4.getParent() == null) goto L22;
        if ((r4.getParent() instanceof ViewGroup) == false) goto L22;
        ViewParent r5 = r4.getParent();     // Catch: Exception -> L17
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L17
        ((ViewGroup) r5).removeView(r4);     // Catch: Exception -> L17
    L17:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L22;
        throw e;
    L22:
        WeakReference<BaseVideoView> r6 = r3.a;
        if (r6 == null) goto L28;
        r6.clear();
        return;
    }

    private static final void m(d r1, e.c r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.f == false) goto L20;
        r1.e.a(r2);
        WeakReference<BaseVideoView> r3 = r1.a;
        if (r3 == null) goto L9;
        BaseVideoView r4 = r3.get();
        if (r4 == null) goto L9;
        r4.requestFocus();
    L9:
        WeakReference<BaseVideoView> r5 = r1.a;
        if (r5 == null) goto L14;
        BaseVideoView r6 = r5.get();
        if (r6 == null) goto L14;
        r6.start();
    L14:
        WeakReference<BaseVideoView> r7 = r1.a;
        if (r7 == null) goto L21;
        BaseVideoView r8 = r7.get();
        if (r8 == null) goto L22;
        r8.setVideoVolume(1.0f);
        return;
    L22:
        return;
    L21:
        return;
    }

    @Override // com.yy.hiyo.videorecord.e
    @MainThread
    public void a(@Nullable final e.c r2) {
        u.W(new com.yy.hiyo.videorecord.video.editvideoplayer.c(this, r2));
    }

    @Override // com.yy.hiyo.videorecord.e
    public void b(@NotNull final String r3, @NotNull final String r4, @NotNull final e.a r5) {
        Intrinsics.checkNotNullParameter(r3, "combinePath");
        Intrinsics.checkNotNullParameter(r4, "backgroundPath");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.c.execute(new com.yy.hiyo.videorecord.video.editvideoplayer.a(this, r3, r4, r5), 0);
    }

    @Override // com.yy.hiyo.videorecord.e
    public void c(@NotNull ViewGroup r6, @NotNull String r7, @NotNull e.b r8) {
        Intrinsics.checkNotNullParameter(r6, "parent");
        Intrinsics.checkNotNullParameter(r7, "path");
        Intrinsics.checkNotNullParameter(r8, "callback");
        boolean r2 = false;
        m.l(this.b, "create path=" + r7, new Object[0]);
        if (r7.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.c().U(com.yy.hiyo.videorecord.u.class)).Zo(false);
    L8:
        BaseVideoView r1 = new BaseVideoView(r6.getContext());
        r1.c(true);
        ViewGroup.LayoutParams r3 = new ViewGroup.LayoutParams(-1, -1);
        this.e.b(r8);
        r1.setMediaPlayerListener(this.e);
        r6.addView(r1, r3);
        if (r7.length() <= 0) goto L11;
        r2 = true;
    L11:
        if (r2 == false) goto L13;
        r1.setVideoPath(r7);
    L13:
        r1.setOnClickListener(this.d);
        this.a = new WeakReference(r1);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.e
    public void d(@NotNull com.yy.hiyo.videorecord.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        k r0 = new k(g.b);
        r0.h(r4.b(), r4.c(), r4.a());
        WeakReference<BaseVideoView> r5 = this.a;
        if (r5 == null) goto L8;
        BaseVideoView r6 = r5.get();
        if (r6 == null) goto L9;
        r6.setVFilters(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.videorecord.e
    public void destroy() {
        u.W(new com.yy.hiyo.videorecord.video.editvideoplayer.b(this));
    }

    public void i(@NotNull EffectConfig r8) {
        Intrinsics.checkNotNullParameter(r8, "config");
        WeakReference<BaseVideoView> r0 = this.a;
        if (r0 == null) goto L13;
        BaseVideoView r1 = r0.get();
        if (r1 == null) goto L14;
        m.l(this.b, "addEffect config=" + r8, new Object[0]);
        j0 r2 = r1.getPlayerFilterSessionWrapper();
        if (r2 == null) goto L15;
        com.yy.hiyo.videorecord.b r3 = com.yy.hiyo.videorecord.b.a;
        int r4 = r2.a(r3.b(r8.h()), "-1");
        HashMap r5 = new HashMap();
        r5.put(1, r8.e());
        if (r8.f() != 1) goto L11;
        r5.putAll(r3.a(r8));
    L11:
        r2.g(r4, r5);
        return;
    L15:
        return;
    L14:
        return;
    }

    public final boolean l() {
        return this.f;
    }

    public final void n(boolean r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.videorecord.e
    public void pause() {
        if (this.f == false) goto L10;
        WeakReference<BaseVideoView> r0 = this.a;
        if (r0 == null) goto L11;
        BaseVideoView r1 = r0.get();
        if (r1 == null) goto L12;
        r1.pause();
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.videorecord.e
    public void setOnClickListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d.a(r2);
    }
}
