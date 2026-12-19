package com.yy.hiyo.bbs.service;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q0;
import com.yy.appbase.unifyconfig.config.r0;
import com.yy.base.utils.s1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.ShareTagPostReq;
import net.ihago.bbs.srv.mgr.ShareTagPostRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class BbsShareService implements com.yy.hiyo.bbs.base.service.c {
    static final /* synthetic */ kotlin.reflect.l<Object>[] j = null;

    @NotNull
    private final com.yy.framework.core.m a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final com.yy.appbase.util.w c;
    private final long d;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h f;

    @Nullable
    private com.yy.appbase.ui.dialog.m0 g;

    @Nullable
    private com.yy.framework.core.t h;

    @Nullable
    private BasePostInfo i;

    public static final class a implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ BbsShareService a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ Function1<String, Unit> d;
        final /* synthetic */ String e;

        /* JADX WARN: Multi-variable type inference failed */
        a(BbsShareService r1, int r2, long r3, Function1<? super String, Unit> r5, String r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(@Nullable String r12, int r13, @Nullable String r14) {
            com.yy.base.logger.m.l("BbsShareService", "convertShortUrl onError " + r13 + ", " + r14, new Object[0]);
            BbsShareService.t(this.a, "", null, this.b, "short_url", 2, "Error " + r13 + " Msg:" + r14, System.currentTimeMillis() - this.c);
            this.d.invoke(this.e);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(@Nullable String r12, @Nullable String r13) {
            com.yy.base.logger.m.l("BbsShareService", "convertShortUrl onSuccess " + r13, new Object[0]);
            BbsShareService.t(this.a, "", null, this.b, "short_url", 1, "", System.currentTimeMillis() - this.c);
            Function1<String, Unit> r14 = this.d;
            if (r13 != null) goto L5;
            r13 = "";
        L5:
            r14.invoke(r13);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ Function1<Map<Long, ? extends UserInfoKS>, Unit> a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ Function1 a;
            final /* synthetic */ List b;

            public a(Function1 r1, List r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Function1 r0 = this.a;
                List r1 = this.b;
                if (r1 != null) goto L5;
                r1 = kotlin.collections.r.m();
            L5:
                ArrayList r2 = new ArrayList(kotlin.collections.r.w(r1, 10));
                Iterator r3 = r1.iterator();
            L7:
                if (r3.hasNext() == false) goto L9;
                UserInfoKS r4 = (UserInfoKS) r3.next();
                r2.add(kotlin.o.a(Long.valueOf(r4.uid), r4));
                goto L7
            L9:
                r0.invoke(kotlin.collections.j0.t(r2));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Map<Long, ? extends UserInfoKS>, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            this.a.invoke(kotlin.collections.j0.h());
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            com.yy.base.taskexecutor.u.X(new a(this.a, r5), 0);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.framework.core.t {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ c a;

            public a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.E0, this.a);
                com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.F0, this.a);
            }
        }

        c(String r1, String r2, int r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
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
        @Override // com.yy.framework.core.t
        public void notify(@NotNull com.yy.framework.core.y r10) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.NOTIFICATION);
            int r0 = r10.a;
            if (r0 != com.yy.appbase.notify.a.E0) goto L40;
            Object r11 = r10.b;
            String r1 = null;
            String r2 = null;
            Long r3 = null;
            if ((r11 instanceof Map) == false) goto L7;
            Map r12 = (Map) r11;
        L8:
            if (r12 == null) goto L43;
            String r4 = this.a;
            String r5 = this.b;
            int r6 = this.c;
            String r7 = this.d;
            Object r8 = r12.get("target_type");
            String r9 = "";
            if (Intrinsics.c(r8, "channel") == false) goto L20;
            Object r13 = r12.get("hago_channel_id");
            if ((r13 instanceof String) == false) goto L14;
            r2 = (String) r13;
        L14:
            b1 r14 = b1.a;
            if (r2 != null) goto L17;
            String r15 = "";
        L18:
            r14.j1(r4, r5, r15, r6, r7);
            return;
        L17:
            r15 = r2;
            goto L18
        L20:
            if (Intrinsics.c(r8, "im") == false) goto L26;
            Object r16 = r12.get("target_uid");
            if ((r16 instanceof Long) == false) goto L24;
            r3 = (Long) r16;
        L24:
            b1.a.l1(r4, r5, String.valueOf(CommonExtensionsKt.p(r3)), r7);
            return;
        L26:
            if (Intrinsics.c(r8, "recent_chat") == false) goto L46;
            Object r17 = r12.get("target_uid");
            if ((r17 instanceof Long) == false) goto L30;
            Long r18 = (Long) r17;
        L31:
            long r19 = CommonExtensionsKt.p(r18);
            Object r110 = r12.get("hago_channel_id");
            if ((r110 instanceof String) == false) goto L34;
            r1 = (String) r110;
        L34:
            b1 r20 = b1.a;
            String r21 = String.valueOf(r19);
            if (r1 == null) goto L38;
            r9 = r1;
        L38:
            r20.n1(r4, r5, r21, r7, r9);
            return;
        L30:
            r18 = null;
            goto L31
        L46:
            return;
        L43:
            return;
        L7:
            r12 = null;
            goto L8
        L40:
            if (r0 != com.yy.appbase.notify.a.F0) goto L48;
            com.yy.base.taskexecutor.u.X(new a(this), 0);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<ShareTagPostRes> {
        final /* synthetic */ BbsShareService g;
        final /* synthetic */ String h;
        final /* synthetic */ BasePostInfo i;
        final /* synthetic */ int j;
        final /* synthetic */ long k;
        final /* synthetic */ Function2<Long, Boolean, Unit> l;

        /* JADX WARN: Multi-variable type inference failed */
        d(BbsShareService r1, String r2, BasePostInfo r3, int r4, long r5, Function2<? super Long, ? super Boolean, Unit> r7) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
            this.k = r5;
            this.l = r7;
            super("BbsShareServicemarkShareable");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ShareTagPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            BbsShareService.t(this.g, this.h, this.i, this.j, "make_shareable", 2, "Error " + r11 + " Reason:" + r10, System.currentTimeMillis() - this.k);
            com.yy.base.logger.m.w("BbsShareService", "markShareable onError " + r10 + ", " + r11, new Object[0]);
            this.l.invoke(Long.valueOf((long) r11), Boolean.FALSE);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ShareTagPostRes) r1, r2, r4);
        }

        public void x(@NotNull ShareTagPostRes r11, long r12, @Nullable String r14) {
            Intrinsics.checkNotNullParameter(r11, "res");
            super.w(r11, r12, r14);
            BbsShareService.t(this.g, this.h, this.i, this.j, "make_shareable", 1, "", System.currentTimeMillis() - this.k);
            com.yy.base.logger.m.l("BbsShareService", "markShareable onResponse " + r12, new Object[0]);
            this.l.invoke(Long.valueOf(r12), Boolean.valueOf(q(r12)));
        }
    }

    static {
        j = new kotlin.reflect.l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(BbsShareService.class, "userInfoService", "getUserInfoService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    public BbsShareService(@NotNull com.yy.framework.core.m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        this.a = r3;
        this.b = kotlin.k.b(BbsShareService$shareService$2.INSTANCE);
        this.c = new com.yy.appbase.util.w(com.yy.appbase.service.g0.class);
        O();
        this.d = 1750;
    }

    private final String A(String r2) {
        String r3 = Uri.encode(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "encode(text)");
        return r3;
    }

    private final void C(long r3) {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r3, null);
    }

    private final void D(List<Long> r3, Function1<? super Map<Long, ? extends UserInfoKS>, Unit> r4) {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).O6(r3, new b(r4));
    }

    private final com.yy.hiyo.share.base.c E() {
        Object r0 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-shareService>(...)");
        return (com.yy.hiyo.share.base.c) r0;
    }

    private final com.yy.appbase.service.g0 H() {
        return (com.yy.appbase.service.g0) this.c.a(this, j[0]);
    }

    private final void J() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.f;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.f = null;
        this.g = null;
    }

    private final void K(String r2, String r3, int r4, String r5) {
        this.h = new c(r3, r2, r4, r5);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.E0, this.h);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.F0, this.h);
    }

    private final void N(String r12, BasePostInfo r13, int r14, Function2<? super Long, ? super Boolean, Unit> r15) {
        if (r13 == null) goto L5;
        String r0 = r13.getPostId();
        if (r0 == null) goto L5;
    L6:
        com.yy.base.logger.m.l("BbsShareService", "markShareable tadId " + r12 + ", postId " + r0, new Object[0]);
        com.yy.hiyo.proto.r.o().H(new ShareTagPostReq.Builder().tid(r12).post_id(r0).build(), new d(this, r12, r13, r14, System.currentTimeMillis(), r15));
        return;
    L5:
        r0 = "";
        goto L6
    }

    private final void O() {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.bbs.service.d());
    }

    private static final void R() {
        File r0 = com.yy.base.utils.filestorage.b.l().g("BBSVideoDownload", false, false, false, 1);
        final long r1 = System.currentTimeMillis() - s1.a.a(1);
        File[] r2 = r0.listFiles(new e(r1));
        if (r2 == null) goto L7;
        int r3 = r2.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L9;
        File r5 = r2[r4];
        w1.B(r5);
        com.yy.base.logger.m.l("BbsShareService", "Delete History File " + r5.getName(), new Object[0]);
        r4 = r4 + 1;
        goto L5
    L9:
        return;
    }

    private static final boolean S(long r2, File r4) {
        if (r4.lastModified() >= r2) goto L5;
        return true;
    L5:
        return false;
    }

    private final void T(String r5, BasePostInfo r6, int r7, String r8, int r9, String r10, long r11) {
        if (r6 != null) goto L4;
        r6 = this.i;
    L4:
        int r0 = 3;
        if (r6 != null) goto L7;
    L14:
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "bbs_share_result_detail");
        if (r6 == null) goto L18;
        String r12 = r6.getPostId();
        if (r12 == null) goto L18;
    L19:
        com.yy.yylite.commonbase.hiido.i.O(r1.p("post_id", r12).p("tag_id", r5).p("share_platform", String.valueOf(r7)).p("share_content_type", String.valueOf(r0)).p("share_step", r8).p("step_result_code", String.valueOf(r9)).p("step_result_msg", r10).p("share_abtest", String.valueOf(com.yy.appbase.abtest.newab.a.d)).p("step_spend_time", String.valueOf(r11)));
        return;
    L18:
        r12 = "";
        goto L19
    L7:
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r6) == null) goto L10;
        r0 = 1;
        goto L14
    L10:
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r6) == null) goto L12;
    L13:
        r0 = 2;
        goto L14
    L12:
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.e(r6) == null) goto L14;
        goto L13
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v26, types: [T] */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52, types: [T] */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r0v71 */
    /* JADX WARN: Type inference failed for: r0v72, types: [T] */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83, types: [T] */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37, types: [T] */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r5v11, types: [T] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [T] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [T] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [T] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [T] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [T] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6, types: [T] */
    /* JADX WARN: Type inference failed for: r5v7 */
    private final void W(final int r23, final BasePostInfo r24, final String r25, final int r26, BasePostInfo r27, final ShareData.b r28, final Function1<? super ShareData, Unit> r29) {
        if (r23 == 1) goto L16;
        if (r23 == 2) goto L15;
        if (r23 != 3) goto L7;
        String r3 = "10";
    L17:
        final Ref$IntRef r14 = new Ref$IntRef();
        String r15 = x0.k(R.string.tips_share_post_text);
        b1 r5 = b1.a;
        r5.m1(r24.getTagId(), r25, r3);
        r5.k1(r24.getTagId(), r25, r26, r3, r14.element);
        K(r25, r24.getTagId(), r23, r3);
        final Ref$ObjectRef r11 = new Ref$ObjectRef();
        r11.element = x0.k(R.string.short_tips_bbs_share_post);
        final Ref$ObjectRef r10 = new Ref$ObjectRef();
        ?? r6 = "";
        r10.element = "";
        final Ref$ObjectRef r9 = new Ref$ObjectRef();
        r9.element = "";
        final Ref$IntRef r8 = new Ref$IntRef();
        int r7 = com.yy.hiyo.bbs.base.s.a.a(r27);
        String r18 = null;
        if (r7 == 1) goto L177;
        if (r7 != 2) goto L21;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r0 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r27);
        if (r0 == null) goto L172;
        ArrayList<PostImage> r1 = r0.a();
        if (r1 == null) goto L172;
        PostImage r2 = r1.get(0);
        if (r2 == null) goto L172;
        String r4 = r2.getMUrl();
    L173:
        if (r4 == null) goto L176;
        r6 = r4;
    L176:
        r10.element = r6;
        BbsShareCardType r12 = BbsShareCardType.POST_IMAGE;
    L185:
        BbsShareCardType r19 = r12;
    L187:
        if (((CharSequence) r9.element).length() != 0) goto L189;
        boolean r13 = true;
    L190:
        if (r13 == false) goto L192;
        ?? r16 = x0.k(R.string.short_tips_bbs_share_post_click_see_more);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.short…hare_post_click_see_more)");
        r9.element = r16;
    L192:
        final Ref$IntRef r17 = new Ref$IntRef();
        com.yy.appbase.unifyconfig.config.a r20 = UnifyConfig.INSTANCE.getConfigData(BssCode.BBS_SHARE_CONFIG);
        if ((r20 instanceof q0) == false) goto L201;
        r0 r21 = ((q0) r20).a();
        if (r21 == null) goto L201;
        if (r21.b() == false) goto L199;
        r17.element = 4;
        boolean r22 = true;
    L200:
        boolean r110 = r22;
    L202:
        if (r110 == false) goto L204;
        r11.element = x0.k(R.string.tips_share_post_text_in);
    L204:
        TextSectionInfo r30 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r27);
        if (r30 == null) goto L207;
        String r31 = r30.getMTxt();
    L208:
        if (r31 != null) goto L210;
    L213:
        boolean r32 = true;
    L214:
        if (r32 == true) goto L219;
        TextSectionInfo r33 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r27);
        if (r33 == null) goto L218;
        r18 = r33.getMTxt();
    L218:
        r11.element = r18;
    L219:
        final String r34 = r3;
        final kotlin.jvm.functions.p<String, String, Integer, String, File, Unit> r111 = new BbsShareService$sharePost$finalBlock$1(r26, r25, r34, r23, this, r9, r17, r10, r24, r28, r29);
        final BbsShareCardType r35 = r19;
        final Function1 r112 = new BbsShareService$sharePost$titleBlock$1(r26, r25, r35, r8, r24, r10, r9, r111, r14);
        if (r26 == 13) goto L224;
        if (r110 == false) goto L223;
        Intrinsics.checkNotNullExpressionValue(r15, "newTitle");
        r112.invoke(r15);
        return;
    L223:
        D(kotlin.collections.r.e(Long.valueOf(com.yy.appbase.account.b.n())), new BbsShareService$sharePost$4(r112, r11));
        return;
    L224:
        Object r36 = r11.element;
        Intrinsics.checkNotNullExpressionValue(r36, "title");
        r112.invoke(r36);
        return;
    L210:
        if (r31.length() == 0) goto L213;
        r32 = false;
        goto L214
    L207:
        r31 = null;
        goto L208
    L199:
        r22 = false;
    L201:
        r110 = false;
        goto L202
    L189:
        r13 = false;
    L172:
        r4 = null;
        goto L173
    L21:
        if (r7 != 3) goto L23;
        r3 = r3;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r37 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r27);
        if (r37 == null) goto L147;
        ArrayList<PostImage> r38 = r37.a();
        if (r38 == null) goto L147;
        PostImage r39 = r38.get(0);
        if (r39 == null) goto L147;
        ?? r40 = r39.getMUrl();
    L148:
        if (r40 != 0) goto L150;
        r40 = "";
    L150:
        r10.element = r40;
        TextSectionInfo r41 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r27);
        if (r41 == null) goto L153;
        String r42 = r41.getMTxt();
    L154:
        if (r42 == null) goto L157;
        r6 = r42;
    L157:
        r9.element = r6;
        BbsShareCardType r43 = BbsShareCardType.POST_IMAGE;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r44 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r27);
        if (r44 == null) goto L162;
        ArrayList<PostImage> r45 = r44.a();
        if (r45 == null) goto L162;
        Integer r46 = Integer.valueOf(r45.size());
    L163:
        r8.element = CommonExtensionsKt.o(r46);
    L139:
        r19 = r43;
    L162:
        r46 = null;
        goto L163
    L153:
        r42 = null;
    L147:
        r40 = 0;
        goto L148
    L23:
        if (r7 != 4) goto L25;
        r3 = r3;
        VideoSectionInfo r47 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r27);
        if (r47 == null) goto L133;
        String r48 = r47.getMSnap();
    L134:
        if (r48 == null) goto L137;
        r6 = r48;
    L137:
        r10.element = r6;
    L138:
        r43 = BbsShareCardType.POST_MEDIA;
        goto L139
    L133:
        r48 = null;
        goto L134
    L25:
        if (r7 != 5) goto L27;
        r3 = r3;
        VideoSectionInfo r49 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r27);
        if (r49 == null) goto L119;
        ?? r50 = r49.getMSnap();
    L120:
        if (r50 != 0) goto L122;
        r50 = "";
    L122:
        r10.element = r50;
        TextSectionInfo r51 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r27);
        if (r51 == null) goto L125;
        String r52 = r51.getMTxt();
    L126:
        if (r52 == null) goto L129;
    L128:
        r6 = r52;
    L129:
        r9.element = r6;
        goto L138
    L125:
        r52 = null;
        goto L126
    L119:
        r50 = 0;
        goto L120
    L27:
        if (r7 == 17) goto L104;
        long r113 = 0;
        if (r7 != 32) goto L31;
        r3 = r3;
        BasePostInfo.e r53 = r27.getSharedChannel();
        if (r53 == null) goto L83;
        String r54 = r53.d();
        if (r54 == null) goto L83;
        if (r54.length() != 0) goto L79;
        boolean r55 = true;
        boolean r56 = true;
    L80:
        if (r56 != r55) goto L83;
        boolean r57 = true;
    L84:
        if (r57 == false) goto L96;
        com.yy.appbase.service.g0 r58 = H();
        if (r58 == null) goto L93;
        BasePostInfo.e r59 = r27.getSharedChannel();
        if (r59 == null) goto L90;
        r113 = r59.b();
    L90:
        UserInfoKS r60 = r58.u3(r113);
        if (r60 == null) goto L93;
        String r61 = r60.avatar;
    L94:
        if (r61 == null) goto L103;
    L102:
        r6 = r61;
    L103:
        r10.element = r6;
        r43 = BbsShareCardType.POST_IMAGE;
    L93:
        r61 = null;
        goto L94
    L96:
        BasePostInfo.e r62 = r27.getSharedChannel();
        if (r62 == null) goto L99;
        r61 = r62.d();
    L100:
        if (r61 != null) goto L102;
    L99:
        r61 = null;
        goto L100
    L79:
        r55 = true;
        r56 = false;
    L83:
        r57 = false;
        goto L84
    L31:
        if (r7 == 33) goto L34;
        r10.element = "";
        r19 = BbsShareCardType.POST_TEXT;
        r3 = r3;
        goto L187
    L34:
        BasePostInfo.e r63 = r27.getSharedChannel();
        if (r63 == null) goto L44;
        String r64 = r63.d();
        if (r64 == null) goto L44;
        if (r64.length() != 0) goto L41;
        boolean r65 = true;
    L42:
        if (r65 != true) goto L44;
        boolean r66 = true;
    L45:
        if (r66 == false) goto L58;
        com.yy.appbase.service.g0 r67 = H();
        if (r67 == null) goto L54;
        BasePostInfo.e r68 = r27.getSharedChannel();
        if (r68 == null) goto L51;
        r113 = r68.b();
    L51:
        r3 = r3;
        UserInfoKS r69 = r67.u3(r113);
        if (r69 == null) goto L55;
        ?? r70 = r69.avatar;
    L56:
        if (r70 == 0) goto L63;
    L64:
        r10.element = r70;
        TextSectionInfo r71 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r27);
        if (r71 == null) goto L67;
        String r72 = r71.getMTxt();
    L68:
        if (r72 == null) goto L71;
        r6 = r72;
    L71:
        r9.element = r6;
        r19 = BbsShareCardType.POST_IMAGE;
        goto L187
    L67:
        r72 = null;
    L63:
        r70 = "";
    L55:
        r70 = 0;
        goto L56
    L54:
        r3 = r3;
        goto L55
    L58:
        r3 = r3;
        BasePostInfo.e r73 = r27.getSharedChannel();
        if (r73 == null) goto L61;
        r70 = r73.d();
    L62:
        if (r70 != 0) goto L64;
    L61:
        r70 = 0;
        goto L62
    L41:
        r65 = false;
    L44:
        r66 = false;
        goto L45
    L104:
        r3 = r3;
        KtvSectionInfo r74 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.e(r27);
        if (r74 == null) goto L107;
        ?? r75 = r74.getMCoverUrl();
    L108:
        if (r75 != 0) goto L110;
        r75 = "";
    L110:
        r10.element = r75;
        TextSectionInfo r76 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r27);
        if (r76 == null) goto L113;
        r52 = r76.getMTxt();
    L114:
        if (r52 != null) goto L128;
    L113:
        r52 = null;
        goto L114
    L107:
        r75 = 0;
        goto L108
    L177:
        TextSectionInfo r77 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r27);
        if (r77 == null) goto L180;
        String r78 = r77.getMTxt();
    L181:
        if (r78 == null) goto L184;
        r6 = r78;
    L184:
        r9.element = r6;
        r12 = BbsShareCardType.POST_TEXT;
        goto L185
    L180:
        r78 = null;
        goto L181
    L7:
        if (r23 != 7) goto L9;
    L13:
        r3 = "11";
        goto L17
    L9:
        if (r23 == 8) goto L15;
        if (r23 == 31) goto L13;
        r3 = "1";
    L15:
        r3 = "9";
        goto L17
    L16:
        r3 = "2";
        goto L17
    }

    private final void X() {
        com.yy.appbase.ui.dialog.m0 r0 = new com.yy.appbase.ui.dialog.m0("", true, true, null);
        if (this.f != null) goto L5;
        this.f = new com.yy.framework.core.ui.dialog.frame.h(this.a.getContext());
    L5:
        com.yy.framework.core.ui.dialog.frame.h r1 = this.f;
        if (r1 == null) goto L8;
        r1.a();
    L8:
        com.yy.framework.core.ui.dialog.frame.h r2 = this.f;
        if (r2 == null) goto L12;
        r2.x(r0);
        return;
    }

    private final void Y(final BasePostInfo r11, final String r12, final int r13, final kotlin.jvm.functions.n<? super Integer, ? super ShareData.b, ? super Function1<? super ShareData, Unit>, Unit> r14) {
        this.i = r11;
        if (r11 == null) goto L6;
        String r0 = r11.getPostId();
        if (r0 == null) goto L6;
    L7:
        final String r7 = r0;
        E().fH(new com.yy.hiyo.bbs.service.c(), new BbsShareService$showShare$2(this, r12, r11, r14, r13, r7), null);
        return;
    L6:
        r0 = "";
        goto L7
    }

    static /* synthetic */ void Z(BbsShareService r0, BasePostInfo r1, String r2, int r3, kotlin.jvm.functions.n r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r2 = "";
    L8:
        r0.Y(r1, r2, r3, r4);
    }

    public static /* synthetic */ boolean b(long r0, File r2) {
        return S(r0, r2);
    }

    public static /* synthetic */ String c() {
        return d0();
    }

    public static /* synthetic */ void d() {
        R();
    }

    private static final String d0() {
        return "bbs";
    }

    public static final /* synthetic */ void e(BbsShareService r0, int r1, String r2, Function1 r3) {
        r0.z(r1, r2, r3);
    }

    public static final /* synthetic */ String f(BbsShareService r0, String r1) {
        return r0.A(r1);
    }

    private final String g0(int r2) {
        if (r2 != 0) goto L4;
        return "6";
    L4:
        if (r2 != 1) goto L6;
        return "5";
    L6:
        if (r2 != 2) goto L8;
        return "1";
    L8:
        if (r2 != 3) goto L10;
        return "3";
    L10:
        if (r2 != 5) goto L12;
        return "2";
    L12:
        if (r2 != 13) goto L14;
        return "8";
    L14:
        if (r2 != 9) goto L16;
        return "4";
    L16:
        if (r2 == 10) goto L18;
        return "";
    L18:
        return "7";
    }

    public static final /* synthetic */ void h(BbsShareService r0, List r1, Function1 r2) {
        r0.D(r1, r2);
    }

    private final void h0(int r6, ShareData.b r7, HagoShareData r8, String r9) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.BBS_SHARE_CONFIG);
        String r1 = r8.getTitle() + '\n' + r8.getSubTitle() + '\n' + r8.getJumpUrl();
        if ((r0 instanceof q0) == false) goto L9;
        r0 r2 = ((q0) r0).a();
        if (r2 == null) goto L9;
        if (r2.b() == false) goto L9;
        r1 = r8.getTitle() + '\n' + r8.getJumpUrl();
    L9:
        r7.e(r8.getImage());
        int r3 = 3;
        boolean r4 = false;
        switch(r6) {
            case 0: goto L47;
            case 1: goto L45;
            case 2: goto L35;
            case 3: goto L25;
            case 4: goto L11;
            case 5: goto L17;
            case 6: goto L15;
            case 7: goto L11;
            case 8: goto L11;
            case 9: goto L14;
            case 10: goto L11;
            case 11: goto L13;
            case 12: goto L11;
            case 13: goto L12;
            default: goto L11;
        };
    L11:
        r7.k(0).g(true).h(r1);
        return;
    L12:
        r7.d(r8);
        return;
    L13:
        r7.j(2).g(true).h(r1).k(0);
        return;
    L14:
        ShareData.b r10 = r7.j(2).h(r1);
    L16:
        r10.k(2);
        return;
    L15:
        r10 = r7.j(1);
        goto L16
    L17:
        String r11 = r8.getVideo();
        if (r11 != null) goto L20;
    L21:
        r4 = true;
    L22:
        if (r4 == false) goto L24;
        r3 = 1;
    L24:
        r7.k(r3).l(r8.getVideo()).h(r1).j(2);
        return;
    L20:
        if (r11.length() != 0) goto L22;
    L25:
        ShareData.b r12 = r7.j(2);
        String r5 = r8.getVideo();
        if (r5 != null) goto L28;
    L29:
        r4 = true;
    L30:
        if (r4 == false) goto L32;
        r3 = 1;
    L32:
        r12.k(r3).l(r8.getVideo()).g(true).h(r1);
        if (TextUtils.isEmpty(r9) == true) goto L62;
    L44:
        r7.e(r9);
        return;
    L62:
        return;
    L28:
        if (r5.length() != 0) goto L30;
    L35:
        ShareData.b r13 = r7.j(2);
        String r14 = r8.getVideo();
        if (r14 != null) goto L38;
    L39:
        r4 = true;
    L40:
        if (r4 == false) goto L42;
        r3 = 1;
    L42:
        r13.k(r3).l(r8.getVideo()).h(r1).g(true);
        if (TextUtils.isEmpty(r9) == false) goto L44;
        return;
    L38:
        if (r14.length() != 0) goto L40;
    L45:
        ShareData.b r15 = r7.j(1).k(0);
    L46:
        r15.h(r1).g(true);
        return;
    L47:
        String r16 = r8.getVideo();
        if (r16 != null) goto L50;
    L53:
        boolean r17 = true;
    L54:
        if (r17 == true) goto L11;
        r15 = r7.j(2).k(3).l(r8.getVideo());
        goto L46
    L50:
        if (r16.length() == 0) goto L53;
        r17 = false;
        goto L54
    }

    public static final /* synthetic */ com.yy.framework.core.m i(BbsShareService r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.share.base.c l(BbsShareService r0) {
        return r0.E();
    }

    public static final /* synthetic */ long n(BbsShareService r2) {
        return r2.d;
    }

    public static final /* synthetic */ void p(BbsShareService r0) {
        r0.J();
    }

    public static final /* synthetic */ void q(BbsShareService r0, String r1, String r2, int r3, String r4) {
        r0.K(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void s(BbsShareService r0, String r1, BasePostInfo r2, int r3, Function2 r4) {
        r0.N(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void t(BbsShareService r0, String r1, BasePostInfo r2, int r3, String r4, int r5, String r6, long r7) {
        r0.T(r1, r2, r3, r4, r5, r6, r7);
    }

    public static final /* synthetic */ void u(BbsShareService r0, int r1, BasePostInfo r2, String r3, int r4, BasePostInfo r5, ShareData.b r6, Function1 r7) {
        r0.W(r1, r2, r3, r4, r5, r6, r7);
    }

    public static final /* synthetic */ void v(BbsShareService r0) {
        r0.X();
    }

    public static final /* synthetic */ String x(BbsShareService r0, int r1) {
        return r0.g0(r1);
    }

    public static final /* synthetic */ void y(BbsShareService r0, int r1, ShareData.b r2, HagoShareData r3, String r4) {
        r0.h0(r1, r2, r3, r4);
    }

    private final void z(int r9, String r10, Function1<? super String, Unit> r11) {
        if (r9 != 13) goto L5;
        r11.invoke(r10);
        return;
    L5:
        long r4 = System.currentTimeMillis();
        com.yy.base.logger.m.l("BbsShareService", "convertShortUrl " + r10, new Object[0]);
        ShortUrlUtil.getShortUrl(r10, new a(this, r9, r4, r11, r10));
    }

    @Override // com.yy.hiyo.bbs.base.service.c
    public void Cj(@NotNull final BasePostInfo r12, @Nullable final com.yy.hiyo.share.base.bean.c r13, final int r14) {
        Intrinsics.checkNotNullParameter(r12, "postInfo");
        if (TextUtils.isEmpty(r12.getPostId()) == false) goto L7;
        com.yy.base.logger.m.d("BbsShareService", "sharePost postId empty", new Object[0]);
        return;
    L7:
        if (r14 != 1) goto L9;
        String r0 = "2";
    L10:
        b1 r1 = b1.a;
        String r2 = r12.getTagId();
        String r3 = r12.getPostId();
        Intrinsics.e(r3);
        r1.m1(r2, r3, r0);
        X();
        final long r8 = System.currentTimeMillis();
        if (r13 == null) goto L13;
        int r4 = r13.b();
    L14:
        N("", r12, r4, new BbsShareService$sharePost$2(this, r14, r12, r8, r13));
        return;
    L13:
        r4 = -1;
        goto L14
    L9:
        r0 = "1";
        goto L10
    }

    @Override // com.yy.hiyo.bbs.base.service.c
    public void cB(@NotNull final BasePostInfo r10, @NotNull final com.yy.hiyo.share.base.bean.c r11, final int r12) {
        Intrinsics.checkNotNullParameter(r10, "postInfo");
        Intrinsics.checkNotNullParameter(r11, "sharePersonBean");
        if (TextUtils.isEmpty(r10.getPostId()) == false) goto L6;
        com.yy.base.logger.m.d("BbsShareService", "sharePostToPlatform postId empty", new Object[0]);
        return;
    L6:
        X();
        this.i = r10;
        final long r5 = System.currentTimeMillis();
        N("", r10, r11.b(), new BbsShareService$sharePostToPlatform$1(this, r12, r10, r11, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.c
    public void iv(@NotNull final String r12, @NotNull final String r13, final long r14, final boolean r16, final int r17, @NotNull final String r18) {
        Intrinsics.checkNotNullParameter(r12, "tagId");
        Intrinsics.checkNotNullParameter(r13, "avatarString");
        Intrinsics.checkNotNullParameter(r18, "tagDetailSouce");
        b1.a.m1(r12, "", "3");
        Z(this, null, r12, r17, new BbsShareService$shareTag$1(r12, this, r17, r13, r14, r16, r18), 1, null);
    }

    @Override // com.yy.hiyo.bbs.base.service.c
    public void nE(@NotNull final BasePostInfo r10, final int r11) {
        Intrinsics.checkNotNullParameter(r10, "postInfo");
        if (TextUtils.isEmpty(r10.getPostId()) == false) goto L7;
        com.yy.base.logger.m.d("BbsShareService", "sharePost postId empty", new Object[0]);
        return;
    L7:
        if (r11 != 1) goto L9;
        String r0 = "2";
    L10:
        b1 r1 = b1.a;
        String r2 = r10.getTagId();
        String r3 = r10.getPostId();
        Intrinsics.e(r3);
        r1.m1(r2, r3, r0);
        Long r4 = r10.getCreatorUid();
        Intrinsics.e(r4);
        C(r4.longValue());
        Z(this, r10, null, r11, new BbsShareService$sharePost$1(r10, this, r11), 2, null);
        return;
    L9:
        r0 = "1";
        goto L10
    }
}
