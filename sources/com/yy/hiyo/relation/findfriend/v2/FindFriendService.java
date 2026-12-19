package com.yy.hiyo.relation.findfriend.v2;

import android.app.Activity;
import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.kvo.CheckStatus;
import com.yy.appbase.kvo.moduledata.PlatformPermissionModuleData;
import com.yy.appbase.kvomodule.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.relation.findfriend.v2.data.o;
import com.yy.hiyo.relation.findfriend.v2.datamapper.g;
import ikxd.apigateway.UserInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.base.srv.apigateway.Friend;
import net.ihago.base.srv.apigateway.GetPlayWithFriendReq;
import net.ihago.base.srv.apigateway.GetPlayWithFriendRes;
import net.ihago.base.srv.apigateway.ListAddrlistFriendNotRegisterReq;
import net.ihago.base.srv.apigateway.ListAddrlistFriendNotRegisterRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FindFriendService implements com.yy.hiyo.relation.findfriend.v2.c {

    @NotNull
    private final String a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @Nullable
    private com.yy.hiyo.relation.findfriend.c h;

    @NotNull
    private final FindFriendModuleData i;

    @NotNull
    private final com.yy.hiyo.login.base.j j;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.login.base.j {
        final /* synthetic */ FindFriendService d;

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.FindFriendService$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2284a implements Runnable {
            final /* synthetic */ FindFriendService a;

            public RunnableC2284a(FindFriendService r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.relation.findfriend.c r0 = FindFriendService.b(this.a);
                if (r0 == null) goto L5;
                Activity r1 = r0.d();
            L6:
                ToastUtils.k(r1, R.string.fb_bind_cancel, 1);
                return;
            L5:
                r1 = null;
                goto L6
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ a b;
            final /* synthetic */ FindFriendService c;

            public b(int r1, a r2, FindFriendService r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Activity r2 = null;
                com.yy.hiyo.login.base.b r3 = null;
                if (this.a != this.b.c) goto L8;
                com.yy.appbase.kvomodule.module.b r0 = (com.yy.appbase.kvomodule.module.b) e.i(com.yy.appbase.kvomodule.module.b.class);
                com.yy.hiyo.relation.findfriend.c r1 = FindFriendService.b(this.c);
                if (r1 == null) goto L7;
                r3 = r1.c();
            L7:
                r0.W(r3);
                return;
            L8:
                com.yy.hiyo.relation.findfriend.c r4 = FindFriendService.b(this.c);
                if (r4 == null) goto L11;
                r2 = r4.d();
            L11:
                ToastUtils.k(r2, R.string.fb_bind_fail, 1);
            }
        }

        @SourceDebugExtension
        public static final class c implements Runnable {
            final /* synthetic */ FindFriendService a;

            public c(FindFriendService r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.relation.findfriend.c r0 = FindFriendService.b(this.a);
                if (r0 == null) goto L5;
                Activity r1 = r0.d();
            L6:
                ToastUtils.k(r1, R.string.bind_fb_success, 1);
                return;
            L5:
                r1 = null;
                goto L6
            }
        }

        a(FindFriendService r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            FindFriendService r0 = this.d;
            if (u.O() == false) goto L9;
            com.yy.hiyo.relation.findfriend.c r1 = FindFriendService.b(r0);
            if (r1 == null) goto L7;
            Activity r2 = r1.d();
        L8:
            ToastUtils.k(r2, R.string.fb_bind_cancel, 1);
            return;
        L7:
            r2 = null;
            goto L8
        L9:
            u.W(new RunnableC2284a(r0));
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r3, @Nullable Exception r4) {
            FindFriendService r5 = this.d;
            if (u.O() == false) goto L14;
            Activity r1 = null;
            com.yy.hiyo.login.base.b r2 = null;
            if (r3 != this.c) goto L10;
            com.yy.appbase.kvomodule.module.b r6 = (com.yy.appbase.kvomodule.module.b) e.i(com.yy.appbase.kvomodule.module.b.class);
            com.yy.hiyo.relation.findfriend.c r7 = FindFriendService.b(r5);
            if (r7 == null) goto L9;
            r2 = r7.c();
        L9:
            r6.W(r2);
            return;
        L10:
            com.yy.hiyo.relation.findfriend.c r8 = FindFriendService.b(r5);
            if (r8 == null) goto L13;
            r1 = r8.d();
        L13:
            ToastUtils.k(r1, R.string.fb_bind_fail, 1);
            return;
        L14:
            u.W(new b(r3, this, r5));
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(@Nullable com.yy.socialplatformbase.data.c r3) {
            FindFriendService r4 = this.d;
            if (u.O() == false) goto L9;
            com.yy.hiyo.relation.findfriend.c r5 = FindFriendService.b(r4);
            if (r5 == null) goto L7;
            Activity r6 = r5.d();
        L8:
            ToastUtils.k(r6, R.string.bind_fb_success, 1);
            return;
        L7:
            r6 = null;
            goto L8
        L9:
            u.W(new c(r4));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ FindFriendService a;
        final /* synthetic */ GetPlayWithFriendRes b;
        final /* synthetic */ Function1 c;

        public b(FindFriendService r1, GetPlayWithFriendRes r2, Function1 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g r0 = FindFriendService.f(this.a);
            List<UserInfo> r1 = this.b.onlineFriends;
            Intrinsics.checkNotNullExpressionValue(r1, "response.onlineFriends");
            List<e0> r2 = r0.b(r1);
            com.yy.hiyo.relation.findfriend.v2.datamapper.e r3 = FindFriendService.e(this.a);
            List<UserInfo> r4 = this.b.offlineFriends;
            Intrinsics.checkNotNullExpressionValue(r4, "response.offlineFriends");
            List<e0> r5 = r3.b(r4);
            com.yy.hiyo.relation.findfriend.v2.datamapper.c r6 = FindFriendService.d(this.a);
            List<UserInfo> r7 = this.b.notRelationFriends;
            Intrinsics.checkNotNullExpressionValue(r7, "response.notRelationFriends");
            List<e0> r8 = r6.b(r7);
            ArrayList r9 = new ArrayList();
            boolean r10 = false;
            if (r2 != null) goto L5;
        L8:
            boolean r11 = true;
        L9:
            if (r11 == true) goto L11;
            r9.addAll(r2);
        L11:
            if (r5 != null) goto L13;
        L16:
            boolean r12 = true;
        L17:
            if (r12 == true) goto L20;
            r9.addAll(r5);
        L20:
            if ((!r9.isEmpty()) == false) goto L22;
            String r13 = x0.k(R.string.title_find_friend_my_friends);
            Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.title_find_friend_my_friends)");
            r9.add(0, new o(r13));
        L22:
            if (r8 != null) goto L24;
        L25:
            r10 = true;
        L26:
            if (r10 == true) goto L28;
            r9.add(new com.yy.hiyo.relation.findfriend.v2.data.e());
            String r14 = x0.k(R.string.title_find_friend_not_following_friends);
            Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.title…nd_not_following_friends)");
            r9.add(new o(r14));
            r9.addAll(r8);
        L28:
            u.X(new c(this.a, r9, this.c), 0);
            return;
        L24:
            if (r8.isEmpty() == false) goto L26;
        L13:
            if (r5.isEmpty() == true) goto L16;
            r12 = false;
            goto L17
        L5:
            if (r2.isEmpty() == true) goto L8;
            r11 = false;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ FindFriendService a;
        final /* synthetic */ List b;
        final /* synthetic */ Function1 c;

        public c(FindFriendService r1, List r2, Function1 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.p().getHagoFriendList().d(this.b);
            Function1 r0 = this.c;
            if (r0 == null) goto L6;
            r0.invoke(this.b);
            return;
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ FindFriendService a;

        d(FindFriendService r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            PlatformPermissionModuleData r4 = FindFriendService.h(this.a);
            if (r4 == null) goto L8;
            CheckStatus r5 = r4.contactState;
            if (r5 == null) goto L9;
            r5.setValue("permissionState", Integer.valueOf(CheckStatus.UNAUTH));
            return;
        L9:
            return;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            PlatformPermissionModuleData r4 = FindFriendService.h(this.a);
            if (r4 == null) goto L8;
            CheckStatus r5 = r4.contactState;
            if (r5 == null) goto L9;
            r5.setValue("permissionState", Integer.valueOf(CheckStatus.AUTH));
            return;
        L9:
            return;
        }
    }

    public FindFriendService() {
        this.a = "FindFriendService";
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        this.b = k.a(r0, FindFriendService$onlineFriendListMapper$2.INSTANCE);
        this.c = k.a(r0, FindFriendService$offlineFriendListMapper$2.INSTANCE);
        this.d = k.a(r0, FindFriendService$noRelationFriendListMapper$2.INSTANCE);
        this.f = k.a(r0, FindFriendService$contactListMapper$2.INSTANCE);
        this.g = k.a(r0, FindFriendService$platformPermissionModuleData$2.INSTANCE);
        this.i = new FindFriendModuleData();
        this.j = new a(this);
    }

    public static final /* synthetic */ com.yy.hiyo.relation.findfriend.c b(FindFriendService r0) {
        return r0.h;
    }

    public static final /* synthetic */ String c(FindFriendService r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.relation.findfriend.v2.datamapper.c d(FindFriendService r0) {
        return r0.q();
    }

    public static final /* synthetic */ com.yy.hiyo.relation.findfriend.v2.datamapper.e e(FindFriendService r0) {
        return r0.s();
    }

    public static final /* synthetic */ g f(FindFriendService r0) {
        return r0.t();
    }

    public static final /* synthetic */ PlatformPermissionModuleData h(FindFriendService r0) {
        return r0.u();
    }

    public static final /* synthetic */ void i(FindFriendService r0, ListAddrlistFriendNotRegisterRes r1, Function1 r2) {
        r0.v(r1, r2);
    }

    public static final /* synthetic */ void l(FindFriendService r0, GetPlayWithFriendRes r1, Function1 r2) {
        r0.x(r1, r2);
    }

    private final com.yy.hiyo.relation.findfriend.v2.datamapper.a n() {
        return (com.yy.hiyo.relation.findfriend.v2.datamapper.a) this.f.getValue();
    }

    private final com.yy.hiyo.relation.findfriend.v2.datamapper.c q() {
        return (com.yy.hiyo.relation.findfriend.v2.datamapper.c) this.d.getValue();
    }

    private final com.yy.hiyo.relation.findfriend.v2.datamapper.e s() {
        return (com.yy.hiyo.relation.findfriend.v2.datamapper.e) this.c.getValue();
    }

    private final g t() {
        return (g) this.b.getValue();
    }

    private final PlatformPermissionModuleData u() {
        return (PlatformPermissionModuleData) this.g.getValue();
    }

    private final void v(ListAddrlistFriendNotRegisterRes r3, Function1<? super List<com.yy.hiyo.relation.findfriend.v2.data.d>, Unit> r4) {
        com.yy.hiyo.relation.findfriend.v2.datamapper.a r0 = n();
        List<Friend> r5 = r3.friend;
        Intrinsics.checkNotNullExpressionValue(r5, "response.friend");
        List<com.yy.hiyo.relation.findfriend.v2.data.d> r6 = r0.b(r5);
        p().getContactList().d(r6);
        if (r4 == null) goto L6;
        r4.invoke(r6);
        return;
    }

    private final void x(GetPlayWithFriendRes r5, Function1<? super List<? extends e0>, Unit> r6) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this, r5, r6), 0, r0.a());
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.c
    public void NL(@NotNull r.d r10, @Nullable final Function1<? super List<com.yy.hiyo.relation.findfriend.v2.data.d>, Unit> r11, @Nullable final Function0<Unit> r12) {
        Intrinsics.checkNotNullParameter(r10, "page");
        m.l(this.a, "fetchContacts page: " + r10, new Object[0]);
        ListAddrlistFriendNotRegisterReq r1 = new ListAddrlistFriendNotRegisterReq.Builder().page(r.z(r10)).build();
        r r13 = r.o();
        Intrinsics.checkNotNullExpressionValue(r13, "getInstance()");
        com.yy.hiyo.mvp.base.k.a.a(com.yy.hiyo.mvp.base.u.b(r13, null, 1, null), r1, null, null, null, new FindFriendService$fetchContacts$1(this, r11, r12), new FindFriendService$fetchContacts$2(this, r12), 14, null);
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.c
    public void PG(boolean r10, boolean r11, boolean r12, @Nullable final Function1<? super List<? extends e0>, Unit> r13, @Nullable final Function0<Unit> r14) {
        m.l(this.a, "fetch friends contact: " + r10 + " , fb: " + r11 + " , zalo: " + r12, new Object[0]);
        GetPlayWithFriendReq r1 = new GetPlayWithFriendReq.Builder().have_contact_permission(Boolean.valueOf(r10)).have_facebook_permission(Boolean.valueOf(r11)).have_zalo_permission(Boolean.valueOf(r12)).build();
        r r15 = r.o();
        Intrinsics.checkNotNullExpressionValue(r15, "getInstance()");
        com.yy.hiyo.mvp.base.k.a.a(com.yy.hiyo.mvp.base.u.b(r15, null, 1, null), r1, null, null, null, new FindFriendService$fetchHagoFriendList$1(this, r13, r14), new FindFriendService$fetchHagoFriendList$2(this, r14), 14, null);
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.c
    public void Xm(@NotNull Activity r6) {
        Intrinsics.checkNotNullParameter(r6, "activity");
        if (this.h != null) goto L6;
        this.h = new com.yy.hiyo.relation.findfriend.c(r6);
    L6:
        if (com.yy.appbase.account.b.r() == false) goto L8;
        Message r7 = Message.obtain();
        r7.what = com.yy.framework.core.d.MSG_GUEST_LOGIN_WITH_TYPE;
        Bundle r0 = new Bundle();
        r0.putInt("key_login_type", 1);
        r0.putInt("key_login_source", 5);
        r7.setData(r0);
        v.r().v(r7);
        return;
    L8:
        PlatformPermissionModuleData r8 = u();
        com.yy.hiyo.login.base.b r1 = null;
        if (r8 == null) goto L11;
        CheckStatus r9 = r8.facebookState;
    L12:
        m.l(this.a, "requestFacebookPermission " + r9, new Object[0]);
        if (r9 == null) goto L15;
        Integer r10 = Integer.valueOf(r9.permissionState);
    L16:
        int r2 = CheckStatus.UNAUTH;
        if (r10 != null) goto L20;
    L25:
        int r3 = CheckStatus.EXPIRE;
        if (r10 != null) goto L29;
        return;
    L29:
        if (r10.intValue() != r3) goto L34;
        ((com.yy.appbase.kvomodule.module.b) e.i(com.yy.appbase.kvomodule.module.b.class)).D(this.j);
        return;
    L34:
        return;
    L20:
        if (r10.intValue() != r2) goto L25;
        com.yy.appbase.kvomodule.module.b r11 = (com.yy.appbase.kvomodule.module.b) e.i(com.yy.appbase.kvomodule.module.b.class);
        com.yy.hiyo.relation.findfriend.c r4 = this.h;
        if (r4 == null) goto L24;
        r1 = r4.c();
    L24:
        r11.W(r1);
        return;
    L15:
        r10 = null;
        goto L16
    L11:
        r9 = null;
        goto L12
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.c
    public void Xt(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        com.yy.appbase.permission.helper.e.E(r2, new d(this));
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.c
    public void dx() {
        if (com.yy.appbase.account.b.r() == false) goto L5;
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_GUEST_LOGIN_WITH_TYPE;
        Bundle r1 = new Bundle();
        r1.putInt("key_login_type", 7);
        r1.putInt("key_login_source", 6);
        r0.setData(r1);
        v.r().v(r0);
        return;
    L5:
        ((com.yy.appbase.kvomodule.module.b) e.i(com.yy.appbase.kvomodule.module.b.class)).i(null);
    }

    @NotNull
    public FindFriendModuleData p() {
        return this.i;
    }
}
