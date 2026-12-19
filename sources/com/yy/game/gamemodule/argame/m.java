package com.yy.game.gamemodule.argame;

import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.utils.w1;
import com.yy.hiyo.game.framework.bean.ShareParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.game.VideoData;
import net.ihago.bbs.srv.mgr.ShareGameVideoReq;
import net.ihago.bbs.srv.mgr.ShareGameVideoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    @NotNull
    public static final a f = null;
    private boolean a;
    private boolean b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @NotNull
    private String e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ m a;
        final /* synthetic */ q b;

        b(m r1, q r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void e(q r0, m r1) {
            f(r0, r1);
        }

        private static final void f(q r1, m r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1 == null) goto L6;
            r1.a(m.e(r2), m.b(r2));
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            q r5 = this.b;
            if (r5 == null) goto L9;
            if (r4 == null) goto L7;
            String r0 = r4.toString();
            if (r0 == null) goto L7;
        L8:
            r5.onFailed(r3, r0);
        L7:
            r0 = "upload cover failed";
        L9:
            com.yy.base.logger.m.l("GameVideoShareModel", "uploadCover, onFailure, code=" + r3 + ", ex=" + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r4) {
            com.yy.base.logger.m.l("GameVideoShareModel", "uploadCover, onSuccess", new Object[0]);
            m.g(this.a, true);
            m r0 = this.a;
            Intrinsics.e(r4);
            String r5 = r4.mUrl;
            Intrinsics.checkNotNullExpressionValue(r5, "request!!.mUrl");
            m.f(r0, r5);
            if (m.d(this.a) == true) goto L5;
            return;
        L5:
            if (m.c(this.a) == false) goto L9;
            final q r6 = this.b;
            final m r1 = this.a;
            com.yy.base.taskexecutor.u.W(new n(r6, r1));
            return;
        }
    }

    public static final class c implements com.yy.appbase.service.oos.b {
        final /* synthetic */ m a;
        final /* synthetic */ q b;

        c(m r1, q r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void e(q r0, m r1) {
            f(r0, r1);
        }

        private static final void f(q r1, m r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1 == null) goto L6;
            r1.a(m.e(r2), m.b(r2));
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            q r5 = this.b;
            if (r5 == null) goto L9;
            if (r4 == null) goto L7;
            String r0 = r4.toString();
            if (r0 == null) goto L7;
        L8:
            r5.onFailed(r3, r0);
        L7:
            r0 = "upload video failed";
        L9:
            com.yy.base.logger.m.l("GameVideoShareModel", "uploadVideo, onFailure, code=" + r3 + ", ex=" + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r4) {
            com.yy.base.logger.m.l("GameVideoShareModel", "uploadVideo, onSuccess", new Object[0]);
            m.h(this.a, true);
            m r0 = this.a;
            Intrinsics.e(r4);
            String r5 = r4.mUrl;
            Intrinsics.checkNotNullExpressionValue(r5, "request!!.mUrl");
            m.i(r0, r5);
            if (m.d(this.a) == true) goto L5;
            return;
        L5:
            if (m.c(this.a) == false) goto L9;
            final q r6 = this.b;
            final m r1 = this.a;
            com.yy.base.taskexecutor.u.W(new o(r6, r1));
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<ShareGameVideoRes> {
        d() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ShareGameVideoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("GameVideoShareModel", "uploadMediaUrl, onFailure, code=" + r4 + ", msg=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ShareGameVideoRes) r1, r2, r4);
        }

        public void x(@NotNull ShareGameVideoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("GameVideoShareModel", "uploadMediaUrl, onResponse, code=" + r3 + ", msg=" + r5, new Object[0]);
        }
    }

    static {
        f = new a(null);
    }

    public m() {
        this.c = "";
        this.d = "";
        this.e = "";
    }

    public static /* synthetic */ void a(m r0, ShareParam r1) {
        n(r0, r1);
    }

    public static final /* synthetic */ String b(m r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean c(m r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean d(m r0) {
        return r0.a;
    }

    public static final /* synthetic */ String e(m r0) {
        return r0.c;
    }

    public static final /* synthetic */ void f(m r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void g(m r0, boolean r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void h(m r0, boolean r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void i(m r0, String r1) {
        r0.c = r1;
    }

    private final void k() {
        this.c = "";
        this.d = "";
        this.e = "";
        this.a = false;
        this.b = false;
    }

    private static final void n(m r5, ShareParam r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$shareParam");
        VideoData r7 = new VideoData.Builder().gid(r6.getGameId()).snapshot(r5.d).uid(Long.valueOf(com.yy.appbase.account.b.n())).url(r5.c).width(Integer.valueOf(((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).mu(r5.e))).height(Integer.valueOf(((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).mu(r5.e))).target(Long.valueOf(r6.getOtherUid())).score(Long.valueOf(r6.getScore())).stars(Integer.valueOf(r6.getStar())).jump_link(r6.getInnerJumpLink()).build();
        com.yy.base.logger.m.l("GameVideoShareModel", "uploadMediaUrl", new Object[0]);
        com.yy.hiyo.proto.r.o().H(new ShareGameVideoReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).data(r7).build(), new d());
    }

    @NotNull
    public final String j() {
        return this.d;
    }

    public final void l(@NotNull String r6, @NotNull ShareParam r7, @Nullable q r8) {
        Intrinsics.checkNotNullParameter(r6, "videoPath");
        Intrinsics.checkNotNullParameter(r7, "shareParam");
        com.yy.base.logger.m.l("GameVideoShareModel", "uploadVideo, path=" + r6, new Object[0]);
        k();
        this.e = r6;
        String r1 = w1.O(r7.getCoverPath());
        String r2 = w1.O(r6);
        ((y) ServiceManagerProxy.getService(y.class)).bf(r1, r7.getCoverPath(), new b(this, r8));
        ((y) ServiceManagerProxy.getService(y.class)).bf(r2, r6, new c(this, r8));
    }

    public final void m(@NotNull final ShareParam r2) {
        Intrinsics.checkNotNullParameter(r2, "shareParam");
        com.yy.base.taskexecutor.u.q(new l(this, r2));
    }
}
