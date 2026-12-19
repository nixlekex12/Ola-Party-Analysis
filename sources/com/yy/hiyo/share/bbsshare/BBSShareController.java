package com.yy.hiyo.share.bbsshare;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.g0;
import com.yy.hiyo.bbs.base.bean.h0;
import com.yy.hiyo.bbs.base.bean.k0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.v;
import com.yy.hiyo.bbs.base.callback.m;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.share.bbsshare.dialog.g;
import com.yy.hiyo.share.t;
import com.yy.hiyo.videorecord.u;
import com.yy.location.d;
import com.yy.location.e;
import com.yy.socialplatformbase.data.BBSShareData;
import com.yy.socialplatformbase.data.ShareData;
import com.yy.yylite.commonbase.hiido.i;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.game.VideoData;
import net.ihago.bbs.srv.mgr.ShareGameVideoReq;
import net.ihago.bbs.srv.mgr.ShareGameVideoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BBSShareController extends k implements com.yy.hiyo.share.bbsshare.b, m, Serializable {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private ArrayList<com.yy.hiyo.bbs.base.bean.a> mAtList;

    @NotNull
    private final j mConfirmDialog$delegate;

    @NotNull
    private String mDraft;

    @Nullable
    private k0 mOriginalPostParam;

    @NotNull
    private final j mPostCallback$delegate;

    @Nullable
    private ShareData mShareData;

    @Nullable
    private g mShareDialog;

    @Nullable
    private com.yy.hiyo.share.bbsshare.dialog.k mShareResultDialog;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.bbs.base.callback.k {
        final /* synthetic */ BBSShareController a;

        b(BBSShareController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.k
        public void a(@NotNull h0 r2) {
            Intrinsics.checkNotNullParameter(r2, "videoData");
            BBSShareController.access$uploadVideoData(this.a, r2);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<ShareGameVideoRes> {
        c() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ShareGameVideoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ShareGameVideoRes) r1, r2, r4);
        }

        public void x(@NotNull ShareGameVideoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
        }
    }

    static {
        Companion = new a(null);
    }

    public BBSShareController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.mDraft = "";
        this.mConfirmDialog$delegate = kotlin.k.b(new BBSShareController$mConfirmDialog$2(this));
        this.mPostCallback$delegate = kotlin.k.b(new BBSShareController$mPostCallback$2(this));
    }

    public static final /* synthetic */ ShareData access$getMShareData$p(BBSShareController r0) {
        return r0.mShareData;
    }

    public static final /* synthetic */ g access$getMShareDialog$p(BBSShareController r0) {
        return r0.mShareDialog;
    }

    public static final /* synthetic */ void access$setMAtList$p(BBSShareController r0, ArrayList r1) {
        r0.mAtList = r1;
    }

    public static final /* synthetic */ void access$setMDraft$p(BBSShareController r0, String r1) {
        r0.mDraft = r1;
    }

    public static final /* synthetic */ void access$showBBSShareResultDialog(BBSShareController r0, ShareData r1) {
        r0.showBBSShareResultDialog(r1);
    }

    public static final /* synthetic */ void access$uploadVideoData(BBSShareController r0, h0 r1) {
        r0.uploadVideoData(r1);
    }

    private final f0 getMConfirmDialog() {
        return (f0) this.mConfirmDialog$delegate.getValue();
    }

    private final BBSShareController$mPostCallback$2.a getMPostCallback() {
        return (BBSShareController$mPostCallback$2.a) this.mPostCallback$delegate.getValue();
    }

    private final int getPostType(BBSShareData r3) {
        int r4 = r3.getInnerMode();
        if (r4 == 1) goto L10;
        if (r4 != 2) goto L6;
    L8:
        return 1;
    L6:
        if (r4 == 3) goto L8;
        return 0;
    L10:
        return 2;
    }

    private static final void handleMessage$lambda$1(BBSShareController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ShareData r0 = r1.mShareData;
        if (r0 == null) goto L8;
        BBSShareData r2 = r0.getBBSShareData();
        if (r2 == null) goto L9;
        r1.mOriginalPostParam = r1.obtainPostData(r2);
        return;
    L9:
        return;
    }

    private final k0 obtainPostData(BBSShareData r26) {
        int r5 = (int) ((u) getServiceManager().U(u.class)).Ln(r26.getVideoPath());
        int r8 = ((u) ServiceManagerProxy.getService(u.class)).mu(r26.getVideoPath());
        int r9 = ((u) ServiceManagerProxy.getService(u.class)).M3(r26.getVideoPath());
        h0 r0 = new h0(r26.getVideoPath(), r5, r26.getImgPath(), 0, r8, r9, null, null, null, null, 968, null);
        TagBean r14 = TagBean.Companion.a().Y(r26.getTagId()).h();
        v r19 = new v(r26.getGameId(), r26.getOtherUid(), getPostType(r26), r26.getJumpLink());
        g0 r1 = new g0(0.0f, 0.0f, null, 7, null);
        e r2 = d.f(true);
        if (r2 == null) goto L10;
        float r3 = (float) r2.f();
        float r4 = (float) r2.e();
        if (TextUtils.isEmpty(r2.c()) == false) goto L7;
        String r6 = r2.a();
    L8:
        Intrinsics.checkNotNullExpressionValue(r6, "if (TextUtils.isEmpty(it…city else it.geocoderCity");
        r1 = new g0(r3, r4, r6);
        goto L10
    L7:
        r6 = r2.c();
    L10:
        return new k0(null, r0, "", r14, r1, 0, null, null, r19, r26.getSourceType(), 0, null, 3297, null);
    }

    private final void showBBSShareDialog(ShareData r4) {
        g r0 = new g(r4, this, this.mDraft, this.mAtList);
        this.mShareDialog = r0;
        this.mDialogLinkManager.x(r0);
    }

    private final void showBBSShareResultDialog(ShareData r2) {
        if (r2 == null) goto L5;
        com.yy.hiyo.share.bbsshare.dialog.k r0 = new com.yy.hiyo.share.bbsshare.dialog.k(r2);
        this.mShareResultDialog = r0;
        this.mDialogLinkManager.x(r0);
        return;
    }

    public static /* synthetic */ void tO(BBSShareController r0) {
        handleMessage$lambda$1(r0);
    }

    private final void uploadVideoData(h0 r6) {
        VideoData.Builder r0 = new VideoData.Builder();
        ShareData r1 = this.mShareData;
        String r2 = null;
        if (r1 == null) goto L7;
        BBSShareData r3 = r1.getBBSShareData();
        if (r3 == null) goto L7;
        String r4 = r3.getGameId();
    L8:
        VideoData.Builder r5 = r0.gid(r4).snapshot(r6.e()).uid(Long.valueOf(com.yy.appbase.account.b.n())).url(r6.f());
        ShareData r7 = this.mShareData;
        if (r7 == null) goto L13;
        BBSShareData r8 = r7.getBBSShareData();
        if (r8 == null) goto L13;
        Long r9 = Long.valueOf(r8.getOtherUid());
    L14:
        VideoData.Builder r10 = r5.target(r9).width(Integer.valueOf(r6.g())).height(Integer.valueOf(r6.c()));
        ShareData r11 = this.mShareData;
        if (r11 == null) goto L19;
        BBSShareData r12 = r11.getBBSShareData();
        if (r12 == null) goto L19;
        Long r13 = Long.valueOf(r12.getScore());
    L20:
        VideoData.Builder r14 = r10.score(r13);
        ShareData r15 = this.mShareData;
        if (r15 == null) goto L25;
        BBSShareData r16 = r15.getBBSShareData();
        if (r16 == null) goto L25;
        Integer r17 = Integer.valueOf(r16.getStar());
    L26:
        VideoData.Builder r18 = r14.stars(r17);
        ShareData r19 = this.mShareData;
        if (r19 == null) goto L31;
        BBSShareData r20 = r19.getBBSShareData();
        if (r20 == null) goto L31;
        r2 = r20.getJumpLink();
    L31:
        r.o().H(new ShareGameVideoReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).data(r18.jump_link(r2).build()).build(), new c());
        return;
    L25:
        r17 = null;
    L19:
        r13 = null;
    L13:
        r9 = null;
    L7:
        r4 = null;
        goto L8
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 == null) goto L5;
        Integer r0 = Integer.valueOf(r3.what);
    L6:
        int r1 = t.d;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L15;
        Object r2 = r3.obj;
        if ((r2 instanceof ShareData) == false) goto L16;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.socialplatformbase.data.ShareData");
        this.mShareData = (ShareData) r2;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.socialplatformbase.data.ShareData");
        showBBSShareDialog((ShareData) r4);
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.share.bbsshare.a(this));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.share.bbsshare.b
    public void mention() {
        g r0 = this.mShareDialog;
        if (r0 == null) goto L6;
        String r1 = r0.o();
        if (r1 == null) goto L6;
    L7:
        this.mDraft = r1;
        this.mDialogLinkManager.a();
        Message r2 = Message.obtain();
        Bundle r3 = new Bundle();
        r3.putInt("at_from", 3);
        r3.putInt("at_source", 1);
        r3.putSerializable("at_callback", this);
        r2.setData(r3);
        r2.what = com.yy.appbase.a.C0726a.l;
        com.yy.framework.core.v.r().v(r2);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "create_post_pop_@_click"));
        return;
    L6:
        r1 = "";
        goto L7
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onBack() {
        m.a.a(this);
        ShareData r0 = this.mShareData;
        if (r0 == null) goto L6;
        showBBSShareDialog(r0);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onBbsMentionAllFetch(int r1, int r2, int r3, @Nullable BasePostInfo r4, @NotNull CharSequence r5) {
        m.a.b(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onBbsMentionDataFetch(long r1, @NotNull String r3, int r4, int r5, @Nullable BasePostInfo r6, @NotNull CharSequence r7) {
        m.a.c(this, r1, r3, r4, r5, r6, r7);
    }

    @Override // com.yy.hiyo.share.bbsshare.b
    public void onClose(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "input");
        this.mDraft = r4;
        if (TextUtils.isEmpty(r4) == true) goto L5;
    L6:
        this.mDialogLinkManager.x(getMConfirmDialog());
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "cancel_post_pop_show"));
    L7:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "create_post_pop_close_click"));
        return;
    L5:
        if (com.yy.base.utils.r.f(this.mAtList) == true) goto L7;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onMentionAllFetch(int r3, int r4) {
        ArrayList<com.yy.hiyo.bbs.base.bean.a> r5 = new ArrayList();
        this.mAtList = r5;
        Intrinsics.e(r5);
        com.yy.hiyo.bbs.base.bean.a r6 = new com.yy.hiyo.bbs.base.bean.a();
        String r0 = x0.k(R.string.title_mention_fans_tips);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_mention_fans_tips)");
        r6.e(r0);
        r5.add(r6);
        k0 r7 = this.mOriginalPostParam;
        if (r7 == null) goto L6;
        r7.l(this.mAtList);
    L6:
        k0 r8 = this.mOriginalPostParam;
        if (r8 == null) goto L10;
        r8.m(2);
    L10:
        ShareData r9 = this.mShareData;
        if (r9 == null) goto L14;
        showBBSShareDialog(r9);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onMentionDataFetch(long r2, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "atNick");
        ArrayList<com.yy.hiyo.bbs.base.bean.a> r6 = new ArrayList();
        this.mAtList = r6;
        Intrinsics.e(r6);
        com.yy.hiyo.bbs.base.bean.a r0 = new com.yy.hiyo.bbs.base.bean.a();
        r0.e(r4);
        r0.f(r2);
        r6.add(r0);
        k0 r3 = this.mOriginalPostParam;
        if (r3 == null) goto L6;
        r3.l(this.mAtList);
    L6:
        k0 r7 = this.mOriginalPostParam;
        if (r7 == null) goto L10;
        r7.m(1);
    L10:
        ShareData r8 = this.mShareData;
        if (r8 == null) goto L14;
        showBBSShareDialog(r8);
        return;
    }

    public void onShareResult(boolean r2, @NotNull ShareData r3) {
        Intrinsics.checkNotNullParameter(r3, "shareData");
        if (r2 == false) goto L6;
        showBBSShareResultDialog(r3);
        return;
    }

    @Override // com.yy.hiyo.share.bbsshare.b
    public void shareToBBS(@Nullable String r4) {
        g r0 = this.mShareDialog;
        if (r0 == null) goto L5;
        r0.p();
    L5:
        if (r4 != null) goto L7;
        String r1 = "";
    L9:
        if (com.yy.base.utils.r.f(this.mAtList) == true) goto L11;
        ArrayList<com.yy.hiyo.bbs.base.bean.a> r2 = this.mAtList;
        Intrinsics.e(r2);
        r2.get(0).d(Integer.valueOf(r1.length() + 1));
        StringBuilder r3 = new StringBuilder();
        r3.append(r4);
        r3.append(" @");
        ArrayList<com.yy.hiyo.bbs.base.bean.a> r5 = this.mAtList;
        Intrinsics.e(r5);
        r3.append(r5.get(0).b());
        r1 = r3.toString();
    L11:
        k0 r6 = this.mOriginalPostParam;
        if (r6 == null) goto L15;
        r6.n(r1);
    L15:
        k0 r7 = this.mOriginalPostParam;
        if (r7 == null) goto L18;
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.g.class)).lu(r7, getMPostCallback(), new b(this));
    L18:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "create_post_pop_submit_click"));
        return;
    L7:
        r1 = r4;
        goto L9
    }
}
