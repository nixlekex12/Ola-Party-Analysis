package com.yy.hiyo.bbs.bussiness.publish;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.data.BBSDraftDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.proto.GlobalBanInterface;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.entity.SourceType;
import net.ihago.bbs.srv.mgr.ECode;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class n0 {

    @NotNull
    public static final a j = null;

    @NotNull
    private static final n0 k = null;

    @NotNull
    private AtomicInteger a;

    @NotNull
    private AtomicInteger b;

    @NotNull
    private AtomicInteger c;
    private boolean d;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.publish.data.c e;
    private boolean f;

    @NotNull
    private final c g;

    @NotNull
    private final d h;

    @NotNull
    private final b i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final n0 a() {
            return n0.h();
        }
    }

    public static final class b implements com.yy.appbase.service.oos.b {
        private long a;
        final /* synthetic */ n0 b;

        b(n0 r3) {
            this.b = r3;
            this.a = System.currentTimeMillis();
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r1, int r2, @Nullable Exception r3) {
            this.b.w().getAndIncrement();
            n0.l(this.b);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r5) {
            if (r5 == null) goto L26;
            String r0 = r5.getObjectKey();
            com.yy.hiyo.bbs.bussiness.publish.data.c r1 = this.b.v();
            String r2 = null;
            if (r1 == null) goto L8;
            com.yy.hiyo.bbs.bussiness.publish.data.e r3 = r1.q();
            if (r3 == null) goto L8;
            String r4 = r3.j();
        L10:
            if (Intrinsics.c(r0, r4) == false) goto L24;
            com.yy.hiyo.bbs.bussiness.publish.data.c r6 = this.b.v();
            if (r6 == null) goto L14;
            com.yy.hiyo.bbs.bussiness.publish.data.e r7 = r6.q();
        L15:
            if (r7 == null) goto L18;
            String r8 = r5.mUrl;
            Intrinsics.checkNotNullExpressionValue(r8, "request.mUrl");
            r7.p(r8);
        L18:
            StringBuilder r9 = new StringBuilder();
            r9.append("upload video  success index:");
            r9.append(this.b.y());
            r9.append(" url:");
            com.yy.hiyo.bbs.bussiness.publish.data.c r10 = this.b.v();
            if (r10 == null) goto L23;
            com.yy.hiyo.bbs.bussiness.publish.data.e r11 = r10.q();
            if (r11 == null) goto L23;
            r2 = r11.g();
        L23:
            r9.append(r2);
            com.yy.base.logger.m.l("PublishBBSService", r9.toString(), new Object[0]);
            goto L24
        L14:
            r7 = null;
        L24:
            this.b.y().incrementAndGet();
        L8:
            r4 = null;
        L26:
            if (this.b.y().get() < this.b.x().get()) goto L29;
            n0.m(this.b, System.currentTimeMillis() - this.a);
            return;
        }

        public final void e(long r1) {
            this.a = r1;
        }
    }

    public static final class c implements com.yy.appbase.service.oos.b {
        private long a;
        final /* synthetic */ n0 b;

        c(n0 r3) {
            this.b = r3;
            this.a = System.currentTimeMillis();
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            this.b.w().getAndIncrement();
            com.yy.base.logger.m.l("PublishBBSService", "mPhotoUploadCallback onFailure code:" + r3, new Object[0]);
            if (r4 == null) goto L5;
            r4.printStackTrace();
        L5:
            n0.l(this.b);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r6) {
            if (r6 == null) goto L18;
            if (this.b.v() == null) goto L18;
            this.b.y().incrementAndGet();
            if (n0.i(this.b) == false) goto L11;
            com.yy.hiyo.bbs.bussiness.publish.data.c r0 = this.b.v();
            Intrinsics.e(r0);
            com.yy.hiyo.bbs.bussiness.publish.data.e r1 = r0.q();
            if (r1 == null) goto L18;
            String r7 = r6.mUrl;
            Intrinsics.checkNotNullExpressionValue(r7, "request.mUrl");
            r1.o(r7);
            goto L18
        L11:
            com.yy.hiyo.bbs.bussiness.publish.data.c r2 = this.b.v();
            Intrinsics.e(r2);
            Iterator<com.yy.hiyo.bbs.bussiness.publish.data.f> r3 = r2.k().iterator();
        L13:
            if (r3.hasNext() == false) goto L18;
            com.yy.hiyo.bbs.bussiness.publish.data.f r4 = r3.next();
            if (Intrinsics.c(r6.getObjectKey(), r4.c()) == false) goto L13;
            String r5 = r6.mUrl;
            Intrinsics.checkNotNullExpressionValue(r5, "request.mUrl");
            r4.g(r5);
            com.yy.base.logger.m.l("PublishBBSService", "upload image  success index:" + this.b.y().get() + " url:" + r4.d(), new Object[0]);
        L18:
            if (this.b.y().get() < this.b.x().get()) goto L26;
            n0.m(this.b, System.currentTimeMillis() - this.a);
            return;
        }

        public final void e(long r1) {
            this.a = r1;
        }
    }

    public static final class d implements com.yy.hiyo.bbs.base.callback.p {
        private long a;
        private long b;
        private boolean c;
        private int d;
        final /* synthetic */ n0 e;

        d(n0 r3) {
            this.e = r3;
            this.a = -2;
            this.b = -1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void a(@Nullable String r13, int r14) {
            this.e.K(false);
            com.yy.base.logger.m.l("PublishBBSService", "mPostPublishCallback onFail:" + r13 + " code:" + r14, new Object[0]);
            if (r14 != 1511) goto L7;
            Context r15 = com.yy.base.g.b;
            int r0 = R.string.publish_failed;
        L5:
            ToastUtils.l(r15, r0);
        L26:
            n0.j(this.e, 3);
            com.yy.hiyo.bbs.b1 r16 = com.yy.hiyo.bbs.b1.a;
            if (r14 != 0) goto L29;
            int r3 = -1;
        L30:
            long r4 = this.a;
            long r6 = System.currentTimeMillis() - this.b;
            com.yy.hiyo.bbs.bussiness.publish.data.c r17 = this.e.v();
            if (r17 == null) goto L33;
            int r9 = r17.i();
        L34:
            com.yy.hiyo.bbs.bussiness.publish.data.c r18 = this.e.v();
            if (r18 == null) goto L40;
            String r19 = r18.f();
            if (r19 == null) goto L40;
            String r10 = r19;
        L41:
            com.yy.hiyo.bbs.bussiness.publish.data.c r110 = this.e.v();
            if (r110 == null) goto L47;
            String r111 = r110.p();
            if (r111 == null) goto L47;
            String r11 = r111;
        L48:
            r16.p(r3, r4, r6, null, r9, r10, r11);
            if (this.c == false) goto L52;
            r16.Y(false, this.d);
            return;
        L52:
            return;
        L47:
            r11 = "";
        L40:
            r10 = "";
            goto L41
        L33:
            r9 = 0;
            goto L34
        L29:
            r3 = r14;
            goto L30
        L7:
            if (r14 != 1520) goto L10;
            r15 = com.yy.base.g.b;
            r0 = R.string.tips_channel_post_fail;
            goto L5
        L10:
            if (r14 != ECode.E_CODE_CHANNEL_SHARE_FREQUENCY_LIMIT.getValue()) goto L21;
            Context r112 = com.yy.base.g.b;
            Object[] r2 = new Object[1];
            com.yy.hiyo.bbs.base.service.b r5 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
            if (r5 == null) goto L18;
            LiveData<com.yy.hiyo.bbs.base.bean.b> r7 = r5.w1();
            if (r7 == null) goto L18;
            com.yy.hiyo.bbs.base.bean.b r8 = r7.f();
            if (r8 == null) goto L18;
            long r12 = r8.b();
        L19:
            r2[0] = Long.valueOf(r12 / ((long) 60));
            ToastUtils.q(r112, com.yy.base.utils.x0.l(R.string.share_room_to_post_to_frequent_try_after_one_hour, r2), 0);
        L18:
            r12 = 3600;
            goto L19
        L21:
            if (com.yy.base.g.f == false) goto L26;
            if (r14 != 1511) goto L24;
            String r113 = "发帖存在敏感词，发帖失败";
        L25:
            ToastUtils.q(com.yy.base.g.b, r113, 0);
            goto L26
        L24:
            r113 = "发帖失败";
            goto L25
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void b(@Nullable BasePostInfo r13) {
            this.e.K(false);
            com.yy.base.logger.m.l("PublishBBSService", "mPostPublishCallback success result:" + r13, new Object[0]);
            if (com.yy.base.g.f == false) goto L6;
            ToastUtils.q(com.yy.base.g.b, "发帖成功", 0);
        L6:
            if (this.c == false) goto L8;
            com.yy.hiyo.bbs.b1.a.Y(true, this.d);
        L8:
            n0.k(this.e, 2, r13);
            n0.g(this.e);
            com.yy.hiyo.bbs.b1 r2 = com.yy.hiyo.bbs.b1.a;
            long r4 = this.a;
            long r6 = System.currentTimeMillis() - this.b;
            com.yy.hiyo.bbs.bussiness.publish.data.c r0 = this.e.v();
            if (r0 == null) goto L11;
            int r9 = r0.i();
        L12:
            com.yy.hiyo.bbs.bussiness.publish.data.c r1 = this.e.v();
            if (r1 == null) goto L18;
            String r3 = r1.f();
            if (r3 == null) goto L18;
            String r10 = r3;
        L19:
            com.yy.hiyo.bbs.bussiness.publish.data.c r5 = this.e.v();
            if (r5 == null) goto L25;
            String r7 = r5.p();
            if (r7 == null) goto L25;
            String r11 = r7;
        L26:
            r2.p(0, r4, r6, r13, r9, r10, r11);
            return;
        L25:
            r11 = "";
        L18:
            r10 = "";
            goto L19
        L11:
            r9 = 0;
            goto L12
        }

        public final void c(boolean r1) {
            this.c = r1;
        }

        public final void d(long r1) {
            this.b = r1;
        }

        public final void e(long r1) {
            this.a = r1;
        }

        public final void f(int r1) {
            this.d = r1;
        }
    }

    static {
        j = new a(null);
        k = new n0();
    }

    public n0() {
        this.a = new AtomicInteger(0);
        this.b = new AtomicInteger(0);
        this.c = new AtomicInteger(0);
        this.g = new c(this);
        this.h = new d(this);
        this.i = new b(this);
    }

    private final void A(com.yy.hiyo.bbs.bussiness.publish.data.c r3) {
        Iterator<com.yy.hiyo.bbs.bussiness.publish.data.f> r0 = r3.k().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.hiyo.bbs.bussiness.publish.data.f r1 = r0.next();
        this.a.getAndIncrement();
        goto L4
    L6:
        com.yy.hiyo.bbs.bussiness.publish.data.e r4 = r3.q();
        if (r4 == null) goto L15;
        String r5 = r4.i();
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

    private final void B(final int r2) {
        com.yy.base.taskexecutor.u.W(new j0(this, r2));
    }

    private final void C(int r4, BasePostInfo r5) {
        com.yy.hiyo.bbs.bussiness.publish.data.c r0 = this.e;
        if (r0 == null) goto L5;
        int r1 = r0.i();
    L6:
        com.yy.framework.core.y r2 = com.yy.framework.core.y.a(com.yy.hiyo.bbs.a1.a.m());
        r2.b = new com.yy.hiyo.bbs.h1(r4, r5, r1);
        com.yy.framework.core.z.i().l(r2);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    private static final void D(n0 r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.publish.data.c r0 = r3.e;
        if (r0 == null) goto L5;
        int r1 = r0.i();
    L6:
        com.yy.framework.core.y r2 = com.yy.framework.core.y.a(com.yy.hiyo.bbs.a1.a.m());
        r2.b = new com.yy.hiyo.bbs.h1(r4, r3.z(), r1);
        com.yy.framework.core.z.i().l(r2);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    private static final void F(com.yy.hiyo.bbs.bussiness.publish.data.c r10, n0 r11, com.yy.appbase.service.y r12) {
        Intrinsics.checkNotNullParameter(r10, "$publishEntity");
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Iterator<com.yy.hiyo.bbs.bussiness.publish.data.f> r13 = r10.k().iterator();
    L4:
        if (r13.hasNext() == false) goto L8;
        com.yy.hiyo.bbs.bussiness.publish.data.f r0 = r13.next();
        if (r11.n(r0.b()) == false) goto L4;
        com.yy.base.logger.m.l("PublishBBSService", "File size:" + (new File(r0.b()).length() / ((long) Segment.SHARE_MINIMUM)) + "kb，photo size:" + r0.e() + ", " + r0.a(), new Object[0]);
        String r1 = u(r11, "bbs/image/", r0.b(), null, 4, null);
        r0.f(r1);
        r12.bf(r1, r0.b(), r11.g);
        goto L4
    }

    private static final void G(com.yy.hiyo.bbs.bussiness.publish.data.c r5, n0 r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "$publishEntity");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r5.q() != null) goto L5;
        return;
    L5:
        if (r6.n(r5.q().c()) == true) goto L7;
        return;
    L7:
        if (r6.n(r5.q().i()) == false) goto L12;
        com.yy.base.logger.m.l("PublishBBSService", "Cover File size:" + (new File(r5.q().c()).length() / ((long) Segment.SHARE_MINIMUM)) + "kb", new Object[0]);
        r6.O(r5, r7);
        r6.P(r5, r7);
        return;
    }

    private static final void J(n0 r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        com.yy.hiyo.bbs.bussiness.publish.data.c r9 = r8.e;
        if (r9 == null) goto L67;
        SharedPreferences.Editor r0 = com.yy.hiyo.bbs.base.e.a().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("topicDraft", true);
        r0.apply();
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        com.yy.appbase.data.j r2 = null;
        if (r1 == null) goto L7;
        com.yy.appbase.service.o r3 = (com.yy.appbase.service.o) r1.U(com.yy.appbase.service.o.class);
    L8:
        BBSDraftDBBean r4 = new BBSDraftDBBean();
        com.yy.hiyo.bbs.bussiness.publish.data.e r5 = r9.q();
        boolean r6 = false;
        if (r5 == null) goto L17;
        String r7 = r5.i();
        if (r7 == null) goto L17;
        if (r7.length() <= 0) goto L15;
        boolean r10 = true;
    L16:
        Boolean r11 = Boolean.valueOf(r10);
    L19:
        if (com.yy.appbase.extension.a.a(r11) == false) goto L25;
        com.yy.hiyo.bbs.bussiness.publish.data.e r12 = r9.q();
        if (r12 == null) goto L23;
        String r13 = r12.i();
    L24:
        r4.H(r13);
        goto L25
    L23:
        r13 = null;
    L25:
        com.yy.hiyo.bbs.bussiness.publish.data.e r14 = r9.q();
        if (r14 == null) goto L34;
        String r15 = r14.c();
        if (r15 == null) goto L34;
        if (r15.length() <= 0) goto L32;
        boolean r16 = true;
    L33:
        Boolean r17 = Boolean.valueOf(r16);
    L36:
        if (com.yy.appbase.extension.a.a(r17) == false) goto L42;
        com.yy.hiyo.bbs.bussiness.publish.data.e r18 = r9.q();
        if (r18 == null) goto L40;
        String r19 = r18.c();
    L41:
        r4.x(r19);
        goto L42
    L40:
        r19 = null;
    L42:
        com.yy.hiyo.bbs.bussiness.publish.data.e r20 = r9.q();
        if (r20 == null) goto L45;
        int r21 = r20.d();
    L46:
        r4.F(r21);
        ArrayList r22 = new ArrayList();
        Iterator<T> r23 = r9.k().iterator();
    L48:
        if (r23.hasNext() == false) goto L50;
        r22.add(((com.yy.hiyo.bbs.bussiness.publish.data.f) r23.next()).b());
        goto L48
    L50:
        r4.A(r4.a(r22));
        String r24 = r9.h();
        if (r24 != null) goto L53;
        Boolean r25 = null;
    L58:
        if (com.yy.appbase.extension.a.a(r25) == false) goto L60;
        r4.w(r9.h());
    L60:
        r4.E(1);
        r4.y(System.currentTimeMillis());
        if (r3 == null) goto L63;
        r2 = r3.Pk(BBSDraftDBBean.class);
    L63:
        if (r2 == null) goto L68;
        r2.U(r4, true);
        return;
    L68:
        return;
    L53:
        if (r24.length() <= 0) goto L55;
        r6 = true;
    L55:
        r25 = Boolean.valueOf(r6);
        goto L58
    L45:
        r21 = 0;
        goto L46
    L32:
        r16 = false;
    L34:
        r17 = null;
        goto L36
    L15:
        r10 = false;
    L17:
        r11 = null;
        goto L19
    L7:
        r3 = null;
        goto L8
    }

    private final void L() {
        if (this.a.get() <= (this.c.get() + this.b.get())) goto L5;
        return;
    L5:
        if (this.c.get() <= 0) goto L11;
        com.yy.base.logger.m.d("PublishBBSService", "uploadFailed 有部分文件上传失败，请重试", new Object[0]);
        this.f = false;
        B(4);
        if (com.yy.base.g.f == false) goto L12;
        ToastUtils.q(com.yy.base.g.b, "发帖上传文件失败", 0);
        return;
    L12:
        return;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void M(final long r22) {
        com.yy.base.logger.m.l("PublishBBSService", "uploadSuccessful", new Object[0]);
        com.yy.hiyo.bbs.bussiness.publish.data.c r1 = this.e;
        if (r1 == null) goto L142;
        com.yy.hiyo.bbs.base.bean.o0.a r3 = com.yy.hiyo.bbs.base.bean.o0.t.a();
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L7;
        final com.yy.hiyo.bbs.base.service.g r5 = (com.yy.hiyo.bbs.base.service.g) r4.U(com.yy.hiyo.bbs.base.service.g.class);
    L9:
        if ((!r1.k().isEmpty()) == false) goto L16;
        ArrayList r7 = new ArrayList();
        Iterator<com.yy.hiyo.bbs.bussiness.publish.data.f> r8 = r1.k().iterator();
    L12:
        if (r8.hasNext() == false) goto L14;
        com.yy.hiyo.bbs.bussiness.publish.data.f r9 = r8.next();
        PostImage r10 = new PostImage();
        r10.setMWidth(Integer.valueOf(r9.e()));
        r10.setMHeight(Integer.valueOf(r9.a()));
        r10.setMUrl(r9.d());
        r7.add(r10);
        goto L12
    L14:
        r3.y(r7);
    L16:
        if (r1.q() == null) goto L18;
        VideoSectionInfo r11 = new VideoSectionInfo();
        r11.setMUrl(r1.q().g());
        r11.setMSnap(r1.q().f());
        r11.setMLength(Integer.valueOf(r1.q().d()));
        r11.setMWidth(Integer.valueOf(r1.q().h()));
        r11.setMHeight(Integer.valueOf(r1.q().e()));
        r11.setMMtvSongId(r1.q().k());
        r11.setMSongName(r1.q().l());
        r11.setMOriginRate(String.valueOf(r1.q().a()));
        r11.setMVideoCodec(r1.q().b());
        r3.K(r11);
    L18:
        r3.A(r1.j().c(), r1.j().b(), r1.j().a());
        ArrayList<com.yy.hiyo.bbs.base.bean.a> r14 = new ArrayList();
        Iterator<T> r12 = r1.e().iterator();
        int r13 = 0;
    L20:
        if (r12.hasNext() == false) goto L25;
        Object r15 = r12.next();
        int r16 = r13 + 1;
        if (r13 >= 0) goto L24;
        kotlin.collections.r.v();
    L24:
        long r17 = ((Number) r15).longValue();
        com.yy.hiyo.bbs.base.bean.a r18 = new com.yy.hiyo.bbs.base.bean.a();
        r18.f(r17);
        r18.d(r1.c().get(r13));
        r18.e(r1.d().get(r13));
        r14.add(r18);
        r13 = r16;
        goto L20
    L25:
        String r19 = r1.h();
        if (r19 != null) goto L28;
    L31:
        boolean r20 = true;
    L32:
        if (r20 == true) goto L35;
        String r21 = r1.h();
        Intrinsics.e(r21);
        r3.J(r21, r14, r1.b());
    L35:
        if (r1.o() != null) goto L37;
        boolean r0 = true;
    L42:
        if (com.yy.base.utils.r.f(r1.g()) == true) goto L44;
        r3.d(r1.g());
    L44:
        r3.a(r1.a());
        if (com.yy.base.utils.r.e(r1.a()) == true) goto L50;
        if (r1.o() == null) goto L50;
        r3.b(r1.a(), r1.o());
    L50:
        if (this.f == true) goto L52;
        B(r0 ? 1 : 0);
    L52:
        r3.C(r14);
        r3.B(r1.b());
        com.yy.hiyo.bbs.bussiness.publish.data.c r6 = this.e;
        if (r6 != null) goto L55;
    L57:
        boolean r110 = false;
    L58:
        if (r110 == false) goto L61;
        com.yy.base.logger.m.l("PublishBBSService", "srouce type: group", new Object[0]);
        SourceType r23 = SourceType.GroupSpace;
    L60:
        r3.G(r23.getValue());
    L69:
        com.yy.hiyo.bbs.bussiness.publish.data.c r24 = this.e;
        if (r24 == null) goto L76;
        com.yy.hiyo.bbs.bussiness.publish.data.e r25 = r24.q();
        if (r25 == null) goto L76;
        if (r25.m() != 8) goto L76;
        boolean r111 = true;
    L77:
        if (r111 == false) goto L111;
        TagBean r26 = r1.o();
        if (r26 == null) goto L81;
        String r27 = r26.getMId();
    L83:
        if (TextUtils.isEmpty(r27) == true) goto L98;
        TagBean r28 = r1.o();
        if (r28 == null) goto L87;
        String r29 = r28.getMId();
    L89:
        if (Intrinsics.c(r29, "-100") == true) goto L98;
        r3.G(SourceType.MTV_EXPORT.getValue());
        StringBuilder r30 = new StringBuilder();
        r30.append("VIDEO FROM MTV SOURCE = 10 ");
        com.yy.hiyo.bbs.bussiness.publish.data.c r31 = this.e;
        if (r31 == null) goto L96;
        com.yy.hiyo.bbs.bussiness.publish.data.e r32 = r31.q();
        if (r32 == null) goto L96;
        Object r33 = Integer.valueOf(r32.d());
    L97:
        r30.append(r33);
        com.yy.base.logger.m.l("PublishBBSService", r30.toString(), new Object[0]);
    L128:
        r3.E(r1.m());
        r3.D(r1.l());
        r3.F(r1.n());
        com.yy.hiyo.bbs.bussiness.publish.data.c r2 = this.e;
        if (r2 != null) goto L131;
    L133:
        r0 = false;
    L134:
        if (r0 == false) goto L136;
        r3.G(SourceType.GoldCoid_Activity.getValue());
    L136:
        final com.yy.hiyo.bbs.base.bean.o0 r34 = r3.c();
        com.yy.base.taskexecutor.u.q(new k0(this, r22, r5, r34));
        return;
    L131:
        if (r2.i() != 31) goto L133;
    L96:
        r33 = null;
        goto L97
    L87:
        r29 = null;
    L98:
        r3.G(SourceType.MTV.getValue());
        StringBuilder r35 = new StringBuilder();
        r35.append("VIDEO FROM MTV SOURCE = 7 ");
        com.yy.hiyo.bbs.bussiness.publish.data.c r36 = this.e;
        if (r36 == null) goto L103;
        com.yy.hiyo.bbs.bussiness.publish.data.e r37 = r36.q();
        if (r37 == null) goto L103;
        Object r38 = Integer.valueOf(r37.d());
    L104:
        r35.append(r38);
        com.yy.base.logger.m.l("PublishBBSService", r35.toString(), new Object[0]);
        this.h.c(r0);
        d r39 = this.h;
        com.yy.hiyo.bbs.bussiness.publish.data.c r40 = this.e;
        if (r40 == null) goto L109;
        com.yy.hiyo.bbs.bussiness.publish.data.e r41 = r40.q();
        if (r41 == null) goto L109;
        int r42 = r41.d();
    L110:
        r39.f(r42);
    L109:
        r42 = 0;
    L103:
        r38 = null;
        goto L104
    L81:
        r27 = null;
        goto L83
    L111:
        com.yy.hiyo.bbs.bussiness.publish.data.c r43 = this.e;
        if (r43 == null) goto L118;
        com.yy.hiyo.bbs.bussiness.publish.data.e r44 = r43.q();
        if (r44 == null) goto L118;
        if (r44.m() != 4) goto L118;
        boolean r112 = true;
    L119:
        if (r112 == false) goto L128;
        r3.G(SourceType.VIDEO_EXPORT.getValue());
        StringBuilder r45 = new StringBuilder();
        r45.append("VIDEO FROM MTV SOURCE = 11 ");
        com.yy.hiyo.bbs.bussiness.publish.data.c r46 = this.e;
        if (r46 == null) goto L125;
        com.yy.hiyo.bbs.bussiness.publish.data.e r47 = r46.q();
        if (r47 == null) goto L125;
        Object r48 = Integer.valueOf(r47.d());
    L126:
        r45.append(r48);
        com.yy.base.logger.m.l("PublishBBSService", r45.toString(), new Object[0]);
    L125:
        r48 = null;
    L118:
        r112 = false;
    L76:
        r111 = false;
        goto L77
    L61:
        com.yy.hiyo.bbs.bussiness.publish.data.c r49 = this.e;
        if (r49 != null) goto L64;
    L66:
        boolean r113 = false;
    L67:
        if (r113 == false) goto L69;
        r23 = SourceType.Channel_Share;
        goto L60
    L64:
        if (r49.i() != 30) goto L66;
        r113 = true;
        goto L67
    L55:
        if (r6.i() != 6) goto L57;
        r110 = true;
        goto L58
    L37:
        if (r1.o().getMType() != 8) goto L39;
        r0 = true;
        r3.H(r1.o().getMId(), r1.o().getMText(), r1.o().getMDesc(), r1.o().getMAid(), r1.o().getMJumpUrl(), r1.o().getMGid(), r1.o().getMType(), r1.o().getMActivityId(), r1.o().getMActivityTemplateName(), r1.o().getMActivityJumpUrl(), r1.o().getMIsFeedShow());
        goto L42
    L39:
        r0 = true;
        r3.I(r1.o().getMId(), r1.o().getMText(), r1.o().getMDesc(), r1.o().getMAid(), r1.o().getMJumpUrl(), r1.o().getMGid(), r1.o().getMActivityId(), r1.o().getMActivityTemplateName(), r1.o().getMActivityJumpUrl(), r1.o().getMIsFeedShow());
        goto L42
    L28:
        if (r19.length() == 0) goto L31;
        r20 = false;
        goto L32
    L7:
        r5 = null;
        goto L9
    }

    private static final void N(n0 r3, long r4, com.yy.hiyo.bbs.base.service.g r6, com.yy.hiyo.bbs.base.bean.o0 r7) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$postEntity");
        r3.h.d(System.currentTimeMillis());
        r3.h.e(r4);
        if (r6 == null) goto L6;
        r6.jO(r7, r3.h);
        return;
    }

    private final void O(com.yy.hiyo.bbs.bussiness.publish.data.c r7, boolean r8) {
        com.yy.hiyo.bbs.bussiness.publish.data.e r0 = r7.q();
        Intrinsics.e(r0);
        String r1 = r(r0.i(), ".mp4");
        r7.q().q(r1);
        com.yy.base.logger.m.l("PublishBBSService", "Video File size:" + (new File(r7.q().i()).length() / ((long) Segment.SHARE_MINIMUM)) + "kb", new Object[0]);
        if (r8 == false) goto L5;
        ((com.yy.appbase.service.z) ServiceManagerProxy.c().U(com.yy.appbase.service.z.class)).Rc(r1, this.i);
        return;
    L5:
        ((com.yy.appbase.service.y) ServiceManagerProxy.c().U(com.yy.appbase.service.y.class)).bf(r1, r7.q().i(), this.i);
    }

    private final void P(com.yy.hiyo.bbs.bussiness.publish.data.c r3, boolean r4) {
        com.yy.hiyo.bbs.bussiness.publish.data.e r0 = r3.q();
        Intrinsics.e(r0);
        String r1 = s(r0.c());
        r3.q().n(r1);
        if (r4 == false) goto L5;
        ((com.yy.appbase.service.z) ServiceManagerProxy.c().U(com.yy.appbase.service.z.class)).Rc(r1, this.g);
        return;
    L5:
        ((com.yy.appbase.service.y) ServiceManagerProxy.c().U(com.yy.appbase.service.y.class)).bf(r1, r3.q().c(), this.g);
    }

    public static /* synthetic */ void a(n0 r0) {
        J(r0);
    }

    public static /* synthetic */ void b(com.yy.hiyo.bbs.bussiness.publish.data.c r0, n0 r1, boolean r2) {
        G(r0, r1, r2);
    }

    public static /* synthetic */ void c(n0 r0) {
        q(r0);
    }

    public static /* synthetic */ void d(n0 r0, long r1, com.yy.hiyo.bbs.base.service.g r3, com.yy.hiyo.bbs.base.bean.o0 r4) {
        N(r0, r1, r3, r4);
    }

    public static /* synthetic */ void e(com.yy.hiyo.bbs.bussiness.publish.data.c r0, n0 r1, com.yy.appbase.service.y r2) {
        F(r0, r1, r2);
    }

    public static /* synthetic */ void f(n0 r0, int r1) {
        D(r0, r1);
    }

    public static final /* synthetic */ void g(n0 r0) {
        r0.p();
    }

    public static final /* synthetic */ n0 h() {
        return k;
    }

    public static final /* synthetic */ boolean i(n0 r0) {
        return r0.d;
    }

    public static final /* synthetic */ void j(n0 r0, int r1) {
        r0.B(r1);
    }

    public static final /* synthetic */ void k(n0 r0, int r1, BasePostInfo r2) {
        r0.C(r1, r2);
    }

    public static final /* synthetic */ void l(n0 r0) {
        r0.L();
    }

    public static final /* synthetic */ void m(n0 r0, long r1) {
        r0.M(r1);
    }

    private final boolean n(String r4) {
        if (new File(r4).exists() == true) goto L5;
        this.f = false;
        B(4);
        com.yy.base.logger.m.l("PublishBBSService", "发布中文件不存在，checkFileExist:" + r4, new Object[0]);
        return false;
    L5:
        return true;
    }

    private final void o() {
        com.yy.base.logger.m.l("PublishBBSService", "clearData", new Object[0]);
        this.a.getAndSet(0);
        this.c.getAndSet(0);
        this.b.getAndSet(0);
        this.e = null;
        this.d = false;
    }

    private final void p() {
        com.yy.base.taskexecutor.u.q(new l0(this));
    }

    private static final void q(n0 r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        String r0 = w1.d0() + File.separator + "bbs";     // Catch: Exception -> L21
        if (new File(r0).exists() == true) goto L7;
    L9:
        com.yy.hiyo.bbs.bussiness.publish.data.c r7 = r6.e;     // Catch: Exception -> L21
        if (r7 == null) goto L32;
        List<com.yy.hiyo.bbs.bussiness.publish.data.f> r8 = r7.k();     // Catch: Exception -> L21
        if (r8 == null) goto L33;
        Iterator<T> r9 = r8.iterator();     // Catch: Exception -> L21
    L14:
        if (r9.hasNext() == false) goto L34;
        com.yy.hiyo.bbs.bussiness.publish.data.f r1 = (com.yy.hiyo.bbs.bussiness.publish.data.f) r9.next();     // Catch: Exception -> L21
        if (com.yy.hiyo.videorecord.v.a.a(r1.b()) == true) goto L18;
        com.yy.base.logger.m.l("PublishBBSService", "img is not bbs crop file", new Object[0]);     // Catch: Exception -> L21
        goto L14
    L18:
        w1.B(new File(r1.b()));     // Catch: Exception -> L21
        goto L14
    L34:
        return;
    L33:
        return;
    L32:
        return;
    L7:
        if (new File(r0).isDirectory() == false) goto L9;
        com.yy.base.logger.m.l("PublishBBSService", "deleteTempBBSFile path:" + r0 + " deleteSuccess:" + w1.B(new File(r0)), new Object[0]);     // Catch: Exception -> L21
    L21:
        e = move-exception;
        e.printStackTrace();
    }

    private final String t(String r8, String r9, String r10) {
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

    static /* synthetic */ String u(n0 r0, String r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = ".jpg";
    L6:
        return r0.t(r1, r2, r3);
    }

    private final BasePostInfo z() {
        com.yy.hiyo.bbs.bussiness.publish.data.c r0 = this.e;
        if (r0 == null) goto L58;
        com.yy.hiyo.bbs.base.bean.o0.a r1 = com.yy.hiyo.bbs.base.bean.o0.t.a();
        boolean r3 = true;
        if ((!r0.k().isEmpty()) == false) goto L19;
        ArrayList r2 = new ArrayList();
        Iterator<com.yy.hiyo.bbs.bussiness.publish.data.f> r5 = r0.k().iterator();
    L8:
        if (r5.hasNext() == false) goto L17;
        com.yy.hiyo.bbs.bussiness.publish.data.f r6 = r5.next();
        PostImage r7 = new PostImage();
        r7.setMWidth(Integer.valueOf(r6.e()));
        r7.setMHeight(Integer.valueOf(r6.a()));
        if (r6.d().length() != 0) goto L12;
        boolean r8 = true;
    L13:
        if (r8 == false) goto L15;
        String r9 = r6.b();
    L16:
        r7.setMUrl(r9);
        r2.add(r7);
        goto L8
    L15:
        r9 = r6.d();
        goto L16
    L12:
        r8 = false;
        goto L13
    L17:
        r1.y(r2);
    L19:
        if (r0.q() == null) goto L35;
        VideoSectionInfo r4 = new VideoSectionInfo();
        if (r0.q().g().length() != 0) goto L23;
        boolean r10 = true;
    L24:
        if (r10 == false) goto L26;
        String r11 = r0.q().i();
    L27:
        r4.setMUrl(r11);
        if (r0.q().f().length() != 0) goto L30;
        boolean r12 = true;
    L31:
        if (r12 == false) goto L33;
        String r13 = r0.q().c();
    L34:
        r4.setMSnap(r13);
        r4.setMLength(Integer.valueOf(r0.q().d()));
        r4.setMWidth(Integer.valueOf(r0.q().h()));
        r4.setMHeight(Integer.valueOf(r0.q().e()));
        r1.K(r4);
        goto L35
    L33:
        r13 = r0.q().f();
        goto L34
    L30:
        r12 = false;
        goto L31
    L26:
        r11 = r0.q().g();
        goto L27
    L23:
        r10 = false;
    L35:
        r1.A(r0.j().c(), r0.j().b(), r0.j().a());
        ArrayList r14 = new ArrayList();
        Iterator<T> r15 = r0.e().iterator();
        int r16 = 0;
    L37:
        if (r15.hasNext() == false) goto L42;
        Object r17 = r15.next();
        int r18 = r16 + 1;
        if (r16 >= 0) goto L41;
        kotlin.collections.r.v();
    L41:
        long r19 = ((Number) r17).longValue();
        com.yy.hiyo.bbs.base.bean.a r20 = new com.yy.hiyo.bbs.base.bean.a();
        r20.f(r19);
        r20.d(r0.c().get(r16));
        r20.e(r0.d().get(r16));
        r14.add(r20);
        r16 = r18;
        goto L37
    L42:
        String r21 = r0.h();
        if (r21 != null) goto L45;
    L48:
        if (r3 == true) goto L51;
        String r22 = r0.h();
        Intrinsics.e(r22);
        r1.J(r22, r14, r0.b());
    L51:
        if (r0.o() != null) goto L53;
    L56:
        r1.E(r0.m());
        return com.yy.hiyo.bbs.base.q.a.b(r1.c());
    L53:
        if (r0.o().getMType() != 8) goto L55;
        r1.H(r0.o().getMId(), r0.o().getMText(), r0.o().getMDesc(), r0.o().getMAid(), r0.o().getMJumpUrl(), r0.o().getMGid(), r0.o().getMType(), r0.o().getMActivityId(), r0.o().getMActivityTemplateName(), r0.o().getMActivityJumpUrl(), r0.o().getMIsFeedShow());
        goto L56
    L55:
        r1.I(r0.o().getMId(), r0.o().getMText(), r0.o().getMDesc(), r0.o().getMAid(), r0.o().getMJumpUrl(), r0.o().getMGid(), r0.o().getMActivityId(), r0.o().getMActivityTemplateName(), r0.o().getMActivityJumpUrl(), r0.o().getMIsFeedShow());
        goto L56
    L45:
        if (r21.length() == 0) goto L48;
        r3 = false;
        goto L48
    L58:
        return null;
    }

    public void E(@NotNull final com.yy.hiyo.bbs.bussiness.publish.data.c r8, final boolean r9) {
        Intrinsics.checkNotNullParameter(r8, "publishEntity");
        GlobalBanInterface r0 = GlobalBanInterface.f;
        if (r0.l() == false) goto L5;
        com.yy.base.logger.m.d("PublishBBSService", "publishBBS ban!!!", new Object[0]);
        r0.o();
    L5:
        long r1 = System.currentTimeMillis();
        this.g.e(r1);
        this.i.e(r1);
        o();
        A(r8);
        this.e = r8;
        if (this.f == true) goto L8;
        B(0);
    L8:
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        Intrinsics.e(r4);
        final com.yy.appbase.service.y r5 = (com.yy.appbase.service.y) r4.U(com.yy.appbase.service.y.class);
        if ((!r8.k().isEmpty()) == false) goto L11;
        this.d = false;
        com.yy.base.taskexecutor.u.q(new h0(r8, this, r5));
    L11:
        com.yy.hiyo.bbs.bussiness.publish.data.e r6 = r8.q();
        if (r6 == null) goto L20;
        String r7 = r6.i();
        if (r7 == null) goto L20;
        if (r7.length() <= 0) goto L18;
        boolean r10 = true;
    L19:
        Boolean r11 = Boolean.valueOf(r10);
    L22:
        if (com.yy.appbase.extension.a.a(r11) == false) goto L25;
        this.d = true;
        com.yy.base.taskexecutor.u.q(new i0(r8, this, r9));
    L25:
        if (this.a.get() != 0) goto L27;
        M(System.currentTimeMillis() - r1);
    L27:
        com.yy.base.logger.m.l("PublishBBSService", "publishBBS  uploadIndex:" + this.a.get() + " publishEntity:" + r8 + ' ', new Object[0]);
        return;
    L18:
        r10 = false;
    L20:
        r11 = null;
        goto L22
    }

    public void H() {
        if (this.e == null) goto L9;
        this.f = true;
        if (this.a.get() != this.b.get()) goto L7;
        M(-1);
        return;
    L7:
        com.yy.hiyo.bbs.bussiness.publish.data.c r0 = this.e;
        Intrinsics.e(r0);
        E(r0, false);
        return;
    }

    public void I() {
        this.f = false;
        com.yy.base.taskexecutor.u.q(new m0(this));
    }

    public final void K(boolean r1) {
        this.f = r1;
    }

    @NotNull
    public final String r(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "defaultSuffix");
        return t("bbs/video/", r2, r3);
    }

    @NotNull
    public final String s(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "path");
        int r0 = kotlin.text.h.n0(r8, ".", 0, false, 6, null);
        if (r0 < 0) goto L5;
        String r1 = r8.substring(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).substring(startIndex)");
    L7:
        return t("bbs/videosnap/", r8, r1);
    L5:
        r1 = ".png";
        goto L7
    }

    @Nullable
    public final com.yy.hiyo.bbs.bussiness.publish.data.c v() {
        return this.e;
    }

    @NotNull
    public final AtomicInteger w() {
        return this.c;
    }

    @NotNull
    public final AtomicInteger x() {
        return this.a;
    }

    @NotNull
    public final AtomicInteger y() {
        return this.b;
    }
}
