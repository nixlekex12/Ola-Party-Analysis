package com.yy.hiyo.relation.findfriend.v2;

import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.CheckStatus;
import com.yy.appbase.kvo.moduledata.PlatformPermissionModuleData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.model.NetCheckUpload;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleModuleData;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleSource;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.relation.findfriend.v2.data.i;
import com.yy.hiyo.relation.findfriend.v2.data.n;
import com.yy.hiyo.relation.findfriend.v2.data.o;
import com.yy.hiyo.share.base.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FindFriendControllerV2 extends l implements com.yy.hiyo.relation.findfriend.b, f {

    @NotNull
    private final String a;
    private boolean b;
    private boolean c;
    private boolean d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @Nullable
    private FindFriendWindowV2 k;

    @NotNull
    private final j l;

    @NotNull
    private final j m;

    public static final class a implements com.yy.appbase.common.e<Boolean> {
        final /* synthetic */ FindFriendControllerV2 a;

        a(FindFriendControllerV2 r1) {
            this.a = r1;
        }

        public void a(@Nullable Boolean r4) {
            FindFriendControllerV2 r0 = this.a;
            if (r4 == null) goto L5;
            boolean r5 = r4.booleanValue();
        L6:
            FindFriendControllerV2.JO(r0, r5);
            m.l(FindFriendControllerV2.AO(this.a), "check has contact permission: " + FindFriendControllerV2.xO(this.a), new Object[0]);
            FindFriendControllerV2.uO(this.a);
            return;
        L5:
            r5 = false;
            goto L6
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(Boolean r1) {
            a(r1);
        }
    }

    public static final class b implements com.yy.appbase.common.e<Boolean> {
        final /* synthetic */ FindFriendControllerV2 a;

        b(FindFriendControllerV2 r1) {
            this.a = r1;
        }

        public void a(@Nullable Boolean r6) {
            com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(5);
            Message r1 = Message.obtain();
            r1.what = com.yy.socialplatformbase.b.j;
            Boolean r2 = null;
            if (r0 == null) goto L5;
            Object r3 = r0.k(r1);
        L7:
            if ((r3 instanceof Boolean) == false) goto L10;
            r2 = (Boolean) r3;
        L10:
            if (com.yy.appbase.extension.a.a(r2) == true) goto L16;
            CheckStatus r4 = FindFriendControllerV2.wO(this.a);
            if (com.yy.appbase.extension.a.a(r6) == false) goto L14;
            int r5 = CheckStatus.EXPIRE;
        L15:
            r4.setValue("permissionState", Integer.valueOf(r5));
            goto L16
        L14:
            r5 = CheckStatus.UNAUTH;
        L16:
            FindFriendControllerV2 r7 = this.a;
            if (com.yy.appbase.extension.a.a(r6) == true) goto L19;
        L21:
            boolean r8 = false;
        L22:
            FindFriendControllerV2.KO(r7, r8);
            m.l(FindFriendControllerV2.AO(this.a), "check has fb permission: " + com.yy.appbase.extension.a.a(r6) + ' ' + com.yy.appbase.extension.a.a(r2), new Object[0]);
            FindFriendControllerV2.vO(this.a);
            return;
        L19:
            if (com.yy.appbase.extension.a.a(r2) == false) goto L21;
            r8 = true;
            goto L22
        L5:
            r3 = null;
            goto L7
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(Boolean r1) {
            a(r1);
        }
    }

    public static final class c implements com.yy.appbase.service.callback.a {
        final /* synthetic */ FindFriendControllerV2 a;

        c(FindFriendControllerV2 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a
        public void a(@Nullable NetCheckUpload r1) {
            FindFriendControllerV2.MO(this.a);
        }

        @Override // com.yy.appbase.service.callback.a
        public void onError(int r4, @Nullable String r5) {
            m.d(FindFriendControllerV2.AO(this.a), "checkUploadContacts onError code: " + r4 + " , msg: " + r5, new Object[0]);
        }
    }

    public static final class d implements INetRespCallback<NetCheckUpload> {
        final /* synthetic */ FindFriendControllerV2 a;

        d(FindFriendControllerV2 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable g<?> r1, @Nullable Exception r2, int r3) {
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r1, @Nullable BaseResponseBean<NetCheckUpload> r2, int r3) {
            if (r2 == null) goto L4;
            Boolean r4 = Boolean.valueOf(r2.isSuccess());
        L6:
            if (com.yy.appbase.extension.a.a(r4) == false) goto L9;
            FindFriendControllerV2.NO(this.a);
            return;
        L9:
            return;
        L4:
            r4 = null;
            goto L6
        }
    }

    public static final class e implements com.yy.appbase.common.e<Boolean> {
        final /* synthetic */ FindFriendControllerV2 a;

        e(FindFriendControllerV2 r1) {
            this.a = r1;
        }

        public void a(@Nullable Boolean r5) {
            FindFriendControllerV2 r0 = this.a;
            if (r5 == null) goto L5;
            boolean r6 = r5.booleanValue();
        L6:
            FindFriendControllerV2.LO(r0, r6);
            m.l(FindFriendControllerV2.AO(this.a), "check has zalo permission: " + FindFriendControllerV2.zO(this.a), new Object[0]);
            FindFriendControllerV2 r7 = this.a;
            FindFriendControllerV2.HO(r7, FindFriendControllerV2.xO(r7), FindFriendControllerV2.yO(this.a), FindFriendControllerV2.zO(this.a), true);
            return;
        L5:
            r6 = false;
            goto L6
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(Boolean r1) {
            a(r1);
        }
    }

    public FindFriendControllerV2(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.a = "FindFriendControllerV2";
        LazyThreadSafetyMode r3 = LazyThreadSafetyMode.NONE;
        this.f = k.a(r3, FindFriendControllerV2$permissionModule$2.INSTANCE);
        this.g = k.a(r3, FindFriendControllerV2$permissionModuleData$2.INSTANCE);
        this.h = k.a(r3, new FindFriendControllerV2$contactState$2(this));
        this.i = k.a(r3, new FindFriendControllerV2$facebookState$2(this));
        this.j = k.a(r3, new FindFriendControllerV2$zaloState$2(this));
        this.l = k.a(r3, FindFriendControllerV2$contactPage$2.INSTANCE);
        this.m = k.a(r3, FindFriendControllerV2$recommendFriendPage$2.INSTANCE);
        registerMessage(com.yy.hiyo.im.m.B);
    }

    public static final /* synthetic */ String AO(FindFriendControllerV2 r0) {
        return r0.a;
    }

    public static final /* synthetic */ PlatformPermissionModuleData BO(FindFriendControllerV2 r0) {
        return r0.YO();
    }

    public static final /* synthetic */ r.d CO(FindFriendControllerV2 r0) {
        return r0.ZO();
    }

    public static final /* synthetic */ void DO(FindFriendControllerV2 r0, List r1) {
        r0.bP(r1);
    }

    public static final /* synthetic */ void EO(FindFriendControllerV2 r0, List r1) {
        r0.cP(r1);
    }

    public static final /* synthetic */ void FO(FindFriendControllerV2 r0) {
        r0.dP();
    }

    public static final /* synthetic */ void GO(FindFriendControllerV2 r0) {
        r0.eP();
    }

    public static final /* synthetic */ void HO(FindFriendControllerV2 r0, boolean r1, boolean r2, boolean r3, boolean r4) {
        r0.gP(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void IO(FindFriendControllerV2 r0, r.d r1) {
        r0.iP(r1);
    }

    public static final /* synthetic */ void JO(FindFriendControllerV2 r0, boolean r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void KO(FindFriendControllerV2 r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void LO(FindFriendControllerV2 r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void MO(FindFriendControllerV2 r0) {
        r0.jP();
    }

    public static final /* synthetic */ void NO(FindFriendControllerV2 r0) {
        r0.kP();
    }

    private final void OO() {
        com.yy.base.event.kvo.a.a(VO(), this, "onContactPermissionChanged");
        if (com.yy.appbase.account.b.p() == true) goto L6;
        com.yy.base.event.kvo.a.a(WO(), this, "onFacebookPermissionChanged");
    L6:
        if (com.yy.appbase.account.b.t() == false) goto L9;
        com.yy.base.event.kvo.a.a(aP(), this, "onZaloPermissionChanged");
        return;
    }

    private final void PO() {
        XO().v0(getActivity(), VO().permissionState, new a(this));
    }

    private final void QO() {
        if (com.yy.appbase.account.b.p() == false) goto L5;
        this.c = false;
        TO();
        return;
    L5:
        XO().I(WO().permissionState, new b(this));
    }

    private final void RO() {
        if (VO().hasUpload == true) goto L6;
        XO().e(new c(this));
        return;
    }

    private final void SO() {
        if (WO().hasUpload == true) goto L6;
        XO().n0(new d(this));
        return;
    }

    private final void TO() {
        if (com.yy.appbase.account.b.t() == false) goto L5;
        XO().g0(aP().permissionState, new e(this));
        return;
    L5:
        this.d = false;
        gP(this.b, this.c, false, true);
    }

    private final r.d UO() {
        return (r.d) this.l.getValue();
    }

    private final CheckStatus VO() {
        return (CheckStatus) this.h.getValue();
    }

    private final CheckStatus WO() {
        return (CheckStatus) this.i.getValue();
    }

    private final com.yy.appbase.kvomodule.module.b XO() {
        return (com.yy.appbase.kvomodule.module.b) this.f.getValue();
    }

    private final PlatformPermissionModuleData YO() {
        return (PlatformPermissionModuleData) this.g.getValue();
    }

    private final r.d ZO() {
        return (r.d) this.m.getValue();
    }

    private final CheckStatus aP() {
        return (CheckStatus) this.j.getValue();
    }

    private final void bP(List<com.yy.hiyo.relation.findfriend.v2.data.d> r5) {
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.hiyo.relation.findfriend.v2.data.e());
        String r2 = x0.k(R.string.title_find_friend_invite_contacts);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title…d_friend_invite_contacts)");
        r0.add(new o(r2));
        r0.addAll(r5);
        FindFriendWindowV2 r6 = this.k;
        if (r6 == null) goto L6;
        r6.xc(r0);
        return;
    }

    private final void cP(List<? extends e0> r8) {
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.hiyo.relation.findfriend.v2.data.k());
        r0.add(new com.yy.hiyo.relation.findfriend.v2.data.e());
        if (this.c == false) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (this.d == false) goto L11;
    L13:
        boolean r4 = false;
    L14:
        boolean r5 = this.b;
        if (r5 == false) goto L19;
        if (r1 == true) goto L19;
        if (r4 == true) goto L19;
        List<com.yy.hiyo.share.base.a> r2 = ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).r0(this);
        Intrinsics.checkNotNullExpressionValue(r2, "shareChannels");
        r0.add(new com.yy.hiyo.relation.findfriend.v2.data.l(r2, true));
        Object r3 = new com.yy.hiyo.relation.findfriend.v2.data.e();
    L20:
        r0.add(r3);
        r0.addAll(r8);
        FindFriendWindowV2 r9 = this.k;
        if (r9 == null) goto L24;
        r9.setDataList(r0);
    L24:
        if (this.b == false) goto L26;
        fP(UO(), false);
    L26:
        com.yy.hiyo.relation.findfriend.v2.a.a.h();
        return;
    L19:
        r0.add(new n(true ^ r5, r1, r4));
        r3 = new com.yy.hiyo.relation.findfriend.v2.data.m();
        goto L20
    L11:
        if (com.yy.appbase.account.b.t() == false) goto L13;
        r4 = true;
        goto L14
    L5:
        if (com.yy.appbase.account.b.p() == true) goto L7;
        r1 = true;
        goto L9
    }

    private final void dP() {
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.hiyo.relation.findfriend.v2.data.k());
        com.yy.hiyo.relation.findfriend.v2.data.e r1 = new com.yy.hiyo.relation.findfriend.v2.data.e();
        r0.add(r1);
        if (this.c == false) goto L5;
    L7:
        boolean r2 = false;
    L9:
        if (this.d == false) goto L11;
    L13:
        boolean r5 = false;
    L14:
        boolean r6 = this.b;
        if (r6 == false) goto L19;
        if (r2 == true) goto L19;
        if (r5 == true) goto L19;
        List<com.yy.hiyo.share.base.a> r3 = ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).r0(this);
        Intrinsics.checkNotNullExpressionValue(r3, "shareChannels");
        r0.add(new com.yy.hiyo.relation.findfriend.v2.data.l(r3, false));
    L20:
        r0.add(r1);
        FindFriendWindowV2 r4 = this.k;
        if (r4 == null) goto L24;
        r4.setDataList(r0);
    L24:
        if (this.b == false) goto L26;
        fP(UO(), true);
        return;
    L26:
        iP(ZO());
        return;
    L19:
        r0.add(new i(!r6, r2, r5));
        goto L20
    L11:
        if (com.yy.appbase.account.b.t() == false) goto L13;
        r5 = true;
        goto L14
    L5:
        if (com.yy.appbase.account.b.p() == true) goto L7;
        r2 = true;
        goto L9
    }

    private final void eP() {
        com.yy.hiyo.relation.findfriend.v2.data.g r2 = new com.yy.hiyo.relation.findfriend.v2.data.g(!com.yy.appbase.account.b.p(), com.yy.appbase.account.b.t());
        FindFriendWindowV2 r0 = this.k;
        if (r0 == null) goto L6;
        r0.setDataList(kotlin.collections.r.e(r2));
        return;
    }

    private final void fP(r.d r4, final boolean r5) {
        com.yy.hiyo.relation.findfriend.v2.c r0 = (com.yy.hiyo.relation.findfriend.v2.c) ServiceManagerProxy.getService(com.yy.hiyo.relation.findfriend.v2.c.class);
        if (r0 == null) goto L6;
        r0.NL(r4, new FindFriendControllerV2$requestContacts$1(r5, this), new FindFriendControllerV2$requestContacts$2(r5, this));
        return;
    }

    private final void gP(boolean r8, boolean r9, boolean r10, final boolean r11) {
        com.yy.hiyo.relation.findfriend.v2.c r1 = (com.yy.hiyo.relation.findfriend.v2.c) ServiceManagerProxy.getService(com.yy.hiyo.relation.findfriend.v2.c.class);
        if (r1 == null) goto L6;
        r1.PG(r8, r9, r10, new FindFriendControllerV2$requestHagoFriends$1(this, r11), new FindFriendControllerV2$requestHagoFriends$2(this, r11));
        return;
    }

    static /* synthetic */ void hP(FindFriendControllerV2 r0, boolean r1, boolean r2, boolean r3, boolean r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = false;
    L5:
        r0.gP(r1, r2, r3, r4);
    }

    private final void iP(r.d r7) {
        com.yy.hiyo.bbs.base.service.f r0 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r0 == null) goto L7;
        DiscoverPeopleModuleData r1 = r0.M();
        if (r1 == null) goto L7;
        com.yy.base.event.kvo.a.h(r1, this, "onRecommendFriendsChanged");
        com.yy.base.event.kvo.a.a(r1, this, "onRecommendFriendsChanged");
    L7:
        com.yy.hiyo.bbs.base.service.f r2 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r2 == null) goto L11;
        com.yy.hiyo.bbs.base.service.f.a.a(r2, DiscoverPeopleSource.HOME_RECOMMEND, null, null, 6, null);
        return;
    }

    private final void jP() {
        if (VO().permissionState == CheckStatus.AUTH) goto L5;
    L9:
        m.l(this.a, "no need upload contacts, contact state: " + VO(), new Object[0]);
        return;
    L5:
        if (VO().checkNeedUpload.need == false) goto L9;
        if (VO().hasUpload == true) goto L9;
        m.l(this.a, "start upload contacts.", new Object[0]);
        XO().k0();
    }

    private final void kP() {
        if (WO().permissionState == CheckStatus.AUTH) goto L5;
    L9:
        m.l(this.a, "no need upload fb friends , fb state: " + WO(), new Object[0]);
        return;
    L5:
        if (WO().checkNeedUpload.need == false) goto L9;
        if (WO().hasUpload == true) goto L9;
        m.l(this.a, "start upload facebook friends.", new Object[0]);
        XO().r();
    }

    private final void lP() {
        com.yy.base.event.kvo.a.h(VO(), this, "onContactPermissionChanged");
        com.yy.base.event.kvo.a.h(WO(), this, "onFacebookPermissionChanged");
        com.yy.base.event.kvo.a.h(aP(), this, "onZaloPermissionChanged");
        com.yy.hiyo.bbs.base.service.f r0 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r0 == null) goto L8;
        DiscoverPeopleModuleData r1 = r0.M();
        if (r1 == null) goto L9;
        com.yy.base.event.kvo.a.h(r1, this, "onRecommendFriendsChanged");
        return;
    L9:
        return;
    }

    public static final /* synthetic */ void tO(FindFriendControllerV2 r0) {
        r0.OO();
    }

    public static final /* synthetic */ void uO(FindFriendControllerV2 r0) {
        r0.QO();
    }

    public static final /* synthetic */ void vO(FindFriendControllerV2 r0) {
        r0.TO();
    }

    public static final /* synthetic */ CheckStatus wO(FindFriendControllerV2 r0) {
        return r0.WO();
    }

    public static final /* synthetic */ boolean xO(FindFriendControllerV2 r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean yO(FindFriendControllerV2 r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean zO(FindFriendControllerV2 r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.share.base.f
    @NotNull
    public String cE() {
        return "new_play_with_friends";
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        if (r4 == false) goto L13;
        FindFriendWindowV2 r5 = this.k;
        if (r5 == null) goto L14;
        this.mWindowMgr.p(false, r5);
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r3.what != com.yy.hiyo.im.m.B) goto L7;
        r4 = true;
        goto L8
    }

    @Override // com.yy.hiyo.relation.findfriend.b
    public void i9() {
        FragmentActivity r1 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r1, "activity");
        FindFriendWindowV2 r0 = new FindFriendWindowV2(r1, this);
        this.k = r0;
        this.mWindowMgr.r(r0, true);
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public final void onContactPermissionChanged(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        if (r8.i() == false) goto L5;
        return;
    L5:
        Integer r9 = (Integer) r8.n(Integer.valueOf(CheckStatus.UNCHECK));
        int r0 = CheckStatus.AUTH;
        if (r9 != null) goto L9;
    L11:
        boolean r10 = false;
    L12:
        this.b = r10;
        m.l(this.a, "onContactPermissionChanged hasPermission: " + this.b, new Object[0]);
        if (this.b == true) goto L15;
        return;
    L15:
        if (VO().checkNeedUpload.need == false) goto L17;
        jP();
    L18:
        hP(this, this.b, this.c, this.d, false, 8, null);
        return;
    L17:
        RO();
        goto L18
    L9:
        if (r9.intValue() != r0) goto L11;
        r10 = true;
        goto L12
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public final void onFacebookPermissionChanged(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        if (r8.i() == false) goto L5;
        return;
    L5:
        Integer r9 = (Integer) r8.n(Integer.valueOf(CheckStatus.UNCHECK));
        int r0 = CheckStatus.AUTH;
        if (r9 != null) goto L9;
    L11:
        boolean r10 = false;
    L12:
        this.c = r10;
        m.l(this.a, "onFacebookPermissionChanged hasPermission: " + this.c + ' ' + WO().checkNeedUpload.need, new Object[0]);
        if (this.c == true) goto L15;
        return;
    L15:
        if (WO().checkNeedUpload.need == false) goto L17;
        kP();
    L18:
        hP(this, this.b, this.c, this.d, false, 8, null);
        return;
    L17:
        SO();
        goto L18
    L9:
        if (r9.intValue() != r0) goto L11;
        r10 = true;
        goto L12
    }

    @KvoMethodAnnotation(name = "homeRecommendPeopleList", sourceClass = DiscoverPeopleModuleData.class)
    public final void onRecommendFriendsChanged(@NotNull com.yy.base.event.kvo.b r11) {
        Intrinsics.checkNotNullParameter(r11, "event");
        if (r11.i() == false) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.list.a r12 = (com.yy.base.event.kvo.list.a) r11.o();
        if (r12 != null) goto L8;
    L11:
        boolean r0 = true;
    L12:
        if (r0 == false) goto L14;
        return;
    L14:
        ArrayList r1 = new ArrayList();
        Iterator<T> r13 = r12.iterator();
    L16:
        if (r13.hasNext() == false) goto L27;
        com.yy.hiyo.bbs.base.bean.o r2 = (com.yy.hiyo.bbs.base.bean.o) r13.next();
        long r3 = r2.a().uid;
        String r4 = r2.a().avatar;
        if (r4 != null) goto L20;
        String r6 = "";
    L21:
        String r5 = r2.a().nick;
        if (r5 != null) goto L24;
        String r7 = "";
    L25:
        String r8 = r6;
        String r9 = r7;
        kotlin.collections.r.A(r1, kotlin.collections.r.e(new com.yy.hiyo.relation.findfriend.v2.data.j(r3, r8, r9, r2.getReason(), r2.b())));
        goto L16
    L24:
        r7 = r5;
        goto L25
    L20:
        r6 = r4;
        goto L21
    L27:
        if (r1.isEmpty() == false) goto L29;
        return;
    L29:
        com.yy.hiyo.bbs.base.service.f r14 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r14 == null) goto L34;
        DiscoverPeopleModuleData r15 = r14.M();
        if (r15 == null) goto L34;
        com.yy.base.event.kvo.a.h(r15, this, "onRecommendFriendsChanged");
    L34:
        String r10 = x0.k(R.string.title_find_friend_recommend_to_you);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.title…_friend_recommend_to_you)");
        o r16 = new o(r10);
        ArrayList r17 = new ArrayList();
        r17.add(r16);
        r17.addAll(r1);
        FindFriendWindowV2 r18 = this.k;
        if (r18 == null) goto L41;
        r18.xc(r17);
        return;
    L41:
        return;
    L8:
        if (r12.isEmpty() == true) goto L11;
        r0 = false;
        goto L12
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r1) {
        super.onWindowAttach(r1);
        PO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.k = null;
        lP();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        FindFriendWindowV2 r2 = this.k;
        if (r2 == null) goto L6;
        r2.showLoading();
        return;
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public final void onZaloPermissionChanged(@NotNull com.yy.base.event.kvo.b r10) {
        Intrinsics.checkNotNullParameter(r10, "event");
        if (r10.i() == false) goto L5;
        return;
    L5:
        Integer r11 = (Integer) r10.n(Integer.valueOf(CheckStatus.UNCHECK));
        int r0 = CheckStatus.AUTH;
        if (r11 != null) goto L9;
    L11:
        boolean r12 = false;
    L12:
        this.d = r12;
        m.l(this.a, "onZaloPermissionChanged hasPermission: " + this.b, new Object[0]);
        if (aP().permissionState != CheckStatus.AUTH) goto L15;
        aP().setValue("hasUpload", Boolean.TRUE);
    L15:
        hP(this, this.b, this.c, this.d, false, 8, null);
        return;
    L9:
        if (r11.intValue() != r0) goto L11;
        r12 = true;
        goto L12
    }
}
