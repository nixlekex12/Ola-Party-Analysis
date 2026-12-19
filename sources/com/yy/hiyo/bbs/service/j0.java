package com.yy.hiyo.bbs.service;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.utils.w1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 {

    @NotNull
    public static final a i = null;

    @NotNull
    private AtomicInteger a;

    @NotNull
    private AtomicInteger b;
    private boolean c;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.k0 d;

    @Nullable
    private com.yy.hiyo.bbs.base.callback.p e;

    @Nullable
    private com.yy.hiyo.bbs.base.callback.k f;

    @NotNull
    private final c g;

    @NotNull
    private final b h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ j0 a;

        b(j0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("PostWrapperHandler", "mMediaUploadCallback onFailure code:" + r3 + ", exception:" + r4, new Object[0]);
            com.yy.hiyo.bbs.base.callback.p r5 = j0.d(this.a);
            if (r5 == null) goto L6;
            r5.a("upload media failed", -1);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r4) {
            if (r4 == null) goto L26;
            String r0 = r4.getObjectKey();
            com.yy.hiyo.bbs.base.bean.k0 r1 = j0.c(this.a);
            String r2 = null;
            if (r1 == null) goto L8;
            com.yy.hiyo.bbs.base.bean.h0 r3 = r1.k();
            if (r3 == null) goto L8;
            String r5 = r3.i();
        L10:
            if (Intrinsics.c(r0, r5) == false) goto L24;
            com.yy.hiyo.bbs.base.bean.k0 r6 = j0.c(this.a);
            if (r6 == null) goto L14;
            com.yy.hiyo.bbs.base.bean.h0 r7 = r6.k();
        L15:
            if (r7 == null) goto L18;
            String r8 = r4.mUrl;
            Intrinsics.checkNotNullExpressionValue(r8, "request.mUrl");
            r7.l(r8);
        L18:
            StringBuilder r9 = new StringBuilder();
            r9.append("upload video  success index:");
            r9.append(this.a.k());
            r9.append(" url:");
            com.yy.hiyo.bbs.base.bean.k0 r10 = j0.c(this.a);
            if (r10 == null) goto L23;
            com.yy.hiyo.bbs.base.bean.h0 r11 = r10.k();
            if (r11 == null) goto L23;
            r2 = r11.f();
        L23:
            r9.append(r2);
            com.yy.base.logger.m.l("PostWrapperHandler", r9.toString(), new Object[0]);
            goto L24
        L14:
            r7 = null;
        L24:
            this.a.k().incrementAndGet();
        L8:
            r5 = null;
        L26:
            if (this.a.k().get() < this.a.j().get()) goto L29;
            j0.f(this.a);
            return;
        }
    }

    public static final class c implements com.yy.appbase.service.oos.b {
        final /* synthetic */ j0 a;

        c(j0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("PostWrapperHandler", "mPhotoUploadCallback onFailure code:" + r3 + ", exception:" + r4, new Object[0]);
            com.yy.hiyo.bbs.base.callback.p r5 = j0.d(this.a);
            if (r5 == null) goto L6;
            r5.a("upload photo failed", -1);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r6) {
            if (r6 == null) goto L24;
            if (j0.c(this.a) == null) goto L24;
            this.a.k().incrementAndGet();
            if (j0.e(this.a) == false) goto L17;
            com.yy.hiyo.bbs.base.bean.k0 r0 = j0.c(this.a);
            Intrinsics.e(r0);
            com.yy.hiyo.bbs.base.bean.h0 r1 = r0.k();
            if (r1 == null) goto L10;
            String r2 = r1.d();
        L12:
            if (Intrinsics.c(r2, r6.getObjectKey()) == false) goto L24;
            com.yy.hiyo.bbs.base.bean.k0 r3 = j0.c(this.a);
            Intrinsics.e(r3);
            com.yy.hiyo.bbs.base.bean.h0 r4 = r3.k();
            if (r4 == null) goto L24;
            String r7 = r6.mUrl;
            Intrinsics.checkNotNullExpressionValue(r7, "request.mUrl");
            r4.k(r7);
            goto L24
        L10:
            r2 = null;
            goto L12
        L17:
            com.yy.hiyo.bbs.base.bean.k0 r5 = j0.c(this.a);
            Intrinsics.e(r5);
            Iterator<com.yy.hiyo.bbs.base.bean.l0> r8 = r5.h().iterator();
        L19:
            if (r8.hasNext() == false) goto L24;
            com.yy.hiyo.bbs.base.bean.l0 r9 = r8.next();
            if (Intrinsics.c(r6.getObjectKey(), r9.c()) == false) goto L19;
            String r10 = r6.mUrl;
            Intrinsics.checkNotNullExpressionValue(r10, "request.mUrl");
            r9.g(r10);
            com.yy.base.logger.m.l("PostWrapperHandler", "upload image  success index:" + this.a.k().get() + " url:" + r9.d(), new Object[0]);
        L24:
            if (this.a.k().get() < this.a.j().get()) goto L32;
            j0.f(this.a);
            return;
        }
    }

    static {
        i = new a(null);
    }

    public j0() {
        this.a = new AtomicInteger(0);
        this.b = new AtomicInteger(0);
        this.g = new c(this);
        this.h = new b(this);
    }

    public static /* synthetic */ void a(com.yy.hiyo.bbs.base.bean.k0 r0, j0 r1, com.yy.appbase.service.y r2) {
        n(r0, r1, r2);
    }

    public static /* synthetic */ void b(com.yy.hiyo.bbs.base.bean.k0 r0, j0 r1, com.yy.appbase.service.y r2) {
        o(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.bean.k0 c(j0 r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.callback.p d(j0 r0) {
        return r0.e;
    }

    public static final /* synthetic */ boolean e(j0 r0) {
        return r0.c;
    }

    public static final /* synthetic */ void f(j0 r0) {
        r0.p();
    }

    private final void g() {
        com.yy.base.logger.m.l("PostWrapperHandler", "clearData", new Object[0]);
        this.a.getAndSet(0);
        this.b.getAndSet(0);
        this.d = null;
        this.c = false;
    }

    private final String h(String r8, String r9, String r10) {
        String r0 = w1.N(new File(r9), 1000);
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = com.yy.appbase.account.b.n() + '_' + com.yy.base.utils.n0.g(r9) + '_' + System.currentTimeMillis();
    L5:
        int r1 = kotlin.text.h.n0(r9, ".", 0, false, 6, null);
        if (r1 < 0) goto L9;
        r10 = r9.substring(r1);
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).substring(startIndex)");
    L9:
        return r8 + r0 + r10;
    }

    static /* synthetic */ String i(j0 r0, String r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = ".jpg";
    L6:
        return r0.h(r1, r2, r3);
    }

    private final void l(com.yy.hiyo.bbs.base.bean.k0 r3) {
        Iterator<com.yy.hiyo.bbs.base.bean.l0> r0 = r3.h().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.hiyo.bbs.base.bean.l0 r1 = r0.next();
        this.a.getAndIncrement();
        goto L4
    L6:
        com.yy.hiyo.bbs.base.bean.h0 r4 = r3.k();
        if (r4 == null) goto L15;
        String r5 = r4.h();
        if (r5 == null) goto L15;
        if (r5.length() <= 0) goto L13;
        boolean r6 = true;
    L14:
        Boolean r7 = Boolean.valueOf(r6);
    L17:
        if (com.yy.appbase.extension.a.a(r7) == false) goto L21;
        this.a.getAndAdd(2);
        return;
    L21:
        return;
    L13:
        r6 = false;
    L15:
        r7 = null;
        goto L17
    }

    private static final void n(com.yy.hiyo.bbs.base.bean.k0 r10, j0 r11, com.yy.appbase.service.y r12) {
        Intrinsics.checkNotNullParameter(r10, "$data");
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Iterator<com.yy.hiyo.bbs.base.bean.l0> r13 = r10.h().iterator();
    L4:
        if (r13.hasNext() == false) goto L8;
        com.yy.hiyo.bbs.base.bean.l0 r0 = r13.next();
        if (new File(r0.b()).exists() == false) goto L4;
        com.yy.base.logger.m.l("PostWrapperHandler", "File size:" + (new File(r0.b()).length() / ((long) Segment.SHARE_MINIMUM)) + "kb", new Object[0]);
        String r1 = i(r11, "bbs/image/", r0.b(), null, 4, null);
        r0.f(r1);
        r12.bf(r1, r0.b(), r11.g);
        goto L4
    }

    private static final void o(com.yy.hiyo.bbs.base.bean.k0 r9, j0 r10, com.yy.appbase.service.y r11) {
        Intrinsics.checkNotNullParameter(r9, "$data");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (r9.k() == null) goto L14;
        com.yy.hiyo.bbs.base.bean.h0 r1 = r9.k();
        Intrinsics.e(r1);
        if (new File(r1.a()).exists() == false) goto L15;
        com.yy.hiyo.bbs.base.bean.h0 r2 = r9.k();
        Intrinsics.e(r2);
        if (new File(r2.h()).exists() == false) goto L16;
        StringBuilder r0 = new StringBuilder();
        r0.append("Cover File size:");
        com.yy.hiyo.bbs.base.bean.h0 r3 = r9.k();
        Intrinsics.e(r3);
        long r4 = new File(r3.a()).length();
        long r5 = Segment.SHARE_MINIMUM;
        r0.append(r4 / r5);
        r0.append("kb");
        com.yy.base.logger.m.l("PostWrapperHandler", r0.toString(), new Object[0]);
        com.yy.hiyo.bbs.base.bean.h0 r6 = r9.k();
        Intrinsics.e(r6);
        String r7 = r10.h("bbs/video/", r6.h(), ".mp4");
        com.yy.hiyo.bbs.base.bean.h0 r8 = r9.k();
        Intrinsics.e(r8);
        r8.m(r7);
        StringBuilder r12 = new StringBuilder();
        r12.append("Video File size:");
        com.yy.hiyo.bbs.base.bean.h0 r13 = r9.k();
        Intrinsics.e(r13);
        r12.append(new File(r13.h()).length() / r5);
        r12.append("kb");
        com.yy.base.logger.m.l("PostWrapperHandler", r12.toString(), new Object[0]);
        com.yy.hiyo.bbs.base.bean.h0 r14 = r9.k();
        Intrinsics.e(r14);
        r11.bf(r7, r14.h(), r10.h);
        com.yy.hiyo.bbs.base.bean.h0 r15 = r9.k();
        Intrinsics.e(r15);
        int r16 = kotlin.text.h.n0(r15.a(), ".", 0, false, 6, null);
        if (r16 < 0) goto L11;
        com.yy.hiyo.bbs.base.bean.h0 r17 = r9.k();
        Intrinsics.e(r17);
        String r18 = r17.a().substring(r16);
        Intrinsics.checkNotNullExpressionValue(r18, "this as java.lang.String).substring(startIndex)");
    L12:
        com.yy.hiyo.bbs.base.bean.h0 r19 = r9.k();
        Intrinsics.e(r19);
        String r20 = r10.h("bbs/videosnap/", r19.a(), r18);
        com.yy.hiyo.bbs.base.bean.h0 r21 = r9.k();
        Intrinsics.e(r21);
        r21.j(r20);
        com.yy.hiyo.bbs.base.bean.h0 r22 = r9.k();
        Intrinsics.e(r22);
        r11.bf(r20, r22.a(), r10.g);
        return;
    L11:
        r18 = ".png";
        goto L12
    L16:
        return;
    L15:
        return;
    }

    private final void p() {
        com.yy.hiyo.bbs.base.callback.k r0 = this.f;
        Integer r1 = null;
        if (r0 == null) goto L9;
        com.yy.hiyo.bbs.base.bean.k0 r2 = this.d;
        if (r2 == null) goto L7;
        com.yy.hiyo.bbs.base.bean.h0 r3 = r2.k();
    L8:
        Intrinsics.e(r3);
        r0.a(r3);
        goto L9
    L7:
        r3 = null;
    L9:
        com.yy.base.logger.m.l("PostWrapperHandler", "uploadSuccessful", new Object[0]);
        com.yy.hiyo.bbs.base.bean.k0 r4 = this.d;
        if (r4 == null) goto L64;
        com.yy.hiyo.bbs.base.bean.o0.a r5 = com.yy.hiyo.bbs.base.bean.o0.t.a();
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L14;
        com.yy.hiyo.bbs.base.service.g r14 = (com.yy.hiyo.bbs.base.service.g) r6.U(com.yy.hiyo.bbs.base.service.g.class);
    L16:
        if ((!r4.h().isEmpty()) == false) goto L23;
        ArrayList r7 = new ArrayList();
        Iterator<com.yy.hiyo.bbs.base.bean.l0> r8 = r4.h().iterator();
    L19:
        if (r8.hasNext() == false) goto L21;
        com.yy.hiyo.bbs.base.bean.l0 r9 = r8.next();
        PostImage r10 = new PostImage();
        r10.setMWidth(Integer.valueOf(r9.e()));
        r10.setMHeight(Integer.valueOf(r9.a()));
        r10.setMUrl(r9.d());
        r7.add(r10);
        goto L19
    L21:
        r5.y(r7);
    L23:
        if (r4.k() == null) goto L44;
        VideoSectionInfo r11 = new VideoSectionInfo();
        com.yy.hiyo.bbs.base.bean.h0 r12 = r4.k();
        if (r12 == null) goto L27;
        String r13 = r12.f();
    L28:
        r11.setMUrl(r13);
        com.yy.hiyo.bbs.base.bean.h0 r15 = r4.k();
        if (r15 == null) goto L31;
        String r16 = r15.e();
    L32:
        r11.setMSnap(r16);
        com.yy.hiyo.bbs.base.bean.h0 r17 = r4.k();
        if (r17 == null) goto L35;
        Integer r18 = Integer.valueOf(r17.b());
    L36:
        r11.setMLength(r18);
        com.yy.hiyo.bbs.base.bean.h0 r19 = r4.k();
        if (r19 == null) goto L39;
        Integer r20 = Integer.valueOf(r19.g());
    L40:
        r11.setMWidth(r20);
        com.yy.hiyo.bbs.base.bean.h0 r21 = r4.k();
        if (r21 == null) goto L43;
        r1 = Integer.valueOf(r21.c());
    L43:
        r11.setMHeight(r1);
        r5.K(r11);
        goto L44
    L39:
        r20 = null;
        goto L40
    L35:
        r18 = null;
        goto L36
    L31:
        r16 = null;
        goto L32
    L27:
        r13 = null;
    L44:
        r5.A(r4.g().c(), r4.g().b(), r4.g().a());
        if (CommonExtensionsKt.k(r4.e()) == false) goto L48;
        r5.J(r4.e(), r4.b(), r4.c());
    L48:
        if (r4.j() == null) goto L51;
        TagBean r22 = r4.j();
        Intrinsics.e(r22);
        String r23 = r22.getMId();
        TagBean r24 = r4.j();
        Intrinsics.e(r24);
        String r25 = r24.getMText();
        TagBean r26 = r4.j();
        Intrinsics.e(r26);
        String r27 = r26.getMDesc();
        TagBean r28 = r4.j();
        Intrinsics.e(r28);
        String r29 = r28.getMAid();
        TagBean r30 = r4.j();
        Intrinsics.e(r30);
        String r31 = r30.getMJumpUrl();
        TagBean r32 = r4.j();
        Intrinsics.e(r32);
        String r33 = r32.getMGid();
        TagBean r34 = r4.j();
        Intrinsics.e(r34);
        String r110 = r34.getMActivityId();
        TagBean r35 = r4.j();
        Intrinsics.e(r35);
        String r111 = r35.getMActivityTemplateName();
        TagBean r36 = r4.j();
        Intrinsics.e(r36);
        String r112 = r36.getMActivityJumpUrl();
        TagBean r37 = r4.j();
        Intrinsics.e(r37);
        r5.I(r23, r25, r27, r29, r31, r33, r110, r111, r112, r37.getMIsFeedShow());
    L51:
        if (com.yy.base.utils.r.f(r4.d()) == true) goto L54;
        r5.d(r4.d());
    L54:
        if (r4.f() == null) goto L56;
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r38 = new com.yy.hiyo.bbs.base.bean.sectioninfo.a();
        com.yy.hiyo.bbs.base.bean.v r39 = r4.f();
        Intrinsics.e(r39);
        r38.h(r39.a());
        com.yy.hiyo.bbs.base.bean.v r40 = r4.f();
        Intrinsics.e(r40);
        r38.k(r40.d());
        com.yy.hiyo.bbs.base.bean.v r41 = r4.f();
        Intrinsics.e(r41);
        r38.j(r41.c());
        com.yy.hiyo.bbs.base.bean.v r42 = r4.f();
        Intrinsics.e(r42);
        r38.i(r42.b());
        r5.e(r38);
    L56:
        ArrayList<com.yy.hiyo.bbs.base.bean.a> r43 = r4.b();
        if (r43 == null) goto L59;
        r5.C(r43);
    L59:
        r5.B(r4.c());
        r5.a(r4.a());
        r5.G(r4.i());
        com.yy.hiyo.bbs.base.bean.o0 r44 = r5.c();
        if (r14 == null) goto L65;
        r14.jO(r44, this.e);
        return;
    L65:
        return;
    L14:
        r14 = null;
        goto L16
    }

    @NotNull
    public final AtomicInteger j() {
        return this.a;
    }

    @NotNull
    public final AtomicInteger k() {
        return this.b;
    }

    public final void m(@NotNull final com.yy.hiyo.bbs.base.bean.k0 r3, @Nullable com.yy.hiyo.bbs.base.callback.p r4, @Nullable com.yy.hiyo.bbs.base.callback.k r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        g();
        l(r3);
        this.d = r3;
        this.e = r4;
        this.f = r5;
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        Intrinsics.e(r6);
        final com.yy.appbase.service.y r7 = (com.yy.appbase.service.y) r6.U(com.yy.appbase.service.y.class);
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(!r3.h().isEmpty())) == false) goto L5;
        this.c = false;
        com.yy.base.taskexecutor.u.q(new h0(r3, this, r7));
    L5:
        com.yy.hiyo.bbs.base.bean.h0 r8 = r3.k();
        if (r8 == null) goto L14;
        String r9 = r8.h();
        if (r9 == null) goto L14;
        if (r9.length() <= 0) goto L12;
        boolean r10 = true;
    L13:
        Boolean r11 = Boolean.valueOf(r10);
    L16:
        if (com.yy.appbase.extension.a.a(r11) == false) goto L19;
        this.c = true;
        com.yy.base.taskexecutor.u.q(new i0(r3, this, r7));
    L19:
        if (this.a.get() != 0) goto L21;
        p();
    L21:
        com.yy.base.logger.m.l("PostWrapperHandler", "postWithResourceUpload  uploadIndex:" + this.a.get() + " publishEntity:" + r3 + ' ', new Object[0]);
        return;
    L12:
        r10 = false;
    L14:
        r11 = null;
        goto L16
    }
}
