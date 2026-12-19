package com.yy.hiyo.user.profile;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.FindFriendShareBean;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.data.Like.LikeInfo;
import com.yy.appbase.data.Like.LikeListBean;
import com.yy.appbase.data.LikeDb;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.honor.HonorInfo;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.user.profile.bean.LikeClickParamBeam;
import com.yy.hiyo.user.profile.bean.UidParamBean;
import common.Header;
import ikxd.activity.Activity;
import ikxd.activity.GetInviteFriendTipsReq;
import ikxd.activity.Uri;
import ikxd.task.GetIconFrameConfigReq;
import ikxd.task.GetIconFrameConfigRes;
import ikxd.task.GetImTitleReq;
import ikxd.task.GetPageTitleReq;
import ikxd.task.GetPageTitleRes;
import ikxd.task.IconFrameConfig;
import ikxd.task.Task;
import ikxd.task.TaskUri;
import ikxd.task.TitleInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import net.ihago.money.api.charm.GetCharmPropRankReq;
import net.ihago.money.api.charm.GetCharmPropRankRes;
import net.ihago.money.api.charm.PropRank;
import net.ihago.online.srv.online.GetOnlineStatusReq;
import net.ihago.online.srv.online.GetOnlineStatusRes;
import net.ihago.online.srv.online.OnlineStatus;

/* JADX INFO: loaded from: classes9.dex */
public class v2 {
    private long a;
    private i3.l b;
    public int c;
    private final List<HonorInfo> d;
    private final List<GameHistoryBean> e;

    class a implements com.yy.appbase.service.k0 {
        final /* synthetic */ com.yy.appbase.service.callback.r a;
        final /* synthetic */ long b;
        final /* synthetic */ v2 c;

        a(v2 r1, com.yy.appbase.service.callback.r r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.k0
        public void a() {
            com.yy.appbase.service.callback.r r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }

        @Override // com.yy.appbase.service.k0
        public void h(List<HonorInfo> r4) {
            if (this.a == null) goto L7;
            if (r4 == null) goto L8;
            HonorInfo r5 = v2.g(this.c, r4, this.b);
            this.a.i(r5);
            return;
        L8:
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.appbase.service.k0 a;
        final /* synthetic */ v2 b;

        b(v2 r1, com.yy.appbase.service.k0 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            List r0 = v2.h(this.b);
            if (r0 != null) goto L5;
        L17:
            com.yy.base.utils.d1.x(v2.i(this.b), 0);
            v2 r1 = this.b;
            com.yy.appbase.service.k0 r2 = this.a;
        L18:
            v2.j(r1, r2);
            return;
        L5:
            if (r0.isEmpty() == true) goto L17;
            if (this.a == null) goto L22;
            List r3 = v2.k(this.b);
            monitor-enter(r3);
            v2.k(this.b).clear();     // Catch: Throwable -> L14
            v2.k(this.b).addAll(r0);     // Catch: Throwable -> L14
            ArrayList r4 = new ArrayList(v2.k(this.b));     // Catch: Throwable -> L14
            monitor-exit(r3);     // Catch: Throwable -> L14
            this.a.h(r4);
            r1 = this.b;
            r2 = null;
        L14:
            th = move-exception;
            throw th;
        }
    }

    class c extends com.yy.hiyo.proto.callback.d<Task> {
        final /* synthetic */ com.yy.appbase.service.k0 d;
        final /* synthetic */ v2 f;

        c(v2 r1, com.yy.appbase.service.k0 r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((Task) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.l("UserInfoModel", "getconfig  err  retryWhenError", new Object[0]);
            com.yy.appbase.service.k0 r5 = this.d;
            if (r5 == null) goto L5;
            r5.a();
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("UserInfoModel", " getconfig timeout retryWhenTimeout", new Object[0]);
            com.yy.appbase.service.k0 r0 = this.d;
            if (r0 == null) goto L5;
            r0.a();
        L5:
            return false;
        }

        public void m(@Nullable Task r7) {
            if (r7 != null) goto L4;
            return;
        L4:
            if (r7.uri != TaskUri.kUriTaskGetIconFrameConfigRes) goto L41;
            GetIconFrameConfigRes r8 = r7.get_icon_frame_config_res;
            List<IconFrameConfig> r0 = r8.config;
            com.yy.base.utils.d1.x(v2.i(this.f), r8.version.longValue());
            ArrayList r9 = new ArrayList();
            int r3 = 0;
            com.yy.base.logger.m.l("UserInfoModel", "getconfig from server success", new Object[0]);
            if (r0 == null) goto L11;
            com.yy.base.logger.m.l("UserInfoModel", "getconfig from server success" + r0.size(), new Object[0]);
        L9:
            if (r3 >= r0.size()) goto L11;
            IconFrameConfig r1 = r0.get(r3);
            HonorInfo r2 = new HonorInfo();
            r2.setId(r1.title_id.intValue());
            r2.setName(r1.name);
            r2.setDesc(r1.desc);
            r2.setSicon(r1.sicon);
            r2.setBicon(r1.bicon);
            r9.add(r2);
            r3 = r3 + 1;
        L11:
            List r4 = v2.k(this.f);
            monitor-enter(r4);
        L32:
            th = move-exception;
            throw th;
        L14:
            if (v2.k(this.f) != null) goto L16;
        L18:
            monitor-exit(r4);     // Catch: Throwable -> L32
            if (this.d == null) goto L31;
            ArrayList r5 = null;
            List r6 = v2.k(this.f);
            monitor-enter(r6);
        L28:
            th = move-exception;
            throw th;
        L24:
            if (v2.k(this.f).isEmpty() == true) goto L26;
            r5 = new ArrayList(v2.k(this.f));     // Catch: Throwable -> L28
        L26:
            monitor-exit(r6);     // Catch: Throwable -> L28
            this.d.h(r5);
        L31:
            v2.l(this.f, r9);
            return;
        L16:
            if (r9.size() <= 0) goto L18;
            v2.k(this.f).clear();     // Catch: Throwable -> L32
            v2.k(this.f).addAll(r9);     // Catch: Throwable -> L32
            goto L18
        }
    }

    class d implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ v2 b;

        d(v2 r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) goto L10;
            return;
        L10:
            com.yy.base.logger.m.l("UserInfoModel", "start saveHonorConfigToLocal", new Object[0]);     // Catch: Exception -> L7
            com.yy.base.utils.w1.R0(new File(com.yy.base.utils.filestorage.b.l().d(true, "honor"), v2.m(this.b)), new com.google.gson.e().u(this.a).getBytes(), false);     // Catch: Exception -> L7
            return;
        L7:
            e = move-exception;
            com.yy.base.logger.m.d("UserInfoModel", "save honor Cofig err：" + e, new Object[0]);
        }
    }

    class e extends com.google.gson.reflect.a<List<HonorInfo>> {
        final /* synthetic */ v2 a;

        e(v2 r1) {
            this.a = r1;
        }
    }

    class f extends com.yy.hiyo.proto.callback.d<Activity> {
        final /* synthetic */ com.yy.appbase.service.l0 d;
        final /* synthetic */ v2 f;

        class a implements Runnable {
            final /* synthetic */ Activity a;
            final /* synthetic */ f b;

            a(f r1, Activity r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean r0 = this.a.invite_friend_tips_res.activity.booleanValue();
                boolean r1 = this.a.invite_friend_tips_res.reward.booleanValue();
                f r2 = this.b;
                v2 r3 = r2.f;
                if (r0 == false) goto L5;
                int r4 = 2;
            L6:
                r3.c = r4;
                com.yy.appbase.service.l0 r5 = r2.d;
                if (r5 == null) goto L9;
                r5.m(r0, r1);
            L9:
                com.yy.base.logger.m.l("UserInfoModel", "get invite friend tip state success：" + r0 + "--" + r1, new Object[0]);
                return;
            L5:
                r4 = 1;
                goto L6
            }
        }

        f(v2 r1, com.yy.appbase.service.l0 r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            m((Activity) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.l("UserInfoModel", "getInviteFriendState retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("UserInfoModel", "getInviteFriendState retryWhenTimeout", new Object[0]);
            return false;
        }

        public void m(Activity r5) {
            if (r5 != null) goto L12;
            return;
        L12:
        L9:
            e = move-exception;
            com.yy.base.logger.m.l("UserInfoModel", "getInviteFriendState onError" + e.toString(), new Object[0]);
            return;
        L6:
            if (r5.uri != Uri.kUriActivityGetInviteFriendTipsRes) goto L15;
            com.yy.base.logger.m.l("UserInfoModel", "get invite friend tip state success", new Object[0]);     // Catch: Exception -> L9
            com.yy.base.taskexecutor.u.W(new a(this, r5));     // Catch: Exception -> L9
            return;
        }
    }

    class g extends com.yy.hiyo.proto.callback.d<GetCharmPropRankRes> {
        final /* synthetic */ com.yy.appbase.service.callback.b d;
        final /* synthetic */ v2 f;

        class a implements Runnable {
            final /* synthetic */ com.yy.hiyo.user.profile.bean.c a;
            final /* synthetic */ g b;

            a(g r1, com.yy.hiyo.user.profile.bean.c r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.appbase.service.callback.b r0 = this.b.d;
                if (r0 == null) goto L6;
                r0.b(this.a);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ g c;

            b(g r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.d.onFailed(this.a, this.b);
            }
        }

        g(v2 r1, com.yy.appbase.service.callback.b r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetCharmPropRankRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.logger.m.l("UserInfoModel", "requestCharismaData retryWhenError reason=%s, code=%s", new Object[]{r5, Integer.valueOf(r6)});
            com.yy.base.taskexecutor.u.W(new b(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetCharmPropRankRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void m(@Nullable GetCharmPropRankRes r3) {
            com.yy.base.logger.m.l("UserInfoModel", "onResponse not used", new Object[0]);
        }

        public void n(@NonNull GetCharmPropRankRes r9, long r10, String r12) {
            if (com.yy.hiyo.proto.r.u(r10) == false) goto L11;
            com.yy.hiyo.user.profile.bean.c r11 = new com.yy.hiyo.user.profile.bean.c();
            ArrayList r13 = new ArrayList();
            Iterator<PropRank> r14 = r9.prop_ranks.iterator();
        L6:
            if (r14.hasNext() == false) goto L8;
            PropRank r0 = r14.next();
            r13.add(new com.yy.hiyo.user.profile.bean.d(r0.prop_id.longValue(), r0.prop_url, r0.prop_num.longValue()));
            goto L6
        L8:
            r11.d(r13);
            r11.c(r9.charm_value.longValue());
            com.yy.base.taskexecutor.u.W(new a(this, r11));
            return;
        }
    }

    class h implements INetRespCallback<LikeInfo> {
        final /* synthetic */ com.yy.appbase.service.callback.w a;
        final /* synthetic */ v2 b;

        h(v2 r1, com.yy.appbase.service.callback.w r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(h r0, BaseResponseBean r1) {
            r0.b(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private /* synthetic */ void b(BaseResponseBean r4) {
            this.b.N(((LikeInfo) r4.data).mTargetUid);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ com.hiyo.grace.v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
            this.a.onError(r2, r3, r4);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r2, final BaseResponseBean<LikeInfo> r3, int r4) {
            LikeInfo r5 = r3.data;
            if (r5 == null) goto L5;
            this.a.g(r5, r3.code);
            com.yy.base.taskexecutor.u.q(new u2(this, r3));
            return;
        L5:
            this.a.k(r3.code, r3.message, r2);
        }
    }

    class i implements INetRespCallback<LikeListBean> {
        final /* synthetic */ com.yy.appbase.service.callback.x a;
        final /* synthetic */ v2 b;

        i(v2 r1, com.yy.appbase.service.callback.x r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ com.hiyo.grace.v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r4, Exception r5, int r6) {
            com.yy.base.logger.m.l("UserInfoModel", "get like status error：" + r5, new Object[0]);
            this.a.onError(r4, r5, r6);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r2, BaseResponseBean<LikeListBean> r3, int r4) {
            LikeListBean r5 = r3.data;
            if (r5 == null) goto L5;
            this.a.b(r5.list, r3.code);
            return;
        L5:
            this.a.k(0, "parse error", r2);
        }
    }

    class j implements INetRespCallback<LikeListBean> {
        final /* synthetic */ com.yy.appbase.service.callback.x a;
        final /* synthetic */ v2 b;

        j(v2 r1, com.yy.appbase.service.callback.x r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ com.hiyo.grace.v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r4, Exception r5, int r6) {
            com.yy.base.logger.m.l("UserInfoModel", "get like count error：" + r5, new Object[0]);
            this.a.onError(r4, r5, r6);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r3, BaseResponseBean<LikeListBean> r4, int r5) {
            com.yy.base.logger.m.l("UserInfoModel", "get like count success：" + r3, new Object[0]);
            LikeListBean r6 = r4.data;
            if (r6 == null) goto L5;
            this.a.b(r6.list, r4.code);
            return;
        L5:
            this.a.k(r4.code, r4.message, r3);
        }
    }

    class k implements INetRespCallback<List<GameHistoryBean>> {
        final /* synthetic */ com.yy.appbase.service.callback.n a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ v2 d;

        k(v2 r1, com.yy.appbase.service.callback.n r2, int r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ void a(com.yy.appbase.service.callback.n r0, com.hiyo.grace.g r1, Exception r2, int r3) {
            b(r0, r1, r2, r3);
        }

        private static /* synthetic */ void b(com.yy.appbase.service.callback.n r0, com.hiyo.grace.g r1, Exception r2, int r3) {
            r0.onError(r1, r2, r3);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ com.hiyo.grace.v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(final com.hiyo.grace.g r4, final Exception r5, final int r6) {
            com.yy.base.logger.m.l("UserInfoModel", "get game history onError" + r5, new Object[0]);
            final com.yy.appbase.service.callback.n r0 = this.a;
            com.yy.base.taskexecutor.u.W(new w2(r0, r4, r5, r6));
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r5, BaseResponseBean<List<GameHistoryBean>> r6, int r7) {
            com.yy.base.logger.m.l("UserInfoModel", "get game history success!", new Object[0]);
            List<GameHistoryBean> r8 = r6.data;
            if (r8 != null) goto L9;
            if (this.a == null) goto L15;
            ArrayList r9 = new ArrayList();
            this.a.b(r9, r6.code);
            return;
        L15:
            return;
        L9:
            if (this.b == 0) goto L11;
        L13:
            this.a.b(r8, r6.code);
            return;
        L11:
            if (com.yy.appbase.account.b.n() != this.c) goto L13;
            v2.d(this.d).clear();
            v2.d(this.d).addAll(r8);
            v2.e(this.d, System.currentTimeMillis());
            goto L13
        }
    }

    class l implements INetRespCallback<FindFriendShareBean> {
        final /* synthetic */ com.yy.appbase.service.callback.s a;
        final /* synthetic */ v2 b;

        l(v2 r1, com.yy.appbase.service.callback.s r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ com.hiyo.grace.v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r4, Exception r5, int r6) {
            com.yy.base.logger.m.l("UserInfoModel", "requestShareFofriendCard onError" + r5, new Object[0]);
            this.a.onError(r4, r5, r6);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r2, BaseResponseBean<FindFriendShareBean> r3, int r4) {
            com.yy.base.logger.m.l("UserInfoModel", "requestShareFofriendCard success：" + r2, new Object[0]);
            FindFriendShareBean r5 = r3.data;
            if (r5 == null) goto L6;
            this.a.f(r5);
            return;
        }
    }

    class m extends com.yy.hiyo.proto.callback.d<Task> {
        final /* synthetic */ com.yy.appbase.service.callback.o d;
        final /* synthetic */ v2 f;

        m(v2 r1, com.yy.appbase.service.callback.o r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((Task) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.l("UserInfoModel", "get all honor retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("UserInfoModel", "get all honor retryWhenTimeout", new Object[0]);
            return false;
        }

        public void m(@Nullable Task r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.uri != TaskUri.kUriTaskGetPageTitleRes) goto L16;
            GetPageTitleRes r5 = r4.get_page_title_res;
            if (r5 != null) goto L10;
            com.yy.appbase.service.callback.o r6 = this.d;
            String r2 = "GetPageTitleRes = null";
        L8:
            r6.k(100, r2, "");
            return;
        L10:
            List<TitleInfo> r7 = r5.title;
            if (r7 != null) goto L13;
            r6 = this.d;
            r2 = "List<TitleInfo> = null";
            goto L8
        L13:
            com.yy.base.logger.m.l("UserInfoModel", "get all honor success:" + r7.size(), new Object[0]);
            v2.f(this.f, r7, this.d);
            return;
        }
    }

    class n implements com.yy.appbase.service.k0 {
        final /* synthetic */ com.yy.appbase.service.callback.o a;
        final /* synthetic */ List b;
        final /* synthetic */ v2 c;

        n(v2 r1, com.yy.appbase.service.callback.o r2, List r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.k0
        public void a() {
        }

        @Override // com.yy.appbase.service.k0
        public void h(List<HonorInfo> r6) {
            if (this.a == null) goto L19;
            if (r6 != null) goto L6;
            return;
        L6:
            if (this.b == null) goto L21;
            ArrayList r0 = new ArrayList();
            int r1 = 0;
        L9:
            if (r1 >= this.b.size()) goto L14;
            HonorInfo r2 = v2.g(this.c, r6, (int) ((TitleInfo) this.b.get(r1)).title_id.longValue());
            if (r2 == null) goto L13;
            r0.add(r2);
        L13:
            r1 = r1 + 1;
            goto L9
        L14:
            this.a.e(r0);
            return;
        L21:
            return;
        }
    }

    class o extends com.yy.hiyo.proto.callback.d<Task> {
        final /* synthetic */ com.yy.appbase.service.callback.r d;
        final /* synthetic */ v2 f;

        o(v2 r1, com.yy.appbase.service.callback.r r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((Task) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.l("UserInfoModel", "get latest honor retryWhenError", new Object[0]);
            com.yy.appbase.service.callback.r r5 = this.d;
            if (r5 == null) goto L5;
            r5.a();
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("UserInfoModel", "get latest honor retryWhenTimeout", new Object[0]);
            com.yy.appbase.service.callback.r r0 = this.d;
            if (r0 == null) goto L5;
            r0.a();
        L5:
            return false;
        }

        public void m(@Nullable Task r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            if (r5.uri != TaskUri.kUriTaskGetImTitleRes) goto L11;
            TitleInfo r6 = r5.get_im_title_res.title;
            if (this.d == null) goto L12;
            if (r6 == null) goto L13;
            this.f.y(r6.title_id.intValue(), this.d);
            com.yy.base.logger.m.l("UserInfoModel", "get latest honor success:" + r6.title_id, new Object[0]);
            return;
        L13:
            return;
        L12:
            return;
        }
    }

    public v2(i3.l r2) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = r2;
    }

    public static <T> void A(String r1, String r2, Map<String, String> r3, INetRespCallback<T> r4, int r5) {
        if (r5 != 1) goto L5;
        HttpUtil.httpReq(r1, r3, 1, r4);
        return;
    L5:
        if (r5 != 2) goto L11;
        HttpUtil.httpReqPostString(r1, r2, null, r4);
        return;
    }

    public static <T> void B(final String r7, final Object r8, final Map<String, String> r9, final INetRespCallback<T> r10, final int r11) {
        if (r8 == null) goto L4;
        com.yy.base.taskexecutor.u.q(new r2(r8, r9, r7, r10, r11));
        return;
    L4:
        A(r7, "", r9, r10, r11);
    }

    private static /* synthetic */ Unit C(com.yy.appbase.service.callback.c r4, GetOnlineStatusRes r5) {
        com.yy.base.logger.m.l("UserInfoModel", "getOnlineStatus success, res:%s", new Object[]{r5});
        if (r4 == null) goto L10;
        List<OnlineStatus> r6 = r5.online_list;
        if (com.yy.base.utils.r.f(r6) == true) goto L7;
        r4.onSuccess(com.yy.appbase.util.y.b(r6.get(0)));
        return null;
    L7:
        r4.onSuccess(0);
        return null;
    L10:
        return null;
    }

    private static /* synthetic */ Unit D(com.yy.appbase.service.callback.c r2, GetOnlineStatusRes r3, Long r4, String r5) {
        com.yy.base.logger.m.l("UserInfoModel", "getOnlineStatus, code: %d, reason: %s", new Object[]{r4, r5});
        if (r2 == null) goto L7;
        r2.onError(r4.intValue(), r5);
        return null;
    L7:
        return null;
    }

    private static /* synthetic */ void E(Object r1, Map r2, String r3, INetRespCallback r4, int r5) {
        String r6 = com.yy.base.utils.json.a.o(r1);
        if (r2 != null) goto L5;
        r2 = new HashMap();
    L5:
        r2.put(RemoteMessageConst.DATA, r6);
        A(r3, r6, r2, r4, r5);
    }

    private synchronized void M(List<HonorInfo> r2) {
        monitor-enter(this);
        com.yy.base.taskexecutor.u.q(new d(this, r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void a(Object r0, Map r1, String r2, INetRespCallback r3, int r4) {
        E(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit b(com.yy.appbase.service.callback.c r0, GetOnlineStatusRes r1) {
        return C(r0, r1);
    }

    public static /* synthetic */ Unit c(com.yy.appbase.service.callback.c r0, GetOnlineStatusRes r1, Long r2, String r3) {
        return D(r0, r1, r2, r3);
    }

    static /* synthetic */ List d(v2 r0) {
        return r0.e;
    }

    static /* synthetic */ long e(v2 r0, long r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ void f(v2 r0, List r1, com.yy.appbase.service.callback.o r2) {
        r0.n(r1, r2);
    }

    static /* synthetic */ HonorInfo g(v2 r0, List r1, long r2) {
        return r0.p(r1, r2);
    }

    static /* synthetic */ List h(v2 r0) {
        return r0.o();
    }

    static /* synthetic */ String i(v2 r0) {
        return r0.t();
    }

    static /* synthetic */ void j(v2 r0, com.yy.appbase.service.k0 r1) {
        r0.s(r1);
    }

    static /* synthetic */ List k(v2 r0) {
        return r0.d;
    }

    static /* synthetic */ void l(v2 r0, List r1) {
        r0.M(r1);
    }

    static /* synthetic */ String m(v2 r0) {
        return r0.r();
    }

    private void n(List<TitleInfo> r2, com.yy.appbase.service.callback.o r3) {
        q(new n(this, r3, r2));
    }

    private synchronized List<HonorInfo> o() {
        monitor-enter(this);
        File r1 = new File(com.yy.base.utils.filestorage.b.l().d(true, "honor"), r());     // Catch: Throwable -> L12
        List<HonorInfo> r0 = null;
        if (r1.exists() == true) goto L16;
    L10:
        monitor-exit(this);
        return r0;
    L16:
        com.yy.base.logger.m.l("UserInfoModel", "start getConfigFromFile", new Object[0]);     // Catch: Exception -> L8 Throwable -> L12
        r0 = (List) new com.google.gson.e().m(new String(com.yy.base.utils.w1.G(r1)), new e(this).getType());     // Catch: Exception -> L8 Throwable -> L12
        goto L10
    L8:
        e = move-exception;
        com.yy.base.logger.m.d("UserInfoModel", "get honor Cofig err：" + e, new Object[0]);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    private HonorInfo p(List<HonorInfo> r6, long r7) {
        int r0 = 0;
    L4:
        if (r0 >= r6.size()) goto L9;
        HonorInfo r1 = r6.get(r0);
        if (r1.getId() == r7) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r1;
    L9:
        return null;
    }

    private void q(com.yy.appbase.service.k0 r4) {
        List<HonorInfo> r0 = this.d;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.d.isEmpty() == true) goto L7;
        ArrayList r1 = new ArrayList(this.d);     // Catch: Throwable -> L17
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L17
        if (r1 != null) goto L11;
    L15:
        com.yy.base.taskexecutor.u.q(new b(this, r4));
        return;
    L11:
        if (r1.size() <= 0) goto L15;
        if (r4 == null) goto L15;
        r4.h(r1);
        return;
    L7:
        r1 = null;
        goto L8
    }

    private String r() {
        return "honorconfig.txt" + SystemUtils.f();
    }

    private void s(com.yy.appbase.service.k0 r6) {
        com.yy.base.logger.m.l("UserInfoModel", "start to  getconfig from server", new Object[0]);
        long r0 = com.yy.base.utils.d1.m(t());
        if (r0 != (-1)) goto L5;
        r0 = 0;
    L5:
        GetIconFrameConfigReq r1 = new GetIconFrameConfigReq.Builder().version(Long.valueOf(r0)).build();
        Header r2 = com.yy.hiyo.proto.r.o().l("ikxd_task_d");
        Task r3 = new Task.Builder().header(r2).uri(TaskUri.kUriTaskGetIconFrameConfigReq).get_icon_frame_config_req(r1).build();
        com.yy.hiyo.proto.r.o().G(r3, new c(this, r6));
    }

    private String t() {
        return "honor_config_res" + SystemUtils.f();
    }

    private String v(String r2, String r3) {
        return r2 + r3;
    }

    public void F(long r1, long r3, int r5, com.yy.appbase.service.callback.b r6) {
        GetCharmPropRankReq r2 = new GetCharmPropRankReq.Builder().uid(Long.valueOf(r1)).prop_num(Integer.valueOf(r5)).build();
        com.yy.hiyo.proto.r.o().M(r2, new g(this, r6));
    }

    public void G(long r11, int r13, com.yy.appbase.service.callback.n r14) {
        HashMap r0 = new HashMap();
        r0.put("uid", String.valueOf(r11));
        r0.put("showcount", String.valueOf(r13));
        String r1 = v(UriProvider.T, "");
        if (r14 != null) goto L5;
        return;
    L5:
        A(r1, "", r0, new k(this, r14, r13, r11), 1);
    }

    public void H(List<Long> r4, com.yy.appbase.service.callback.x r5) {
        UidParamBean r0 = new UidParamBean();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.size() <= 0) goto L12;
        r0.uids.addAll(r4);
        if (r5 != null) goto L9;
        return;
    L9:
        B(UriProvider.Y, r0, null, new j(this, r5), 1);
        return;
    }

    public void I(List<Long> r4, com.yy.appbase.service.callback.x r5) {
        UidParamBean r0 = new UidParamBean();
        if (com.yy.base.utils.r.f(r4) == true) goto L9;
        r0.uids.addAll(r4);
        if (r5 != null) goto L7;
        return;
    L7:
        B(UriProvider.b0, r0, null, new i(this, r5), 1);
        return;
    }

    public void J(long r3, com.yy.appbase.service.callback.w r5) {
        LikeClickParamBeam r0 = new LikeClickParamBeam();
        r0.targetUid = r3;
        if (r5 != null) goto L5;
        return;
    L5:
        B(UriProvider.a0, r0, null, new h(this, r5), 1);
    }

    public void K(com.yy.appbase.service.callback.n r7) {
        if (r7 != null) goto L5;
        return;
    L5:
        if (this.e.isEmpty() == false) goto L7;
    L10:
        G(com.yy.appbase.account.b.n(), 0, r7);
        return;
    L7:
        if ((System.currentTimeMillis() - this.a) > 300000) goto L10;
        r7.b(this.e, 0);
    }

    public void L(long r3, com.yy.appbase.service.callback.s r5) {
        HashMap r0 = new HashMap();
        r0.put("uid", String.valueOf(r3));
        String r4 = v(UriProvider.z0, "");
        if (r5 != null) goto L5;
        return;
    L5:
        A(r4, "", r0, new l(this, r5), 1);
    }

    public void N(long r3) {
        com.yy.appbase.service.o r0 = this.b.a();
        if (r0 == null) goto L5;
        com.yy.appbase.data.j r1 = r0.Pk(LikeDb.class);
    L6:
        if (r1 == null) goto L9;
        r1.U(new LikeDb(r3), true);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public void u(long r4, com.yy.appbase.service.callback.o r6) {
        com.yy.base.logger.m.l("UserInfoModel", "start to get honor title list", new Object[0]);
        GetPageTitleReq r5 = new GetPageTitleReq.Builder().uid(Long.valueOf(r4)).build();
        Header r7 = com.yy.hiyo.proto.r.o().l("ikxd_task_d");
        Task r8 = new Task.Builder().header(r7).uri(TaskUri.kUriTaskGetPageTitleReq).get_page_title_req(r5).build();
        com.yy.hiyo.proto.r.o().G(r8, new m(this, r6));
    }

    public void w(com.yy.appbase.service.l0 r4) {
        GetInviteFriendTipsReq r0 = new GetInviteFriendTipsReq.Builder().build();
        Header r1 = com.yy.hiyo.proto.r.o().l("ikxd_activity_d");
        Activity r2 = new Activity.Builder().header(r1).uri(Uri.kUriActivityGetInviteFriendTipsReq).invite_friend_tips_req(r0).build();
        com.yy.hiyo.proto.r.o().G(r2, new f(this, r4));
    }

    public void x(long r2, com.yy.appbase.service.callback.r r4) {
        GetImTitleReq r3 = new GetImTitleReq.Builder().uid(Long.valueOf(r2)).build();
        Header r5 = com.yy.hiyo.proto.r.o().l("ikxd_task_d");
        Task r6 = new Task.Builder().header(r5).uri(TaskUri.kUriTaskGetImTitleReq).get_im_title_req(r3).build();
        com.yy.hiyo.proto.r.o().G(r6, new o(this, r4));
    }

    public void y(long r2, com.yy.appbase.service.callback.r r4) {
        q(new a(this, r4, r2));
    }

    public void z(long r4, final com.yy.appbase.service.callback.c r6) {
        com.yy.base.logger.m.l("UserInfoModel", "getOnlineStatus, uid %s", new Object[]{Long.valueOf(r4)});
        ((net.ihago.online.srv.online.a) com.yy.hiyo.proto.p0.a(net.ihago.online.srv.online.a.class)).a(new GetOnlineStatusReq.Builder().uids(Collections.singletonList(Long.valueOf(r4))).build()).a().a(new s2(r6)).a(new t2(r6));
    }
}
