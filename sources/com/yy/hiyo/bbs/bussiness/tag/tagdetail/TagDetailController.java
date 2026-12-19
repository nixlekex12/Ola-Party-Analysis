package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.b1;
import com.yy.hiyo.bbs.base.bean.g1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.PostFilterParam;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.TagDetailTabId;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.InfoStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagDetailController extends com.yy.hiyo.mvp.base.r implements com.yy.hiyo.bbs.bussiness.tag.tagdetail.a {

    @NotNull
    public static final a y = null;

    @Nullable
    private TagDetailWindow b;
    private TagDetailPageVM c;
    private boolean d;
    private long f;

    @Nullable
    private String g;
    private boolean h;
    private int i;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c j;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c k;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c l;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c m;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c n;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c> o;
    private boolean p;

    @Nullable
    private TagBean q;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r;
    private w0 s;
    private int t;
    private long u;

    @NotNull
    private String v;
    private int w;

    @NotNull
    private final kotlin.j<androidx.lifecycle.u<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>>> x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d {
        final /* synthetic */ TagDetailController a;

        b(TagDetailController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void a(@NotNull j0 r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void b(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void c() {
            TagDetailController.FO(this.a);
        }
    }

    public static final class c implements com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d {
        final /* synthetic */ TagDetailController a;

        c(TagDetailController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void a(@NotNull j0 r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void b(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void c() {
            TagDetailController.FO(this.a);
        }
    }

    public static final class d implements com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d {
        final /* synthetic */ TagDetailController a;

        d(TagDetailController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void a(@NotNull j0 r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void b(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void c() {
            TagDetailController.FO(this.a);
        }
    }

    public static final class e implements com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d {
        final /* synthetic */ TagDetailController a;

        e(TagDetailController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void a(@NotNull j0 r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void b(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void c() {
            TagDetailController.FO(this.a);
        }
    }

    public static final class f implements com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d {
        final /* synthetic */ TagDetailController a;

        f(TagDetailController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void a(@NotNull j0 r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void b(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            TagDetailWindow r0 = TagDetailController.GO(this.a);
            if (r0 == null) goto L8;
            TagDetailPage r1 = r0.getPage();
            if (r1 == null) goto L9;
            r1.fe(r2);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void c() {
            TagDetailController.FO(this.a);
        }
    }

    public static final class g implements com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d {
        final /* synthetic */ TagDetailController a;

        g(TagDetailController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void a(@NotNull j0 r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void b(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            TagDetailWindow r0 = TagDetailController.GO(this.a);
            if (r0 == null) goto L8;
            TagDetailPage r1 = r0.getPage();
            if (r1 == null) goto L9;
            r1.fe(r2);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d
        public void c() {
            TagDetailController.FO(this.a);
        }
    }

    static {
        y = new a(null);
    }

    public TagDetailController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.o = new ArrayList();
        this.r = new ArrayList();
        this.t = 2;
        this.v = "";
        this.x = kotlin.k.b(new TagDetailController$loadmoreObserver$1(this));
    }

    public static /* synthetic */ void AO(TagDetailController r0, FollowState r1) {
        TO(r0, r1);
    }

    public static /* synthetic */ void BO(TagDetailController r0, com.yy.hiyo.bbs.bussiness.tag.bean.u r1) {
        VO(r0, r1);
    }

    public static /* synthetic */ void CO(TagDetailController r0, Integer r1) {
        YO(r0, r1);
    }

    public static /* synthetic */ void DO(TagDetailPage r0, com.yy.hiyo.bbs.bussiness.tag.bean.u r1) {
        WO(r0, r1);
    }

    public static /* synthetic */ void EO(TagDetailController r0, com.yy.hiyo.bbs.base.service.d r1, TagDetailPageVM r2, String r3, Ref$BooleanRef r4, int r5, Ref$BooleanRef r6, Triple r7) {
        RO(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static final /* synthetic */ void FO(TagDetailController r0) {
        r0.PO();
    }

    public static final /* synthetic */ TagDetailWindow GO(TagDetailController r0) {
        return r0.b;
    }

    private final void HO(TagBean r18, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r19) {
        if (r18.getMType() != 6) goto L18;
        com.yy.hiyo.mvp.base.h r11 = vO();
        Intrinsics.checkNotNullExpressionValue(r11, "mvpContext");
        TagDetailPageVM r6 = this.c;
        if (r6 != null) goto L7;
        Intrinsics.x("tagDetailVM");
        r6 = null;
    L7:
        String r12 = r6.x();
        TagDetailPageVM r7 = this.c;
        if (r7 != null) goto L10;
        Intrinsics.x("tagDetailVM");
        r7 = null;
    L10:
        TagBean r14 = r7.y();
        TagDetailPageVM r8 = this.c;
        if (r8 != null) goto L13;
        Intrinsics.x("tagDetailVM");
        r8 = null;
    L13:
        UserInfoKS r15 = r8.M();
        w0 r9 = this.s;
        if (r9 != null) goto L16;
        Intrinsics.x("openParam");
        w0 r16 = null;
    L17:
        VideoTabPresenter r2 = new VideoTabPresenter(r11, r12, 1, r14, r15, r16);
        this.k = r2;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        r2.x(r19);
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r1 = this.k;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        ((VideoTabPresenter) r1).F(new b(this));
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r3 = this.k;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b r4 = ((VideoTabPresenter) r3).w();
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r5 = this.r;
        Intrinsics.e(r4);
        String r10 = x0.k(R.string.title_tab_all);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.title_tab_all)");
        r5.add(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a(r4, r10, TagDetailTabId.ALL));
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c> r13 = this.o;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r17 = this.k;
        Intrinsics.f(r17, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r20 = (VideoTabPresenter) r17;
    L32:
        r13.add(r20);
        return;
    L16:
        r16 = r9;
        goto L17
    L18:
        com.yy.hiyo.mvp.base.h r21 = vO();
        Intrinsics.checkNotNullExpressionValue(r21, "mvpContext");
        TagDetailPageVM r22 = this.c;
        if (r22 != null) goto L21;
        Intrinsics.x("tagDetailVM");
        r22 = null;
    L21:
        String r110 = r22.x();
        TagDetailPageVM r23 = this.c;
        if (r23 != null) goto L24;
        Intrinsics.x("tagDetailVM");
        r23 = null;
    L24:
        TagBean r111 = r23.y();
        TagDetailPageVM r24 = this.c;
        if (r24 != null) goto L27;
        Intrinsics.x("tagDetailVM");
        r24 = null;
    L27:
        UserInfoKS r112 = r24.M();
        w0 r25 = this.s;
        if (r25 != null) goto L30;
        Intrinsics.x("openParam");
        w0 r26 = null;
    L31:
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p r27 = new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p(r21, r110, 1, r111, r112, r26);
        this.k = r27;
        Intrinsics.f(r27, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        r27.x(r19);
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r28 = this.k;
        Intrinsics.f(r28, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        ((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p) r28).F(new c(this));
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r29 = this.k;
        Intrinsics.f(r29, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b r30 = ((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p) r29).w();
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r31 = this.r;
        Intrinsics.e(r30);
        String r32 = x0.k(R.string.title_tab_all);
        Intrinsics.checkNotNullExpressionValue(r32, "getString(R.string.title_tab_all)");
        r31.add(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a(r30, r32, TagDetailTabId.ALL));
        r13 = this.o;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r33 = this.k;
        Intrinsics.f(r33, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        r20 = (com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p) r33;
        goto L32
    L30:
        r26 = r25;
        goto L31
    }

    private final void IO(com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r10) {
        com.yy.hiyo.mvp.base.h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        TagDetailPageVM r0 = this.c;
        TagDetailPageVM r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r0 = null;
    L5:
        String r4 = r0.x();
        TagDetailPageVM r3 = this.c;
        if (r3 != null) goto L8;
        Intrinsics.x("tagDetailVM");
        r3 = null;
    L8:
        TagBean r7 = r3.y();
        TagDetailPageVM r5 = this.c;
        if (r5 != null) goto L11;
        Intrinsics.x("tagDetailVM");
    L12:
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group.f r6 = new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group.f(r1, r4, 3, r7, r2.M());
        this.m = r6;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group.GroupListPresenter");
        r6.x(r10);
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r11 = this.m;
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group.GroupListPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b r12 = ((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group.f) r11).w();
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r8 = this.r;
        Intrinsics.e(r12);
        String r9 = x0.k(R.string.title_tab_channel_group);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.title_tab_channel_group)");
        r8.add(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a(r12, r9, TagDetailTabId.GROUP));
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c> r13 = this.o;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r14 = this.m;
        Intrinsics.f(r14, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group.GroupListPresenter");
        r13.add((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group.f) r14);
        return;
    L11:
        r2 = r5;
        goto L12
    }

    private final void JO(TagBean r18, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r19) {
        if (r18.getMType() != 6) goto L18;
        com.yy.hiyo.mvp.base.h r11 = vO();
        Intrinsics.checkNotNullExpressionValue(r11, "mvpContext");
        TagDetailPageVM r6 = this.c;
        if (r6 != null) goto L7;
        Intrinsics.x("tagDetailVM");
        r6 = null;
    L7:
        String r12 = r6.x();
        TagDetailPageVM r7 = this.c;
        if (r7 != null) goto L10;
        Intrinsics.x("tagDetailVM");
        r7 = null;
    L10:
        TagBean r14 = r7.y();
        TagDetailPageVM r8 = this.c;
        if (r8 != null) goto L13;
        Intrinsics.x("tagDetailVM");
        r8 = null;
    L13:
        UserInfoKS r15 = r8.M();
        w0 r9 = this.s;
        if (r9 != null) goto L16;
        Intrinsics.x("openParam");
        w0 r16 = null;
    L17:
        VideoTabPresenter r2 = new VideoTabPresenter(r11, r12, 5, r14, r15, r16);
        this.n = r2;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        r2.x(r19);
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r1 = this.n;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        ((VideoTabPresenter) r1).F(new d(this));
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r3 = this.n;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b r4 = ((VideoTabPresenter) r3).w();
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r5 = this.r;
        Intrinsics.e(r4);
        String r10 = x0.k(R.string.title_tab_new);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.title_tab_new)");
        r5.add(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a(r4, r10, TagDetailTabId.NEW));
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c> r13 = this.o;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r17 = this.n;
        Intrinsics.f(r17, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r20 = (VideoTabPresenter) r17;
    L32:
        r13.add(r20);
        return;
    L16:
        r16 = r9;
        goto L17
    L18:
        com.yy.hiyo.mvp.base.h r21 = vO();
        Intrinsics.checkNotNullExpressionValue(r21, "mvpContext");
        TagDetailPageVM r22 = this.c;
        if (r22 != null) goto L21;
        Intrinsics.x("tagDetailVM");
        r22 = null;
    L21:
        String r110 = r22.x();
        TagDetailPageVM r23 = this.c;
        if (r23 != null) goto L24;
        Intrinsics.x("tagDetailVM");
        r23 = null;
    L24:
        TagBean r111 = r23.y();
        TagDetailPageVM r24 = this.c;
        if (r24 != null) goto L27;
        Intrinsics.x("tagDetailVM");
        r24 = null;
    L27:
        UserInfoKS r112 = r24.M();
        w0 r25 = this.s;
        if (r25 != null) goto L30;
        Intrinsics.x("openParam");
        w0 r26 = null;
    L31:
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p r27 = new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p(r21, r110, 5, r111, r112, r26);
        this.n = r27;
        Intrinsics.f(r27, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        r27.x(r19);
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r28 = this.n;
        Intrinsics.f(r28, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        ((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p) r28).F(new e(this));
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r29 = this.n;
        Intrinsics.f(r29, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b r30 = ((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p) r29).w();
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r31 = this.r;
        Intrinsics.e(r30);
        String r32 = x0.k(R.string.title_tab_new);
        Intrinsics.checkNotNullExpressionValue(r32, "getString(R.string.title_tab_new)");
        r31.add(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a(r30, r32, TagDetailTabId.NEW));
        r13 = this.o;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r33 = this.n;
        Intrinsics.f(r33, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        r20 = (com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p) r33;
        goto L32
    L30:
        r26 = r25;
        goto L31
    }

    private final void KO(TagBean r18, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r19) {
        if (r18.getMType() != 6) goto L18;
        com.yy.hiyo.mvp.base.h r11 = vO();
        Intrinsics.checkNotNullExpressionValue(r11, "mvpContext");
        TagDetailPageVM r6 = this.c;
        if (r6 != null) goto L7;
        Intrinsics.x("tagDetailVM");
        r6 = null;
    L7:
        String r12 = r6.x();
        TagDetailPageVM r7 = this.c;
        if (r7 != null) goto L10;
        Intrinsics.x("tagDetailVM");
        r7 = null;
    L10:
        TagBean r14 = r7.y();
        TagDetailPageVM r8 = this.c;
        if (r8 != null) goto L13;
        Intrinsics.x("tagDetailVM");
        r8 = null;
    L13:
        UserInfoKS r15 = r8.M();
        w0 r9 = this.s;
        if (r9 != null) goto L16;
        Intrinsics.x("openParam");
        w0 r16 = null;
    L17:
        VideoTabPresenter r2 = new VideoTabPresenter(r11, r12, 2, r14, r15, r16);
        this.j = r2;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        r2.x(r19);
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r1 = this.j;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b r3 = ((VideoTabPresenter) r1).w();
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r4 = this.j;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        ((VideoTabPresenter) r4).F(new f(this));
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r5 = this.r;
        Intrinsics.e(r3);
        String r10 = x0.k(R.string.title_tab_recommend);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.title_tab_recommend)");
        r5.add(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a(r3, r10, TagDetailTabId.RECOMMEND));
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c> r13 = this.o;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r17 = this.j;
        Intrinsics.f(r17, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r20 = (VideoTabPresenter) r17;
    L32:
        r13.add(r20);
        return;
    L16:
        r16 = r9;
        goto L17
    L18:
        com.yy.hiyo.mvp.base.h r21 = vO();
        Intrinsics.checkNotNullExpressionValue(r21, "mvpContext");
        TagDetailPageVM r22 = this.c;
        if (r22 != null) goto L21;
        Intrinsics.x("tagDetailVM");
        r22 = null;
    L21:
        String r110 = r22.x();
        TagDetailPageVM r23 = this.c;
        if (r23 != null) goto L24;
        Intrinsics.x("tagDetailVM");
        r23 = null;
    L24:
        TagBean r111 = r23.y();
        TagDetailPageVM r24 = this.c;
        if (r24 != null) goto L27;
        Intrinsics.x("tagDetailVM");
        r24 = null;
    L27:
        UserInfoKS r112 = r24.M();
        w0 r25 = this.s;
        if (r25 != null) goto L30;
        Intrinsics.x("openParam");
        w0 r26 = null;
    L31:
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p r27 = new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p(r21, r110, 2, r111, r112, r26);
        this.j = r27;
        Intrinsics.f(r27, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        r27.x(r19);
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r28 = this.j;
        Intrinsics.f(r28, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b r29 = ((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p) r28).w();
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r30 = this.j;
        Intrinsics.f(r30, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        ((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p) r30).F(new g(this));
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r31 = this.r;
        Intrinsics.e(r29);
        String r32 = x0.k(R.string.title_tab_recommend);
        Intrinsics.checkNotNullExpressionValue(r32, "getString(R.string.title_tab_recommend)");
        r31.add(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a(r29, r32, TagDetailTabId.RECOMMEND));
        r13 = this.o;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r33 = this.j;
        Intrinsics.f(r33, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabPresenter");
        r20 = (com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p) r33;
        goto L32
    L30:
        r26 = r25;
        goto L31
    }

    private final void LO(int r2, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r3) {
        if (r2 != 1) goto L5;
        TagBean r4 = this.q;
        if (r4 == null) goto L31;
        HO(r4, r3);
        return;
    L31:
        return;
    L5:
        if (r2 != 2) goto L7;
        TagBean r5 = this.q;
        if (r5 == null) goto L29;
        KO(r5, r3);
        return;
    L29:
        return;
    L7:
        if (r2 != 3) goto L9;
        IO(r3);
        return;
    L9:
        if (r2 != 4) goto L11;
        MO(r3);
        return;
    L11:
        if (r2 != 5) goto L32;
        TagBean r6 = this.q;
        if (r6 == null) goto L25;
        JO(r6, r3);
        return;
    L25:
        return;
    }

    private final void MO(com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r11) {
        com.yy.hiyo.mvp.base.h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        TagDetailPageVM r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r0 = null;
    L5:
        String r4 = r0.x();
        TagDetailPageVM r2 = this.c;
        if (r2 != null) goto L8;
        Intrinsics.x("tagDetailVM");
        r2 = null;
    L8:
        TagBean r6 = r2.y();
        TagDetailPageVM r3 = this.c;
        if (r3 != null) goto L11;
        Intrinsics.x("tagDetailVM");
        r3 = null;
    L11:
        UserInfoKS r8 = r3.M();
        w0 r5 = this.s;
        if (r5 != null) goto L14;
        Intrinsics.x("openParam");
        w0 r9 = null;
    L15:
        VideoTabPresenter r7 = new VideoTabPresenter(r1, r4, 4, r6, r8, r9);
        this.l = r7;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        r7.x(r11);
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r12 = this.l;
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b r13 = ((VideoTabPresenter) r12).w();
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r10 = this.r;
        Intrinsics.e(r13);
        String r14 = x0.k(R.string.title_tab_video);
        Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.title_tab_video)");
        r10.add(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a(r13, r14, TagDetailTabId.VIDEO));
        List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c> r15 = this.o;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c r16 = this.l;
        Intrinsics.f(r16, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.VideoTabPresenter");
        r15.add((VideoTabPresenter) r16);
        return;
    L14:
        r9 = r5;
        goto L15
    }

    private final void NO() {
        if (this.h == false) goto L6;
        com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
        return;
    }

    private final void OO() {
        w0 r0 = this.s;
        if (r0 != null) goto L6;
        Intrinsics.x("openParam");
        r0 = null;
    L6:
        if (r0.c() != 12) goto L9;
        com.yy.base.logger.m.l("TagDetailController", "back to tag square", new Object[0]);
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.l, new b1(FromType.TAG_ENTER, null, false, null, null, null, 62, null));
        return;
    }

    private final void PO() {
        G0();
        com.yy.hiyo.bbs.b1.a.x0(this.t);
    }

    private final void QO(List<? extends com.yy.hiyo.bbs.base.bean.e0> r7) {
        this.v = "";
        int r1 = 0;
        if (r7 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L30;
        int r4 = r7.size();
        if (r4 < 3) goto L13;
        r4 = 3;
    L13:
        int r5 = r4 - 1;
        if (r5 < 0) goto L32;
    L15:
        com.yy.hiyo.bbs.base.bean.e0 r2 = r7.get(r1);
        if ((r2 instanceof BasePostInfo) == false) goto L18;
        BasePostInfo r6 = (BasePostInfo) r2;
    L19:
        if (r6 == null) goto L22;
        String r8 = r6.getCreatorAvatar();
        if (r8 == null) goto L22;
    L24:
        if (CommonExtensionsKt.k(r8) == false) goto L28;
        this.v += r8;
        if (r1 >= r5) goto L28;
        this.v += ",,";
    L28:
        if (r1 == r5) goto L33;
        r1 = r1 + 1;
        goto L15
    L33:
        return;
    L22:
        r8 = "";
        goto L24
    L18:
        r6 = null;
        goto L19
    L32:
        return;
    L30:
        return;
    L5:
        if (r7.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    private static final void RO(TagDetailController r21, com.yy.hiyo.bbs.base.service.d r22, TagDetailPageVM r23, String r24, Ref$BooleanRef r25, int r26, Ref$BooleanRef r27, Triple r28) {
        Intrinsics.checkNotNullParameter(r21, "this$0");
        Intrinsics.checkNotNullParameter(r23, "$this_apply");
        Intrinsics.checkNotNullParameter(r24, "$tagId");
        Intrinsics.checkNotNullParameter(r25, "$isTagDetailExposed");
        Intrinsics.checkNotNullParameter(r27, "$isShareIconExposed");
        TagDetailWindow r5 = r21.b;
        List<com.yy.hiyo.bbs.base.bean.e0> r7 = null;
        if (r5 == null) goto L78;
        TagDetailPage r6 = r5.getPage();
        if (r6 == null) goto L78;
        if (((TagBean) r28.getSecond()).getMStatus() != InfoStatus.INFO_STATUS_DELETED.getValue()) goto L15;
        r6.Qd(false);
        ToastUtils.m(r21.mContext, R.string.tips_tag_not_exist, 1);
        String r4 = x0.k(R.string.tips_tag_not_exist);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_tag_not_exist)");
        r6.Sd(r4);
        com.yy.base.logger.m.l("TagDetailController", "tag has been deleted, tagStatus: " + ((TagBean) r28.getSecond()).getMStatus() + " tagId: " + r24, new Object[0]);
        if (r25.element == true) goto L78;
        r25.element = true;
        com.yy.hiyo.bbs.b1 r13 = com.yy.hiyo.bbs.b1.a;
        String r2 = (String) r28.getThird();
        if (r2 != null) goto L13;
        String r16 = "";
    L14:
        r13.O1("", 2, r16, r26, "", r21.g);
        goto L78
    L13:
        r16 = r2;
        goto L14
    L15:
        r6.Dd(((TagBean) r28.getSecond()).getMImage(), ((TagBean) r28.getSecond()).getMBlurThumbnail());
        r6.setTagName(((TagBean) r28.getSecond()).getMText());
        r21.u = ((TagBean) r28.getSecond()).getMFansNum();
        r21.w = ((TagBean) r28.getSecond()).getMType();
        r6.Fd(((TagBean) r28.getSecond()).getMTotalPost(), ((TagBean) r28.getSecond()).getMFansNum());
        r6.setTagDesc(((TagBean) r28.getSecond()).getMDesc());
        r6.setTagMode(((TagBean) r28.getSecond()).getMode());
        r6.setCreatePostIcon(((TagBean) r28.getSecond()).getCreatePostIcon());
        if (((TagBean) r28.getSecond()).getMType() == 3) goto L18;
        boolean r3 = true;
    L19:
        r6.Qd(r3);
        com.yy.hiyo.bbs.base.service.g r8 = (com.yy.hiyo.bbs.base.service.g) r21.getServiceManager().U(com.yy.hiyo.bbs.base.service.g.class);
        if (r8 == null) goto L22;
        Boolean r9 = Boolean.valueOf(r8.CB());
    L23:
        boolean r10 = com.yy.appbase.extension.a.a(r9);
        long r11 = com.yy.appbase.account.b.n();
        long r14 = ((TagBean) r28.getSecond()).getMCreator();
        boolean r12 = r25.element;
        if (r11 != r14) goto L32;
        if (r12 == true) goto L31;
        r25.element = true;
        com.yy.hiyo.bbs.b1 r15 = com.yy.hiyo.bbs.b1.a;
        String r17 = String.valueOf(((TagBean) r28.getSecond()).getMCreator());
        String r18 = (String) r28.getThird();
        if (r18 != null) goto L29;
        String r19 = "";
    L30:
        r15.O1(r17, 1, r19, r26, ((TagBean) r28.getSecond()).getTagAid(), r21.g);
        goto L31
    L29:
        r19 = r18;
    L31:
        k0 r20 = new k0.a(((TagBean) r28.getSecond()).getMCanBeShare(), r10);
    L51:
        UserInfoKS r29 = (UserInfoKS) r28.getFirst();
        if (r29 == null) goto L54;
        Long r30 = Long.valueOf(r29.uid);
    L55:
        UserInfoKS r31 = (UserInfoKS) r28.getFirst();
        if (r31 == null) goto L58;
        String r32 = r31.nick;
    L59:
        UserInfoKS r33 = (UserInfoKS) r28.getFirst();
        if (r33 == null) goto L62;
        String r34 = r33.avatar;
    L63:
        r6.yd(r30, r32, r34);
        r6.Gd(r20, r26);
        if ((r20 instanceof k0.a) == false) goto L66;
        int r35 = 1;
    L67:
        r21.t = r35;
        if (((TagBean) r28.getSecond()).getMCanBeShare() == true) goto L70;
    L76:
        r6.bd();
        goto L78
    L70:
        if (r27.element == true) goto L76;
        r27.element = true;
        com.yy.hiyo.bbs.b1 r110 = com.yy.hiyo.bbs.b1.a;
        String r111 = ((TagBean) r28.getSecond()).getMId();
        String r36 = (String) r28.getThird();
        if (r36 != null) goto L74;
        String r112 = "";
    L75:
        com.yy.hiyo.bbs.b1.i1(r110, r111, null, "3", r112, 3, 0, 34, null);
        goto L76
    L74:
        r112 = r36;
        goto L75
    L66:
        r35 = 2;
        goto L67
    L62:
        r34 = null;
        goto L63
    L58:
        r32 = null;
        goto L59
    L54:
        r30 = null;
        goto L55
    L32:
        if (r12 == true) goto L38;
        r25.element = true;
        com.yy.hiyo.bbs.b1 r113 = com.yy.hiyo.bbs.b1.a;
        String r114 = String.valueOf(((TagBean) r28.getSecond()).getMCreator());
        String r37 = (String) r28.getThird();
        if (r37 != null) goto L36;
        String r115 = "";
    L37:
        r113.O1(r114, 2, r115, r26, ((TagBean) r28.getSecond()).getTagAid(), r21.g);
        goto L38
    L36:
        r115 = r37;
    L38:
        UserInfoKS r38 = (UserInfoKS) r28.getFirst();
        if (r38 == null) goto L41;
        long r116 = r38.uid;
    L42:
        String r117 = ((TagBean) r28.getSecond()).getMText();
        boolean r118 = ((TagBean) r28.getSecond()).getMIsFollowing();
        boolean r119 = ((TagBean) r28.getSecond()).getMCanBeShare();
        UserInfoKS r39 = (UserInfoKS) r28.getFirst();
        if (r39 != null) goto L45;
        Boolean r40 = null;
    L50:
        r20 = new k0.b(r116, r117, r118, r119, r10, com.yy.appbase.extension.a.a(r40));
        goto L51
    L45:
        if (r39.uid == 0) goto L47;
        boolean r120 = true;
    L48:
        r40 = Boolean.valueOf(r120);
        goto L50
    L47:
        r120 = false;
        goto L48
    L41:
        r116 = 0;
        goto L42
    L22:
        r9 = null;
        goto L23
    L18:
        r3 = false;
    L78:
        if (((TagBean) r28.getSecond()).isOperation() == false) goto L81;
        if (r22 == null) goto L81;
        r22.Oi(new g1(((TagBean) r28.getSecond()).getMId()));
    L81:
        r21.q = (TagBean) r28.getSecond();
        com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r1 = r23.A();
        if (r1 == null) goto L84;
        r7 = r1.a();
    L84:
        r21.QO(r7);
    }

    private static final void SO(TagDetailController r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L10;
        TagDetailWindow r3 = r1.b;
        if (r3 == null) goto L11;
        TagDetailPage r4 = r3.getPage();
        if (r4 == null) goto L12;
        r4.fe(r2);
        return;
    L12:
        return;
    L11:
        return;
    }

    private static final void TO(TagDetailController r1, FollowState r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        TagDetailWindow r3 = r1.b;
        if (r3 == null) goto L8;
        TagDetailPage r4 = r3.getPage();
        if (r4 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r4.setFollowState(r2);
        return;
    L9:
        return;
    }

    private static final void UO(TagDetailController r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L9;
        TagDetailWindow r3 = r1.b;
        if (r3 == null) goto L11;
        TagDetailPage r4 = r3.getPage();
        if (r4 == null) goto L12;
        r4.Wd();
        return;
    L12:
        return;
    L11:
        return;
    L9:
        ToastUtils.l(r1.getContext(), R.string.tips_post_report_fail);
    }

    private static final void VO(TagDetailController r2, final com.yy.hiyo.bbs.bussiness.tag.bean.u r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L16;
        TagDetailWindow r0 = r2.b;
        if (r0 == null) goto L17;
        final TagDetailPage r1 = r0.getPage();
        if (r1 != null) goto L9;
        return;
    L9:
        if (r3.a().isEmpty() == false) goto L12;
        r1.showNoData();
        return;
    L12:
        if (r2.d == true) goto L14;
        com.yy.base.taskexecutor.u.X(new i(r1, r3), 200);
        return;
    L14:
        r1.Cd(r3.a(), r3.b().e());
        return;
    L17:
        return;
    }

    private static final void WO(TagDetailPage r1, com.yy.hiyo.bbs.bussiness.tag.bean.u r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullParameter(r2, "$pageData");
        r1.Cd(r2.a(), r2.b().e());
    }

    private static final void XO(TagDetailController r3, j0 r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L32;
        TagDetailWindow r0 = r3.b;
        if (r0 == null) goto L33;
        TagDetailPage r1 = r0.getPage();
        if (r1 == null) goto L34;
        TagDetailWindow r2 = r3.b;
        if (r2 == null) goto L13;
        TagDetailPage r5 = r2.getPage();
        if (r5 == null) goto L13;
        r5.Xd(r4.a());
    L13:
        TagDetailWindow r6 = r3.b;
        if (r6 == null) goto L18;
        TagDetailPage r7 = r6.getPage();
        if (r7 == null) goto L18;
        r7.Zd(r4);
    L18:
        TagDetailWindow r8 = r3.b;
        if (r8 == null) goto L23;
        TagDetailPage r9 = r8.getPage();
        if (r9 == null) goto L23;
        r9.ce(r4);
    L23:
        TagDetailWindow r10 = r3.b;
        if (r10 == null) goto L28;
        TagDetailPage r11 = r10.getPage();
        if (r11 == null) goto L28;
        r11.be(r4.e());
    L28:
        r1.setJoinedCounts(r4.b());
        List<Integer> r12 = r4.d();
        if (r12 == null) goto L35;
        r3.ZO(r12);
        return;
    L35:
        return;
    L34:
        return;
    L33:
        return;
    }

    private static final void YO(TagDetailController r0, Integer r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        TagDetailWindow r2 = r0.b;
        if (r2 == null) goto L7;
        TagDetailPage r3 = r2.getPage();
        if (r3 == null) goto L7;
        r3.Ud();
    L7:
        TagDetailWindow r4 = r0.b;
        if (r4 == null) goto L13;
        TagDetailPage r5 = r4.getPage();
        if (r5 == null) goto L14;
        r5.Qd(false);
        return;
    L14:
        return;
    }

    private final void ZO(List<Integer> r5) {
        if (this.p == false) goto L5;
        return;
    L5:
        boolean r0 = true;
        this.p = true;
        this.o.clear();
        this.r.clear();
        TagDetailPageVM r1 = this.c;
        if (r1 != null) goto L8;
        Intrinsics.x("tagDetailVM");
        r1 = null;
    L8:
        com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r2 = r1.A();
        Iterator<Integer> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L16;
        int r3 = r6.next().intValue();
        if (r0 == false) goto L14;
        LO(r3, r2);
    L15:
        r0 = false;
        goto L10
    L14:
        LO(r3, null);
        goto L15
    L16:
        TagDetailWindow r7 = this.b;
        if (r7 == null) goto L25;
        TagDetailPage r8 = r7.getPage();
        if (r8 == null) goto L26;
        r8.setTabList(this.r);
        return;
    L26:
        return;
    }

    private final void aP() {
        if (this.f != 0) goto L5;
        return;
    L5:
        long r0 = System.currentTimeMillis() - this.f;
        String r2 = this.g;
        if (r2 == null) goto L9;
        com.yy.hiyo.bbs.b1.a.P1(r2, r0);
        return;
    }

    private final void bP() {
        int r0 = com.yy.appbase.a.v;
        TagDetailPageVM r1 = this.c;
        if (r1 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r1 = null;
    L5:
        sendMessage(r0, 3, -1, r1.y());
    }

    public static /* synthetic */ void xO(TagDetailController r0, List r1) {
        SO(r0, r1);
    }

    public static /* synthetic */ void yO(TagDetailController r0, Boolean r1) {
        UO(r0, r1);
    }

    public static /* synthetic */ void zO(TagDetailController r0, j0 r1) {
        XO(r0, r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void Ac() {
        TagDetailPageVM r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r0 = null;
    L5:
        TagBean r1 = r0.y();
        if (r1 == null) goto L9;
        com.yy.hiyo.bbs.bussiness.tag.tagedit.b r2 = new com.yy.hiyo.bbs.bussiness.tag.tagedit.b(r1.getMId(), r1.getMImage(), r1.getMText(), r1.getMDesc());
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.i, r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void Aw(long r4) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r4));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(17);
        com.yy.framework.core.v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 0, -1, r0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void C() {
        TagDetailWindow r0 = this.b;
        if (r0 == null) goto L7;
        TagDetailPage r1 = r0.getPage();
        if (r1 == null) goto L7;
        r1.showLoading();
    L7:
        TagDetailPageVM r2 = this.c;
        TagDetailPageVM r3 = null;
        if (r2 != null) goto L10;
        Intrinsics.x("tagDetailVM");
        r2 = null;
    L10:
        TagDetailPageVM r4 = this.c;
        if (r4 != null) goto L13;
        Intrinsics.x("tagDetailVM");
    L14:
        r2.I(r3.x());
        return;
    L13:
        r3 = r4;
        goto L14
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void G0() {
        com.yy.hiyo.bbs.base.a r0 = com.yy.hiyo.bbs.base.a.a;
        String r1 = this.g;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r0.t("2", r1);
        TagBean r2 = this.q;
        if (r2 == null) goto L12;
        if (r2 != null) goto L9;
        return;
    L9:
        if (CommonExtensionsKt.k(r2.getUniversalJumpUrl()) == false) goto L12;
        if (((com.yy.appbase.service.i0) getServiceManager().U(com.yy.appbase.service.i0.class)).oe(r2.getUniversalJumpUrl(), this.q) < 0) goto L12;
        return;
    L12:
        bP();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void N9(boolean r2) {
        TagDetailPageVM r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r0 = null;
    L5:
        r0.v(r2);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void T() {
        TagDetailWindow r0 = this.b;
        if (r0 == null) goto L7;
        TagDetailPage r1 = r0.getPage();
        if (r1 == null) goto L7;
        r1.showLoading();
    L7:
        TagDetailPageVM r2 = this.c;
        TagDetailPageVM r3 = null;
        if (r2 != null) goto L10;
        Intrinsics.x("tagDetailVM");
        r2 = null;
    L10:
        TagDetailPageVM r4 = this.c;
        if (r4 != null) goto L13;
        Intrinsics.x("tagDetailVM");
    L14:
        r2.I(r3.x());
        return;
    L13:
        r3 = r4;
        goto L14
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void aK() {
        TagDetailPageVM r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r0 = null;
    L5:
        r0.N();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void d4(boolean r1) {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void f9() {
        TagDetailPageVM r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r0 = null;
    L5:
        r0.t();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void gF() {
        String r1 = this.g;
        if (r1 == null) goto L9;
        com.yy.hiyo.bbs.base.service.c r0 = (com.yy.hiyo.bbs.base.service.c) getServiceManager().U(com.yy.hiyo.bbs.base.service.c.class);
        String r2 = this.v;
        long r3 = this.u;
        if (this.w != 2) goto L7;
        boolean r5 = true;
    L8:
        r0.iv(r1, r2, r3, r5, 3, String.valueOf(this.i));
        goto L9
    L7:
        r5 = false;
    L9:
        TagDetailPageVM r4 = this.c;
        String r6 = null;
        if (r4 != null) goto L12;
        Intrinsics.x("tagDetailVM");
        r4 = null;
    L12:
        Triple<UserInfoKS, TagBean, String> r7 = r4.F().f();
        com.yy.hiyo.bbs.b1 r8 = com.yy.hiyo.bbs.b1.a;
        if (r7 == null) goto L17;
        TagBean r9 = r7.getSecond();
        if (r9 == null) goto L17;
        String r10 = r9.getMId();
    L19:
        if (r10 != null) goto L21;
        r10 = "";
    L21:
        if (r7 == null) goto L23;
        r6 = r7.getThird();
    L23:
        if (r6 != null) goto L25;
        String r11 = "";
    L26:
        com.yy.hiyo.bbs.b1.g1(r8, r10, null, "3", r11, 3, 0, 34, null);
        return;
    L25:
        r11 = r6;
    L17:
        r10 = null;
        goto L19
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void gz(@NotNull PostFilterParam r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r14) {
        super.handleMessage(r14);
        TagDetailPageVM r0 = null;
        if (r14 == null) goto L5;
        Integer r1 = Integer.valueOf(r14.what);
    L6:
        int r2 = com.yy.appbase.a.s.a;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L59;
        Object r15 = r14.obj;
        if ((r15 instanceof w0) == false) goto L14;
        w0 r16 = (w0) r15;
    L15:
        if (r16 != null) goto L17;
        return;
    L17:
        this.s = r16;
        TagDetailWindow r17 = this.b;
        if (r17 == null) goto L20;
        this.mWindowMgr.p(false, r17);
    L20:
        FragmentActivity r18 = getContext();
        if ((r18 instanceof AppCompatActivity) == false) goto L23;
        AppCompatActivity r19 = (AppCompatActivity) r18;
    L24:
        if (r19 == null) goto L60;
        w0 r3 = this.s;
        if (r3 != null) goto L28;
        Intrinsics.x("openParam");
        r3 = null;
    L28:
        final String r4 = r3.e();
        w0 r5 = this.s;
        if (r5 != null) goto L31;
        Intrinsics.x("openParam");
        r5 = null;
    L31:
        final int r10 = r5.c();
        this.i = r10;
        w0 r6 = this.s;
        if (r6 != null) goto L34;
        Intrinsics.x("openParam");
        r6 = null;
    L34:
        this.h = r6.a();
        this.g = r4;
        com.yy.hiyo.mvp.base.h r7 = vO();
        Intrinsics.checkNotNullExpressionValue(r7, "mvpContext");
        TagDetailWindow r8 = new TagDetailWindow(r19, this, r7, this.g);
        boolean r9 = true;
        this.mWindowMgr.r(r8, true);
        this.b = r8;
        final TagDetailPageVM r110 = new TagDetailPageVM();
        r110.P(r4);
        final com.yy.hiyo.bbs.base.service.d r11 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r11 == null) goto L37;
        r9 = r11.iz(new g1(r4));
    L37:
        r110.Q(r9);
        w0 r12 = this.s;
        if (r12 != null) goto L41;
        Intrinsics.x("openParam");
        r12 = null;
    L41:
        if (r12.b().getBoolean("key_need_set_top_post", false) == false) goto L46;
        w0 r13 = this.s;
        if (r13 != null) goto L45;
        Intrinsics.x("openParam");
        r13 = null;
    L45:
        r110.R(r13.d());
    L46:
        UserInfoKS r20 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r20, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        r110.S(r20);
        r110.C().j(vO().G2(), new com.yy.hiyo.bbs.bussiness.tag.tagdetail.b(this));
        r110.B().k(this.x.getValue());
        r110.H().j(vO().G2(), new com.yy.hiyo.bbs.bussiness.tag.tagdetail.c(this));
        r110.z().j(vO().G2(), new com.yy.hiyo.bbs.bussiness.tag.tagdetail.d(this));
        final Ref$BooleanRef r21 = new Ref$BooleanRef();
        final Ref$BooleanRef r111 = new Ref$BooleanRef();
        r110.F().j(vO(), new com.yy.hiyo.bbs.bussiness.tag.tagdetail.e(this, r11, r110, r4, r21, r10, r111));
        r110.w().j(vO().G2(), new com.yy.hiyo.bbs.bussiness.tag.tagdetail.f(this));
        r110.E().j(vO().G2(), new com.yy.hiyo.bbs.bussiness.tag.tagdetail.g(this));
        r110.L().j(vO(), new h(this));
        this.c = r110;
        if (com.yy.base.utils.network.g.N(this.mContext) == false) goto L53;
        TagDetailPageVM r112 = this.c;
        if (r112 != null) goto L51;
        Intrinsics.x("tagDetailVM");
    L52:
        r0.I(r4);
        return;
    L51:
        r0 = r112;
        goto L52
    L53:
        TagDetailWindow r113 = this.b;
        if (r113 == null) goto L62;
        TagDetailPage r114 = r113.getPage();
        if (r114 == null) goto L63;
        r114.Ud();
        return;
    L63:
        return;
    L62:
        return;
    L60:
        return;
    L23:
        r19 = null;
        goto L24
    L14:
        r16 = null;
        goto L15
    L59:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void ij() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void onBack() {
        NO();
        OO();
        this.mWindowMgr.p(true, this.b);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r2) {
        super.onWindowAttach(r2);
        Iterator<T> r3 = this.o.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c) r3.next()).l();
        goto L4
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        NO();
        OO();
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r5) {
        super.onWindowDetach(r5);
        TagDetailPageVM r6 = this.c;
        if (r6 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r6 = null;
    L5:
        r6.B().o(this.x.getValue());
        com.yy.base.logger.m.l("TagDetailController", "onWindowDetach", new Object[0]);
        Iterator<T> r1 = this.o.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        ((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c) r1.next()).onDetached();
        goto L7
    L9:
        this.b = null;
        this.d = false;
        this.f = 0;
        this.g = null;
        this.h = false;
        this.o.clear();
        this.r.clear();
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.p = false;
        this.u = 0;
        this.v = "";
        this.w = 0;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r3) {
        super.onWindowHidden(r3);
        aP();
        this.f = 0;
        TagDetailWindow r4 = this.b;
        if (r4 == null) goto L7;
        TagDetailPage r5 = r4.getPage();
        if (r5 == null) goto L7;
        int r6 = r5.getCurrentIndex();
    L9:
        if (this.o.size() <= r6) goto L12;
        this.o.get(r6).onPageHide();
        return;
    L12:
        return;
    L7:
        r6 = 0;
        goto L9
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r3) {
        super.onWindowShown(r3);
        this.d = true;
        this.f = System.currentTimeMillis();
        TagDetailWindow r4 = this.b;
        if (r4 == null) goto L7;
        TagDetailPage r5 = r4.getPage();
        if (r5 == null) goto L7;
        int r6 = r5.getCurrentIndex();
    L9:
        if (this.o.size() <= r6) goto L12;
        this.o.get(r6).onPageShow();
        return;
    L12:
        return;
    L7:
        r6 = 0;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void tl() {
        TagDetailPageVM r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r0 = null;
    L5:
        r0.O();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void wu() {
        TagDetailPageVM r0 = this.c;
        TagDetailPageVM r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r0 = null;
    L5:
        TagDetailPageVM r3 = this.c;
        if (r3 != null) goto L8;
        Intrinsics.x("tagDetailVM");
    L9:
        r0.I(r1.x());
        return;
    L8:
        r1 = r3;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void xu(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        ((com.yy.appbase.service.i0) getServiceManager().U(com.yy.appbase.service.i0.class)).nO(r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void yz() {
        TagDetailPageVM r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("tagDetailVM");
        r0 = null;
    L5:
        r0.u();
    }
}
