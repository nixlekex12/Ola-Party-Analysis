package com.yy.hiyo.share.invite;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.u;
import com.yy.base.utils.r;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import common.Header;
import ikxd.apigateway.ApiGateway;
import ikxd.apigateway.GetHFAFriendsReq;
import ikxd.apigateway.Uri;
import ikxd.apigateway.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class b implements u {

    class a extends com.yy.hiyo.proto.callback.d<ApiGateway> {
        final /* synthetic */ u.a d;
        final /* synthetic */ b f;

        /* JADX INFO: renamed from: com.yy.hiyo.share.invite.b$a$a, reason: collision with other inner class name */
        class RunnableC2334a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2334a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.b();
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.share.invite.b$a$b, reason: collision with other inner class name */
        class RunnableC2335b implements Runnable {
            final /* synthetic */ a a;

            RunnableC2335b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.b();
            }
        }

        class c implements Runnable {
            final /* synthetic */ a a;

            c(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.b();
            }
        }

        a(b r1, u.a r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((ApiGateway) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.featurelog.d.b("FTInvite", "获取好友列表 error:%s ,code:%d", new Object[]{r3, Integer.valueOf(r4)});
            com.yy.base.taskexecutor.u.W(new c(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTInvite", "获取好友列表 timeout:" + r4, new Object[0]);
            com.yy.base.taskexecutor.u.W(new RunnableC2335b(this));
            return false;
        }

        public void m(@Nullable ApiGateway r8) {
            if (r8 != null) goto L6;
            com.yy.base.featurelog.d.b("FTInvite", "获取好友列表 error, proto is null", new Object[0]);
            com.yy.base.taskexecutor.u.W(new RunnableC2334a(this));
            return;
        L6:
            List<UserInfo> r9 = r8.get_hfa_friends_res.users;
            ArrayList r2 = new ArrayList();
            ArrayList r3 = new ArrayList();
            Iterator<UserInfo> r10 = r9.iterator();
        L8:
            if (r10.hasNext() == false) goto L13;
            com.yy.appbase.kvo.a r4 = com.yy.appbase.kvo.a.A(r10.next());
            com.yy.appbase.invite.a r5 = new com.yy.appbase.invite.a(r4);
            if (r4.m() == true) goto L12;
            r5.b = 3;
        L12:
            r2.add(r5);
            r3.add(Long.valueOf(r4.i()));
            goto L8
        L13:
            b.b(this.f, r2, this.d);
            com.yy.base.featurelog.d.b("FTInvite", "获取好友列表 success, size:%d, uids:%s", new Object[]{Integer.valueOf(r2.size()), r3});
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.share.invite.b$b, reason: collision with other inner class name */
    class C2336b extends com.yy.hiyo.proto.callback.d<ApiGateway> {
        final /* synthetic */ u.a d;
        final /* synthetic */ b f;

        /* JADX INFO: renamed from: com.yy.hiyo.share.invite.b$b$a */
        class a implements Runnable {
            final /* synthetic */ C2336b a;

            a(C2336b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.b();
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.share.invite.b$b$b, reason: collision with other inner class name */
        class RunnableC2337b implements Runnable {
            final /* synthetic */ C2336b a;

            RunnableC2337b(C2336b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.b();
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.share.invite.b$b$c */
        class c implements Runnable {
            final /* synthetic */ C2336b a;

            c(C2336b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.b();
            }
        }

        C2336b(b r1, u.a r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((ApiGateway) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.featurelog.d.b("FTInvite", "获取好友列表 error:%s ,code:%d", new Object[]{r3, Integer.valueOf(r4)});
            com.yy.base.taskexecutor.u.W(new c(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTInvite", "获取好友列表 timeout:" + r4, new Object[0]);
            com.yy.base.taskexecutor.u.W(new RunnableC2337b(this));
            return false;
        }

        public void m(@Nullable ApiGateway r8) {
            if (r8 != null) goto L6;
            com.yy.base.featurelog.d.b("FTInvite", "获取好友列表 error, proto is null", new Object[0]);
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L6:
            List<UserInfo> r9 = r8.get_hfa_friends_res.users;
            ArrayList r2 = new ArrayList();
            ArrayList r3 = new ArrayList();
            Iterator<UserInfo> r10 = r9.iterator();
        L8:
            if (r10.hasNext() == false) goto L13;
            com.yy.appbase.kvo.a r4 = com.yy.appbase.kvo.a.A(r10.next());
            com.yy.appbase.invite.a r5 = new com.yy.appbase.invite.a(r4);
            if (r4.m() == true) goto L12;
            r5.b = 3;
        L12:
            r2.add(r5);
            r3.add(Long.valueOf(r4.i()));
            goto L8
        L13:
            b.b(this.f, r2, this.d);
            com.yy.base.featurelog.d.b("FTInvite", "获取好友列表 success, size:%d, uids:%s", new Object[]{Integer.valueOf(r2.size()), r3});
        }
    }

    class c implements Runnable {
        final /* synthetic */ u.a a;
        final /* synthetic */ List b;
        final /* synthetic */ b c;

        c(b r1, u.a r2, List r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b);
            com.yy.base.featurelog.d.b("FTInvite", "获取用户详情数据成功", new Object[0]);
        }
    }

    public b() {
    }

    static /* synthetic */ void b(b r0, List r1, u.a r2) {
        r0.c(r1, r2);
    }

    private void c(@NotNull List<com.yy.appbase.invite.a> r7, @NotNull u.a r8) {
        com.yy.base.featurelog.d.b("FTInvite", "邀请列表补充本地通讯录的Hago好友", new Object[0]);
        FriendInfoList r1 = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.friend.a.class)).Yh(false);
        ArrayList r3 = new ArrayList(r1.getFriendList());
        if (r.f(r1.getFriendList()) == false) goto L6;
        r8.a(r7);
        return;
    L6:
        Iterator<com.yy.appbase.invite.a> r2 = r7.iterator();
    L8:
        if (r2.hasNext() == false) goto L15;
        com.yy.appbase.invite.a r4 = r2.next();
        if (r4 == null) goto L8;
        com.yy.appbase.kvo.a r5 = r4.a;
        if (r5 == null) goto L8;
        d(r3, r5.i());
        goto L8
    L15:
        com.yy.base.featurelog.d.b("FTInvite", "remote list size:%d, local list size:%d", new Object[]{Integer.valueOf(r7.size()), Integer.valueOf(r3.size())});
        Iterator<com.yy.hiyo.relation.base.friend.data.a> r0 = r3.iterator();
    L17:
        if (r0.hasNext() == false) goto L19;
        com.yy.appbase.invite.a r6 = new com.yy.appbase.invite.a(com.yy.appbase.kvo.a.z(r0.next().a()));
        r6.b = 3;
        r7.add(r6);
        goto L17
    L19:
        com.yy.base.taskexecutor.u.W(new c(this, r8, r7));
    }

    private void d(List<com.yy.hiyo.relation.base.friend.data.a> r6, long r7) {
        Iterator<com.yy.hiyo.relation.base.friend.data.a> r0 = r6.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        com.yy.hiyo.relation.base.friend.data.a r1 = r0.next();
        if (r1.a().uid != r7) goto L4;
        r6.remove(r1);
        return;
    }

    @Override // com.yy.appbase.service.u
    public void Ut(@NonNull u.a r4) {
        GetHFAFriendsReq r0 = new GetHFAFriendsReq.Builder().build();
        Header r1 = com.yy.hiyo.proto.r.o().l("ikxd_apigateway_d");
        ApiGateway r2 = new ApiGateway.Builder().header(r1).get_hfa_friends_req(r0).uri(Uri.kUriGetHFAFriendsReq).build();
        com.yy.hiyo.proto.r.o().G(r2, new C2336b(this, r4));
    }

    @Override // com.yy.appbase.service.u
    public void c9(@NotNull u.a r3, String r4) {
        GetHFAFriendsReq.Builder r5 = new GetHFAFriendsReq.Builder().game_id(r4);
        Boolean r0 = Boolean.TRUE;
        GetHFAFriendsReq r6 = r5.need_bifollow(r0).need_is_follow(r0).build();
        Header r1 = com.yy.hiyo.proto.r.o().l("ikxd_apigateway_d");
        ApiGateway r7 = new ApiGateway.Builder().header(r1).get_hfa_friends_req(r6).uri(Uri.kUriGetHFAFriendsReq).build();
        com.yy.hiyo.proto.r.o().G(r7, new a(this, r3));
    }
}
