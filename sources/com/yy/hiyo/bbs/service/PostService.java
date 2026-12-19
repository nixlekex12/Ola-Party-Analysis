package com.yy.hiyo.bbs.service;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import biz.UserInfo;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.home.DiscoverPageType;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyPostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.bussiness.post.PostPublishUtil;
import com.yy.hiyo.bbs.bussiness.post.postitem.ReportParamBean;
import com.yy.hiyo.bbs.g1;
import com.yy.weight.YYPlaceHolderView;
import common.Page;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.entity.Post;
import net.ihago.bbs.srv.entity.PostSecType;
import net.ihago.bbs.srv.entity.PostSection;
import net.ihago.bbs.srv.mgr.ClickPushReq;
import net.ihago.bbs.srv.mgr.ClickPushRes;
import net.ihago.bbs.srv.mgr.DeleteReq;
import net.ihago.bbs.srv.mgr.DeleteRes;
import net.ihago.bbs.srv.mgr.ECode;
import net.ihago.bbs.srv.mgr.GetChannelDigestPostsReq;
import net.ihago.bbs.srv.mgr.GetChannelDigestPostsRes;
import net.ihago.bbs.srv.mgr.GetChannelPostsReq;
import net.ihago.bbs.srv.mgr.GetChannelPostsRes;
import net.ihago.bbs.srv.mgr.GetConfigReq;
import net.ihago.bbs.srv.mgr.GetHotTagsReq;
import net.ihago.bbs.srv.mgr.GetHotTagsRes;
import net.ihago.bbs.srv.mgr.GetIMNewPostReq;
import net.ihago.bbs.srv.mgr.GetIMNewPostRes;
import net.ihago.bbs.srv.mgr.GetLikeUserInfoReq;
import net.ihago.bbs.srv.mgr.GetLikeUserInfoRes;
import net.ihago.bbs.srv.mgr.GetPermissionStatusReq;
import net.ihago.bbs.srv.mgr.GetPostInfoReq;
import net.ihago.bbs.srv.mgr.GetPostInfoRes;
import net.ihago.bbs.srv.mgr.GetUserPostInfoReq;
import net.ihago.bbs.srv.mgr.GetUserPostInfoRes;
import net.ihago.bbs.srv.mgr.IndexPostReq;
import net.ihago.bbs.srv.mgr.IndexPostRes;
import net.ihago.bbs.srv.mgr.LikeItem;
import net.ihago.bbs.srv.mgr.LikeReq;
import net.ihago.bbs.srv.mgr.LikeRes;
import net.ihago.bbs.srv.mgr.ListHomePagePostReq;
import net.ihago.bbs.srv.mgr.PostInfo;
import net.ihago.bbs.srv.mgr.PostReq;
import net.ihago.bbs.srv.mgr.PostRes;
import net.ihago.bbs.srv.mgr.ReadChannelPostsReq;
import net.ihago.bbs.srv.mgr.ReadChannelPostsRes;
import net.ihago.bbs.srv.mgr.RemoveChannelPostReq;
import net.ihago.bbs.srv.mgr.RemoveChannelPostRes;
import net.ihago.bbs.srv.mgr.RemovePostTagReq;
import net.ihago.bbs.srv.mgr.RemovePostTagRes;
import net.ihago.bbs.srv.mgr.ReportEventReq;
import net.ihago.bbs.srv.mgr.ReportEventRes;
import net.ihago.bbs.srv.mgr.SetBottomPostReq;
import net.ihago.bbs.srv.mgr.SetBottomPostRes;
import net.ihago.bbs.srv.mgr.SetChannelPostDigestReq;
import net.ihago.bbs.srv.mgr.SetChannelPostDigestRes;
import net.ihago.bbs.srv.mgr.SetChannelPostTopReq;
import net.ihago.bbs.srv.mgr.SetChannelPostTopRes;
import net.ihago.bbs.srv.mgr.SetDigestPostReq;
import net.ihago.bbs.srv.mgr.SetDigestPostRes;
import net.ihago.bbs.srv.mgr.SetTagPostDigestReq;
import net.ihago.bbs.srv.mgr.SetTagPostDigestRes;
import net.ihago.bbs.srv.mgr.SetTopPostReq;
import net.ihago.bbs.srv.mgr.SetTopPostRes;
import net.ihago.bbs.srv.mgr.UnsetDigestPostReq;
import net.ihago.bbs.srv.mgr.UnsetDigestPostRes;
import net.ihago.bbs.srv.mgr.ViewReplyReq;
import net.ihago.bbs.srv.mgr.ViewReplyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PostService implements com.yy.hiyo.bbs.base.service.g, com.yy.framework.core.t {

    @NotNull
    private static final a m = null;

    @NotNull
    private final com.yy.framework.core.m a;

    @Nullable
    private Integer b;
    private boolean c;

    @NotNull
    private com.yy.appbase.safelivedata.a<com.yy.hiyo.bbs.base.bean.b> d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.hiyo.bbs.base.bean.n0> k;
    private boolean l;

    @DontProguardClass
    private final class ReportData {

        @SerializedName("session_id")
        @Nullable
        private String sessionId;
        final /* synthetic */ PostService this$0;

        public ReportData(PostService r1) {
            this.this$0 = r1;
        }

        @Nullable
        public final String getSessionId() {
            return this.sessionId;
        }

        public final void setSessionId(@Nullable String r1) {
            this.sessionId = r1;
        }
    }

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class a0 extends com.yy.hiyo.proto.callback.k<SetBottomPostRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.n g;

        a0(com.yy.hiyo.bbs.base.callback.n r1) {
            this.g = r1;
            super("SetBottomPostReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetBottomPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.bbs.base.callback.n r0 = this.g;
            if (r0 == null) goto L6;
            r0.onFail(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetBottomPostRes) r1, r2, r4);
        }

        public void x(@NotNull SetBottomPostRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L7;
            com.yy.hiyo.bbs.base.callback.n r4 = this.g;
            if (r4 == null) goto L11;
            r4.onSuccess();
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.bbs.base.callback.n r6 = this.g;
            if (r6 == null) goto L13;
            r6.onFail((int) r2.result.errcode.longValue(), r2.result.errmsg);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.k<GetHotTagsRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.c g;

        b(com.yy.hiyo.bbs.base.callback.c r1) {
            this.g = r1;
            super("GetHotTagsReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetHotTagsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            com.yy.hiyo.bbs.base.callback.c r3 = this.g;
            if (r3 == null) goto L6;
            r3.onError();
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetHotTagsRes) r1, r2, r4);
        }

        public void x(@NotNull GetHotTagsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L14;
            List<Tag> r5 = r3.tags;
            ArrayList r7 = new ArrayList();
            if (r5 == null) goto L10;
            Iterator<T> r8 = r5.iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            Tag r9 = (Tag) r8.next();
            com.yy.hiyo.bbs.bussiness.common.r r10 = com.yy.hiyo.bbs.bussiness.common.r.a;
            Intrinsics.checkNotNullExpressionValue(r9, "it");
            r7.add(com.yy.hiyo.bbs.bussiness.common.r.t(r10, r9, null, 2, null));
        L10:
            com.yy.hiyo.bbs.base.callback.c r11 = this.g;
            if (r11 == null) goto L19;
            r11.onSuccess(r7);
            return;
        L19:
            return;
        L14:
            com.yy.hiyo.bbs.base.callback.c r12 = this.g;
            if (r12 == null) goto L20;
            r12.onError();
            return;
        }
    }

    public static final class b0 extends com.yy.hiyo.proto.callback.k<SetChannelPostTopRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.n h;

        b0(String r1, com.yy.hiyo.bbs.base.callback.n r2) {
            this.g = r1;
            this.h = r2;
            super("SetChannelPostTopReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetChannelPostTopRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.l("PostService", "setChannelPostToTop onError:" + r5, new Object[0]);
            com.yy.hiyo.bbs.base.callback.n r0 = this.h;
            if (r0 == null) goto L6;
            r0.onFail(r5, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetChannelPostTopRes) r1, r2, r4);
        }

        public void x(@NotNull SetChannelPostTopRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L7;
            com.yy.base.logger.m.l("PostService", "setChannelPostToTop success:" + this.g, new Object[0]);
            com.yy.hiyo.bbs.base.callback.n r6 = this.h;
            if (r6 == null) goto L11;
            r6.onSuccess();
            return;
        L11:
            return;
        L7:
            com.yy.base.logger.m.l("PostService", "setChannelPostToTop failed:" + r5, new Object[0]);
            com.yy.hiyo.bbs.base.callback.n r8 = this.h;
            if (r8 == null) goto L13;
            r8.onFail((int) r4.result.errcode.longValue(), r4.result.errmsg);
            return;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<SetChannelPostDigestRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> h;

        c(String r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.g = r1;
            this.h = r2;
            super("Ibbs.SetChannelPostDigestRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetChannelPostDigestRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            String r6 = "addChannelPostToDigest onError, postId:" + this.g + ", code:" + r5 + ", reason:" + r4;
            com.yy.base.logger.m.d("PostService", r6, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r1 = this.h;
            if (r1 == null) goto L6;
            r1.W8(r5, r6, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetChannelPostDigestRes) r1, r2, r4);
        }

        public void x(@NotNull SetChannelPostDigestRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L7;
            com.yy.base.logger.m.l("PostService", "addChannelPostToDigest success:" + this.g, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r5 = this.h;
            if (r5 == null) goto L11;
            r5.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            String r7 = "addChannelPostToDigest code not success, code:" + r4;
            com.yy.base.logger.m.d("PostService", r7, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r8 = this.h;
            if (r8 == null) goto L13;
            r8.W8((int) r4, r7, new Object[0]);
            return;
        }
    }

    public static final class c0 extends com.yy.hiyo.proto.callback.k<SetBottomPostRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.n g;

        c0(com.yy.hiyo.bbs.base.callback.n r1) {
            this.g = r1;
            super("SetBottomPostReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetBottomPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.bbs.base.callback.n r0 = this.g;
            if (r0 == null) goto L6;
            r0.onFail(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetBottomPostRes) r1, r2, r4);
        }

        public void x(@NotNull SetBottomPostRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L7;
            com.yy.hiyo.bbs.base.callback.n r4 = this.g;
            if (r4 == null) goto L11;
            r4.onSuccess();
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.bbs.base.callback.n r6 = this.g;
            if (r6 == null) goto L13;
            r6.onFail((int) r2.result.errcode.longValue(), r2.result.errmsg);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<SetDigestPostRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> h;

        d(String r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.g = r1;
            this.h = r2;
            super("Ibbs.SetDigestPostRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetDigestPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            String r0 = x0.k(R.string.set_post_digest_failed) + ", " + r5;
            com.yy.base.logger.m.d("PostService", this.g + ", " + r6 + ", " + r5, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r7 = this.h;
            if (r7 == null) goto L6;
            r7.W8(r6, r0, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetDigestPostRes) r1, r2, r4);
        }

        public void x(@NotNull SetDigestPostRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L7;
            com.yy.base.logger.m.l("PostService", "addPostToDigest success:" + this.g, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r6 = this.h;
            if (r6 == null) goto L11;
            r6.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            String r8 = x0.k(R.string.set_post_digest_failed) + ", " + r7;
            com.yy.base.logger.m.d("PostService", r5 + ", " + r8, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r9 = this.h;
            if (r9 == null) goto L13;
            r9.W8((int) r5, r8, new Object[0]);
            return;
        }
    }

    public static final class d0 extends com.yy.hiyo.proto.callback.k<SetTopPostRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.n g;

        d0(com.yy.hiyo.bbs.base.callback.n r1) {
            this.g = r1;
            super("SetTopPostReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetTopPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.bbs.base.callback.n r0 = this.g;
            if (r0 == null) goto L6;
            r0.onFail(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetTopPostRes) r1, r2, r4);
        }

        public void x(@NotNull SetTopPostRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L7;
            com.yy.hiyo.bbs.base.callback.n r4 = this.g;
            if (r4 == null) goto L11;
            r4.onSuccess();
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.bbs.base.callback.n r6 = this.g;
            if (r6 == null) goto L13;
            r6.onFail((int) r2.result.errcode.longValue(), r2.result.errmsg);
            return;
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<ClickPushRes> {
        e() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.logger.m.l("PostService", "retryWhenError clickPush: code:" + r4 + " reason:" + r3, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("PostService", "retryWhenTimeout clickPush", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ClickPushRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ClickPushRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            com.yy.base.logger.m.l("PostService", "onResponse clickPush success", new Object[0]);
            return;
        L5:
            com.yy.base.logger.m.l("PostService", "onResponse clickPush failed code: " + r5 + " msg: " + r7, new Object[0]);
        }
    }

    public static final class e0 extends com.yy.hiyo.proto.callback.k<SetTagPostDigestRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> h;

        e0(String r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.g = r1;
            this.h = r2;
            super("SetTagPostDigestReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetTagPostDigestRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.base.logger.m.l("PostService", "setTagPostDigest onError:" + r6, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetTagPostDigestRes) r1, r2, r4);
        }

        public void x(@NotNull SetTagPostDigestRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L7;
            com.yy.base.logger.m.l("PostService", "setTagPostDigest success:" + this.g, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r6 = this.h;
            if (r6 == null) goto L11;
            r6.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.base.logger.m.l("PostService", "setTagPostDigest failed:" + r5, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r8 = this.h;
            if (r8 == null) goto L13;
            r8.W8((int) r4.result.errcode.longValue(), r4.result.errmsg, new Object[0]);
            return;
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<DeleteRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.b g;
        final /* synthetic */ String h;

        f(com.yy.hiyo.bbs.base.callback.b r1, String r2) {
            this.g = r1;
            this.h = r2;
            super("DeleteReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((DeleteRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.bbs.base.callback.b r0 = this.g;
            if (r0 == null) goto L6;
            r0.onFail(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((DeleteRes) r1, r2, r4);
        }

        public void x(@NotNull DeleteRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L7;
            com.yy.hiyo.bbs.base.callback.b r4 = this.g;
            if (r4 == null) goto L11;
            r4.onSuccess(this.h);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.bbs.base.callback.b r6 = this.g;
            if (r6 == null) goto L13;
            r6.onFail((int) r2.result.errcode.longValue(), r2.result.errmsg);
            return;
        }
    }

    public static final class f0 extends com.yy.hiyo.proto.callback.k<SetTopPostRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.n g;

        f0(com.yy.hiyo.bbs.base.callback.n r1) {
            this.g = r1;
            super("SetTopPostReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetTopPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.bbs.base.callback.n r0 = this.g;
            if (r0 == null) goto L6;
            r0.onFail(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetTopPostRes) r1, r2, r4);
        }

        public void x(@NotNull SetTopPostRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L7;
            com.yy.hiyo.bbs.base.callback.n r4 = this.g;
            if (r4 == null) goto L11;
            r4.onSuccess();
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.bbs.base.callback.n r6 = this.g;
            if (r6 == null) goto L13;
            r6.onFail((int) r2.result.errcode.longValue(), r2.result.errmsg);
            return;
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<UnsetDigestPostRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> h;

        g(String r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.g = r1;
            this.h = r2;
            super("Ibbs.UnsetDigestPostRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UnsetDigestPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            String r7 = "deletePostFromDigest onError, postId:" + this.g + ", code:" + r6 + ", reason:" + r5;
            com.yy.base.logger.m.d("PostService", RemoteMessageConst.MessageBody.MSG, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r1 = this.h;
            if (r1 == null) goto L6;
            r1.W8(r6, r7, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UnsetDigestPostRes) r1, r2, r4);
        }

        public void x(@NotNull UnsetDigestPostRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L7;
            com.yy.base.logger.m.l("PostService", "deletePostFromDigest success:" + this.g, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r5 = this.h;
            if (r5 == null) goto L11;
            r5.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            String r7 = "deletePostFromDigest code not success, postId:" + this.g + ", code:" + r4;
            com.yy.base.logger.m.d("PostService", r7, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r8 = this.h;
            if (r8 == null) goto L13;
            r8.W8((int) r4, r7, new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class g0 implements Runnable {
        final /* synthetic */ PostService a;

        public g0(PostService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PostService.t(this.a);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<GetIMNewPostRes> {
        final /* synthetic */ com.yy.appbase.callback.b<PostInfo> g;

        h(com.yy.appbase.callback.b<PostInfo> r1) {
            this.g = r1;
            super("GetIMNewPostReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetIMNewPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.base.logger.m.d("PostService", "GetIMNewPostReq onError code: " + r6 + ", reason: " + r5, new Object[0]);
            com.yy.appbase.callback.b<PostInfo> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetIMNewPostRes) r1, r2, r4);
        }

        public void x(@NotNull GetIMNewPostRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("PostService", "GetIMNewPostReq onResponse code: " + r5, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r5) == true) goto L8;
            com.yy.appbase.callback.b<PostInfo> r6 = this.g;
            if (r6 == null) goto L22;
            r6.W8((int) r5, "not success code", new Object[0]);
            return;
        L22:
            return;
        L8:
            PostInfo r8 = r4.post;
            if (r8 != null) goto L14;
            com.yy.appbase.callback.b<PostInfo> r9 = this.g;
            if (r9 == null) goto L23;
            r9.W8((int) r5, "post info is null", new Object[0]);
            return;
        L23:
            return;
        L14:
            StringBuilder r10 = new StringBuilder();
            r10.append("post id: ");
            Post r11 = r8.post;
            if (r11 == null) goto L17;
            String r12 = r11.post_id;
        L18:
            r10.append(r12);
            com.yy.base.logger.m.l("PostService", r10.toString(), new Object[0]);
            com.yy.appbase.callback.b<PostInfo> r13 = this.g;
            if (r13 == null) goto L24;
            r13.O1(r8, new Object[0]);
            return;
        L24:
            return;
        L17:
            r12 = null;
            goto L18
        }
    }

    @SourceDebugExtension
    public static final class h0 extends com.yy.hiyo.proto.callback.k<ViewReplyRes> {
        final /* synthetic */ g1 g;
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.t h;
        final /* synthetic */ String i;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ ViewReplyRes a;
            final /* synthetic */ String b;
            final /* synthetic */ com.yy.hiyo.bbs.base.callback.t c;

            public a(ViewReplyRes r1, String r2, com.yy.hiyo.bbs.base.callback.t r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList r0 = new ArrayList();
                List<PostInfo> r1 = this.a.replys;
                Intrinsics.checkNotNullExpressionValue(r1, "message.replys");
                Iterator<T> r2 = r1.iterator();
            L4:
                if (r2.hasNext() == false) goto L11;
                PostInfo r3 = (PostInfo) r2.next();
                com.yy.hiyo.bbs.base.q r4 = com.yy.hiyo.bbs.base.q.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                BasePostInfo r5 = r4.e(r3);
                if (r5 == null) goto L4;
                if ((r5 instanceof CommentReplyPostInfo) == false) goto L10;
                ((CommentReplyPostInfo) r5).setCommentId(this.b);
            L10:
                r0.add(r5);
                goto L4
            L11:
                com.yy.base.taskexecutor.u.X(new b(this.c, this.b, this.a, r0), 0);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.hiyo.bbs.base.callback.t a;
            final /* synthetic */ String b;
            final /* synthetic */ ViewReplyRes c;
            final /* synthetic */ ArrayList d;

            public b(com.yy.hiyo.bbs.base.callback.t r1, String r2, ViewReplyRes r3, ArrayList r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.bbs.base.callback.t r0 = this.a;
                if (r0 == null) goto L6;
                String r1 = this.b;
                com.yy.hiyo.proto.r.d r2 = com.yy.hiyo.proto.r.y(this.c.page);
                Intrinsics.checkNotNullExpressionValue(r2, "obtainPage(message.page)");
                r0.b(r1, r2, this.d);
                return;
            }
        }

        h0(g1 r1, com.yy.hiyo.bbs.base.callback.t r2, String r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super("ViewReplyReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ViewReplyRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.hiyo.bbs.base.callback.t r0 = this.h;
            if (r0 == null) goto L5;
            r0.a(this.i, r4, r5);
        L5:
            this.g.a(false, r5);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ViewReplyRes) r1, r2, r4);
        }

        public void x(@NotNull ViewReplyRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.w(r6, r7, r9);
            if (com.yy.hiyo.proto.r.u(r7) == false) goto L6;
            String r10 = this.i;
            com.yy.hiyo.bbs.base.callback.t r0 = this.h;
            com.yy.weight.extensions.a.C2724a r3 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r6, r10, r0), 0, r3.a());
            g1 r8 = this.g;
            boolean r11 = true;
        L5:
            r8.a(r11, r7);
            return;
        L6:
            com.yy.hiyo.bbs.base.callback.t r12 = this.h;
            if (r12 == null) goto L9;
            r12.a(this.i, "", (int) r7);
        L9:
            r8 = this.g;
            r11 = false;
            goto L5
        }
    }

    public static final class i extends com.yy.hiyo.proto.callback.d<GetChannelDigestPostsRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetChannelDigestPostsRes> d;
        final /* synthetic */ String f;

        i(com.yy.appbase.callback.b<GetChannelDigestPostsRes> r1, String r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            com.yy.base.logger.m.l("PostService", "retryWhenError uid: " + this.f + " code: " + r6 + " reason: " + r5, new Object[0]);
            this.d.W8(r6, r5, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("PostService", "retryWhenTimeout uid: " + this.f, new Object[0]);
            this.d.W8(-1, "retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetChannelDigestPostsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetChannelDigestPostsRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            this.d.O1(r4, new Object[0]);
            return;
        L5:
            com.yy.base.logger.m.l("PostService", "onResponse failed code: " + r5 + " uid: " + this.f + " msg: " + r7, new Object[0]);
            this.d.W8((int) r5, r7, new Object[0]);
        }
    }

    public static final class j extends com.yy.hiyo.proto.callback.d<GetChannelPostsRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetChannelPostsRes> d;
        final /* synthetic */ String f;

        j(com.yy.appbase.callback.b<GetChannelPostsRes> r1, String r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            com.yy.base.logger.m.l("PostService", "retryWhenError uid: " + this.f + " code: " + r6 + " reason: " + r5, new Object[0]);
            this.d.W8(r6, r5, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("PostService", "retryWhenTimeout uid: " + this.f, new Object[0]);
            this.d.W8(-1, "retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetChannelPostsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetChannelPostsRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            this.d.O1(r4, new Object[0]);
            return;
        L5:
            com.yy.base.logger.m.l("PostService", "onResponse failed code: " + r5 + " uid: " + this.f + " msg: " + r7, new Object[0]);
            this.d.W8((int) r5, r7, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class k extends com.yy.hiyo.proto.callback.k<GetChannelPostsRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.o g;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ GetChannelPostsRes a;
            final /* synthetic */ com.yy.hiyo.bbs.base.callback.o b;

            public a(GetChannelPostsRes r1, com.yy.hiyo.bbs.base.callback.o r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList r0 = new ArrayList();
                List<PostInfo> r1 = this.a.posts;
                if (r1 == null) goto L10;
                Intrinsics.checkNotNullExpressionValue(r1, "posts");
                Iterator<T> r2 = r1.iterator();
            L6:
                if (r2.hasNext() == false) goto L10;
                PostInfo r3 = (PostInfo) r2.next();
                com.yy.hiyo.bbs.base.q r4 = com.yy.hiyo.bbs.base.q.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                BasePostInfo r5 = r4.e(r3);
                if (r5 == null) goto L6;
                r0.add(r5);
            L10:
                com.yy.base.taskexecutor.u.X(new b(this.b, this.a, r0), 0);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.hiyo.bbs.base.callback.o a;
            final /* synthetic */ GetChannelPostsRes b;
            final /* synthetic */ List c;

            public b(com.yy.hiyo.bbs.base.callback.o r1, GetChannelPostsRes r2, List r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.bbs.base.callback.o r0 = this.a;
                if (r0 == null) goto L6;
                Long r1 = this.b.page.total;
                Intrinsics.checkNotNullExpressionValue(r1, "message.page.total");
                r0.c(r1.longValue(), this.c);
                return;
            }
        }

        k(com.yy.hiyo.bbs.base.callback.o r1) {
            this.g = r1;
            super("Ibbs.GetChannelPostReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetChannelPostsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.bbs.base.callback.o r0 = this.g;
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetChannelPostsRes) r1, r2, r4);
        }

        public void x(@NotNull GetChannelPostsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L5;
            com.yy.hiyo.bbs.base.callback.o r5 = this.g;
            com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r3, r5), 0, r0.a());
            return;
        L5:
            com.yy.hiyo.bbs.base.callback.o r7 = this.g;
            if (r7 == null) goto L10;
            r7.a("", (int) r4);
            return;
        }
    }

    @SourceDebugExtension
    public static final class l extends com.yy.hiyo.proto.callback.k<IndexPostRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.d g;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ IndexPostRes a;
            final /* synthetic */ com.yy.hiyo.bbs.base.callback.d b;

            public a(IndexPostRes r1, com.yy.hiyo.bbs.base.callback.d r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.bbs.base.q r0 = com.yy.hiyo.bbs.base.q.a;
                PostInfo r1 = this.a.post;
                Intrinsics.checkNotNullExpressionValue(r1, "message.post");
                BasePostInfo r2 = r0.e(r1);
                Integer r3 = this.a.req_type;
                Intrinsics.checkNotNullExpressionValue(r3, "message.req_type");
                int r4 = r3.intValue();
                Integer r5 = this.a.del_type;
                Intrinsics.checkNotNullExpressionValue(r5, "message.del_type");
                com.yy.hiyo.bbs.base.bean.z r6 = new com.yy.hiyo.bbs.base.bean.z(r2, r4, r5.intValue());
                com.yy.base.taskexecutor.u.X(new b(this.b, r6), 0);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.hiyo.bbs.base.callback.d a;
            final /* synthetic */ com.yy.hiyo.bbs.base.bean.z b;

            public b(com.yy.hiyo.bbs.base.callback.d r1, com.yy.hiyo.bbs.base.bean.z r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.bbs.base.callback.d r0 = this.a;
                if (r0 == null) goto L6;
                r0.b(this.b);
                return;
            }
        }

        l(com.yy.hiyo.bbs.base.callback.d r1) {
            this.g = r1;
            super("IndexPostReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((IndexPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.hiyo.bbs.base.callback.d r0 = this.g;
            if (r0 == null) goto L5;
            r0.a(r3, r4);
        L5:
            com.yy.base.logger.m.l("PostService", "getIndexPost onError, code: " + r4 + " reason: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((IndexPostRes) r1, r2, r4);
        }

        public void x(@NotNull IndexPostRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L5;
            com.yy.hiyo.bbs.base.callback.d r5 = this.g;
            com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r3, r5), 0, r0.a());
            return;
        L5:
            com.yy.hiyo.bbs.base.callback.d r7 = this.g;
            if (r7 == null) goto L10;
            r7.a("", (int) r4);
            return;
        }
    }

    @SourceDebugExtension
    public static final class m extends com.yy.hiyo.proto.callback.k<GetLikeUserInfoRes> {
        final /* synthetic */ com.yy.appbase.common.f<com.yy.hiyo.bbs.base.bean.d0> g;
        final /* synthetic */ String h;
        final /* synthetic */ boolean i;

        m(com.yy.appbase.common.f<com.yy.hiyo.bbs.base.bean.d0> r1, String r2, boolean r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            if (this.i == true) goto L5;
            return 0;
        L5:
            return super.j();
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetLikeUserInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.d("PostService", "getLikedUsers error, code=" + r5 + ", msg=" + r4, new Object[0]);
            com.yy.appbase.common.f<com.yy.hiyo.bbs.base.bean.d0> r0 = this.g;
            if (r0 == null) goto L9;
            long r1 = r5;
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            r0.a(r1, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetLikeUserInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetLikeUserInfoRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, "res");
            super.w(r7, r8, r10);
            int r1 = 0;
            if (com.yy.hiyo.proto.r.u(r8) == false) goto L17;
            com.yy.hiyo.proto.r.d r9 = com.yy.hiyo.proto.r.y(r7.page);
            ArrayList r11 = new ArrayList();
            ArrayList r12 = new ArrayList();
            List<UserInfoKS> r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).K8(r7.liked_items);
            Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…ikeItems(res.liked_items)");
            Iterator<T> r2 = r0.iterator();
        L6:
            if (r2.hasNext() == false) goto L14;
            Object r3 = r2.next();
            int r4 = r1 + 1;
            if (r1 >= 0) goto L10;
            kotlin.collections.r.v();
        L10:
            UserInfoKS r5 = (UserInfoKS) r3;
            List<LikeItem> r6 = r7.liked_items;
            Intrinsics.checkNotNullExpressionValue(r6, "res.liked_items");
            LikeItem r13 = (LikeItem) kotlin.collections.r.k0(r6, r1);
            if (r13 == null) goto L13;
            r12.add(Long.valueOf(r5.uid));
            Intrinsics.checkNotNullExpressionValue(r5, "userInfoKS");
            Boolean r14 = r13.online;
            Intrinsics.checkNotNullExpressionValue(r14, "it.online");
            r11.add(new com.yy.hiyo.bbs.base.bean.c0(r5, r14.booleanValue()));
        L13:
            r1 = r4;
            goto L6
        L14:
            com.yy.appbase.common.f<com.yy.hiyo.bbs.base.bean.d0> r15 = this.g;
            if (r15 == null) goto L26;
            String r16 = this.h;
            Intrinsics.checkNotNullExpressionValue(r9, "resPage");
            r15.onSuccess(new com.yy.hiyo.bbs.base.bean.d0(r16, r9, r11));
            return;
        L26:
            return;
        L17:
            com.yy.base.logger.m.d("PostService", "getLikedUsers error, code=" + r8 + ", msg=" + r10, new Object[0]);
            com.yy.appbase.common.f<com.yy.hiyo.bbs.base.bean.d0> r17 = this.g;
            if (r17 == null) goto L28;
            if (r10 != null) goto L21;
            r10 = "";
        L21:
            r17.a(r8, r10);
            return;
        }
    }

    @SourceDebugExtension
    public static final class n extends com.yy.hiyo.proto.callback.k<GetPostInfoRes> {
        final /* synthetic */ g1 g;
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.f h;
        final /* synthetic */ String i;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ GetPostInfoRes a;
            final /* synthetic */ com.yy.hiyo.bbs.base.callback.f b;
            final /* synthetic */ String c;

            public a(GetPostInfoRes r1, com.yy.hiyo.bbs.base.callback.f r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.bbs.base.q r0 = com.yy.hiyo.bbs.base.q.a;
                PostInfo r1 = this.a.info;
                Intrinsics.checkNotNullExpressionValue(r1, "message.info");
                BasePostInfo r2 = r0.g(r1, this.a.list);
                com.yy.base.taskexecutor.u.X(new b(this.b, this.c, r2), 0);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.hiyo.bbs.base.callback.f a;
            final /* synthetic */ String b;
            final /* synthetic */ BasePostInfo c;

            public b(com.yy.hiyo.bbs.base.callback.f r1, String r2, BasePostInfo r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.bbs.base.callback.f r0 = this.a;
                if (r0 == null) goto L6;
                r0.b(this.b, this.c);
                return;
            }
        }

        n(g1 r1, com.yy.hiyo.bbs.base.callback.f r2, String r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super("GetPostInfoReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPostInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.hiyo.bbs.base.callback.f r0 = this.h;
            if (r0 == null) goto L5;
            r0.a(this.i, r4, r5);
        L5:
            this.g.a(false, r5);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPostInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetPostInfoRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.w(r6, r7, r9);
            if (com.yy.hiyo.proto.r.u(r7) == false) goto L6;
            com.yy.hiyo.bbs.base.callback.f r10 = this.h;
            String r0 = this.i;
            com.yy.weight.extensions.a.C2724a r3 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r6, r10, r0), 0, r3.a());
            g1 r8 = this.g;
            boolean r11 = true;
        L5:
            r8.a(r11, r7);
            return;
        L6:
            com.yy.hiyo.bbs.base.callback.f r12 = this.h;
            if (r12 == null) goto L9;
            r12.a(this.i, "", (int) r7);
        L9:
            r8 = this.g;
            r11 = false;
            goto L5
        }
    }

    public static final class o extends com.yy.hiyo.proto.callback.d<GetUserPostInfoRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetUserPostInfoRes> d;
        final /* synthetic */ g1 f;
        final /* synthetic */ long g;

        o(com.yy.appbase.callback.b<GetUserPostInfoRes> r1, g1 r2, long r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            com.yy.base.logger.m.l("PostService", "retryWhenError uid: " + this.g + " code: " + r6 + " reason: " + r5, new Object[0]);
            this.d.W8(r6, r5, new Object[0]);
            this.f.a(false, (long) r6);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("PostService", "retryWhenTimeout uid: " + this.g, new Object[0]);
            this.d.W8(-1, "retryWhenTimeout", new Object[0]);
            this.f.a(false, 99);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetUserPostInfoRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetUserPostInfoRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.l(r5, r6, r8);
            if (com.yy.hiyo.proto.r.u(r6) == false) goto L5;
            this.d.O1(r5, new Object[0]);
            this.f.a(true, r6);
            return;
        L5:
            com.yy.base.logger.m.l("PostService", "onResponse failed code: " + r6 + " uid: " + this.g + " msg: " + r8, new Object[0]);
            this.d.W8((int) r6, r8, new Object[0]);
            this.f.a(false, r6);
        }
    }

    public static final class p extends com.yy.hiyo.proto.callback.k<LikeRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.l g;
        final /* synthetic */ String h;
        final /* synthetic */ PostService i;
        final /* synthetic */ boolean j;
        final /* synthetic */ g1 k;

        p(com.yy.hiyo.bbs.base.callback.l r1, String r2, PostService r3, boolean r4, g1 r5) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
            this.k = r5;
            super("LikeReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((LikeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.hiyo.bbs.base.callback.l r0 = this.g;
            if (r0 == null) goto L5;
            r0.a(this.h, r3, r4);
        L5:
            this.k.a(false, r4);
            PostService.u(this.i, false);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((LikeRes) r1, r2, r4);
        }

        public void x(@NotNull LikeRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.w(r6, r7, r9);
            if (com.yy.hiyo.proto.r.u(r7) == false) goto L8;
            com.yy.hiyo.bbs.base.callback.l r10 = this.g;
            if (r10 == null) goto L7;
            String r2 = this.h;
            Long r3 = r6.nums;
            Intrinsics.checkNotNullExpressionValue(r3, "message.nums");
            r10.c(r2, r3.longValue());
        L7:
            PostService r11 = this.i;
            String r4 = this.h;
            Long r8 = r6.nums;
            Intrinsics.checkNotNullExpressionValue(r8, "message.nums");
            PostService.s(r11, r4, r8.longValue(), this.j);
            this.k.a(true, r7);
        L12:
            PostService.u(this.i, false);
            return;
        L8:
            PostService.q(this.i).a(r7, r6.result.errmsg);
            com.yy.hiyo.bbs.base.callback.l r12 = this.g;
            if (r12 == null) goto L11;
            r12.a(this.h, "", (int) r7);
        L11:
            this.k.a(false, r7);
            goto L12
        }
    }

    @SourceDebugExtension
    public static final class q extends com.yy.hiyo.proto.callback.k<PostRes> {
        final /* synthetic */ boolean g;
        final /* synthetic */ g1 h;
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.p i;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ PostRes a;
            final /* synthetic */ com.yy.hiyo.bbs.base.callback.p b;

            public a(PostRes r1, com.yy.hiyo.bbs.base.callback.p r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.bbs.base.q r1 = com.yy.hiyo.bbs.base.q.a;
                PostInfo r2 = this.a.post;
                Intrinsics.checkNotNullExpressionValue(r2, "message.post");
                BasePostInfo r3 = r1.e(r2);
                if (r3 == null) goto L6;
                String r4 = this.a.jump_url;
                Intrinsics.checkNotNullExpressionValue(r4, "message.jump_url");
                r3.setJumpUrl(r4);
            L6:
                c r5 = new c(r3, this.b);
                if ((r3 instanceof CommentReplyPostInfo) == false) goto L26;
                CommentReplyPostInfo r6 = (CommentReplyPostInfo) r3;
                if (TextUtils.isEmpty(r6.replyNick) == false) goto L26;
                com.yy.appbase.service.c0 r7 = ServiceManagerProxy.d();
                if (r7 == null) goto L16;
                com.yy.appbase.service.g0 r8 = (com.yy.appbase.service.g0) r7.U(com.yy.appbase.service.g0.class);
                if (r8 == null) goto L16;
                UserInfoKS r9 = r8.u3(r6.replyUid);
            L17:
                if (r9 != null) goto L19;
            L21:
                com.yy.base.logger.m.l("PostService", r6.replyUid + " userinfo is null, wait", new Object[0]);
                com.yy.appbase.service.c0 r10 = ServiceManagerProxy.d();
                if (r10 == null) goto L28;
                com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) r10.U(com.yy.appbase.service.g0.class);
                if (r0 == null) goto L29;
                r0.EB(r6.replyUid, new b(r3, r5));
                return;
            L29:
                return;
            L28:
                return;
            L19:
                if (r9.ver <= 0) goto L21;
                r6.replyNick = r9.nick;
            L16:
                r9 = null;
            L26:
                r5.run();
            }
        }

        public static final class b implements com.yy.appbase.service.callback.t {
            final /* synthetic */ BasePostInfo a;
            final /* synthetic */ Runnable b;

            b(BasePostInfo r1, Runnable r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(@Nullable String r1, long r2) {
                this.b.run();
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(@NotNull List<? extends UserInfoKS> r3) {
                Intrinsics.checkNotNullParameter(r3, "userInfo");
                if (r3.size() <= 0) goto L5;
                CommentReplyPostInfo r0 = (CommentReplyPostInfo) this.a;
                r0.replyNick = r3.get(0).nick;
            L5:
                this.b.run();
            }
        }

        @SourceDebugExtension
        static final class c implements Runnable {
            final /* synthetic */ BasePostInfo a;
            final /* synthetic */ com.yy.hiyo.bbs.base.callback.p b;

            @SourceDebugExtension
            public static final class a implements Runnable {
                final /* synthetic */ com.yy.hiyo.bbs.base.callback.p a;
                final /* synthetic */ BasePostInfo b;

                public a(com.yy.hiyo.bbs.base.callback.p r1, BasePostInfo r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    com.yy.hiyo.bbs.base.callback.p r0 = this.a;
                    if (r0 == null) goto L6;
                    r0.b(this.b);
                    return;
                }
            }

            c(BasePostInfo r1, com.yy.hiyo.bbs.base.callback.p r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                BasePostInfo r0 = this.a;
                if (r0 == null) goto L5;
                Long r1 = r0.getCreatorUid();
            L6:
                if (r1 == null) goto L8;
                com.yy.appbase.service.g0 r2 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
                Long r3 = this.a.getCreatorUid();
                Intrinsics.e(r3);
                UserInfoKS r4 = r2.u3(r3.longValue());
                Intrinsics.checkNotNullExpressionValue(r4, "serviceOf<IUserInfoServi…fo(postInfo.creatorUid!!)");
                this.a.setCreatorNick(r4.nick);
                this.a.setCreatorAvatar(r4.avatar);
                this.a.setCreatorBirthday(r4.birthday);
                this.a.setCreatorSex(Integer.valueOf(r4.sex));
            L8:
                com.yy.base.taskexecutor.u.X(new a(this.b, this.a), 0);
                return;
            L5:
                r1 = null;
                goto L6
            }
        }

        q(boolean r1, g1 r2, com.yy.hiyo.bbs.base.callback.p r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super("PostReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.hiyo.bbs.base.callback.p r0 = this.i;
            if (r0 == null) goto L5;
            r0.a(r4, r5);
        L5:
            this.h.a(true, r5);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PostRes) r1, r2, r4);
        }

        public void x(@NotNull PostRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.w(r6, r7, r9);
            if (com.yy.hiyo.proto.r.u(r7) == false) goto L5;
        L8:
            boolean r10 = true;
        L9:
            if (r10 == true) goto L11;
        L13:
            if (r10 == true) goto L15;
        L17:
            com.yy.hiyo.bbs.base.callback.p r11 = this.i;
            if (r11 == null) goto L20;
            r11.a(r6.result.errmsg, (int) r7);
        L20:
            this.h.a(false, r7);
            return;
        L15:
            if (r6.post == null) goto L17;
            com.yy.hiyo.bbs.base.callback.p r12 = this.i;
            com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r6, r12), 0, r0.a());
            this.h.a(true, r7);
            return;
        L11:
            if (this.g == false) goto L13;
            PostPublishUtil.clearUseStickerId();
            goto L13
        L5:
            if (r7 == 1512) goto L8;
            r10 = false;
            goto L9
        }
    }

    public static final class r extends com.yy.hiyo.proto.callback.k<RemoveChannelPostRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.b h;

        r(String r1, com.yy.hiyo.bbs.base.callback.b r2) {
            this.g = r1;
            this.h = r2;
            super("RemoveChannelPostReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RemoveChannelPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.l("PostService", "removeChannelPost onError:" + r5, new Object[0]);
            com.yy.hiyo.bbs.base.callback.b r0 = this.h;
            if (r0 == null) goto L6;
            r0.onFail(r5, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RemoveChannelPostRes) r1, r2, r4);
        }

        public void x(@NotNull RemoveChannelPostRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L7;
            com.yy.base.logger.m.l("PostService", "removeChannelPost success:" + this.g, new Object[0]);
            com.yy.hiyo.bbs.base.callback.b r6 = this.h;
            if (r6 == null) goto L11;
            r6.onSuccess(this.g);
            return;
        L11:
            return;
        L7:
            com.yy.base.logger.m.l("PostService", "removeChannelPost failed:" + r5, new Object[0]);
            com.yy.hiyo.bbs.base.callback.b r8 = this.h;
            if (r8 == null) goto L13;
            r8.onFail((int) r4.result.errcode.longValue(), r4.result.errmsg);
            return;
        }
    }

    public static final class s extends com.yy.hiyo.proto.callback.k<SetChannelPostDigestRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> h;

        s(String r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.g = r1;
            this.h = r2;
            super("Ibbs.SetChannelPostDigestRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetChannelPostDigestRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            String r6 = "removeChannelPostFromDigest onError, postId:" + this.g + ", code:" + r5 + ", reason:" + r4;
            com.yy.base.logger.m.d("PostService", r6, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r1 = this.h;
            if (r1 == null) goto L6;
            r1.W8(r5, r6, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetChannelPostDigestRes) r1, r2, r4);
        }

        public void x(@NotNull SetChannelPostDigestRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L7;
            com.yy.base.logger.m.l("PostService", "removeChannelPostFromDigest success:" + this.g, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r5 = this.h;
            if (r5 == null) goto L11;
            r5.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            String r7 = "removeChannelPostFromDigest code not success, code:" + r4;
            com.yy.base.logger.m.d("PostService", r7, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r8 = this.h;
            if (r8 == null) goto L13;
            r8.W8((int) r4, r7, new Object[0]);
            return;
        }
    }

    public static final class t extends com.yy.hiyo.proto.callback.k<SetChannelPostTopRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.n h;

        t(String r1, com.yy.hiyo.bbs.base.callback.n r2) {
            this.g = r1;
            this.h = r2;
            super("SetChannelPostTopReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetChannelPostTopRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.l("PostService", "removeChannelPostFromTop onError:" + r5, new Object[0]);
            com.yy.hiyo.bbs.base.callback.n r0 = this.h;
            if (r0 == null) goto L6;
            r0.onFail(r5, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetChannelPostTopRes) r1, r2, r4);
        }

        public void x(@NotNull SetChannelPostTopRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L7;
            com.yy.base.logger.m.l("PostService", "removeChannelPostFromTop success:" + this.g, new Object[0]);
            com.yy.hiyo.bbs.base.callback.n r6 = this.h;
            if (r6 == null) goto L11;
            r6.onSuccess();
            return;
        L11:
            return;
        L7:
            com.yy.base.logger.m.l("PostService", "removeChannelPostFromTop failed:" + r5, new Object[0]);
            com.yy.hiyo.bbs.base.callback.n r8 = this.h;
            if (r8 == null) goto L13;
            r8.onFail((int) r4.result.errcode.longValue(), r4.result.errmsg);
            return;
        }
    }

    public static final class u extends com.yy.hiyo.proto.callback.k<RemovePostTagRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<String> h;

        u(String r1, com.yy.appbase.callback.b<String> r2) {
            this.g = r1;
            this.h = r2;
            super("RemovePostTagReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RemovePostTagRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.base.logger.m.l("PostService", "removePostTag onError:" + r6, new Object[0]);
            com.yy.appbase.callback.b<String> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RemovePostTagRes) r1, r2, r4);
        }

        public void x(@NotNull RemovePostTagRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L7;
            com.yy.base.logger.m.l("PostService", "removePostTag success:" + this.g, new Object[0]);
            com.yy.appbase.callback.b<String> r6 = this.h;
            if (r6 == null) goto L11;
            r6.O1(r4.new_tag_id, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.base.logger.m.l("PostService", "removePostTag failed:" + r5, new Object[0]);
            com.yy.appbase.callback.b<String> r8 = this.h;
            if (r8 == null) goto L13;
            r8.W8((int) r4.result.errcode.longValue(), r4.result.errmsg, new Object[0]);
            return;
        }
    }

    public static final class v implements com.yy.hiyo.bbs.base.callback.p {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.r a;
        final /* synthetic */ com.yy.hiyo.bbs.base.bean.p0 b;
        final /* synthetic */ PostService c;

        v(com.yy.hiyo.bbs.base.callback.r r1, com.yy.hiyo.bbs.base.bean.p0 r2, PostService r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void a(@Nullable String r3, int r4) {
            com.yy.hiyo.bbs.base.callback.r r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(this.b, r3, r4);
        L6:
            if (r4 != ECode.E_CODE_UNABLE_COMMENT.getValue()) goto L9;
            PostService.i(this.c).x(com.yy.appbase.ui.dialog.l.c().p(x0.k(R.string.reply_unable_comment)).j());
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void b(@Nullable BasePostInfo r3) {
            com.yy.hiyo.bbs.base.callback.r r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b, r3);
            return;
        }
    }

    public static final class w implements com.yy.hiyo.report.base.c {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.s a;

        public static final class a extends com.google.gson.reflect.a<BaseResponseBean<ReportData>> {
            a() {
            }
        }

        w(com.yy.hiyo.bbs.base.callback.s r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(com.yy.hiyo.bbs.base.callback.s r0, BaseResponseBean r1) {
            n(r0, r1);
        }

        public static /* synthetic */ void c(com.yy.hiyo.bbs.base.callback.s r0) {
            l(r0);
        }

        public static /* synthetic */ void d(com.yy.hiyo.bbs.base.callback.s r0, int r1) {
            i(r0, r1);
        }

        public static /* synthetic */ void e(String r0, com.yy.hiyo.bbs.base.callback.s r1) {
            k(r0, r1);
        }

        public static /* synthetic */ void f(com.yy.hiyo.bbs.base.callback.s r0) {
            m(r0);
        }

        public static /* synthetic */ void g(com.yy.hiyo.bbs.base.callback.s r0) {
            j(r0);
        }

        public static /* synthetic */ void h(com.yy.hiyo.bbs.base.callback.s r0) {
            o(r0);
        }

        private static final void i(com.yy.hiyo.bbs.base.callback.s r1, int r2) {
            if (r1 == null) goto L5;
            r1.onFail(r2, "");
            return;
        }

        private static final void j(com.yy.hiyo.bbs.base.callback.s r2) {
            if (r2 == null) goto L5;
            r2.onFail(-1, "");
            return;
        }

        private static final void k(String r6, final com.yy.hiyo.bbs.base.callback.s r7) {
            Intrinsics.checkNotNullParameter(r6, "$response");
            final BaseResponseBean r8 = (BaseResponseBean) com.yy.base.utils.json.a.l(r6, new a().getType());     // Catch: Exception -> L12
            if (r8 != null) goto L8;
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.t(r7));     // Catch: Exception -> L12
            com.yy.base.logger.m.l("PostService", "send report parseData null", new Object[0]);     // Catch: Exception -> L12
            return;
        L8:
            if (r8.isSuccess() == false) goto L10;
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.u(r7));     // Catch: Exception -> L12
            return;
        L10:
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.v(r7, r8));     // Catch: Exception -> L12
            com.yy.base.logger.m.l("PostService", "send report error，code:%s, message:%s", new Object[]{Integer.valueOf(r8.code), r8.message});     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            com.yy.base.logger.m.l("PostService", "parse json error:%s", new Object[]{e.toString()});
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.w(r7));
        }

        private static final void l(com.yy.hiyo.bbs.base.callback.s r2) {
            if (r2 == null) goto L5;
            r2.onFail(-1, "");
            return;
        }

        private static final void m(com.yy.hiyo.bbs.base.callback.s r0) {
            if (r0 == null) goto L5;
            r0.onSuccess();
            return;
        }

        private static final void n(com.yy.hiyo.bbs.base.callback.s r1, BaseResponseBean r2) {
            if (r1 == null) goto L5;
            r1.onFail(r2.code, r2.message);
            return;
        }

        private static final void o(com.yy.hiyo.bbs.base.callback.s r2) {
            if (r2 == null) goto L5;
            r2.onFail(-1, "");
            return;
        }

        @Override // com.yy.hiyo.report.base.c
        public void a(final int r3, @NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            com.yy.base.logger.m.l("PostService", "reportPost fail code: " + r3, new Object[0]);
            final com.yy.hiyo.bbs.base.callback.s r5 = this.a;
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.s(r5, r3));
        }

        @Override // com.yy.hiyo.report.base.c
        public void onSuccess(@NotNull final String r5) {
            Intrinsics.checkNotNullParameter(r5, "response");
            boolean r1 = false;
            com.yy.base.logger.m.l("PostService", "reportPost success response: " + r5, new Object[0]);
            if (r5.length() != 0) goto L5;
            r1 = true;
        L5:
            if (r1 == false) goto L8;
            final com.yy.hiyo.bbs.base.callback.s r6 = this.a;
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.q(r6));
            return;
        L8:
            final com.yy.hiyo.bbs.base.callback.s r0 = this.a;
            com.yy.base.taskexecutor.u.q(new com.yy.hiyo.bbs.service.r(r5, r0));
        }
    }

    public static final class x extends com.yy.hiyo.proto.callback.k<ReadChannelPostsRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;

        x(com.yy.appbase.callback.b<Boolean> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReadChannelPostsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<Boolean> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReadChannelPostsRes) r1, r2, r4);
        }

        public void x(@NotNull ReadChannelPostsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r4 = this.g;
            if (r4 == null) goto L11;
            r4.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r6 = this.g;
            if (r6 == null) goto L13;
            r6.W8((int) r3, r5, new Object[0]);
            return;
        }
    }

    public static final class y extends com.yy.hiyo.proto.callback.k<ReportEventRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;

        y(com.yy.appbase.callback.b<Boolean> r1) {
            this.g = r1;
            super("ReportEventReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportEventRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.base.logger.m.d("PostService", "ReportEventReq onError code: " + r6, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r0 = this.g;
            if (r0 == null) goto L8;
            if (r5 != null) goto L6;
            r5 = "";
        L6:
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportEventRes) r1, r2, r4);
        }

        public void x(@NotNull ReportEventRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            com.yy.base.logger.m.l("PostService", "ReportEventReq onResponse code: " + r4, new Object[0]);
            boolean r5 = com.yy.hiyo.proto.r.u(r4);
            com.yy.appbase.callback.b<Boolean> r7 = this.g;
            if (r7 == null) goto L6;
            r7.O1(Boolean.valueOf(r5), new Object[0]);
            return;
        }
    }

    public static final class z implements com.yy.hiyo.report.base.c {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.s a;

        public static final class a extends com.google.gson.reflect.a<BaseResponseBean<ReportData>> {
            a() {
            }
        }

        z(com.yy.hiyo.bbs.base.callback.s r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(String r0, com.yy.hiyo.bbs.base.callback.s r1) {
            k(r0, r1);
        }

        public static /* synthetic */ void c(com.yy.hiyo.bbs.base.callback.s r0, BaseResponseBean r1) {
            n(r0, r1);
        }

        public static /* synthetic */ void d(com.yy.hiyo.bbs.base.callback.s r0) {
            j(r0);
        }

        public static /* synthetic */ void e(com.yy.hiyo.bbs.base.callback.s r0, int r1) {
            i(r0, r1);
        }

        public static /* synthetic */ void f(com.yy.hiyo.bbs.base.callback.s r0) {
            l(r0);
        }

        public static /* synthetic */ void g(com.yy.hiyo.bbs.base.callback.s r0) {
            m(r0);
        }

        public static /* synthetic */ void h(com.yy.hiyo.bbs.base.callback.s r0) {
            o(r0);
        }

        private static final void i(com.yy.hiyo.bbs.base.callback.s r1, int r2) {
            if (r1 == null) goto L5;
            r1.onFail(r2, "");
            return;
        }

        private static final void j(com.yy.hiyo.bbs.base.callback.s r2) {
            if (r2 == null) goto L5;
            r2.onFail(-1, "");
            return;
        }

        private static final void k(String r3, final com.yy.hiyo.bbs.base.callback.s r4) {
            Intrinsics.checkNotNullParameter(r3, "$response");
            final BaseResponseBean r5 = (BaseResponseBean) com.yy.base.utils.json.a.l(r3, new a().getType());
            if (r5 != null) goto L7;
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.b0(r4));
            com.yy.base.logger.m.l("PostService", "send report parseData null", new Object[0]);
            return;
        L7:
            if (r5.isSuccess() == false) goto L9;
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.c0(r4));
            return;
        L9:
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.d0(r4, r5));
            com.yy.base.logger.m.l("PostService", "send report error，code:%s, message:%s", new Object[]{Integer.valueOf(r5.code), r5.message});
        }

        private static final void l(com.yy.hiyo.bbs.base.callback.s r2) {
            if (r2 == null) goto L5;
            r2.onFail(-1, "");
            return;
        }

        private static final void m(com.yy.hiyo.bbs.base.callback.s r0) {
            if (r0 == null) goto L5;
            r0.onSuccess();
            return;
        }

        private static final void n(com.yy.hiyo.bbs.base.callback.s r1, BaseResponseBean r2) {
            if (r1 == null) goto L5;
            r1.onFail(r2.code, r2.message);
            return;
        }

        private static final void o(com.yy.hiyo.bbs.base.callback.s r2) {
            if (r2 == null) goto L5;
            r2.onFail(-1, "");
            return;
        }

        @Override // com.yy.hiyo.report.base.c
        public void a(final int r3, @NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            com.yy.base.logger.m.l("PostService", "reportPost fail code: " + r3, new Object[0]);
            final com.yy.hiyo.bbs.base.callback.s r5 = this.a;
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.x(r5, r3));
        }

        @Override // com.yy.hiyo.report.base.c
        public void onSuccess(@NotNull final String r6) {
            Intrinsics.checkNotNullParameter(r6, "response");
            com.yy.base.logger.m.l("PostService", "reportPost success response: " + r6, new Object[0]);
            if (r6.length() != 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L14;
            final com.yy.hiyo.bbs.base.callback.s r7 = this.a;
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.y(r7));
            return;
        L14:
            final com.yy.hiyo.bbs.base.callback.s r1 = this.a;     // Catch: Exception -> L11
            com.yy.base.taskexecutor.u.q(new com.yy.hiyo.bbs.service.z(r6, r1));     // Catch: Exception -> L11
            return;
        L11:
            e = move-exception;
            com.yy.base.logger.m.l("PostService", "parse json error:%s", new Object[]{e.toString()});
            final com.yy.hiyo.bbs.base.callback.s r8 = this.a;
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.service.a0(r8));
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    static {
        m = new a(null);
    }

    public PostService(@NotNull com.yy.framework.core.m r4) {
        Intrinsics.checkNotNullParameter(r4, "env");
        this.a = r4;
        this.d = new com.yy.appbase.safelivedata.a();
        this.f = kotlin.k.b(PostService$mPostWrapperHandler$2.INSTANCE);
        this.g = kotlin.k.b(PostService$activityModel$2.INSTANCE);
        this.h = kotlin.k.b(new PostService$mDialogLinkManager$2(this));
        this.i = kotlin.k.b(new PostService$postServiceFailHandler$2(this));
        this.j = kotlin.k.b(PostService$rpcService$2.INSTANCE);
        this.k = new com.yy.appbase.safelivedata.a();
        if (com.yy.base.g.o == false) goto L6;
        com.yy.weight.extensions.a.C2724a r5 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new g0(this), 0, r5.a());
        return;
    }

    private final j0 A() {
        return (j0) this.f.getValue();
    }

    private final String C() {
        return "key_operation_post_permission" + com.yy.appbase.account.b.n();
    }

    private final String D() {
        return "key_send_post_permission" + com.yy.appbase.account.b.n();
    }

    private final com.yy.hiyo.bbs.service.e0 E() {
        return (com.yy.hiyo.bbs.service.e0) this.i.getValue();
    }

    private final net.ihago.bbs.srv.mgr.a H() {
        return (net.ihago.bbs.srv.mgr.a) this.j.getValue();
    }

    private final Post J(com.yy.hiyo.bbs.base.bean.o0 r8) {
        Post.Builder r0 = new Post.Builder().lng(Float.valueOf(r8.h())).lat(Float.valueOf(r8.g())).namespace(CommonExtensionsKt.A(r8.a())).location(r8.i()).visibility(Integer.valueOf(r8.k())).source(Integer.valueOf(r8.n())).produce_mode(Integer.valueOf(r8.j())).channel_share_cid(r8.m());
        com.yy.base.logger.m.l("PostService", "obtainPost produce_mode:" + r8.j(), new Object[0]);
        ArrayList<TagBean> r1 = r8.o();
        if (r1 == null) goto L8;
        Iterator<T> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        TagBean r3 = (TagBean) r2.next();
        r0.tags(Collections.singletonList(new Tag.Builder().tid(r3.getMId()).text(r3.getMText()).aid(r3.getMAid()).jump_url(r3.getMJumpUrl()).build()));
    L8:
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r4 = r8.e();
        Object[] r5 = null;
        if (r4 == null) goto L13;
        ArrayList<PostImage> r6 = r4.a();
        if (r6 == null) goto L13;
        Boolean r7 = Boolean.valueOf(!r6.isEmpty());
    L15:
        if (com.yy.appbase.extension.a.a(r7) == false) goto L38;
        StringBuilder r9 = new StringBuilder();
        r9.append("obtainPost photo size:");
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r10 = r8.e();
        if (r10 == null) goto L23;
        ArrayList<PostImage> r11 = r10.a();
        if (r11 == null) goto L23;
        PostImage r12 = (PostImage) kotlin.collections.r.h0(r11);
        if (r12 == null) goto L23;
        Integer r13 = r12.getMWidth();
    L24:
        r9.append(r13);
        r9.append(", ");
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r14 = r8.e();
        if (r14 == null) goto L31;
        ArrayList<PostImage> r15 = r14.a();
        if (r15 == null) goto L31;
        PostImage r16 = (PostImage) kotlin.collections.r.h0(r15);
        if (r16 == null) goto L31;
        Integer r17 = r16.getMHeight();
    L32:
        r9.append(r17);
        com.yy.base.logger.m.l("PostService", r9.toString(), new Object[0]);
        PostSection.Builder r18 = new PostSection.Builder().type(Integer.valueOf(PostSecType.POST_SEC_TYPE_IMAGES.getValue()));
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r19 = r8.e();
        if (r19 == null) goto L37;
        ArrayList<PostImage> r20 = r19.a();
        if (r20 == null) goto L37;
        r5 = r20.toArray();
    L37:
        r0.sections.add(r18.content(com.yy.base.utils.json.a.o(r5)).build());
    L31:
        r17 = null;
    L23:
        r13 = null;
    L38:
        VideoSectionInfo r21 = r8.q();
        if (r21 == null) goto L41;
        r0.sections.add(new PostSection.Builder().type(Integer.valueOf(PostSecType.POST_SEC_TYPE_VEDIO.getValue())).content(com.yy.base.utils.json.a.o(r21)).build());
    L41:
        KtvSectionInfo r22 = r8.f();
        if (r22 == null) goto L44;
        r0.sections.add(new PostSection.Builder().type(Integer.valueOf(PostSecType.POST_SEC_TYPE_SHARE.getValue())).content(com.yy.base.utils.json.a.o(r22)).build());
    L44:
        TextSectionInfo r23 = r8.p();
        if (r23 == null) goto L47;
        r0.sections.add(new PostSection.Builder().type(Integer.valueOf(PostSecType.POST_SEC_TYPE_TEXT.getValue())).content(com.yy.base.utils.json.a.o(r23)).build());
    L47:
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r24 = r8.b();
        if (r24 == null) goto L50;
        r0.sections.add(new PostSection.Builder().type(Integer.valueOf(PostSecType.POST_SEC_TYPE_BANNER.getValue())).content(com.yy.base.utils.json.a.o(r24)).build());
    L50:
        com.yy.hiyo.bbs.base.bean.sectioninfo.d r25 = r8.d();
        if (r25 == null) goto L53;
        r0.sections.add(new PostSection.Builder().type(Integer.valueOf(PostSecType.POST_SEC_FAMILY_PARTY.getValue())).content(com.yy.base.utils.json.a.o(r25)).build());
    L53:
        Post r26 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r26, "postBuilder.build()");
        return r26;
    L13:
        r7 = null;
        goto L15
    }

    private final Post K(com.yy.hiyo.bbs.base.bean.p0 r5) {
        Post.Builder r0 = new Post.Builder().root_id(r5.e()).parent_id(r5.c());
        if (r5.h() == null) goto L5;
        r0.sections(Collections.singletonList(new PostSection.Builder().type(Integer.valueOf(PostSecType.POST_SEC_TYPE_TEXT.getValue())).content(com.yy.base.utils.json.a.o(r5.h())).build()));
    L5:
        r0.reply_at_userinfo(new UserInfo.Builder().uid(Long.valueOf(r5.g())).nick(r5.f()).build());
        Post r6 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r6, "postBuilder.build()");
        return r6;
    }

    private final void N(String r2, long r3, boolean r5) {
        com.yy.hiyo.bbs.bussiness.common.a0 r0 = new com.yy.hiyo.bbs.bussiness.common.a0(r2, r5, r3);
        com.yy.base.event.fw.b.l(this, FWEventActionKey.FWAction_On_Bbs_Like_Changed, new Object[]{r0});
    }

    private final void O() {
        mc(new com.yy.hiyo.bbs.service.o(), true);
    }

    private static final void R(com.yy.hiyo.bbs.base.bean.b r1) {
        if (r1 == null) goto L4;
        int r2 = r1.k();
    L5:
        d1.w("key_bbs_txt_post_limit", r2);
        return;
    L4:
        r2 = 80;
        goto L5
    }

    private final void S(PostReq r4, com.yy.hiyo.bbs.base.callback.p r5, boolean r6) {
        g1 r0 = com.yy.hiyo.bbs.b.a.a("PostService", "bbs/post");
        com.yy.hiyo.proto.r.o().M(r4, new q(r6, r0, r5));
    }

    static /* synthetic */ void T(PostService r0, PostReq r1, com.yy.hiyo.bbs.base.callback.p r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        r0.S(r1, r2, r3);
    }

    private static final void W(ReportParamBean r2, com.yy.hiyo.bbs.base.callback.s r3) {
        Intrinsics.checkNotNullParameter(r2, "$bean");
        String r4 = com.yy.base.utils.json.a.o(r2);
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.report.base.d r1 = (com.yy.hiyo.report.base.d) r0.U(com.yy.hiyo.report.base.d.class);
        if (r1 == null) goto L9;
        r1.hO(r4, new w(r3));
        return;
    L9:
        return;
    }

    private static final void X(ReportParamBean r2, com.yy.hiyo.bbs.base.callback.s r3) {
        Intrinsics.checkNotNullParameter(r2, "$bean");
        String r4 = com.yy.base.utils.json.a.o(r2);
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.report.base.d r1 = (com.yy.hiyo.report.base.d) r0.U(com.yy.hiyo.report.base.d.class);
        if (r1 == null) goto L9;
        r1.hO(r4.toString(), new z(r3));
        return;
    L9:
        return;
    }

    private final DiscoverPageType Y(int r2) {
        if (r2 == 1) goto L12;
        if (r2 == 2) goto L15;
        if (r2 == 3) goto L14;
        return null;
    L14:
        return DiscoverPageType.PEOPLE;
    L15:
        return DiscoverPageType.SQUARE;
    L12:
        return DiscoverPageType.FOLLOW;
    }

    public static /* synthetic */ void b(ReportParamBean r0, com.yy.hiyo.bbs.base.callback.s r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void c(com.yy.hiyo.bbs.base.bean.b r0) {
        R(r0);
    }

    public static /* synthetic */ void d(ReportParamBean r0, com.yy.hiyo.bbs.base.callback.s r1) {
        W(r0, r1);
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a e(PostService r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a f(PostService r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.framework.core.m h(PostService r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h i(PostService r0) {
        return r0.z();
    }

    public static final /* synthetic */ boolean l(PostService r0) {
        return r0.c;
    }

    public static final /* synthetic */ String n(PostService r0) {
        return r0.C();
    }

    public static final /* synthetic */ String p(PostService r0) {
        return r0.D();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.service.e0 q(PostService r0) {
        return r0.E();
    }

    public static final /* synthetic */ void s(PostService r0, String r1, long r2, boolean r4) {
        r0.N(r1, r2, r4);
    }

    public static final /* synthetic */ void t(PostService r0) {
        r0.O();
    }

    public static final /* synthetic */ void u(PostService r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void v(PostService r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void x(PostService r0, Integer r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ DiscoverPageType y(PostService r0, int r1) {
        return r0.Y(r1);
    }

    private final com.yy.framework.core.ui.dialog.frame.h z() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.h.getValue();
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public boolean CB() {
        boolean r0 = this.c;
        if (r0 == true) goto L5;
        return r0;
    L5:
        return d1.g(C(), false);
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void Fj(@NotNull String r3, @Nullable com.yy.hiyo.bbs.base.bean.m0 r4, @Nullable com.yy.hiyo.bbs.base.callback.b r5) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        DeleteReq.Builder r0 = new DeleteReq.Builder().post_id(r3);
        if (r4 == null) goto L8;
        String r1 = r4.e();
        if (r1 != null) goto L7;
        r1 = "";
    L7:
        r0.token = r1;
        r0.post_pg_source = b1.a.d(r4.a());
    L8:
        com.yy.hiyo.proto.r.o().M(r0.build(), new f(r5, r3));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void HB(long r10, @Nullable PostInfo r12, @NotNull Page r13, @NotNull com.yy.appbase.callback.b<GetUserPostInfoRes> r14) {
        Intrinsics.checkNotNullParameter(r13, "page");
        Intrinsics.checkNotNullParameter(r14, "callback");
        in(r10, r12, r13, 0, r14);
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void IH(long r2, @Nullable com.yy.appbase.callback.b<PostInfo> r4) {
        GetIMNewPostReq r3 = new GetIMNewPostReq.Builder().uid(Long.valueOf(r2)).build();
        com.yy.hiyo.proto.r.o().M(r3, new h(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void Ie(@NotNull String r3, @Nullable com.yy.hiyo.bbs.base.callback.n r4) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        SetBottomPostReq r5 = new SetBottomPostReq.Builder().post_id(r3).build();
        com.yy.hiyo.proto.r.o().M(r5, new a0(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void JN(@Nullable final com.yy.hiyo.bbs.base.callback.e r5) {
        GetPermissionStatusReq r0 = new GetPermissionStatusReq.Builder().build();
        com.yy.base.logger.m.l("PostService", "getPermissionStatus", new Object[0]);
        net.ihago.bbs.srv.mgr.a r1 = H();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.e(r0).a().a(new PostService$getPermissionStatus$1(r5, this)).a(new PostService$getPermissionStatus$2(r5, this));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void M8(@NotNull String r3, @Nullable com.yy.hiyo.bbs.base.callback.n r4) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        SetBottomPostReq r5 = new SetBottomPostReq.Builder().post_id(r3).bottom_type(1).build();
        com.yy.hiyo.proto.r.o().M(r5, new c0(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void Ma(int r5, @Nullable String r6, @Nullable Long r7, @Nullable String r8, @Nullable String r9, @Nullable final com.yy.hiyo.bbs.base.callback.s r10) {
        com.yy.base.logger.m.l("PostService", "reportPost postId: " + r6 + ", type: " + r5, new Object[0]);
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        final ReportParamBean r1 = new ReportParamBean();
        r1.type = r5;
        r1.reportUserName = r0.nick;
        if (r7 == null) goto L5;
        long r2 = r7.longValue();
    L6:
        r1.reportedUid = r2;
        r1.reportedUserName = r8;
        r1.reportedAvatarUrl = r9;
        r1.postId = r6;
        r1.ip = com.yy.base.utils.network.g.u();
        r1.mac = com.yy.base.utils.network.g.w(com.yy.base.g.b);
        r1.makeSign();
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.bbs.service.n(r1, r10));
        return;
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void Mv(@NotNull String r3, @NotNull String r4, @Nullable com.yy.hiyo.bbs.base.callback.n r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "postId");
        SetChannelPostTopReq r6 = new SetChannelPostTopReq.Builder().cid(r3).post_id(r4).is_set(Boolean.TRUE).build();
        com.yy.hiyo.proto.r.o().M(r6, new b0(r4, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void OA(@NotNull Page r2, @NotNull String r3, @Nullable com.yy.hiyo.bbs.base.callback.o r4) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "cid");
        GetChannelPostsReq r5 = new GetChannelPostsReq.Builder().cid(r3).page(r2).build();
        com.yy.hiyo.proto.r.o().M(r5, new k(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void OK(@NotNull String r3, @Nullable com.yy.hiyo.bbs.base.callback.n r4) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        SetTopPostReq r5 = new SetTopPostReq.Builder().post_id(r3).build();
        com.yy.hiyo.proto.r.o().M(r5, new f0(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void Oy(@NotNull String r3, @NotNull String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "postId");
        SetChannelPostDigestReq r6 = new SetChannelPostDigestReq.Builder().cid(r3).post_id(r4).is_set(Boolean.FALSE).build();
        com.yy.hiyo.proto.r.o().M(r6, new s(r4, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void Ru(int r3, @Nullable com.yy.hiyo.bbs.base.callback.c r4) {
        GetHotTagsReq r5 = new GetHotTagsReq.Builder().post_pg_ab(Integer.valueOf(r3)).build();
        com.yy.hiyo.proto.r.o().M(r5, new b(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void Sg(int r3) {
        ClickPushReq r0 = new ClickPushReq(Integer.valueOf(r3));
        com.yy.hiyo.proto.r.o().H(r0, new e());
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void TJ(@Nullable String r6, @Nullable Long r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable final com.yy.hiyo.bbs.base.callback.s r11) {
        com.yy.base.logger.m.l("PostService", "reportPost postId: " + r6 + ", type: $45", new Object[0]);
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        final ReportParamBean r2 = new ReportParamBean();
        r2.type = 45;
        r2.reportUserName = r0.nick;
        if (r7 == null) goto L5;
        long r3 = r7.longValue();
    L6:
        r2.reportedUid = r3;
        r2.reportedUserName = r8;
        r2.reportedAvatarUrl = r9;
        r2.postId = r6;
        r2.ip = com.yy.base.utils.network.g.u();
        r2.mac = com.yy.base.utils.network.g.w(com.yy.base.g.b);
        r2.reportVideos = kotlin.collections.r.r(new String[]{r10});
        r2.makeSign();
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.bbs.service.p(r2, r11));
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void Ty(@NotNull com.yy.hiyo.bbs.base.bean.p0 r9, @Nullable com.yy.hiyo.bbs.base.callback.r r10) {
        Intrinsics.checkNotNullParameter(r9, "replyData");
        Post r0 = K(r9);
        PostReq.Builder r1 = new PostReq.Builder().post(r0);
        com.yy.hiyo.bbs.base.bean.m0 r2 = r9.b();
        if (r2 == null) goto L9;
        String r3 = r2.e();
        if (r3 != null) goto L7;
        r3 = "";
    L7:
        r1.token = r3;
        r1.post_pg_source = b1.a.d(r2.a());
    L9:
        if (TextUtils.isEmpty(r9.a()) == true) goto L11;
        r1.comment_id(r9.a());
    L11:
        PostReq r4 = r1.build();
        Intrinsics.checkNotNullExpressionValue(r4, HiAnalyticsConstant.Direction.REQUEST);
        T(this, r4, new v(r10, r9, this), false, 4, null);
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void Vp(@NotNull final Function1<? super com.yy.hiyo.bbs.base.bean.postinfo.a, Unit> r11) {
        Intrinsics.checkNotNullParameter(r11, "callback");
        com.yy.base.logger.m.l("PostService", "fetchHomeHotPost", new Object[0]);
        ListHomePagePostReq r2 = new ListHomePagePostReq.Builder().build();
        com.yy.hiyo.proto.r r0 = com.yy.hiyo.proto.r.o();
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance()");
        com.yy.hiyo.mvp.base.k r1 = com.yy.hiyo.mvp.base.u.b(r0, null, 1, null);
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        com.yy.hiyo.mvp.base.k.a.a(r1, r2, null, PostService$fetchNewHomeHotPost$1.INSTANCE, null, new PostService$fetchNewHomeHotPost$2(r11), null, 42, null);
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    @NotNull
    public LiveData<com.yy.hiyo.bbs.base.bean.n0> Yr() {
        if (this.k.f() != null) goto L5;
    L6:
        JN(null);
    L8:
        return this.k;
    L5:
        if (Intrinsics.c(this.k.f(), com.yy.hiyo.bbs.base.bean.n0.f.a()) == false) goto L8;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public int aA() {
        Integer r0 = this.b;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        return r0.intValue();
    L5:
        return d1.l(D(), 1);
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void aF(long r2, @Nullable com.yy.appbase.callback.b<Boolean> r4) {
        ReportEventReq r3 = new ReportEventReq.Builder().event(Long.valueOf(r2)).build();
        com.yy.hiyo.proto.r.o().M(r3, new y(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void aM(@NotNull String r3, int r4, @NotNull com.yy.hiyo.proto.r.d r5, @Nullable com.yy.hiyo.bbs.base.callback.t r6) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        Intrinsics.checkNotNullParameter(r5, "page");
        ViewReplyReq r7 = new ViewReplyReq.Builder().post_id(r3).post_type(Integer.valueOf(r4)).page(com.yy.hiyo.proto.r.z(r5)).build();
        g1 r8 = com.yy.hiyo.bbs.b.a.a("PostService", "bbs/viewReply");
        com.yy.hiyo.proto.r.o().H(r7, new h0(r8, r6, r3));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    @NotNull
    public com.yy.hiyo.bbs.base.l hF(@NotNull YYPlaceHolderView r2, int r3, int r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "placeViewHolder");
        com.yy.hiyo.bbs.service.m r0 = new com.yy.hiyo.bbs.service.m();
        r0.b(r2, r3, r4, r5);
        return r0;
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void hu(@NotNull String r3, @Nullable com.yy.hiyo.bbs.base.callback.n r4) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        SetTopPostReq r5 = new SetTopPostReq.Builder().post_id(r3).top_type(1).build();
        com.yy.hiyo.proto.r.o().M(r5, new d0(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void hz(@NotNull String r7, @Nullable com.yy.hiyo.bbs.base.callback.f r8) {
        Intrinsics.checkNotNullParameter(r7, "postId");
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        com.yy.location.e r1 = com.yy.location.d.f(false);
        GetPostInfoReq.Builder r2 = new GetPostInfoReq.Builder().post_id(r7);
        float r3 = 0.0f;
        if (r1 == null) goto L5;
        float r4 = (float) r1.e();
    L6:
        GetPostInfoReq.Builder r5 = r2.lat(Float.valueOf(r4));
        if (r1 == null) goto L9;
        r3 = (float) r1.f();
    L9:
        GetPostInfoReq r6 = r5.lng(Float.valueOf(r3)).need_tag_albums(Boolean.TRUE).bbs_show_tag(3).my_gender(Integer.valueOf(r0.sex)).my_age(Integer.valueOf(com.yy.appbase.util.a.a(r0.birthday))).build();
        g1 r9 = com.yy.hiyo.bbs.b.a.a("PostService", "bbs/getPostInfo");
        com.yy.hiyo.proto.r.o().H(r6, new n(r9, r8, r7));
        return;
    L5:
        r4 = 0.0f;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void in(long r4, @Nullable PostInfo r6, @NotNull Page r7, long r8, @NotNull com.yy.appbase.callback.b<GetUserPostInfoRes> r10) {
        Intrinsics.checkNotNullParameter(r7, "page");
        Intrinsics.checkNotNullParameter(r10, "callback");
        com.yy.location.e r0 = com.yy.location.d.f(false);
        GetUserPostInfoReq.Builder r9 = new GetUserPostInfoReq.Builder().uid(Long.valueOf(r4)).page(r7).type(Long.valueOf(r8));
        float r11 = 0.0f;
        if (r0 == null) goto L5;
        float r12 = (float) r0.e();
    L6:
        GetUserPostInfoReq.Builder r13 = r9.lat(Float.valueOf(r12));
        if (r0 == null) goto L9;
        r11 = (float) r0.f();
    L9:
        GetUserPostInfoReq.Builder r14 = r13.lng(Float.valueOf(r11));
        if (r6 == null) goto L12;
        r14.selector = r6;
    L12:
        g1 r15 = com.yy.hiyo.bbs.b.a.a("PostService", "bbs/getUserPostInfo");
        com.yy.hiyo.proto.r.o().M(r14.build(), new o(r10, r15, r4));
        return;
    L5:
        r12 = 0.0f;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void jO(@NotNull com.yy.hiyo.bbs.base.bean.o0 r4, @Nullable com.yy.hiyo.bbs.base.callback.p r5) {
        Intrinsics.checkNotNullParameter(r4, "postPublishData");
        int r0 = PostPublishUtil.getUseStickerId();
        PostReq.Builder r6 = new PostReq.Builder().post(J(r4)).sync_cids(r4.c()).source_type(Integer.valueOf(r4.n()));
        if (r0 != (-1)) goto L5;
        String r1 = "";
    L6:
        PostReq r7 = r6.special_sticker_id(r1).build();
        Intrinsics.checkNotNullExpressionValue(r7, HiAnalyticsConstant.Direction.REQUEST);
        S(r7, r5, true);
        return;
    L5:
        r1 = String.valueOf(r0);
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void kB(@NotNull String r3, @NotNull String r4, @Nullable com.yy.hiyo.bbs.base.callback.n r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "postId");
        SetChannelPostTopReq r6 = new SetChannelPostTopReq.Builder().cid(r3).post_id(r4).is_set(Boolean.FALSE).build();
        com.yy.hiyo.proto.r.o().M(r6, new t(r4, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void kJ(@NotNull String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        SetDigestPostReq r0 = new SetDigestPostReq.Builder().post_id(r4).build();
        com.yy.hiyo.proto.r.o().M(r0, new d(r4, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void lN(@NotNull String r2, @NotNull String r3, @Nullable com.yy.appbase.callback.b<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "firstPostId");
        ReadChannelPostsReq r5 = new ReadChannelPostsReq.Builder().cid(r2).post_id(r3).build();
        com.yy.hiyo.proto.r.o().M(r5, new x(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void lt(@NotNull String r3, @NotNull String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "postId");
        SetChannelPostDigestReq r6 = new SetChannelPostDigestReq.Builder().cid(r3).post_id(r4).is_set(Boolean.TRUE).build();
        com.yy.hiyo.proto.r.o().M(r6, new c(r4, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void lu(@NotNull com.yy.hiyo.bbs.base.bean.k0 r2, @Nullable com.yy.hiyo.bbs.base.callback.p r3, @Nullable com.yy.hiyo.bbs.base.callback.k r4) {
        Intrinsics.checkNotNullParameter(r2, "postParam");
        A().m(r2, r3, r4);
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void mb(@NotNull String r2, @NotNull String r3, boolean r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r2, "postId");
        Intrinsics.checkNotNullParameter(r3, "tagId");
        SetTagPostDigestReq r6 = new SetTagPostDigestReq.Builder().post_id(r2).tag_id(r3).is_set(Boolean.valueOf(r4)).build();
        com.yy.hiyo.proto.r.o().M(r6, new e0(r2, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void mc(@Nullable final com.yy.base.callback.a<com.yy.hiyo.bbs.base.bean.b> r4, final boolean r5) {
        if (this.d.f() == null) goto L7;
        if (r5 == false) goto L7;
        if (r4 == null) goto L9;
        r4.onResponse(this.d.f());
        return;
    L9:
        return;
    L7:
        GetConfigReq r0 = new GetConfigReq.Builder().build();
        net.ihago.bbs.srv.mgr.a r1 = H();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.c(r0).a().a(new PostService$getBBSConfig$1(this, r5, r4)).a(new PostService$getBBSConfig$2(this, r4));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.a != com.yy.framework.core.e.h) goto L8;
        O();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void pe(@NotNull String r10, boolean r11, @Nullable com.yy.hiyo.bbs.base.bean.m0 r12, @Nullable com.yy.hiyo.bbs.base.callback.l r13) {
        Intrinsics.checkNotNullParameter(r10, "postId");
        LikeReq.Builder r0 = new LikeReq.Builder().post_id(r10).like(Boolean.valueOf(r11));
        if (r12 == null) goto L8;
        String r1 = r12.e();
        if (r1 != null) goto L7;
        r1 = "";
    L7:
        r0.token = r1;
        r0.post_pg_source = b1.a.d(r12.a());
    L8:
        this.l = true;
        g1 r8 = com.yy.hiyo.bbs.b.a.a("PostService", "bbs/like");
        com.yy.hiyo.proto.r.o().M(r0.build(), new p(r13, r10, this, r11, r8));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void qO(@NotNull String r3, @NotNull String r4, @Nullable com.yy.hiyo.bbs.base.callback.b r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "postId");
        RemoveChannelPostReq r6 = new RemoveChannelPostReq.Builder().cid(r3).post_id(r4).build();
        com.yy.hiyo.proto.r.o().M(r6, new r(r4, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void rn(@NotNull String r4, @Nullable com.yy.appbase.callback.b<String> r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        RemovePostTagReq r0 = new RemovePostTagReq.Builder().post_id(r4).build();
        com.yy.hiyo.proto.r.o().M(r0, new u(r4, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void u8(@NotNull String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        UnsetDigestPostReq r0 = new UnsetDigestPostReq.Builder().post_id(r4).build();
        com.yy.hiyo.proto.r.o().M(r0, new g(r4, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void uD(@Nullable String r3, @Nullable com.yy.hiyo.bbs.base.callback.d r4) {
        IndexPostReq r5 = new IndexPostReq.Builder().post_id(r3).build();
        com.yy.hiyo.proto.r.o().M(r5, new l(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    @NotNull
    public LiveData<com.yy.hiyo.bbs.base.bean.b> w1() {
        return this.d;
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void w3(@NotNull Page r3, @NotNull String r4, @NotNull com.yy.appbase.callback.b<GetChannelDigestPostsRes> r5) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (com.yy.base.utils.r.e(r4) == false) goto L5;
        return;
    L5:
        GetChannelDigestPostsReq.Builder r6 = new GetChannelDigestPostsReq.Builder().cid(r4).page(r3);
        com.yy.hiyo.proto.r.o().M(r6.build(), new i(r5, r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    @Nullable
    public BasePostInfo wh(@NotNull PostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        return com.yy.hiyo.bbs.base.q.a.e(r2);
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void xg(@NotNull Page r3, @NotNull String r4, @NotNull com.yy.appbase.callback.b<GetChannelPostsRes> r5) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (com.yy.base.utils.r.e(r4) == false) goto L5;
        return;
    L5:
        GetChannelPostsReq.Builder r6 = new GetChannelPostsReq.Builder().cid(r4).page(r3);
        com.yy.hiyo.proto.r.o().M(r6.build(), new j(r5, r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.g
    public void xw(@NotNull String r3, @NotNull com.yy.hiyo.proto.r.d r4, @Nullable com.yy.appbase.common.f<com.yy.hiyo.bbs.base.bean.d0> r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        Intrinsics.checkNotNullParameter(r4, "page");
        GetLikeUserInfoReq r7 = new GetLikeUserInfoReq.Builder().post_id(r3).page(com.yy.hiyo.proto.r.z(r4)).build();
        com.yy.hiyo.proto.r.o().H(r7, new m(r5, r3, r6));
    }
}
