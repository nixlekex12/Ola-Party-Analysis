package com.yy.hiyo.bbs.bussiness.post.postdetail;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.d0;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.p0;
import com.yy.hiyo.bbs.base.bean.postinfo.BackFlowInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyReplyPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentTextPostInfo;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.base.bean.z;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.PostDetailPageV2;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.SerializableWrapper;
import com.yy.hiyo.bbs.bussiness.post.postmore.PostMoreManager;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.ihago.bbs.srv.entity.SourceType;
import net.ihago.bbs.srv.mgr.ECode;
import net.ihago.bbs.srv.mgr.HagoTVSceneType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class PostDetailBaseController extends com.yy.framework.core.k implements com.yy.hiyo.bbs.bussiness.post.postdetail.c, com.yy.hiyo.bbs.base.callback.m, Serializable {
    private boolean afterGetPostDetailInfo;
    private int behaviorAfterPageShow;
    private String channelId;
    private boolean fromHagoTv;
    private BackFlowInfo mBackFlowInfo;
    private String mBackPostTagId;
    private long mBeginDragTimestamp;
    private final com.yy.base.event.kvo.helper.a mBinder;
    private ChannelPostInfo mChannelPostInfo;
    private boolean mDealWithNewPage;
    private com.yy.hiyo.bbs.base.callback.b mDeleteCallback;
    private float mDeltaX;
    private boolean mEnterEmptyPostInfo;
    private boolean mEntryByVideoPost;
    private com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.c mExitCallback;
    private int mFrom;
    private boolean mGetPostDetailFlag;
    private boolean mHasShowRefreshInfo;
    private int mImageInitIndex;
    private com.yy.hiyo.bbs.base.callback.l mLikeCallback;
    private o mModel;
    private boolean mNeedBackToChannelPost;
    private boolean mNeedBackToSquare;
    private String mPPostId;
    private String mPostId;
    protected BasePostInfo mPostInfo;
    private List<BasePostInfo> mPostInfos;
    private com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d mPostListLoader;
    private PostMoreManager mPostMoreManager;
    private int mPostSource;
    private int mProfileWindowCreateState;
    private int mPtype;
    private RelationInfo mRelation;
    private com.yy.hiyo.bbs.base.callback.r mReplyCallback;
    private int mServiceAtType;
    private boolean mShowHagoEntry;
    private boolean mShowIme;
    private String mToken;
    private int mType;
    private boolean mUpdatePostDetailFlag;
    private int mVelocity;
    private com.yy.hiyo.bbs.base.callback.t mViewReplyCallback;
    protected PostDetailWindow mWindow;
    private boolean mWindowShown;
    private long ptrStartTime;
    private boolean supportLoadMoreVideo;

    class a implements com.yy.hiyo.bbs.bussiness.post.postmore.a {
        final /* synthetic */ PostDetailBaseController a;

        a(PostDetailBaseController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postmore.a
        public void a(@NotNull String r2) {
            PostDetailWindow r0 = this.a.mWindow;
            if (r0 != null) goto L5;
        L6:
            this.a.postDeleted(r2);
            return;
        L5:
            if ((r0.getPage() instanceof PostDetailPageV2) == false) goto L6;
        }
    }

    class b implements com.yy.appbase.common.f<d0> {
        final /* synthetic */ String a;
        final /* synthetic */ PostDetailBaseController b;

        b(PostDetailBaseController r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r1, @NotNull String r3) {
            PostDetailWindow r2 = this.b.mWindow;
            if (r2 != null) goto L5;
            return;
        L5:
            if (r2.getPage() == null) goto L10;
            this.b.mWindow.getPage().f5(this.a);
            return;
        }

        public void b(@Nullable d0 r2) {
            PostDetailWindow r0 = this.b.mWindow;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.getPage() == null) goto L13;
            if (r2 != null) goto L9;
            this.b.mWindow.getPage().f5(this.a);
            return;
        L9:
            this.b.mWindow.getPage().Ib(r2);
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(@Nullable d0 r1) {
            b(r1);
        }
    }

    class c implements Runnable {
        final /* synthetic */ PostDetailBaseController a;

        c(PostDetailBaseController r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PostDetailBaseController.access$000(this.a) == false) goto L8;
            AbstractWindow r0 = PostDetailBaseController.access$100(this.a).f();
            com.yy.base.logger.m.l("PostDetailBaseController", "get dealWithNewPage window=%s", new Object[]{r0.getName()});
            if ("Profile".equals(r0.getName()) == false) goto L9;
            com.yy.base.logger.m.l("PostDetailBaseController", "get dealWithNewPage=%s profile", new Object[]{Boolean.valueOf(PostDetailBaseController.access$000(this.a))});
            r0.snapToDestinationForLeftScrollWindow(PostDetailBaseController.access$200(this.a), PostDetailBaseController.access$300(this.a));
            PostDetailBaseController.access$002(this.a, false);
            return;
        L9:
            return;
        }
    }

    class d implements com.yy.base.callback.a<com.yy.hiyo.bbs.base.bean.b> {
        final /* synthetic */ PostDetailBaseController a;

        d(PostDetailBaseController r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.bbs.base.bean.b r2) {
            PostDetailWindow r0 = this.a.mWindow;
            if (r0 == null) goto L6;
            r0.a4(r2.c());
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.bbs.base.bean.b r1) {
            a(r1);
        }
    }

    class e implements o.b {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ AbstractWindow c;
        final /* synthetic */ boolean d;
        final /* synthetic */ PostDetailBaseController e;

        e(PostDetailBaseController r1, boolean r2, String r3, AbstractWindow r4, boolean r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.o.b
        public void b(BasePostInfo r8) {
            if (PostDetailBaseController.access$400(this.e) == 0) goto L12;
            if (r8 == null) goto L10;
            com.yy.hiyo.bbs.base.a r0 = com.yy.hiyo.bbs.base.a.a;
            long r5 = PostDetailBaseController.access$400(this.e);
            if (r8.getToken() != null) goto L8;
            String r1 = "no_token";
        L9:
            r0.j(1, r5, r1);
            goto L10
        L8:
            r1 = r8.getToken();
        L10:
            PostDetailBaseController.access$402(this.e, 0);
        L12:
            if (com.yy.base.utils.r.k(this.b, PostDetailBaseController.access$500(this.e)) == true) goto L16;
            com.yy.base.logger.m.l("PostDetailBaseController", "postId != mPostId", new Object[0]);
            return;
        L16:
            if (com.yy.base.utils.r.k(this.c, this.e.mWindow) == true) goto L19;
            com.yy.base.logger.m.l("PostDetailBaseController", "curWindow != mWindow", new Object[0]);
            return;
        L19:
            if (r8 != null) goto L22;
            PostDetailBaseController.access$700(this.e);
            PostDetailBaseController.access$802(this.e, 0);
            return;
        L22:
            PostDetailWindow r2 = this.e.mWindow;
            if (r2 != null) goto L25;
        L57:
            PostDetailBaseController.access$802(this.e, 0);
            return;
        L25:
            if (r2.getPage() == null) goto L57;
            PostDetailBaseController r3 = this.e;
            r3.mPostInfo = r8;
            r8.setToken(PostDetailBaseController.access$900(r3));
            if (PostDetailBaseController.access$1000(this.e) == false) goto L29;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "notice_detail_pg_hagosquare_show"));
        L29:
            this.e.mPostInfo.setCanJumpToLocation(false);
            if (PostDetailBaseController.access$1000(this.e) == false) goto L34;
            PostDetailBaseController r4 = this.e;
            BackFlowInfo r6 = new BackFlowInfo(1);
        L32:
            PostDetailBaseController.access$1102(r4, r6);
        L37:
            if (this.a == false) goto L48;
            Object r7 = this.e.mPostInfo;
            if ((r7 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.l) == true) goto L41;
        L43:
            boolean r9 = false;
        L44:
            boolean r10 = this.e.mWindow.getPage() instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.j;
            if (r9 == false) goto L48;
            if (r10 == false) goto L48;
            this.e.mWindow.wc();
            com.yy.base.logger.m.l("PostDetailBaseController", "videopost new replace style====", new Object[0]);
            goto L48
        L41:
            if (((com.yy.hiyo.bbs.base.bean.sectioninfo.l) r7).getVideoSectionInfo() == null) goto L43;
            r9 = true;
        L48:
            PostDetailBaseController.access$1302(this.e, true);
            if (PostDetailBaseController.access$1400(this.e) == false) goto L51;
            PostDetailBaseController.access$1500(this.e);
            PostDetailBaseController.access$1602(this.e, false);
        L53:
            if (this.d == true) goto L57;
            ((com.yy.hiyo.bbs.base.service.h) ServiceManagerProxy.d().U(com.yy.hiyo.bbs.base.service.h.class)).Ef(r8.getPostId());
            if (TextUtils.isEmpty(this.e.mPostInfo.getActivityId()) == true) goto L57;
            b1.a.n(this.e.mPostInfo.getPostId(), this.e.mPostInfo.getActivityId());
            goto L57
        L51:
            PostDetailBaseController.access$1702(this.e, true);
            goto L53
        L34:
            if (PostDetailBaseController.access$1200(this.e) != 6) goto L37;
            r4 = this.e;
            r6 = new BackFlowInfo(2);
            goto L32
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.o.b
        public void onFail(int r7, @Nullable String r8) {
            com.yy.base.logger.m.l("PostDetailBaseController", "getpostError==" + r8 + this.a, new Object[0]);
            PostDetailBaseController.access$402(this.e, 0);
            if (com.yy.base.utils.r.k(this.b, PostDetailBaseController.access$500(this.e)) == true) goto L7;
            com.yy.base.logger.m.l("PostDetailBaseController", "postId != mPostId", new Object[0]);
            return;
        L7:
            if (com.yy.base.utils.r.k(this.c, this.e.mWindow) == true) goto L10;
            com.yy.base.logger.m.l("PostDetailBaseController", "curWindow != mWindow", new Object[0]);
            return;
        L10:
            PostDetailBaseController.access$600(this.e, r7, r8);
        }
    }

    class f implements com.yy.hiyo.bbs.base.callback.d {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ PostDetailBaseController c;

        f(PostDetailBaseController r1, String r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void c(f r0, BasePostInfo r1, BasePostInfo r2) {
            r0.d(r1, r2);
        }

        private /* synthetic */ void d(BasePostInfo r2, BasePostInfo r3) {
            PostDetailBaseController.access$1800(this.c, r2, r3);
        }

        @Override // com.yy.hiyo.bbs.base.callback.d
        public void a(@Nullable String r4, int r5) {
            com.yy.base.logger.m.l("PostDetailBaseController", "getIndexPost onFail reason=%s, code=%s", new Object[]{r4, Integer.valueOf(r5)});
            if (com.yy.base.utils.r.k(this.a, PostDetailBaseController.access$500(this.c)) == true) goto L6;
            com.yy.base.logger.m.l("PostDetailBaseController", "postId != mPostId", new Object[0]);
            return;
        L6:
            PostDetailBaseController.access$700(this.c);
            ToastUtils.q(PostDetailBaseController.access$2300(this.c), r4, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.bbs.base.callback.d
        public void b(@NotNull z r10) {
            com.yy.base.logger.m.l("PostDetailBaseController", "getIndexPost onSuccess", new Object[0]);
            if (com.yy.base.utils.r.k(this.a, PostDetailBaseController.access$500(this.c)) == true) goto L6;
            com.yy.base.logger.m.l("PostDetailBaseController", "postId != mPostId", new Object[0]);
            return;
        L6:
            PostDetailWindow r1 = this.c.mWindow;
            if (r1 != null) goto L9;
        L53:
            com.yy.base.logger.m.l("PostDetailBaseController", "mWindow is NULL", new Object[0]);
            return;
        L9:
            if (r1.getPage() == null) goto L53;
            final BasePostInfo r2 = r10.b();
            int r3 = r10.c();
            int r11 = r10.a();
            com.yy.base.logger.m.l("PostDetailBaseController", "getIndexPost onSuccess postId=%s, reqType=%s, delType=%s", new Object[]{this.a, Integer.valueOf(r3), Integer.valueOf(r11)});
            if (this.b == true) goto L14;
        L23:
            if (r2 == 0) goto L35;
            if (r3 != 2) goto L35;
            ArrayList<BasePostInfo> r12 = r2.getReplys();
            if (com.yy.base.utils.r.f(r12) == true) goto L52;
            final BasePostInfo r13 = r12.get(0);
            if ((r13 instanceof CommentTextPostInfo) == false) goto L30;
            ((CommentTextPostInfo) r13).showHightLight = true;
        L30:
            PostDetailBaseController r0 = this.c;
            r0.mPostInfo = r2;
            PostDetailBaseController.access$1500(r0);
            if (PostDetailBaseController.access$1400(this.c) == false) goto L33;
            PostDetailBaseController.access$1800(this.c, r2, r13);
            return;
        L33:
            u.X(new m(this, r2, r13), 200);
            return;
        L52:
            return;
        L35:
            if (r2 == 0) goto L39;
            if (r3 == 3) goto L38;
            if (r3 != 4) goto L39;
        L38:
            PostDetailBaseController.access$1900(this.c, r2);
            return;
        L39:
            PostDetailBaseController.access$700(this.c);
            if (r11 > 0) goto L42;
            return;
        L42:
            if (PostDetailBaseController.access$800(this.c) != 2) goto L46;
            Context r14 = PostDetailBaseController.access$2000(this.c);
            int r4 = R.string.tips_comment_deleted;
        L44:
            ToastUtils.l(r14, r4);
            return;
        L46:
            if (PostDetailBaseController.access$800(this.c) != 3) goto L48;
        L51:
            r14 = PostDetailBaseController.access$2100(this.c);
            r4 = R.string.tips_reply_deleted;
            goto L44
        L48:
            if (PostDetailBaseController.access$800(this.c) == 4) goto L51;
            r14 = PostDetailBaseController.access$2200(this.c);
            r4 = R.string.tips_post_deleted;
            goto L44
        L14:
            if ((r2 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.l) == true) goto L16;
        L18:
            boolean r5 = false;
        L19:
            boolean r6 = this.c.mWindow.getPage() instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.j;
            if (r5 == false) goto L23;
            if (r6 == false) goto L23;
            this.c.mWindow.wc();
            com.yy.base.logger.m.l("PostDetailBaseController", "videopost index post new replace style====", new Object[0]);
            goto L23
        L16:
            if (((com.yy.hiyo.bbs.base.bean.sectioninfo.l) r2).getVideoSectionInfo() == null) goto L18;
            r5 = true;
            goto L19
        }
    }

    class g implements o.b {
        final /* synthetic */ AbstractWindow a;
        final /* synthetic */ PostDetailBaseController b;

        g(PostDetailBaseController r1, AbstractWindow r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(g r0, AbstractWindow r1) {
            r0.c(r1);
        }

        private /* synthetic */ void c(AbstractWindow r2) {
            PostDetailWindow r0 = this.b.mWindow;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.getPage() == null) goto L11;
            PostDetailWindow r1 = this.b.mWindow;
            if (r2 != r1) goto L12;
            r1.getPage().P8(this.b.mPostInfo);
            return;
        L12:
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.o.b
        public void b(@Nullable BasePostInfo r5) {
            if (com.yy.base.utils.r.k(this.a, this.b.mWindow) == true) goto L6;
            com.yy.base.logger.m.l("PostDetailBaseController", "updatePostDetail Failed curWindow != mWindow", new Object[0]);
            return;
        L6:
            BasePostInfo r0 = this.b.mPostInfo;
            if (r0 == null) goto L14;
            if (r5 == null) goto L15;
            r0.setLikeCnt(r5.getLikeCnt());
            this.b.mPostInfo.setReplyCnt(r5.getReplyCnt());
            this.b.mPostInfo.setViewCnt(r5.getViewCnt());
            this.b.mPostInfo.setAlbumList(r5.getAlbumList());
            this.b.mPostInfo.setFamilyGroupData(r5.getFamilyGroupData());
            this.b.mPostInfo.setChannelAct(r5.getChannelAct());
            com.yy.base.logger.m.l("PostDetailBaseController", "updatePostDetail=" + PostDetailBaseController.access$1400(this.b), new Object[0]);
            if (PostDetailBaseController.access$1400(this.b) == false) goto L12;
            final AbstractWindow r6 = this.a;
            u.W(new n(this, r6));
            return;
        L12:
            PostDetailBaseController.access$2402(this.b, true);
            return;
        L15:
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.o.b
        public void onFail(int r3, @Nullable String r4) {
            if (com.yy.base.utils.r.k(this.a, this.b.mWindow) == true) goto L6;
            com.yy.base.logger.m.l("PostDetailBaseController", "updatePostDetail Failed curWindow != mWindow", new Object[0]);
            return;
        L6:
            PostDetailBaseController.access$600(this.b, r3, r4);
        }
    }

    class h implements com.yy.hiyo.bbs.base.callback.l {
        final /* synthetic */ PostDetailBaseController a;

        h(PostDetailBaseController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void a(@NotNull String r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("PostDetailBaseController", "like onFail pid:%s, code:%s, reason:%s", new Object[]{r3, Integer.valueOf(r5), r4});
            if (r5 != ECode.E_CODE_POST_NOT_EXIST.getValue()) goto L5;
            Context r6 = PostDetailBaseController.access$2500(this.a);
            int r7 = R.string.tips_post_deleted;
        L6:
            ToastUtils.l(r6, r7);
            return;
        L5:
            r6 = PostDetailBaseController.access$2600(this.a);
            r7 = R.string.tips_like_failt;
            goto L6
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void c(@NotNull String r4, long r5) {
            com.yy.base.logger.m.l("PostDetailBaseController", "like onSuccess pid:%s, num:%s", new Object[]{r4, Long.valueOf(r5)});
            PostDetailWindow r0 = this.a.mWindow;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.getPage() == null) goto L9;
            this.a.mWindow.getPage().w6(r4, r5);
            return;
        }
    }

    class i implements com.yy.hiyo.bbs.base.callback.b {
        final /* synthetic */ PostDetailBaseController a;

        i(PostDetailBaseController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.b
        public void onFail(int r3, String r4) {
            com.yy.base.logger.m.l("PostDetailBaseController", "delete onFail:%s, %s", new Object[]{Integer.valueOf(r3), r4});
        }

        @Override // com.yy.hiyo.bbs.base.callback.b
        public void onSuccess(String r4) {
            com.yy.base.logger.m.l("PostDetailBaseController", "delete onSuccess:%s", new Object[]{r4});
            PostDetailWindow r0 = this.a.mWindow;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.getPage() == null) goto L9;
            this.a.mWindow.getPage().d(r4);
            return;
        }
    }

    class j implements com.yy.hiyo.bbs.base.callback.r {
        final /* synthetic */ PostDetailBaseController a;

        j(PostDetailBaseController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.r
        public void a(p0 r6, @Nullable BasePostInfo r7) {
            if (r7 != null) goto L6;
            com.yy.base.logger.m.l("PostDetailBaseController", "sendReply post null", new Object[0]);
            return;
        L6:
            UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            if (r2 != null) goto L10;
            com.yy.base.logger.m.l("PostDetailBaseController", "sendReply user null", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("PostDetailBaseController", "sendReply success, replyData:%s, postInfo:%s", new Object[]{r6, r7});
            PostDetailWindow r0 = this.a.mWindow;
            if (r0 != null) goto L13;
            return;
        L13:
            if (r0.getPage() == null) goto L17;
            this.a.mWindow.getPage().K0(r2, r6, r7);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.r
        public void b(p0 r8, @Nullable String r9, int r10) {
            if (r8 != null) goto L6;
            ToastUtils.l(PostDetailBaseController.access$2700(this.a), R.string.tips_reply_fail);
            return;
        L6:
            com.yy.base.logger.m.l("PostDetailBaseController", "sendReply post fail, code:%s, reason:%s, postType:%s", new Object[]{Integer.valueOf(r10), r9, Integer.valueOf(r8.d())});
            if (r10 != ECode.E_CODE_PARENT_NOT_EXIST.getValue()) goto L18;
            if (r8.d() != 2) goto L12;
            Context r11 = PostDetailBaseController.access$2800(this.a);
            int r12 = R.string.tips_post_deleted;
        L20:
            ToastUtils.l(r11, r12);
            return;
        L12:
            if (r8.d() != 3) goto L15;
            r11 = PostDetailBaseController.access$2900(this.a);
            r12 = R.string.tips_comment_deleted;
            goto L20
        L15:
            if (r8.d() != 4) goto L29;
            r11 = PostDetailBaseController.access$3000(this.a);
            r12 = R.string.tips_reply_deleted;
            goto L20
        L29:
            return;
        L18:
            if (r10 != ECode.E_CODE_SENSITIVE.getValue()) goto L22;
            r11 = PostDetailBaseController.access$3100(this.a);
            r12 = R.string.tips_reply_error_new;
            goto L20
        L22:
            if (r10 == ECode.E_CODE_BLACK_LIST.getValue()) goto L24;
            ToastUtils.l(PostDetailBaseController.access$3300(this.a), R.string.tips_reply_fail);
            return;
        L24:
            if (TextUtils.isEmpty(r9) == false) goto L26;
            r9 = x0.k(R.string.tips_reply_post_fail_by_black);
        L26:
            PostDetailBaseController.access$3200(this.a).x(com.yy.appbase.ui.dialog.l.c().k(true).l(true).m(x0.k(R.string.btn_ok)).p(r9).j());
        }
    }

    class k implements com.yy.hiyo.bbs.base.callback.t {
        final /* synthetic */ PostDetailBaseController a;

        k(PostDetailBaseController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.t
        public void a(@NotNull String r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("PostDetailBaseController", "viewReply fail, pid:%s, code:%s, reason:%s", new Object[]{r3, Integer.valueOf(r5), r4});
            PostDetailWindow r6 = this.a.mWindow;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.getPage() == null) goto L9;
            this.a.mWindow.getPage().s1();
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.t
        public void b(@NotNull String r4, @NotNull com.yy.hiyo.proto.r.d r5, @NotNull List<? extends BasePostInfo> r6) {
            com.yy.base.logger.m.l("PostDetailBaseController", "viewReply success, postId:%s, page:%s, replyList:%s", new Object[]{r4, r5, r6});
            PostDetailWindow r0 = this.a.mWindow;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.getPage() == null) goto L9;
            this.a.mWindow.getPage().K7(r4, r5, r6);
            return;
        }
    }

    public PostDetailBaseController(com.yy.framework.core.m r3) {
        super(r3);
        this.mFrom = -1;
        this.mToken = "";
        this.mBeginDragTimestamp = -1;
        this.mBinder = new com.yy.base.event.kvo.helper.a(this);
        this.mLikeCallback = new h(this);
        this.mDeleteCallback = new i(this);
        this.mReplyCallback = new j(this);
        this.mViewReplyCallback = new k(this);
        this.mModel = new o();
    }

    static /* synthetic */ boolean access$000(PostDetailBaseController r0) {
        return r0.mDealWithNewPage;
    }

    static /* synthetic */ boolean access$002(PostDetailBaseController r0, boolean r1) {
        r0.mDealWithNewPage = r1;
        return r1;
    }

    static /* synthetic */ com.yy.framework.core.ui.f access$100(PostDetailBaseController r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ boolean access$1000(PostDetailBaseController r0) {
        return r0.mShowHagoEntry;
    }

    static /* synthetic */ BackFlowInfo access$1102(PostDetailBaseController r0, BackFlowInfo r1) {
        r0.mBackFlowInfo = r1;
        return r1;
    }

    static /* synthetic */ int access$1200(PostDetailBaseController r0) {
        return r0.mPostSource;
    }

    static /* synthetic */ boolean access$1302(PostDetailBaseController r0, boolean r1) {
        r0.afterGetPostDetailInfo = r1;
        return r1;
    }

    static /* synthetic */ boolean access$1400(PostDetailBaseController r0) {
        return r0.mWindowShown;
    }

    static /* synthetic */ void access$1500(PostDetailBaseController r0) {
        r0.setPostInfo();
    }

    static /* synthetic */ boolean access$1602(PostDetailBaseController r0, boolean r1) {
        r0.mShowIme = r1;
        return r1;
    }

    static /* synthetic */ boolean access$1702(PostDetailBaseController r0, boolean r1) {
        r0.mGetPostDetailFlag = r1;
        return r1;
    }

    static /* synthetic */ void access$1800(PostDetailBaseController r0, BasePostInfo r1, BasePostInfo r2) {
        r0.addCommentPostInfo(r1, r2);
    }

    static /* synthetic */ void access$1900(PostDetailBaseController r0, BasePostInfo r1) {
        r0.addReplyPostInfo(r1);
    }

    static /* synthetic */ float access$200(PostDetailBaseController r0) {
        return r0.mDeltaX;
    }

    static /* synthetic */ Context access$2000(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context access$2100(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context access$2200(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context access$2300(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ boolean access$2402(PostDetailBaseController r0, boolean r1) {
        r0.mUpdatePostDetailFlag = r1;
        return r1;
    }

    static /* synthetic */ Context access$2500(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context access$2600(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context access$2700(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context access$2800(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context access$2900(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ int access$300(PostDetailBaseController r0) {
        return r0.mVelocity;
    }

    static /* synthetic */ Context access$3000(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context access$3100(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h access$3200(PostDetailBaseController r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ Context access$3300(PostDetailBaseController r0) {
        return r0.mContext;
    }

    static /* synthetic */ long access$400(PostDetailBaseController r2) {
        return r2.ptrStartTime;
    }

    static /* synthetic */ long access$402(PostDetailBaseController r0, long r1) {
        r0.ptrStartTime = r1;
        return r1;
    }

    static /* synthetic */ String access$500(PostDetailBaseController r0) {
        return r0.mPostId;
    }

    static /* synthetic */ void access$600(PostDetailBaseController r0, int r1, String r2) {
        r0.handleGetDetailFail(r1, r2);
    }

    static /* synthetic */ void access$700(PostDetailBaseController r0) {
        r0.hideWindow();
    }

    static /* synthetic */ int access$800(PostDetailBaseController r0) {
        return r0.mType;
    }

    static /* synthetic */ int access$802(PostDetailBaseController r0, int r1) {
        r0.mType = r1;
        return r1;
    }

    static /* synthetic */ String access$900(PostDetailBaseController r0) {
        return r0.mToken;
    }

    private void addCommentPostInfo(BasePostInfo r4, BasePostInfo r5) {
        PostDetailWindow r0 = this.mWindow;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPage() == null) goto L10;
        if (r5 == null) goto L11;
        r4.setCanJumpToLocation(false);
        this.mWindow.getPage().Zb(r4, r5, null);
        this.mPostInfo = r4;
        this.mShowIme = false;
        return;
    L11:
        return;
    }

    private void addCommentReplyPostInfo(BasePostInfo r2, BasePostInfo r3, BasePostInfo r4) {
        PostDetailWindow r0 = this.mWindow;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPage() == null) goto L9;
        this.mWindow.getPage().Zb(r2, r3, r4);
        this.mShowIme = false;
        return;
    }

    private void addReplyPostInfo(BasePostInfo r11) {
        this.mPostInfo = r11;
        ArrayList<BasePostInfo> r12 = r11.getReplys();
        if (com.yy.base.utils.r.f(r12) == true) goto L25;
        final BasePostInfo r13 = r12.get(0);
        if (r13 == null) goto L26;
        ArrayList<BasePostInfo> r1 = r13.getReplys();
        if (com.yy.base.utils.r.f(r1) == true) goto L27;
        BasePostInfo r2 = r1.get(0);
        boolean r3 = r2 instanceof CommentReplyPostInfo;
        if (r3 == false) goto L28;
        final CommentReplyPostInfo r4 = (CommentReplyPostInfo) r2;
        r4.setCommentId(r13.getPostId());
        r4.showHightLight = true;
        final BasePostInfo r5 = null;
        if (r1.size() <= 1) goto L15;
        BasePostInfo r6 = r1.get(1);
        r5 = r6;
        if (r3 == false) goto L15;
        CommentReplyPostInfo r7 = (CommentReplyPostInfo) r6;
        r7.setCommentId(r13.getPostId());
        r7.showGray = true;
        com.yy.base.logger.m.l("PostDetailBaseController", "addReplyPostInfo finalNextReplyPostInfo: " + r7.getPostId() + ", showHightLight: " + r7.showHightLight + ", showGray: " + r7.showGray, new Object[0]);
        r5 = r7;
    L15:
        PostDetailWindow r8 = this.mWindow;
        if (r8 != null) goto L18;
    L20:
        com.yy.base.logger.m.l("PostDetailBaseController", "addReplyPostInfo commentReplyPostInfo: " + r4.getCommentId() + ", showHightLight: " + r4.showHightLight + ", showGray: " + r4.showGray, new Object[0]);
        if (this.mWindowShown == false) goto L23;
        addCommentReplyPostInfo(r13, r4, r5);
        return;
    L23:
        u.X(new l(this, r13, r4, r5), 200);
        return;
    L18:
        if (r8.getPage() == null) goto L20;
        setPostInfo();
        goto L20
    L28:
        return;
    L27:
        return;
    L26:
        return;
    }

    private void checkBackToSquare() {
        AbstractWindow r0 = this.mWindowMgr.h(this.mWindow);
        if (r0 != null) goto L5;
        String r1 = "";
    L7:
        if (this.mNeedBackToChannelPost == false) goto L13;
        if (TextUtils.isEmpty(this.channelId) == false) goto L11;
        return;
    L11:
        com.yy.base.logger.m.l("PostDetailBaseController", "click push to channel post", new Object[0]);
        ChannelDetailInfo r2 = new ChannelDetailInfo();
        r2.baseInfo.gid = this.channelId;
        v.r().d(com.yy.appbase.a.C0726a.c, -1000, 0, r2);
    L15:
        com.yy.base.logger.m.l("PostDetailBaseController", "checkBackToSquare mNeedBackToSquare: %b, behindName: %s", new Object[]{Boolean.valueOf(this.mNeedBackToSquare), r1});
        return;
    L13:
        if (this.mNeedBackToSquare == false) goto L15;
        ((com.yy.hiyo.newhome.v5.d) getServiceManager().U(com.yy.hiyo.newhome.v5.d.class)).mJ(null);
        goto L15
    L5:
        r1 = r0.getName();
        goto L7
    }

    private void checkBackToTagDetail() {
        AbstractWindow r0 = this.mWindowMgr.h(this.mWindow);
        if (r0 != null) goto L5;
        String r1 = "";
    L6:
        com.yy.base.logger.m.l("PostDetailBaseController", "checkBackToSquare mNeedBackToSquare: %b, behindName: %s", new Object[]{Boolean.valueOf(this.mNeedBackToSquare), r1});
        v.r().e(com.yy.appbase.a.s.a, new w0(this.mBackPostTagId, 1, false));
        return;
    L5:
        r1 = r0.getName();
        goto L6
    }

    private void getIndexPost(String r2) {
        getIndexPost(r2, false);
    }

    private void getIndexPost(String r3, boolean r4) {
        this.mModel.c(r3, new f(this, r3, r4));
    }

    private void getPostDetail(String r2, boolean r3) {
        getPostDetail(r2, r3, false);
    }

    private void getPostDetail(String r9, boolean r10, boolean r11) {
        PostDetailWindow r4 = this.mWindow;
        this.mModel.e(r9, new e(this, r11, r9, r4, r10));
    }

    private void handleGetDetailFail(int r2, String r3) {
        if (r2 != ECode.E_CODE_POST_NOT_EXIST.getValue()) goto L15;
        int r4 = this.mType;
        if (r4 != 2) goto L9;
        Context r5 = this.mContext;
        int r6 = R.string.tips_comment_deleted;
    L7:
        ToastUtils.l(r5, r6);
    L16:
        PostDetailWindow r7 = this.mWindow;
        if (r7 != null) goto L19;
        return;
    L19:
        if (r7.getPage() == null) goto L23;
        this.mWindow.getPage().showError();
        return;
    L23:
        return;
    L9:
        if (r4 != 3) goto L11;
    L14:
        r5 = this.mContext;
        r6 = R.string.tips_reply_deleted;
        goto L7
    L11:
        if (r4 == 4) goto L14;
        hideWindow();
        r5 = this.mContext;
        r6 = R.string.tips_post_deleted;
        goto L7
    L15:
        ToastUtils.q(this.mContext, r3, 0);
        goto L16
    }

    private void hideWindow() {
        if (com.yy.base.utils.r.e(this.mBackPostTagId) == false) goto L5;
        checkBackToSquare();
    L6:
        PostDetailWindow r0 = this.mWindow;
        if (r0 == null) goto L10;
        this.mWindowMgr.p(true, r0);
        onExitPostDetailPage();
        this.mWindow = null;
        return;
    L10:
        return;
    L5:
        checkBackToTagDetail();
        goto L6
    }

    private /* synthetic */ void lambda$addReplyPostInfo$0(BasePostInfo r1, CommentReplyPostInfo r2, BasePostInfo r3) {
        addCommentReplyPostInfo(r1, r2, r3);
    }

    private void onExitPostDetailPage() {
        PostDetailWindow r0 = this.mWindow;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPage() != null) goto L7;
        return;
    L7:
        if ((this.mWindow.getPage() instanceof PostDetailPageV2) == false) goto L16;
        BasePostInfo r1 = this.mWindow.getPage().getCurPostInfo();
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.c r2 = this.mExitCallback;
        if (r2 == null) goto L12;
        r2.a(r1);
    L12:
        this.mExitCallback = null;
        return;
    }

    private void resetData() {
        this.mPostInfo = null;
        this.mPostInfos = null;
        this.mPostId = null;
        this.mPPostId = null;
        this.mFrom = -1;
        this.mType = 0;
        this.mPtype = 0;
        this.mShowIme = false;
        this.mNeedBackToSquare = false;
        this.mNeedBackToChannelPost = false;
        this.mPostMoreManager = null;
        this.mBackPostTagId = "";
        this.mBackFlowInfo = null;
        this.mWindowShown = false;
        this.mGetPostDetailFlag = false;
        this.mUpdatePostDetailFlag = false;
        this.mEnterEmptyPostInfo = false;
        this.mHasShowRefreshInfo = false;
        this.mExitCallback = null;
        this.mPostListLoader = null;
        this.mPostSource = 0;
        this.behaviorAfterPageShow = 0;
        this.afterGetPostDetailInfo = false;
    }

    private void sendReplyData(BasePostInfo r10, BasePostInfo r11, String r12, List<com.yy.hiyo.bbs.base.bean.a> r13) {
        if (this.mModel == null) goto L23;
        if (r10 != null) goto L6;
        return;
    L6:
        if (r13 != null) goto L8;
    L9:
        this.mServiceAtType = 0;
    L11:
        if (r10.getPostType().intValue() != 2) goto L14;
    L12:
        this.mModel.i(r10, r12, r11, this.mReplyCallback, r13, this.mServiceAtType, getPostDetaiFrom());
    L21:
        this.mServiceAtType = 0;
        return;
    L14:
        if (r10.getPostType().intValue() != 3) goto L18;
        CommentReplyPostInfo r0 = (CommentReplyPostInfo) r10;
    L16:
        r0.setCommentId(r0.getCommentId());
        goto L12
    L18:
        if (r10.getPostType().intValue() != 4) goto L20;
        r0 = (CommentReplyReplyPostInfo) r10;
        goto L16
    L20:
        this.mModel.j(r10, r12, this.mReplyCallback, r13, this.mServiceAtType, this.mFrom);
        goto L21
    L8:
        if (r13.isEmpty() == false) goto L11;
    }

    private void setBehaviorAfterPageShow(com.yy.hiyo.bbs.bussiness.post.postdetail.b r3) {
        int r0 = this.behaviorAfterPageShow;
        if (r0 != 0) goto L5;
        return;
    L5:
        if (this.afterGetPostDetailInfo == false) goto L10;
        r3.setBehavior(r0);
        this.behaviorAfterPageShow = 0;
        this.afterGetPostDetailInfo = false;
        return;
    }

    private void setPostInfo() {
        if (this.mPostInfos != null) goto L6;
        this.mPostInfos = new ArrayList();
    L6:
        if (this.mPostInfos.isEmpty() == false) goto L10;
        BasePostInfo r0 = this.mPostInfo;
        if (r0 == null) goto L10;
        this.mPostInfos.add(r0);
    L10:
        PostDetailWindow r1 = this.mWindow;
        if (r1 != null) goto L13;
    L18:
        com.yy.base.logger.m.d("PostDetailBaseController", "Window or Page Is NULL ?", new Object[0]);
        return;
    L13:
        if (r1.getPage() == null) goto L18;
        com.yy.hiyo.bbs.bussiness.post.postdetail.b r2 = this.mWindow.getPage();
        setBehaviorAfterPageShow(r2);
        if ((r2 instanceof PostDetailPageV2) == false) goto L17;
        r2.C6(this.mPostInfo, this.mPostInfos, this.mPostListLoader, this.mModel.f(this.mFrom));
        return;
    L17:
        r2.da(this.mPostInfo, this.mShowIme, this.mBackFlowInfo);
    }

    private void setPostListLoader() {
        if (this.mEntryByVideoPost == true) goto L5;
        this.mPostListLoader = null;
        com.yy.base.logger.m.l("PostDetailBaseController", "CHANGE POSTLISTLOADER TO NULL mfrom=" + this.mFrom, new Object[0]);
        return;
    L5:
        if (this.supportLoadMoreVideo == false) goto L7;
        com.yy.base.logger.m.l("PostDetailBaseController", "source 支持加载更多纯视频接口", new Object[0]);
        return;
    L7:
        ArrayList r0 = new ArrayList();
        this.mPostInfos = r0;
        BasePostInfo r3 = this.mPostInfo;
        if (r3 == null) goto L11;
        r0.add(r3);
    L11:
        if (this.fromHagoTv == false) goto L13;
        com.yy.hiyo.bbs.bussiness.post.a r1 = com.yy.hiyo.bbs.bussiness.post.a.a;
        r1.f();
        r1.e(this.mPostInfo, HagoTVSceneType.Square_Scene);
        this.mPostListLoader = r1;
        com.yy.base.logger.m.l("PostDetailBaseController", "CHANGE POSTLISTLOADER TO HAGOTVLOAD2", new Object[0]);
        return;
    L13:
        com.yy.hiyo.bbs.bussiness.post.g r2 = com.yy.hiyo.bbs.bussiness.post.g.a;
        r2.d();
        r2.g(this.mPostId);
        this.mPostListLoader = r2;
        com.yy.base.logger.m.l("PostDetailBaseController", "CHANGE POSTLISTLOADER TO PUREVIDEOLOADER", new Object[0]);
    }

    private void showWindow() {
        PostDetailWindow r0 = this.mWindow;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        PostDetailWindow r1 = new PostDetailWindow(this.mContext, this, this.mEntryByVideoPost);
        this.mWindow = r1;
        this.mWindowMgr.r(r1, true);
    }

    public static /* synthetic */ void tO(PostDetailBaseController r0, BasePostInfo r1, CommentReplyPostInfo r2, BasePostInfo r3) {
        r0.lambda$addReplyPostInfo$0(r1, r2, r3);
    }

    private void updatePostDetail(String r4) {
        PostDetailWindow r0 = this.mWindow;
        this.mModel.e(r4, new g(this, r0));
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void clickBack() {
        hideWindow();
    }

    public void clickFollow(@NotNull BasePostInfo r13) {
        if (r13.getCreatorUid() != null) goto L5;
        return;
    L5:
        if (r13.getRelation() == null) goto L9;
        String r5 = String.valueOf(9);
        ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).Bd(r13.getRelation().getUid(), com.yy.hiyo.relation.base.follow.c.a.b(r5), null, null);
        com.yy.hiyo.bbs.base.a.a.n(r13, r13.getCreatorUid().longValue(), r5, 1, getPostDetaiFrom(), "");
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void clickHeader(long r4) {
        if (r4 <= 0) goto L6;
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setUid(Long.valueOf(r4));
        r0.setSource(16);
        com.yy.framework.core.z.i().l(y.b(a0.R, r0));
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void clickMore(@NotNull BasePostInfo r5) {
        PostMoreManager r0 = this.mPostMoreManager;
        if (r0 != null) goto L8;
        PostMoreManager r1 = new PostMoreManager(this.mContext, r5, 1, this.mFrom);
        this.mPostMoreManager = r1;
        ChannelPostInfo r6 = this.mChannelPostInfo;
        if (r6 == null) goto L7;
        r1.y0(r6);
    L7:
        this.mPostMoreManager.C0(new a(this));
    L9:
        this.mPostMoreManager.G0();
        return;
    L8:
        r0.B0(r5);
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void clickShare(@NotNull BasePostInfo r10) {
        if (com.yy.base.utils.r.e(r10.getPostId()) == true) goto L5;
        ((com.yy.hiyo.bbs.base.service.c) getServiceManager().U(com.yy.hiyo.bbs.base.service.c.class)).nE(r10, 3);
    L5:
        b1.a.f1(r10.getTagId(), "" + r10.getPostId(), "2", "" + r10.getToken(), 3, getPostDetaiFrom());
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void commentChanged(@NotNull String r2, long r3) {
        com.yy.hiyo.bbs.bussiness.common.y r0 = new com.yy.hiyo.bbs.bussiness.common.y(r2, r3);
        com.yy.framework.core.z.i().l(y.b(a1.a.h(), r0));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void dealWithNewPage(float r11, int r12) {
        com.yy.base.logger.m.l("PostDetailBaseController", "dealWithNewPage deltaX=%s, velocity=%s", new Object[]{Float.valueOf(r11), Integer.valueOf(r12)});
        long r4 = SystemClock.uptimeMillis() - this.mBeginDragTimestamp;
        this.mBeginDragTimestamp = -1;
        if (r4 >= 4) goto L5;
        return;
    L5:
        AbstractWindow r0 = this.mWindowMgr.f();
        if (r0 != null) goto L8;
    L10:
        this.mDealWithNewPage = true;
        this.mDeltaX = r11;
        this.mVelocity = r12;
        com.yy.base.logger.m.l("PostDetailBaseController", "mDealWithNewPage mDeltaX", new Object[0]);
        return;
    L8:
        if ("Profile".equals(r0.getName()) == false) goto L10;
        r0.snapToDestinationForLeftScrollWindow(r11, r12);
        this.mDealWithNewPage = false;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void delete(@NotNull String r3, m0 r4) {
        o r0 = this.mModel;
        if (r0 == null) goto L6;
        r0.a(r3, r4, this.mDeleteCallback);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void getFullText(@NotNull String r2, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a r3) {
        this.mModel.b(r2, r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public int getPostDetaiFrom() {
        return this.mFrom;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void goToHagoSquare(BackFlowInfo r3) {
        int r4 = r3.from;
        if (r4 != 1) goto L6;
        sendMessage(com.yy.framework.core.d.OPEN_ME_SQUARE_PAGE);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "notice_detail_pg_hagosquare_click"));
        return;
    L6:
        if (r4 != 2) goto L12;
        PostDetailWindow r5 = this.mWindow;
        if (r5 == null) goto L13;
        this.mWindowMgr.p(true, r5);
        onExitPostDetailPage();
        this.mWindow = null;
        return;
    L13:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r1) {
        super.handleMessage(r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void jumpDetail(@NotNull String r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r1 = new Bundle();
        r1.putSerializable("bbs_post_detail_postid", r4);
        r1.putInt("bbs_post_detail_from", 6);
        r1.putBoolean("showSquareEntry", true);
        r0.setData(r1);
        sendMessage(r0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void like(@NotNull String r3, boolean r4, m0 r5) {
        o r0 = this.mModel;
        if (r0 == null) goto L6;
        r0.g(r3, r4, r5, this.mLikeCallback);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void likeChanged(@NotNull String r2, boolean r3, long r4) {
        com.yy.hiyo.bbs.bussiness.common.a0 r0 = new com.yy.hiyo.bbs.bussiness.common.a0(r2, r3, r4);
        com.yy.framework.core.z.i().l(y.b(a1.a.l(), r0));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        super.notify(r5);
        int r0 = r5.a;
        a1 r1 = a1.a;
        if (r0 != r1.l()) goto L8;
        com.yy.hiyo.bbs.bussiness.common.a0 r6 = (com.yy.hiyo.bbs.bussiness.common.a0) r5.b;
        PostDetailWindow r2 = this.mWindow;
        if (r2 == null) goto L21;
        r2.e6(r6);
        return;
    L21:
        return;
    L8:
        if (r5.a != r1.h()) goto L14;
        com.yy.hiyo.bbs.bussiness.common.y r7 = (com.yy.hiyo.bbs.bussiness.common.y) r5.b;
        PostDetailWindow r3 = this.mWindow;
        if (r3 != null) goto L12;
        return;
    L12:
        if (r3.getPage() == null) goto L24;
        this.mWindow.getPage().U0(r7);
        return;
    L24:
        return;
    L14:
        int r4 = r5.a;
        com.yy.hiyo.user.base.f r8 = com.yy.hiyo.user.base.f.a;
        if (r4 != r8.a()) goto L18;
        this.mProfileWindowCreateState = 2;
        com.yy.base.logger.m.l("PostDetailBaseController", "get dealWithNewPage=%s", new Object[]{Boolean.valueOf(this.mDealWithNewPage)});
        u.X(new c(this), 200);
        return;
    L18:
        if (r5.a != r8.b()) goto L27;
        this.mProfileWindowCreateState = 0;
        return;
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onBack() {
        PostDetailWindow r0 = this.mWindow;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPage() == null) goto L9;
        this.mWindow.getPage().onBack();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onBbsMentionAllFetch(int r9, int r10, int r11, @Nullable BasePostInfo r12, CharSequence r13) {
        this.mServiceAtType = r10;
        PostDetailWindow r14 = this.mWindow;
        if (r14 != null) goto L5;
        return;
    L5:
        if (r14.getPage() != null) goto L7;
        return;
    L7:
        if (r11 != 2) goto L9;
        this.mWindow.getPage().T8(0, x0.k(R.string.title_mention_fans_tips), r9, r13);
        return;
    L9:
        this.mWindow.getPage().c2(0, x0.k(R.string.title_mention_fans_tips), r9, r12, r13);
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onBbsMentionDataFetch(long r8, @NotNull String r10, int r11, int r12, @Nullable BasePostInfo r13, CharSequence r14) {
        this.mServiceAtType = 1;
        PostDetailWindow r0 = this.mWindow;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPage() != null) goto L7;
        return;
    L7:
        if (r12 != 2) goto L9;
        this.mWindow.getPage().T8(r8, r10, r11, r14);
        return;
    L9:
        this.mWindow.getPage().c2(r8, r10, r11, r13, r14);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onDrag(int r9) {
        com.yy.base.logger.m.l("PostDetailBaseController", "onDrag deltaX=%s, state=%s", new Object[]{Integer.valueOf(r9), Integer.valueOf(this.mProfileWindowCreateState)});
        if (this.mBeginDragTimestamp >= 0) goto L6;
        this.mBeginDragTimestamp = SystemClock.uptimeMillis();
    L6:
        if ((SystemClock.uptimeMillis() - this.mBeginDragTimestamp) < 4) goto L23;
        AbstractWindow r0 = this.mWindowMgr.f();
        PostDetailWindow r4 = this.mWindow;
        if (r0 == r4) goto L10;
    L17:
        AbstractWindow r1 = this.mWindowMgr.f();
        if (r1 != null) goto L20;
        return;
    L20:
        if ("Profile".equals(r1.getName()) == false) goto L25;
        r1.onXDrag(r9);
        return;
    L25:
        return;
    L10:
        if (this.mProfileWindowCreateState != 0) goto L17;
        if (r4 == null) goto L17;
        if (r4.getPage() == null) goto L17;
        if (this.mWindow.getPage().getCurPostInfo() == null) goto L17;
        ProfileReportBean r2 = new ProfileReportBean();
        r2.setUid(this.mWindow.getPage().getCurPostInfo().getCreatorUid());
        r2.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.y()));
        r2.setSource(17);
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 15, -1, r2);
        this.mProfileWindowCreateState = 1;
        com.yy.base.logger.m.l("PostDetailBaseController", "onDrag profile deltaX=%s", new Object[]{Integer.valueOf(r9)});
        goto L17
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onMentionAllFetch(int r1, int r2) {
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onMentionDataFetch(long r1, @NotNull String r3, int r4) {
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r3) {
        super.onWindowAttach(r3);
        com.yy.framework.core.z r4 = com.yy.framework.core.z.i();
        a1 r0 = a1.a;
        r4.p(r0.l(), this);
        com.yy.framework.core.z.i().p(r0.h(), this);
        com.yy.framework.core.z r5 = com.yy.framework.core.z.i();
        com.yy.hiyo.user.base.f r1 = com.yy.hiyo.user.base.f.a;
        r5.p(r1.a(), this);
        com.yy.framework.core.z.i().p(r1.b(), this);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        if (com.yy.base.utils.r.e(this.mBackPostTagId) == false) goto L5;
        checkBackToSquare();
    L7:
        return super.onWindowBackKeyEvent();
    L5:
        checkBackToTagDetail();
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        onExitPostDetailPage();
        if (this.mWindow != null) goto L5;
    L7:
        resetData();
        com.yy.framework.core.z r4 = com.yy.framework.core.z.i();
        a1 r0 = a1.a;
        r4.t(r0.l(), this);
        com.yy.framework.core.z.i().t(r0.h(), this);
        com.yy.framework.core.z r5 = com.yy.framework.core.z.i();
        com.yy.hiyo.user.base.f r1 = com.yy.hiyo.user.base.f.a;
        r5.t(r1.a(), this);
        com.yy.framework.core.z.i().t(r1.b(), this);
        this.mBinder.a();
        return;
    L5:
        if ((r3 instanceof PostDetailWindow) == false) goto L7;
        this.mWindow = null;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r4) {
        super.onWindowShown(r4);
        this.mWindowShown = true;
        if (this.mEnterEmptyPostInfo == false) goto L5;
    L7:
        this.mProfileWindowCreateState = 0;
        return;
    L5:
        if (this.mHasShowRefreshInfo == true) goto L7;
        setPostInfo();
        this.mShowIme = false;
        this.mHasShowRefreshInfo = true;
        com.yy.base.logger.m.l("PostDetailBaseController", "onWindowShown get=%s, update=%s", new Object[]{Boolean.valueOf(this.mGetPostDetailFlag), Boolean.valueOf(this.mUpdatePostDetailFlag)});
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void openAtWindow(int r4, int r5, @Nullable BasePostInfo r6, CharSequence r7) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putInt("at_from", r4);
        r1.putInt("input_show_from", r5);
        r1.putSerializable("postInfo", r6);
        r1.putCharSequence("replyContent", r7);
        r1.putSerializable("at_callback", this);
        String r8 = "";
        if (r6 != null) goto L5;
    L8:
        r1.putString("postId", "");
    L9:
        if (r6 != null) goto L11;
    L14:
        r1.putString("tagId", "");
    L16:
        if (r6 != null) goto L18;
    L21:
        r1.putString("token", r8);
        r1.putInt("at_source", 1);
        r1.putInt("pg_source", this.mPostSource);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.C0726a.l;
        v.r().v(r0);
        return;
    L18:
        if (r6.getToken() == null) goto L21;
        r8 = r6.getToken();
        goto L21
    L11:
        if (r6.getListTopicId() == null) goto L14;
        r1.putString("postId", r6.getListTopicId());
        goto L16
    L5:
        if (r6.getPostId() == null) goto L8;
        r1.putString("postId", r6.getPostId());
        goto L9
    }

    protected void openDetailPage(Message r7) {
        Bundle r8 = r7.getData();
        this.mEntryByVideoPost = r8.getBoolean("bbs_post_detail_entry_video", false);
        if (r8.containsKey("bbs_post_detail_postinfo") == false) goto L5;
        this.mPostInfo = (BasePostInfo) r8.getSerializable("bbs_post_detail_postinfo");
    L6:
        Object r0 = this.mPostInfo;
        if (r0 != null) goto L9;
    L17:
        showWindow();
        if (r8.containsKey("bbs_post_detail_post_list") == false) goto L20;
        this.mPostInfos = (List) r8.getSerializable("bbs_post_detail_post_list");
    L22:
        if (r8.containsKey("bbs_post_detail_post_list_callback") == false) goto L25;
        this.mPostListLoader = (com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d) ((SerializableWrapper) r8.getSerializable("bbs_post_detail_post_list_callback")).getData();
    L25:
        if (r8.containsKey("bbs_post_detail_exit_callback") == false) goto L28;
        this.mExitCallback = (com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.c) ((SerializableWrapper) r8.getSerializable("bbs_post_detail_exit_callback")).getData();
    L28:
        if (r8.containsKey("bbs_post_detail_postid") == false) goto L31;
        this.mPostId = r8.getString("bbs_post_detail_postid");
    L31:
        if (r8.containsKey("bbs_post_detail_ppostid") == false) goto L34;
        this.mPPostId = r8.getString("bbs_post_detail_ppostid");
    L34:
        if (r8.containsKey("bbs_post_detail_show_ime") == false) goto L37;
        this.mShowIme = r8.getBoolean("bbs_post_detail_show_ime", false);
    L37:
        if (r8.containsKey("bbs_post_detail_from") == false) goto L42;
        this.mFrom = r8.getInt("bbs_post_detail_from");
        com.yy.base.logger.m.l("PostDetailBaseController", "POST DETAIL FORM ===" + this.mFrom, new Object[0]);
        PostDetailWindow r1 = this.mWindow;
        if (r1 == null) goto L42;
        r1.getPage().setEnterDetailFromPage(this.mFrom);
    L42:
        if (r8.containsKey("bbs_post_detail_type") == false) goto L45;
        this.mType = r8.getInt("bbs_post_detail_type");
    L45:
        if (r8.containsKey("bbs_post_detail_ptype") == false) goto L48;
        this.mPtype = r8.getInt("bbs_post_detail_ptype");
    L48:
        if (r8.containsKey("bbs_post_detail_channelpost_info") == false) goto L54;
        ChannelPostInfo r2 = (ChannelPostInfo) r8.getSerializable("bbs_post_detail_channelpost_info");
        this.mChannelPostInfo = r2;
        PostDetailWindow r3 = this.mWindow;
        if (r3 == null) goto L54;
        if (r2 == null) goto L54;
        r3.getPage().setChannelPostInfo(this.mChannelPostInfo);
    L54:
        if (r8.containsKey("pg_source") == false) goto L56;
        this.mPostSource = r8.getInt("pg_source");
    L56:
        PostDetailWindow r4 = this.mWindow;
        if (r4 == null) goto L59;
        r4.uc(this.mPostSource, this.mType);
    L59:
        this.mShowHagoEntry = false;
        if (r8.containsKey("showSquareEntry") == false) goto L62;
        this.mShowHagoEntry = r8.getBoolean("showSquareEntry", false);
    L62:
        this.mNeedBackToSquare = r8.getBoolean("needBackToSquare", false);
        if (r8.getInt("needBackToChannelPost", 0) != SourceType.GroupSpace.getValue()) goto L65;
        boolean r5 = true;
    L66:
        this.mNeedBackToChannelPost = r5;
        String r6 = "";
        this.channelId = r8.getString("needBackToChannelid", "");
        if (r8.containsKey("default_tab") == false) goto L72;
        int r9 = r8.getInt("default_tab", 1);
        PostDetailWindow r10 = this.mWindow;
        if (r10 == null) goto L72;
        r10.getPage().setDefaultTab(r9);
    L72:
        if (r8.containsKey("bbs_post_detail_back_tagId") == false) goto L75;
        this.mBackPostTagId = r8.getString("bbs_post_detail_back_tagId");
    L75:
        if (r8.containsKey("bbs_post_detail_entry_imageIndex") == false) goto L77;
        this.mImageInitIndex = r8.getInt("bbs_post_detail_entry_imageIndex", 0);
    L78:
        PostDetailWindow r11 = this.mWindow;
        if (r11 == null) goto L82;
        r11.getPage().setImageDefaultIndex(this.mImageInitIndex);
    L82:
        if (r8.containsKey("bbs_post_detail_entry_fromhagotv") == false) goto L84;
        this.fromHagoTv = r8.getBoolean("bbs_post_detail_entry_fromhagotv", false);
    L86:
        if (r8.containsKey("bbs_post_detail_entry_sup_loadmore_video") == false) goto L88;
        this.supportLoadMoreVideo = r8.getBoolean("bbs_post_detail_entry_sup_loadmore_video", false);
    L89:
        this.mToken = r8.getString("bbs_post_detail_token", "");
        PostDetailWindow r12 = this.mWindow;
        if (r12 != null) goto L92;
    L96:
        this.behaviorAfterPageShow = r8.getInt("bbs_post_detail_do_action", 0);
        setPostListLoader();
        com.yy.base.logger.m.l("PostDetailBaseController", "receive open detail msg, postId: %s, postInfo: %s, mType: %s, mPtype: %s,mPPostId: %s, mNeedBackToSquare: %b", new Object[]{this.mPostId, this.mPostInfo, Integer.valueOf(this.mType), Integer.valueOf(this.mPtype), this.mPPostId, Boolean.valueOf(this.mNeedBackToSquare)});
        if (this.mPostInfo == null) goto L99;
    L106:
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.d().U(com.yy.hiyo.bbs.base.service.g.class)).mc(new d(this), true);
        if (com.yy.base.utils.r.e(this.mPostId) == true) goto L109;
        String r13 = this.mPostId;
    L114:
        if (com.yy.base.utils.r.e(r13) == false) goto L116;
    L121:
        BasePostInfo r14 = this.mPostInfo;
        if (r14 != null) goto L126;
        requestPostDetailnew();
        return;
    L126:
        if (com.yy.base.utils.r.e(r14.getPostId()) == false) goto L129;
        com.yy.base.logger.m.l("PostDetailBaseController", "postId null", new Object[0]);
        hideWindow();
        return;
    L129:
        updatePostDetail(this.mPostInfo.getPostId());
        if (this.mWindow == null) goto L143;
        if (this.mShowHagoEntry == false) goto L134;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "notice_detail_pg_hagosquare_show"));
    L134:
        this.mPostInfo.setCanJumpToLocation(false);
        if (this.mShowHagoEntry == false) goto L139;
        BackFlowInfo r15 = new BackFlowInfo(1);
    L137:
        this.mBackFlowInfo = r15;
    L141:
        this.mWindow.getPage().C2(this.mPostInfo);
        ((com.yy.hiyo.bbs.base.service.h) ServiceManagerProxy.d().U(com.yy.hiyo.bbs.base.service.h.class)).Ef(this.mPostInfo.getPostId());
        goto L143
    L139:
        if (this.mPostSource != 6) goto L141;
        r15 = new BackFlowInfo(2);
    L143:
        if (TextUtils.isEmpty(this.mPostInfo.getActivityId()) == true) goto L146;
        b1.a.n(this.mPostInfo.getPostId(), this.mPostInfo.getActivityId());
        return;
    L146:
        return;
    L116:
        if (this.mPostInfo != null) goto L118;
    L120:
        b1.a.l(r13, p1.I(r6));
        goto L121
    L118:
        if (com.yy.appbase.abtest.newab.a.d.equals(com.yy.appbase.abtest.newab.d.u.getTest()) == false) goto L120;
        r6 = this.mPostInfo.getDistance();
        goto L120
    L109:
        BasePostInfo r16 = this.mPostInfo;
        if (r16 == null) goto L112;
        r13 = r16.getPostId();
        goto L114
    L112:
        r13 = "";
        goto L114
    L99:
        if (com.yy.base.utils.r.e(this.mPostId) == false) goto L106;
        if (com.yy.base.g.f == true) goto L105;
        hideWindow();
        return;
    L105:
        throw new RuntimeException("传进一个空的帖子信息，检查一下");
    L92:
        if (this.fromHagoTv == false) goto L96;
        if ((r12.getPage() instanceof PostDetailPageV2) == false) goto L96;
        this.mWindow.getPage().setFromHagoTv(true);
        goto L96
    L88:
        this.supportLoadMoreVideo = false;
        goto L89
    L84:
        this.fromHagoTv = false;
        goto L86
    L77:
        this.mImageInitIndex = 0;
        goto L78
    L65:
        r5 = false;
        goto L66
    L20:
        this.mPostInfos = null;
        goto L22
    L9:
        if (this.mEntryByVideoPost == true) goto L17;
        if ((r0 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.l) == true) goto L13;
    L15:
        boolean r17 = false;
    L16:
        this.mEntryByVideoPost = r17;
        com.yy.base.logger.m.l("PostDetailBaseController", " from mPostInfo is VideoSelectPost", new Object[0]);
        goto L17
    L13:
        if (((com.yy.hiyo.bbs.base.bean.sectioninfo.l) r0).getVideoSectionInfo() == null) goto L15;
        r17 = true;
        goto L16
    L5:
        this.mPostInfo = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void postDeleted(@NotNull String r1) {
        hideWindow();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void postShown(@NotNull String r3) {
        if (ServiceManagerProxy.d() != null) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.d().U(com.yy.hiyo.bbs.base.service.g.class) == null) goto L9;
        ArrayList r0 = new ArrayList();
        r0.add(r3);
        ((com.yy.hiyo.bbs.base.service.h) ServiceManagerProxy.d().U(com.yy.hiyo.bbs.base.service.h.class)).DM(r0);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void pullLiked(@NotNull String r3, @NotNull com.yy.hiyo.proto.r.d r4, boolean r5) {
        o r0 = this.mModel;
        if (r0 == null) goto L6;
        r0.d(r3, r4, new b(this, r3), r5);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void pullReply(@NotNull com.yy.hiyo.proto.r.d r3, @NotNull String r4, int r5) {
        o r0 = this.mModel;
        if (r0 == null) goto L6;
        r0.k(r3, r4, r5, this.mViewReplyCallback);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void refresh(@NotNull String r5) {
        long r0 = System.currentTimeMillis();
        this.ptrStartTime = r0;
        com.yy.hiyo.bbs.base.a.a.i(1, r0);
        getPostDetail(r5, true);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void report(int r8, @NotNull String r9, long r10, @NotNull String r12, @NotNull String r13, @NotNull com.yy.hiyo.bbs.base.callback.s r14) {
        o r0 = this.mModel;
        if (r0 == null) goto L6;
        r0.h(28, r9, Long.valueOf(r10), r12, r13, r14);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void requestPostDetail() {
        if (this.mPostInfo == null) goto L6;
        return;
    L6:
        if (this.mFrom == 1) goto L8;
    L11:
        getPostDetail(this.mPostId, false);
        return;
    L8:
        if (this.mType == 1) goto L11;
        this.mEnterEmptyPostInfo = true;
        getIndexPost(this.mPostId);
    }

    public void requestPostDetailnew() {
        if (this.mPostInfo == null) goto L6;
        return;
    L6:
        if (this.mFrom == 1) goto L8;
    L14:
        getPostDetail(this.mPostId, false, true);
        return;
    L8:
        if (this.behaviorAfterPageShow != 0) goto L14;
        if (this.mType == 1) goto L14;
        this.mEnterEmptyPostInfo = true;
        getIndexPost(this.mPostId, true);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void sendReply(@NotNull BasePostInfo r1, @androidx.annotation.Nullable BasePostInfo r2, @NotNull String r3, List<com.yy.hiyo.bbs.base.bean.a> r4) {
        sendReplyData(r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void setWindowEnableSwipeGesture(boolean r2) {
        PostDetailWindow r0 = this.mWindow;
        if (r0 == null) goto L6;
        r0.setEnableSwipeGesture(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void topViewInited(@NotNull BasePostInfo r6) {
        if (r6.getCreatorUid() != null) goto L5;
        return;
    L5:
        if (r6.getCreatorUid().longValue() != com.yy.appbase.account.b.n()) goto L7;
        return;
    L7:
        if (this.mRelation == null) goto L9;
        this.mBinder.a();
    L9:
        RelationInfo r7 = ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).zE(r6.getCreatorUid().longValue());
        this.mRelation = r7;
        this.mBinder.d(r7);
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void updateFollowStatus(com.yy.base.event.kvo.b r5) {
        RelationInfo r6 = (RelationInfo) r5.t();
        this.mRelation = r6;
        BasePostInfo r0 = this.mPostInfo;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setRelation(r6);
        if (this.mPostInfo.getCreatorUid() != null) goto L8;
        return;
    L8:
        if (this.mRelation.getUid() != this.mPostInfo.getCreatorUid().longValue()) goto L18;
        PostDetailWindow r7 = this.mWindow;
        if (r7 != null) goto L12;
        return;
    L12:
        if (r7.getPage() != null) goto L14;
        return;
    L14:
        if (this.mPostInfo.getRelation() == null) goto L21;
        this.mWindow.getPage().q7(!this.mPostInfo.getRelation().isFollow());
        return;
    L21:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.c
    public void viewReply(@NotNull com.yy.hiyo.proto.r.d r2, @NotNull String r3, int r4, @NotNull com.yy.hiyo.bbs.base.callback.t r5) {
        o r0 = this.mModel;
        if (r0 == null) goto L6;
        r0.k(r2, r3, r4, r5);
        return;
    }
}
