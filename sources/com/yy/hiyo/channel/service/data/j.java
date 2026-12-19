package com.yy.hiyo.channel.service.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.FamilyGateInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import net.ihago.ymicro.srv.fmgrowup.GetFamilyGrowUpInfoReq;
import net.ihago.ymicro.srv.fmgrowup.GetFamilyGrowUpInfoRes;

/* JADX INFO: loaded from: classes7.dex */
public class j extends com.yy.hiyo.channel.service.a implements com.yy.hiyo.channel.base.service.y {
    private final com.yy.hiyo.channel.service.data.f d;
    private com.yy.hiyo.channel.service.request.a f;
    private final HashMap<String, Object> g;
    private final HashMap<String, Object> h;
    private List<WeakReference<com.yy.hiyo.channel.base.service.y.g>> i;
    private com.yy.hiyo.channel.module.endpage.data.d j;
    private com.yy.hiyo.channel.base.bean.o k;

    class a implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l b;
        final /* synthetic */ j c;

        a(j r1, int r2, com.yy.hiyo.channel.base.service.y.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.Mi(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateGuestSpeakLimit errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).J(this.c.Eg(), this.a, -1);
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.Hi(this.c));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateGuestSpeakLimit success:%d", new Object[]{Integer.valueOf(this.a)});
            return;
        }
    }

    class b implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l c;
        final /* synthetic */ j d;

        b(j r1, int r2, int r3, com.yy.hiyo.channel.base.service.y.l r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.c;
            if (r0 == null) goto L6;
            r0.a(j.Pi(this.d).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.d.Eg() + ",updateChannelPostSyncContent errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.d).L(this.d.Eg(), this.a, this.b);
            com.yy.hiyo.channel.base.service.y.l r0 = this.c;
            if (r0 == null) goto L6;
            r0.b(j.Ni(this.d));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.d.Eg() + ",updateChannelPostSyncContent success:%s", new Object[]{Integer.valueOf(this.b)});
            return;
        }
    }

    class c implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l d;
        final /* synthetic */ j e;

        c(j r1, int r2, int r3, int r4, com.yy.hiyo.channel.base.service.y.l r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.d;
            if (r0 == null) goto L6;
            r0.a(j.Ri(this.e).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.e.Eg() + ",updateChannelPostSyncContent errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.e).M(this.e.Eg(), this.a, this.b, this.c);
            com.yy.hiyo.channel.base.service.y.l r0 = this.d;
            if (r0 == null) goto L6;
            r0.b(j.Qi(this.e));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.e.Eg() + ",updateChannelPostSyncContent success:%s", new Object[]{Integer.valueOf(this.b)});
            return;
        }
    }

    class d implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l c;
        final /* synthetic */ j d;

        d(j r1, String r2, int r3, com.yy.hiyo.channel.base.service.y.l r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.c;
            if (r0 == null) goto L6;
            r0.a(j.Vi(this.d).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.d.Eg() + ",updateJoinMode errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.c;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.c;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.d).U(this.d.Eg(), this.a, "", this.b, -1);
            com.yy.hiyo.channel.base.service.y.l r0 = this.c;
            if (r0 == null) goto L6;
            r0.b(j.Ui(this.d));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.d.Eg() + ",updateJoinMode success:%d password:%s", new Object[]{Integer.valueOf(this.b), this.a});
            return;
        }
    }

    class e implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l b;
        final /* synthetic */ j c;

        e(j r1, boolean r2, com.yy.hiyo.channel.base.service.y.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.cj(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updatePrivacyMode errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void d() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.d();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void f(String r2) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.f(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).c0(this.c.Eg(), this.a);
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.Yi(this.c));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updatePrivacyMode success:%d", new Object[]{Integer.valueOf(this.a ? 1 : 0)});
            return;
        }
    }

    class f implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l a;
        final /* synthetic */ String b;
        final /* synthetic */ j c;

        f(j r1, com.yy.hiyo.channel.base.service.y.l r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(j.rj(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateJoinMode errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(j.mj(this.c));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateJoinMode success: lightEffect:%s", new Object[]{this.b});
            return;
        }
    }

    class g implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l b;
        final /* synthetic */ j c;

        g(j r1, int r2, com.yy.hiyo.channel.base.service.y.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.xj(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateRoleJoinMode errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void d() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.d();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void f(String r2) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.f(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).d0(this.c.Eg(), this.a);
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.wj(this.c));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateRoleJoinMode success:%d", new Object[]{Integer.valueOf(this.a)});
            return;
        }
    }

    class h implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ FamilyGateInfo a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.k b;
        final /* synthetic */ j c;

        h(j r1, FamilyGateInfo r2, com.yy.hiyo.channel.base.service.y.k r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.k r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.Aj(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateannouncement errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).R(this.c.Eg(), this.a);
            com.yy.hiyo.channel.base.service.y.k r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.zj(this.c));
            return;
        }
    }

    class i implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l b;
        final /* synthetic */ j c;

        i(j r1, int r2, com.yy.hiyo.channel.base.service.y.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.Hj(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateOpenVoiceChatMode errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void d() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.d();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void f(String r2) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.f(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).a0(this.c.Eg(), this.a);
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.Ej(this.c));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateOpenVoiceChatMode success:%d", new Object[]{Integer.valueOf(this.a)});
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.data.j$j, reason: collision with other inner class name */
    class C1684j implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l b;
        final /* synthetic */ j c;

        C1684j(j r1, ArrayList r2, com.yy.hiyo.channel.base.service.y.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.Sj(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateTag errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void d() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.d();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void f(String r2) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.f(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).g0(this.c.Eg(), this.a);
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.Oj(this.c));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateTag success:%s", new Object[]{this.a});
            return;
        }
    }

    class k implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.m b;
        final /* synthetic */ j c;

        k(j r1, String r2, com.yy.hiyo.channel.base.service.y.m r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.m r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.Fi(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateName errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void d() {
            com.yy.hiyo.channel.base.service.y.m r0 = this.b;
            if (r0 == null) goto L6;
            r0.d();
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",limitNoToast", new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.m r0 = this.b;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void f(String r4) {
            com.yy.hiyo.channel.base.service.y.m r0 = this.b;
            if (r0 == null) goto L6;
            r0.c(r4);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateLimit:%s", new Object[]{r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void g(@Nullable String r2) {
            j.Zh(this.c).B(r2);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).V(this.c.Eg(), this.a, -1);
            com.yy.hiyo.channel.base.service.y.m r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.bi(this.c));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",renameSuccess:%s", new Object[]{this.a});
            return;
        }
    }

    class l implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.d a;
        final /* synthetic */ j b;

        l(j r1, com.yy.hiyo.channel.base.service.y.d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(String r2, int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(String r2, ChannelDetailInfo r3) {
            com.yy.hiyo.channel.base.service.y.d r0 = this.a;
            if (r0 == null) goto L9;
            if (r3 == null) goto L6;
            ChannelInfo r4 = r3.baseInfo;
        L7:
            r0.b(r2, r4);
            return;
        L6:
            r4 = null;
            goto L7
        }
    }

    class m implements com.yy.appbase.service.callback.t {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.base.callback.a b;
        final /* synthetic */ j c;

        m(j r1, String r2, com.yy.base.callback.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ Unit c(com.yy.base.callback.a r0, String r1, String r2) {
            return e(r0, r1, r2);
        }

        private void d(final String r4) {
            com.yy.base.logger.m.l("FTRoomGroupDataService", "isSameRegion chanelRegion: %s, userRegion: %s", new Object[]{this.a, r4});
            final com.yy.base.callback.a r0 = this.b;
            final String r1 = this.a;
            com.yy.hiyo.mvp.base.a.d(new com.yy.hiyo.channel.service.data.k(r0, r1, r4));
        }

        private static /* synthetic */ Unit e(com.yy.base.callback.a r0, String r1, String r2) {
            r0.onResponse(Boolean.valueOf(com.yy.appbase.util.r.b(r1, r2)));
            return null;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
            d("");
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r2) {
            if (r2 != null) goto L4;
        L6:
            String r3 = "";
        L7:
            d(r3);
            return;
        L4:
            if (r2.isEmpty() == true) goto L6;
            r3 = r2.get(0).region;
            goto L7
        }
    }

    class n implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.j a;
        final /* synthetic */ String b;
        final /* synthetic */ j c;

        n(j r1, com.yy.hiyo.channel.base.service.y.j r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.j r6 = this.a;
            if (r6 == null) goto L6;
            r6.onError(r3, r4);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateGroupChatBg error:%d,%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            com.yy.hiyo.channel.base.service.y.j r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess();
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateGroupChatBg success:%s", new Object[]{this.b});
            return;
        }
    }

    class o implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.j a;
        final /* synthetic */ j b;

        o(j r1, com.yy.hiyo.channel.base.service.y.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.j r6 = this.a;
            if (r6 == null) goto L6;
            r6.onError(r3, r4);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.b.Eg() + ",clearGroupChatBg error:%d,%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.b).j(this.b.Eg());
            com.yy.hiyo.channel.base.service.y.j r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess();
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.b.Eg() + ",clearGroupChatBg success", new Object[0]);
            return;
        }
    }

    class p implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.yy.appbase.callback.b b;
        final /* synthetic */ j c;

        p(j r1, boolean r2, com.yy.appbase.callback.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            com.yy.appbase.callback.b r0 = this.b;
            if (r0 == null) goto L6;
            r0.W8(r2, r3, r4);
            return;
        }

        public void a(Boolean r3, Object... r4) {
            j.Zh(this.c).b0(this.c.Eg(), this.a);
            com.yy.appbase.callback.b r5 = this.b;
            if (r5 == null) goto L6;
            r5.O1(r3, new Object[0]);
            return;
        }
    }

    class q extends com.yy.hiyo.proto.callback.k<GetFamilyGrowUpInfoRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.a g;
        final /* synthetic */ j h;

        q(j r1, com.yy.hiyo.channel.base.service.y.a r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetFamilyGrowUpInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
            this.g.onError();
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetFamilyGrowUpInfoRes) r1, r2, r4);
        }

        public void x(@NonNull GetFamilyGrowUpInfoRes r4, long r5, String r7) {
            super.w(r4, r5, r7);
            j.Uj(this.h, new com.yy.hiyo.channel.base.bean.o(r4.growup_info.level.longValue(), r4.growup_info.medal_icon, r4.is_show.booleanValue()));
            this.g.a(r4.growup_info.level.longValue(), r4.growup_info.medal_icon);
        }
    }

    class r implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.n a;
        final /* synthetic */ boolean b;
        final /* synthetic */ j c;

        r(j r1, com.yy.hiyo.channel.base.service.y.n r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.n r6 = this.a;
            if (r6 == null) goto L6;
            r6.onError(r3, r4);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateGroupChatBg error:%d,%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            if (this.a == null) goto L6;
            j.Zh(this.c).W(this.c.Eg(), this.b);
            this.a.onSuccess();
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateNoShowInPublic success:%s", new Object[]{Boolean.valueOf(this.b)});
            return;
        }
    }

    class s implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.h b;
        final /* synthetic */ j c;

        s(j r1, String r2, com.yy.hiyo.channel.base.service.y.h r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.h r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.ij(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateAvatar errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).e0(this.c.Eg(), this.a);
            com.yy.hiyo.channel.base.service.y.h r0 = this.b;
            if (r0 == null) goto L6;
            r0.onSuccess(this.a);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateAvatarSuccess:%s", new Object[]{this.a});
            return;
        }
    }

    class t implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.h b;
        final /* synthetic */ j c;

        t(j r1, String r2, com.yy.hiyo.channel.base.service.y.h r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.h r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.Tj(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateAvatar errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).I(this.c.Eg(), this.a);
            com.yy.hiyo.channel.base.service.y.h r0 = this.b;
            if (r0 == null) goto L6;
            r0.onSuccess(this.a);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateAvatarSuccess:%s", new Object[]{this.a});
            return;
        }
    }

    class u implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.i a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ j d;

        u(j r1, com.yy.hiyo.channel.base.service.y.i r2, int r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.i r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(j.Wj(this.d).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.d.Eg() + ",updateCategory errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.i r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(j.dk(this.d).e(), 400, "onFailUnauthorized", null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void d() {
            com.yy.hiyo.channel.base.service.y.i r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(j.Zj(this.d).e(), 400, "limitNoToast", null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.i r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(j.jk(this.d).e(), 400, "onContainSensitiveWord", null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void f(String r2) {
            com.yy.hiyo.channel.base.service.y.i r0 = this.a;
            if (r0 == null) goto L6;
            r0.f(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void g(@Nullable String r5) {
            com.yy.hiyo.channel.base.service.y.i r6 = this.a;
            if (r6 == null) goto L6;
            r6.a(j.mk(this.d).e(), 400, "onRecommendTagUpdate", null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.d).H(this.d.Eg(), this.b, this.c);
            com.yy.hiyo.channel.base.service.y.i r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(this.d.Eg(), this.b, this.c);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.d.Eg() + ",updateCategory Success:%d %d", new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c)});
            return;
        }
    }

    class v implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l b;
        final /* synthetic */ j c;

        v(j r1, String r2, com.yy.hiyo.channel.base.service.y.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.fi(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateannouncement errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void d() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.d();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void f(String r2) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.f(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).h0(this.c.Eg(), this.a, -1);
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.ci(this.c));
            return;
        }
    }

    class w implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l b;
        final /* synthetic */ j c;

        w(j r1, String r2, com.yy.hiyo.channel.base.service.y.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.hi(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateIntro errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void d() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.d();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void f(String r2) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.f(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).T(this.c.Eg(), this.a);
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.gi(this.c));
            return;
        }
    }

    class x implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l b;
        final /* synthetic */ j c;

        x(j r1, boolean r2, com.yy.hiyo.channel.base.service.y.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.oi(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",setOpenPartyPermission errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).Z(this.c.Eg(), this.a);
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.ki(this.c));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",setOpenPartyPermission success:%d", new Object[]{Boolean.valueOf(this.a)});
            return;
        }
    }

    class y implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l b;
        final /* synthetic */ j c;

        y(j r1, int r2, com.yy.hiyo.channel.base.service.y.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.ui(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateSpeakMode errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).f0(this.c.Eg(), this.a, -1);
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.si(this.c));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateSpeakMode success:%d", new Object[]{Integer.valueOf(this.a)});
            return;
        }
    }

    class z implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.l b;
        final /* synthetic */ j c;

        z(j r1, int r2, com.yy.hiyo.channel.base.service.y.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(j.Bi(this.c).e(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.c.Eg() + ",updateVoiceEnterMode errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void e() {
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.e();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            j.Zh(this.c).Q(this.c.Eg(), this.a, -1);
            com.yy.hiyo.channel.base.service.y.l r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(j.vi(this.c));
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.c.Eg() + ",updateVoiceEnterMode success:%d", new Object[]{Integer.valueOf(this.a)});
            return;
        }
    }

    public j(com.yy.hiyo.channel.base.service.j r3, final com.yy.hiyo.channel.service.data.l r4) {
        super(r3, r4);
        this.g = new HashMap();
        this.h = new HashMap();
        this.k = null;
        this.d = new com.yy.hiyo.channel.service.data.f(Eg(), r4, new com.yy.hiyo.channel.service.data.g(this, r4));
        this.f = new com.yy.hiyo.channel.service.request.a();
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Aj(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Bi(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Ej(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Fi(j r0) {
        return r0.a;
    }

    private static /* synthetic */ Unit Gk(com.yy.base.callback.a r1) {
        r1.onResponse(Boolean.TRUE);
        return null;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Hi(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Hj(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Mi(j r0) {
        return r0.a;
    }

    public static /* synthetic */ Unit Nh(com.yy.base.callback.a r0) {
        return Gk(r0);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Ni(j r0) {
        return r0.a;
    }

    private /* synthetic */ void Nk(long r3, com.yy.base.callback.a r5, String r6, ChannelInfo r7) {
        String r8 = r7.region.region;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "channel region: %s", new Object[]{r8});
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r3, new m(this, r8, r5));
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Oj(j r0) {
        return r0.a;
    }

    private /* synthetic */ com.yy.hiyo.channel.base.service.j Ok(com.yy.hiyo.channel.service.data.l r3) {
        ChannelInfo r4 = r3.b(Eg());
        if (r4 != null) goto L5;
        return null;
    L5:
        if (com.yy.base.utils.r.e(r4.getParentId()) == false) goto L7;
        return null;
    L7:
        if (p1.k(r4.getParentId(), r4.getChannelId()) == false) goto L9;
        return null;
    L9:
        return ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r4.getParentId());
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Pi(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Qi(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Ri(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Sj(j r0) {
        return r0.a;
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.j Th(j r0, com.yy.hiyo.channel.service.data.l r1) {
        return r0.Ok(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Tj(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Ui(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.bean.o Uj(j r0, com.yy.hiyo.channel.base.bean.o r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Vi(j r0) {
        return r0.a;
    }

    public static /* synthetic */ void Wh(j r0, long r1, com.yy.base.callback.a r3, String r4, ChannelInfo r5) {
        r0.Nk(r1, r3, r4, r5);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Wj(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Yi(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.service.data.f Zh(j r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Zj(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j bi(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j ci(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j cj(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j dk(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j fi(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j gi(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j hi(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j ij(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j jk(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j ki(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j mj(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j mk(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j oi(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j rj(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j si(j r0) {
        return r0.a;
    }

    private void tk(com.yy.hiyo.channel.base.service.y.d r7, boolean r8) {
        this.d.m(Eg(), null, new l(this, r7), true, r8);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j ui(j r0) {
        return r0.a;
    }

    private HashMap<String, Object> uk(Boolean r1) {
        if (r1.booleanValue() == false) goto L6;
        return this.g;
    L6:
        return this.h;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j vi(j r0) {
        return r0.a;
    }

    private <T> T vk(String r1, T r2, boolean r3) {
        T r4 = (T) uk(Boolean.valueOf(r3)).get(r1);
        if (r4 != null) goto L5;
    L8:
        return r2;
    L5:
        if (r4.getClass().isInstance(r2) == true) goto L7;
        if (r2 != null) goto L8;
    L7:
        return r4;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j wj(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j xj(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j zj(j r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public com.yy.hiyo.channel.base.bean.o A0() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void Bg(com.yy.hiyo.channel.base.bean.n r3, com.yy.hiyo.channel.base.service.y.c r4) {
        this.d.l(Eg(), r3, r4);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Bh(String r2, long r3) {
        this.d.D(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void C0(com.yy.hiyo.channel.base.service.y.c r8, boolean r9) {
        ChannelDetailInfo r0 = this.d.o(Eg());
        if (r0 == null) goto L11;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L11;
        if (r1.ownerUid <= 0) goto L11;
        if (r9 == true) goto L11;
        if (r8 == null) goto L13;
        r8.b(r1.gid, r0);
        return;
    L13:
        return;
    L11:
        this.d.m(Eg(), new com.yy.hiyo.channel.base.bean.n(false, r9), r8, false, true);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void D0(com.yy.hiyo.channel.base.service.y.g r4) {
        if (r4 == null) goto L23;
        List<WeakReference<com.yy.hiyo.channel.base.service.y.g>> r0 = this.i;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.size() <= 0) goto L25;
        Iterator<WeakReference<com.yy.hiyo.channel.base.service.y.g>> r1 = this.i.iterator();
    L10:
        if (r1.hasNext() == false) goto L26;
        WeakReference<com.yy.hiyo.channel.base.service.y.g> r2 = r1.next();
        if (r2 == null) goto L10;
        if (r2.get() != r4) goto L10;
        this.i.remove(r2);
        return;
    L26:
        return;
    L25:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void D2(String r3, Object r4) {
        Boolean r0 = Boolean.TRUE;
        if (uk(r0) == null) goto L6;
        uk(r0).put(r3, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void D5(String r4, com.yy.hiyo.channel.base.service.y.h r5) {
        this.f.j0(Eg(), r4, new s(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    @Nullable
    public Object Df() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void E0(int r7, String r8, int r9, com.yy.hiyo.channel.base.service.y.l r10) {
        this.f.c0(Eg(), r7, r8, r9, new d(this, r8, r7, r10));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public String F0() {
        return p1.I(U5(null).baseInfo.tag.getFirstTag().getTagId());
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public <T> T G0(String r2, T r3) {
        return (T) vk(r2, r3, true);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Gg(long r1, boolean r3, long r4) {
        this.d.i(Eg(), com.yy.appbase.account.b.n(), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void H5(com.yy.hiyo.channel.base.service.y.e r3) {
        this.f.M(Eg(), r3);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Hg(NotifyDataDefine.CreateGroup r1) {
        this.d.C();
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void L0(String r4, com.yy.hiyo.channel.base.service.y.m r5) {
        this.f.f0(Eg(), r4, new k(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Lh(boolean r2) {
        this.d.E(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void M0(Object r2) {
        if ((r2 instanceof com.yy.hiyo.channel.module.endpage.data.d) == false) goto L5;
        this.j = (com.yy.hiyo.channel.module.endpage.data.d) r2;
    L5:
        if (r2 != null) goto L8;
        this.j = null;
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void N1(com.yy.hiyo.channel.base.service.y.g r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        List<WeakReference<com.yy.hiyo.channel.base.service.y.g>> r0 = this.i;
        if (r0 != null) goto L7;
        this.i = new CopyOnWriteArrayList();
    L15:
        this.i.add(new WeakReference(r3));
        return;
    L7:
        Iterator<WeakReference<com.yy.hiyo.channel.base.service.y.g>> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L15;
        WeakReference<com.yy.hiyo.channel.base.service.y.g> r2 = r1.next();
        if (r2 == null) goto L9;
        if (r2.get() != r3) goto L9;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public boolean Nd() {
        return this.d.i0();
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void O0(String r3, com.yy.base.callback.a<Boolean> r4) {
        ArrayList<String> r0 = new ArrayList(1);
        r0.add(r3);
        df(r0, new com.yy.hiyo.channel.service.data.m(r4));
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Og(long r3) {
        this.d.X(Eg(), r3);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Pg(@NonNull List<UserInfo> r3) {
        this.d.Y(Eg(), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void T3(boolean r3) {
        com.yy.hiyo.channel.service.data.f r0 = this.d;
        if (r0 == null) goto L6;
        r0.O(Eg(), r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void Te(boolean r3) {
        com.yy.hiyo.channel.service.data.f r0 = this.d;
        if (r0 == null) goto L6;
        r0.b0(Eg(), r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void U3(com.yy.hiyo.channel.base.service.y.b r2) {
        this.d.F(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public ChannelDetailInfo U5(com.yy.hiyo.channel.base.service.y.c r4) {
        return this.d.n(Eg(), r4, false);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void V0(int r4, com.yy.hiyo.channel.base.service.y.l r5) {
        this.f.l0(Eg(), r4, new z(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void V5(int r4, int r5, com.yy.hiyo.channel.base.service.y.l r6) {
        this.f.p0(Eg(), r4, r5, new b(this, r5, r4, r6));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void Vf(com.yy.hiyo.channel.base.service.y.d r2) {
        tk(r2, true);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Wg(NotifyDataDefine.SetAnnouncement r6) {
        this.d.h0(Eg(), r6.announcement, r6.getSignalVer());
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void Xc(int r4, com.yy.hiyo.channel.base.service.y.l r5) {
        this.f.w0(Eg(), r4, new g(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Xg(NotifyDataDefine.SetGuestSpeakLimit r6) {
        this.d.J(Eg(), r6.guestSpeakLimit, r6.getSignalVer());
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void Y3(String r4, boolean r5, com.yy.hiyo.channel.base.service.y.l r6) {
        this.f.Z(Eg(), r4, r5, new v(this, r4, r6));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    @Nullable
    public ChannelDetailInfo a1() {
        ChannelDetailInfo r0 = this.d.o(Eg());
        if (r0 != null) goto L9;
        ChannelDetailInfo r1 = this.d.m(Eg(), null, null, false, true);
        boolean r2 = d1.g("pageautoswitch", false);
        boolean r3 = d1.g("pageautovoiceswitch", false);
        if (r2 == true) goto L8;
        if (r3 == true) goto L8;
        return r0;
    L8:
        return r1;
    L9:
        return r0;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void ah(NotifyDataDefine.SetJoinMode r8) {
        this.d.U(Eg(), r8.password, p1.I(r8.pwdToken), r8.joinmode, r8.getSignalVer());
        List<WeakReference<com.yy.hiyo.channel.base.service.y.g>> r0 = this.i;
        if (r0 == null) goto L12;
        Iterator<WeakReference<com.yy.hiyo.channel.base.service.y.g>> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L20;
        WeakReference<com.yy.hiyo.channel.base.service.y.g> r2 = r1.next();
        if (r2 == null) goto L6;
        com.yy.hiyo.channel.base.service.y.g r3 = r2.get();
        if (r3 == null) goto L6;
        r3.a(r8);
        goto L6
    L20:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void b8(int r7, int r8, boolean r9, @Nullable com.yy.hiyo.channel.base.service.y.i r10) {
        this.f.n0(Eg(), r7, r8, r9, new u(this, r10, r7, r8));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void bb(String r4, com.yy.hiyo.channel.base.service.y.j r5) {
        this.f.r0(Eg(), r4, new n(this, r5, r4));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void c5(com.yy.hiyo.channel.base.service.y.b r2) {
        this.d.h(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public <T> T d2(String r2, T r3) {
        return (T) vk(r2, r3, false);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void df(ArrayList<String> r4, com.yy.hiyo.channel.base.service.y.l r5) {
        if (r4 != null) goto L4;
    L8:
        r5.a(Eg(), -1, "", new Exception());
        return;
    L4:
        if (r4.size() <= 0) goto L8;
        this.f.y0(Eg(), r4, new C1684j(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.service.a
    public void dh(NotifyDataDefine.SetName r6) {
        this.d.V(Eg(), r6.name, r6.getSignalVer());
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void ec(String r4, com.yy.hiyo.channel.base.service.y.l r5) {
        this.f.s0(Eg(), r4, new f(this, r5, r4));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void ed(com.yy.hiyo.channel.base.service.y.j r4) {
        this.f.s(Eg(), new o(this, r4));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void f(FamilyGateInfo r4, com.yy.hiyo.channel.base.service.y.k r5) {
        this.f.r(Eg(), r4, new h(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void fb(com.yy.hiyo.channel.base.service.y.c r7) {
        this.d.m(Eg(), null, r7, false, true);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void g9(boolean r3) {
        com.yy.hiyo.channel.service.data.f r0 = this.d;
        if (r0 == null) goto L6;
        r0.K(Eg(), r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void h1(int r4, com.yy.hiyo.channel.base.service.y.l r5) {
        this.f.k0(Eg(), r4, new y(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void h8(int r4, com.yy.hiyo.channel.base.service.y.l r5) {
        this.f.d0(Eg(), r4, new a(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.service.a
    public void hh(NotifyDataDefine.SetSpeakMode r6) {
        this.d.f0(Eg(), r6.mode, r6.getSignalVer());
    }

    @Override // com.yy.hiyo.channel.service.a
    public void ih(NotifyDataDefine.SetVoiceEnterMode r6) {
        this.d.Q(Eg(), r6.voiceEnterMode, r6.getSignalVer());
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void k2(boolean r4, com.yy.hiyo.channel.base.service.y.l r5) {
        this.f.g0(Eg(), r4, new x(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void k4(String r4, com.yy.hiyo.channel.base.service.y.l r5) {
        this.f.e0(Eg(), r4, new w(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void k8(boolean r4, com.yy.hiyo.channel.base.service.y.l r5) {
        this.f.v0(Eg(), r4, new e(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void lf(int r4, com.yy.hiyo.channel.base.service.y.l r5) {
        this.f.u0(Eg(), r4, new i(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void o8(boolean r4, com.yy.appbase.callback.b<Boolean> r5) {
        this.f.x0(Eg(), r4, new p(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void od(String r4, com.yy.hiyo.channel.base.service.y.h r5) {
        this.f.b0(Eg(), r4, new t(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void q8(com.yy.hiyo.channel.base.service.y.f r3) {
        this.d.p(r3, false);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void qa(com.yy.hiyo.channel.base.service.y.d r2) {
        tk(r2, false);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void s2(int r10, int r11, int r12, com.yy.hiyo.channel.base.service.y.l r13) {
        this.f.o0(Eg(), r10, r11, r12, new c(this, r11, r10, r12, r13));
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r2, ChannelDetailInfo r3, com.yy.hiyo.channel.base.bean.x r4) {
        super.sh(r2, r3, r4);
        this.d.y(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void t7(boolean r4, com.yy.hiyo.channel.base.service.y.n r5) {
        this.f.t0(Eg(), r4, new r(this, r5, r4));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void ta(com.yy.hiyo.channel.base.service.y.a r4) {
        GetFamilyGrowUpInfoReq r0 = new GetFamilyGrowUpInfoReq.Builder().cid(this.a.e()).build();
        com.yy.hiyo.proto.r.o().H(r0, new q(this, r4));
    }

    @Override // com.yy.hiyo.channel.service.a
    public void uh() {
        this.d.A(Eg());
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void v3(com.yy.base.callback.a<Boolean> r3) {
        ArrayList<String> r0 = new ArrayList(1);
        r0.add("");
        df(r0, new com.yy.hiyo.channel.service.data.m(r3));
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void xa(String r3, Object r4) {
        Boolean r0 = Boolean.FALSE;
        if (uk(r0) == null) goto L6;
        uk(r0).put(r3, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        this.d.z();
        this.g.clear();
        super.xh();
    }

    public void xk(final long r4, final com.yy.base.callback.a<Boolean> r6) {
        if (a1() != null) goto L5;
    L8:
        qa(new com.yy.hiyo.channel.service.data.i(this, r4, r6));
        return;
    L5:
        if (r4 != a1().baseInfo.ownerUid) goto L8;
        com.yy.hiyo.mvp.base.a.d(new com.yy.hiyo.channel.service.data.h(r6));
    }

    @Override // com.yy.hiyo.channel.service.a
    public void yh(com.yy.hiyo.channel.base.bean.q r6) {
        int r0 = r6.b;
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.M) goto L10;
        NotifyDataDefine.SetVoiceOpenMode r7 = r6.c.P;
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.mode <= 0) goto L43;
        this.d.a0(Eg(), r7.mode);
        return;
    L43:
        return;
    L10:
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.L) goto L15;
        NotifyDataDefine.SetPrivacyMode r8 = r6.c.O;
        if (r8 == null) goto L45;
        this.d.c0(Eg(), r8.isPrivateMode);
        return;
    L45:
        return;
    L15:
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.K) goto L22;
        NotifyDataDefine.SetJoinChannelMode r9 = r6.c.N;
        if (r9 != null) goto L19;
        return;
    L19:
        if (r9.mode <= 0) goto L48;
        this.d.d0(Eg(), r9.mode);
        return;
    L48:
        return;
    L22:
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.C) goto L27;
        NotifyDataDefine.d r10 = r6.c.z;
        if (r10 == null) goto L50;
        this.d.P(Eg(), r10.a, r10.b);
        return;
    L50:
        return;
    L27:
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.b0) goto L32;
        NotifyDataDefine.ChannelShowPermit r11 = r6.c.Z;
        if (r11 == null) goto L52;
        this.d.N(Eg(), r11.channelShowPermit);
        return;
    L52:
        return;
    L32:
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.f) goto L54;
        NotifyDataDefine.LeaveNotify r12 = r6.c.b;
        ChannelDetailInfo r1 = this.a.x().a1();
        if (r12 == null) goto L55;
        if (r1 != null) goto L37;
        return;
    L37:
        if (r1.baseInfo.isGroupParty() == true) goto L39;
        return;
    L39:
        if (r12.user != r1.baseInfo.showUid) goto L58;
        this.d.S(Eg(), 0);
        return;
    L58:
        return;
    L55:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public boolean z0() {
        com.yy.hiyo.channel.base.service.j r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.R2() != null) goto L7;
        return false;
    L7:
        if (this.a.R2().yf() == null) goto L30;
        int r1 = this.a.R2().yf().mode;
        ABConfig<com.yy.appbase.abtest.i> r2 = com.yy.appbase.abtest.newab.d.s0;
        if (r2.matchB() == false) goto L11;
    L14:
        boolean r3 = true;
    L15:
        if (r1 != 1) goto L17;
    L23:
        boolean r4 = false;
    L24:
        if (r3 == false) goto L31;
        if (r4 == false) goto L32;
        return true;
    L32:
        return false;
    L31:
        return false;
    L17:
        if (r1 == 14) goto L23;
        if (r1 == 19) goto L23;
        if (r1 == 15) goto L23;
        r4 = true;
        goto L24
    L11:
        if (r2.matchC() == true) goto L14;
        r3 = false;
        goto L15
    L30:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.y
    public void zb(com.yy.hiyo.channel.base.service.y.c r9) {
        ChannelDetailInfo r0 = this.d.o(Eg());
        if (r0 == null) goto L10;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L10;
        if (r1.ownerUid <= 0) goto L10;
        if (r9 == null) goto L12;
        r9.b(r1.gid, r0);
        return;
    L12:
        return;
    L10:
        this.d.m(Eg(), null, r9, false, true);
    }
}
