package com.yy.hiyo.game.framework.bean;

import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import common.Header;
import ikxd.apigateway.ApiGateway;
import ikxd.apigateway.GetHFAFriendsReq;
import ikxd.apigateway.Uri;
import ikxd.apigateway.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private static b a;

    class a extends com.yy.hiyo.proto.callback.d<ApiGateway> {
        final /* synthetic */ c d;
        final /* synthetic */ b f;

        a(b r1, c r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((ApiGateway) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.l("FriendListDataModel", "on load friends error:%s ,code:%d", new Object[]{r3, Integer.valueOf(r4)});
            b.b(this.f, this.d);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("FriendListDataModel", "on load friends timeout:" + r4, new Object[0]);
            b.b(this.f, this.d);
            return false;
        }

        public void m(@Nullable ApiGateway r6) {
            if (r6 != null) goto L6;
            com.yy.base.logger.m.d("FriendListDataModel", "getFriends error, proto is null", new Object[0]);
            b.b(this.f, this.d);
            return;
        L6:
            List<UserInfo> r7 = r6.get_hfa_friends_res.users;
            ArrayList r2 = new ArrayList();
            Iterator<UserInfo> r8 = r7.iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            r2.add(new FriendBean(r8.next()));
            goto L8
        L10:
            com.yy.base.logger.m.l("FriendListDataModel", "on get friends success,size:%d", new Object[]{Integer.valueOf(r2.size())});
            b.c(this.f, r2, this.d);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.bean.b$b, reason: collision with other inner class name */
    class RunnableC1826b implements Runnable {
        final /* synthetic */ c a;
        final /* synthetic */ b b;

        RunnableC1826b(b r1, c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    public interface c {
        void a();

        void onSuccess(List<FriendBean> r1);
    }

    private b() {
    }

    public static /* synthetic */ void a(c r0, List r1) {
        e(r0, r1);
    }

    static /* synthetic */ void b(b r0, c r1) {
        r0.f(r1);
    }

    static /* synthetic */ void c(b r0, List r1, c r2) {
        r0.g(r1, r2);
    }

    public static b d() {
        if (a != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    private static /* synthetic */ void e(c r0, List r1) {
        if (r0 == null) goto L5;
        r0.onSuccess(r1);
        return;
    }

    private void f(c r2) {
        u.W(new RunnableC1826b(this, r2));
    }

    private void g(final List<FriendBean> r2, final c r3) {
        u.W(new com.yy.hiyo.game.framework.bean.a(r3, r2));
    }

    public void h(c r4) {
        GetHFAFriendsReq r0 = new GetHFAFriendsReq.Builder().limit(40L).build();
        Header r1 = com.yy.hiyo.proto.r.o().l("ikxd_apigateway_d");
        ApiGateway r2 = new ApiGateway.Builder().header(r1).get_hfa_friends_req(r0).uri(Uri.kUriGetHFAFriendsReq).build();
        com.yy.hiyo.proto.r.o().G(r2, new a(this, r4));
    }
}
