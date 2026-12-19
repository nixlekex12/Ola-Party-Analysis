package com.yy.hiyo.user.profile;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.UserInfoBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.o3;
import com.yy.appbase.user.UserBBSMedalInfo;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.event.fw.FWEventAnnotation;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.hiyo.user.base.data.MyLikeListRes;
import com.yy.hiyo.user.base.data.MyLikeUserInfo;
import com.yy.hiyo.user.base.data.UserModuleData;
import com.yy.hiyo.user.profile.online.OnlineModel;
import common.Page;
import ikxd.pkgame.TeammateInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import net.ihago.base.api.accessrecords.AccessInfo;
import net.ihago.base.api.accessrecords.GetUserHomePageAccessRecordsReq;
import net.ihago.base.api.accessrecords.GetUserHomePageAccessRecordsRsp;
import net.ihago.base.srv.iplocation.GetClientIPRes;
import net.ihago.base.srv.iplocation.IPInfo;
import net.ihago.base.srv.strategy.GetUserStatusReq;
import net.ihago.base.srv.strategy.GetUserStatusRes;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import net.ihago.bbs.srv.mgr.LikeItem;
import net.ihago.medal.srv.mgr.BatchGetMedalReq;
import net.ihago.medal.srv.mgr.BatchGetMedalRes;
import net.ihago.medal.srv.mgr.UserMedalInfos;
import net.ihago.uinfo.api.uinfo.SetLabelReq;
import net.ihago.uinfo.api.uinfo.SetLabelRes;

/* JADX INFO: loaded from: classes9.dex */
public class i3 extends com.yy.framework.core.k implements com.yy.appbase.service.g0 {
    private final com.yy.hiyo.user.profile.sevice.a a;
    private final com.yy.hiyo.user.profile.sevice.b b;
    private final v2 c;
    private final PhotoModel d;
    private final o0 f;
    private final com.yy.hiyo.user.profile.f g;
    private final OnlineModel h;
    private final OfficialAccountAuthModel i;
    private final l3 j;
    private long k;
    private final UserModuleData l;
    private final Set<Long> m;
    private final Object n;
    private final Runnable o;

    class a implements com.yy.appbase.service.callback.v {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.appbase.service.callback.v b;
        final /* synthetic */ i3 c;

        a(i3 r1, String r2, com.yy.appbase.service.callback.v r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r4, long r5) {
            com.yy.base.logger.m.d("UserInfoService", "onError code: %s , reason: %s , msg: %s", new Object[]{Long.valueOf(r5), r4, this.a});
            com.yy.appbase.service.callback.v r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r4, r5);
            return;
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull UserInfoKS r4) {
            com.yy.base.logger.m.l("UserInfoService", "onSuccess res flag bit: %s , msg: %s", new Object[]{Long.valueOf(r4.flatBit), this.a});
            com.yy.appbase.service.callback.v r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r4);
            return;
        }
    }

    class b implements com.yy.appbase.service.callback.v {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.appbase.service.callback.v b;
        final /* synthetic */ i3 c;

        b(i3 r1, String r2, com.yy.appbase.service.callback.v r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r4, long r5) {
            com.yy.base.logger.m.d("UserInfoService", "onError code: %s , reason: %s , msg: %s", new Object[]{Long.valueOf(r5), r4, this.a});
            com.yy.appbase.service.callback.v r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r4, r5);
            return;
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull UserInfoKS r4) {
            com.yy.base.logger.m.l("UserInfoService", "onSuccess res flag bit: %s , msg: %s", new Object[]{Long.valueOf(r4.flatBit), this.a});
            com.yy.appbase.service.callback.v r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r4);
            return;
        }
    }

    class c implements INetRespCallback<MyLikeListRes> {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ MyLikeListRes.Page b;
        final /* synthetic */ i3 c;

        c(i3 r1, com.yy.appbase.callback.b r2, MyLikeListRes.Page r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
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
        public void onError(com.hiyo.grace.g r3, Exception r4, int r5) {
            com.yy.base.logger.m.l("UserInfoService", "get like count error：" + r4, new Object[0]);
            com.yy.appbase.callback.b r6 = this.a;
            if (r6 == null) goto L6;
            r6.W8(r5, "", new Object[0]);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r18, BaseResponseBean<MyLikeListRes> r19, int r20) {
            com.yy.base.logger.m.l("UserInfoService", "get my like list success：" + r18, new Object[0]);
            MyLikeListRes r2 = r19.data;
            if (r2 != null) goto L7;
            this.a.W8(r19.code, r19.message, new Object[0]);
            return;
        L7:
            if (this.b.offset != 0) goto L9;
            i3.CO(this.c, r2.lastTime);
        L9:
            MyLikeListRes r3 = r19.data;
            MyLikeListRes.Page r4 = r3.page;
            if (r3.list != null) goto L12;
            List<MyLikeUserInfo> r5 = new ArrayList();
        L13:
            List<MyLikeUserInfo> r6 = r5;
            Iterator<MyLikeUserInfo> r7 = r6.iterator();
        L15:
            if (r7.hasNext() == false) goto L17;
            r7.next().lastRequestTime = r19.data.lastTime;
            goto L15
        L17:
            KvoPageList<MyLikeUserInfo> r8 = i3.DO(this.c).myLikeUserList;
            MyLikeListRes.Page r9 = this.b;
            long r10 = r9.limit;
            long r11 = r4.total;
            long r13 = r9.offset;
            r8.combineList(r6, 0, r10, r11, r13, r13 + ((long) r6.size()));
            com.yy.appbase.callback.b r12 = this.a;
            if (r12 == null) goto L22;
            r12.O1(r19.data, new Object[]{Integer.valueOf(r19.code)});
            return;
        L22:
            return;
        L12:
            r5 = r3.list;
            goto L13
        }
    }

    class d implements com.yy.appbase.service.oos.b {
        final /* synthetic */ com.yy.appbase.service.callback.c0 a;
        final /* synthetic */ i3 b;

        d(i3 r1, com.yy.appbase.service.callback.c0 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r3, int r4, Exception r5) {
            com.yy.base.logger.m.l("UserInfoService", "updateAlbum uploadFile err：" + r5.toString(), new Object[0]);
            this.a.onError(null, r5, r4);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r4) {
            String r5 = r4.mUrl;
            com.yy.base.logger.m.l("UserInfoService", "updateAlbum uploadFile success url: %s", new Object[]{r5});
            i3.EO(this.b).addPhotoToAlbum(r5, this.a);
        }
    }

    class e implements com.yy.appbase.service.oos.b {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.appbase.service.callback.c0 c;
        final /* synthetic */ String d;
        final /* synthetic */ i3 e;

        e(i3 r1, String r2, int r3, com.yy.appbase.service.callback.c0 r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r3, int r4, Exception r5) {
            com.yy.base.logger.m.l("UserInfoService", "replaceFromAlbum %s", new Object[]{this.d});
            this.c.onError(null, r5, r4);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r5) {
            String r6 = r5.mUrl;
            i3.EO(this.e).replacePhotoFromAlbum(r6, this.a, this.b, this.c);
        }
    }

    class f implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ com.yy.appbase.service.callback.i b;
        final /* synthetic */ i3 c;

        f(i3 r1, ArrayList r2, com.yy.appbase.service.callback.i r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            i3.FO(this.c).AF(this.a, this.b);
        }
    }

    class g extends com.yy.hiyo.proto.callback.k<GetUserStatusRes> {
        final /* synthetic */ com.yy.hiyo.proto.callback.k g;
        final /* synthetic */ i3 h;

        g(i3 r1, com.yy.hiyo.proto.callback.k r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetUserStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.proto.callback.k r0 = this.g;
            if (r0 == null) goto L6;
            r0.u(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetUserStatusRes) r1, r2, r4);
        }

        public void x(@NonNull GetUserStatusRes r2, long r3, String r5) {
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L7;
            com.yy.hiyo.proto.callback.k r0 = this.g;
            if (r0 == null) goto L11;
            r0.w(r2, r3, r5);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.proto.callback.k r4 = this.g;
            if (r4 == null) goto L13;
            r4.u(r5, (int) r3);
            return;
        }
    }

    class h extends com.yy.hiyo.proto.callback.k<GetUserStatusRes> {
        final /* synthetic */ com.yy.hiyo.proto.callback.k g;
        final /* synthetic */ i3 h;

        h(i3 r1, com.yy.hiyo.proto.callback.k r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetUserStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.proto.callback.k r0 = this.g;
            if (r0 == null) goto L6;
            r0.u(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetUserStatusRes) r1, r2, r4);
        }

        public void x(@NonNull GetUserStatusRes r2, long r3, String r5) {
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L7;
            com.yy.hiyo.proto.callback.k r0 = this.g;
            if (r0 == null) goto L11;
            r0.w(r2, r3, r5);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.proto.callback.k r4 = this.g;
            if (r4 == null) goto L13;
            r4.u(r5, (int) r3);
            return;
        }
    }

    class i extends com.yy.hiyo.proto.callback.k<SetLabelRes> {
        final /* synthetic */ List g;
        final /* synthetic */ com.yy.hiyo.proto.callback.k h;
        final /* synthetic */ i3 i;

        i(i3 r1, List r2, com.yy.hiyo.proto.callback.k r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((SetLabelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.d("UserInfoService", "updateLabels onError code %d, msg %s", new Object[]{Integer.valueOf(r5), r4});
            com.yy.hiyo.proto.callback.k r0 = this.h;
            if (r0 == null) goto L6;
            r0.u(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((SetLabelRes) r1, r2, r4);
        }

        public void x(@NonNull SetLabelRes r4, long r5, String r7) {
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("UserInfoService", "updateLabels onResponse code %d, msg %s", new Object[]{Long.valueOf(r5), r7});
            if (q(r5) == false) goto L7;
            UserInfoKS r0 = this.i.u3(com.yy.appbase.account.b.n());
            r0.setValue("label", com.yy.base.utils.json.a.o(this.g));
            this.i.qv(r0);
            com.yy.hiyo.proto.callback.k r1 = this.h;
            if (r1 == null) goto L11;
            r1.w(r4, r5, r7);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.proto.callback.k r6 = this.h;
            if (r6 == null) goto L13;
            r6.u(r7, (int) r5);
            return;
        }
    }

    class j implements com.yy.appbase.service.callback.v {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.appbase.service.callback.v b;
        final /* synthetic */ boolean c;
        final /* synthetic */ Map d;
        final /* synthetic */ i3 e;

        j(i3 r1, String r2, com.yy.appbase.service.callback.v r3, boolean r4, Map r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r4, long r5) {
            com.yy.base.logger.m.d("UserInfoService", "onError code: %s , reason: %s , msg: %s", new Object[]{Long.valueOf(r5), r4, this.a});
            com.yy.appbase.service.callback.v r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r4, r5);
            return;
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull UserInfoKS r5) {
            com.yy.base.logger.m.l("UserInfoService", "onSuccess res flag bit: %s , msg: %s", new Object[]{Long.valueOf(r5.flatBit), this.a});
            com.yy.appbase.service.callback.v r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r5);
        L6:
            if (this.c == false) goto L9;
            com.yy.base.utils.d1.u("key_show_dress_setting_red_point", false);
        L9:
            if (com.yy.base.utils.r.g(this.d) == false) goto L11;
            return;
        L11:
            if (this.c == false) goto L13;
            String r6 = "space_avatar_synchro_suss";
        L14:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e(r6).q(this.d));
            return;
        L13:
            r6 = "cancel_avatar_synchro";
            goto L14
        }
    }

    class k implements com.yy.appbase.service.callback.v {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.appbase.service.callback.v b;
        final /* synthetic */ i3 c;

        k(i3 r1, String r2, com.yy.appbase.service.callback.v r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r4, long r5) {
            com.yy.base.logger.m.d("UserInfoService", "onError code: %s , reason: %s , msg: %s", new Object[]{Long.valueOf(r5), r4, this.a});
            com.yy.appbase.service.callback.v r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r4, r5);
            return;
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull UserInfoKS r4) {
            com.yy.base.logger.m.l("UserInfoService", "onSuccess res flag bit: %s , msg: %s", new Object[]{Long.valueOf(r4.flatBit), this.a});
            com.yy.appbase.service.callback.v r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r4);
            return;
        }
    }

    public interface l {
        com.yy.appbase.service.o a();
    }

    public i3(com.yy.framework.core.m r4) {
        super(r4);
        this.m = new HashSet();
        this.n = new byte[0];
        this.o = new a3(this);
        this.l = new UserModuleData();
        com.yy.base.event.fw.b.e(this, "onVisitorIncrease");
        this.a = new com.yy.hiyo.user.profile.sevice.a(r4);
        this.b = new com.yy.hiyo.user.profile.sevice.b(r4);
        this.c = new v2(new b3(this));
        this.d = new PhotoModel(getEnvironment());
        o0 r5 = new o0();
        this.f = r5;
        this.g = new com.yy.hiyo.user.profile.f();
        this.h = new OnlineModel();
        this.j = new l3();
        this.i = new OfficialAccountAuthModel();
        if (com.yy.base.taskexecutor.u.O() == true) goto L5;
        com.yy.base.taskexecutor.u.W(new c3(this));
    L7:
        if (com.yy.base.g.o == false) goto L9;
        com.yy.base.taskexecutor.u.q(new d3(this));
        Objects.requireNonNull(r5);
        com.yy.base.taskexecutor.u.q(new e3(r5));
        return;
    L9:
        com.yy.base.logger.m.l("UserInfoService", "not start finished", new Object[0]);
        return;
    L5:
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.h, this);
        goto L7
    }

    public static /* synthetic */ com.yy.appbase.service.o AO(i3 r0) {
        return r0.PO();
    }

    public static /* synthetic */ Unit BO(BatchGetMedalRes r0, Long r1, String r2) {
        return MO(r0, r1, r2);
    }

    static /* synthetic */ long CO(i3 r0, long r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ UserModuleData DO(i3 r0) {
        return r0.l;
    }

    static /* synthetic */ PhotoModel EO(i3 r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.hiyo.user.profile.sevice.a FO(i3 r0) {
        return r0.a;
    }

    private void GO(List<Long> r2) {
        if (r2.size() != 0) goto L5;
        return;
    L5:
        BatchGetMedalReq r3 = new BatchGetMedalReq.Builder().uids(r2).build();
        ((net.ihago.medal.srv.mgr.a) com.yy.hiyo.proto.p0.a(net.ihago.medal.srv.mgr.a.class)).a(r3).a().a(new f3()).a(new g3());
    }

    private void HO(Long r4, MyLikeListRes.Page r5, com.yy.appbase.callback.b r6) {
        com.google.gson.m r0 = new com.google.gson.m();
        r0.n("offset", Long.valueOf(r5.offset));
        r0.n("limit", Long.valueOf(r5.limit));
        com.google.gson.m r1 = new com.google.gson.m();
        r1.l("page", r0);
        r1.n("last_time", r4);
        v2.B(UriProvider.Z, r1, null, new c(this, r6, r5), 1);
    }

    private void IO(long r2, final Page r4, final com.yy.appbase.callback.b<GetUserHomePageAccessRecordsRsp> r5) {
        GetUserHomePageAccessRecordsReq r3 = new GetUserHomePageAccessRecordsReq.Builder().page(r4).start_time(Long.valueOf(r2)).build();
        ((net.ihago.base.api.accessrecords.a) com.yy.hiyo.proto.p0.a(net.ihago.base.api.accessrecords.a.class)).a(r3).a().a(new y2(this, r4, r5)).a(new z2(r5));
    }

    private String JO(int r3) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEFAULT_GENDER_DRESS);
        if ((r0 instanceof com.yy.appbase.unifyconfig.config.c3) == false) goto L13;
        com.yy.appbase.unifyconfig.config.d3 r1 = ((com.yy.appbase.unifyconfig.config.c3) r0).a();
        if (r3 != 1) goto L7;
        o3 r4 = r1.b();
    L10:
        return r4.a();
    L7:
        if (r3 == 2) goto L11;
        r4 = r1.c();
        goto L10
    L11:
        r4 = r1.a();
        goto L10
    L13:
        return "";
    }

    private String KO(int r3) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEFAULT_GENDER_DRESS);
        if ((r0 instanceof com.yy.appbase.unifyconfig.config.c3) == false) goto L13;
        com.yy.appbase.unifyconfig.config.d3 r1 = ((com.yy.appbase.unifyconfig.config.c3) r0).a();
        if (r3 != 1) goto L7;
        o3 r4 = r1.b();
    L10:
        return r4.b();
    L7:
        if (r3 == 2) goto L11;
        r4 = r1.c();
        goto L10
    L11:
        r4 = r1.a();
        goto L10
    L13:
        return "";
    }

    private static /* synthetic */ Unit LO(BatchGetMedalRes r3) {
        Iterator<UserMedalInfos> r4 = r3.user_medal_infos_list.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        UserMedalInfos r0 = r4.next();
        UserBBSMedalInfo.info(r0.uid.longValue()).fromProto(r0);
        goto L4
    L6:
        return null;
    }

    private static /* synthetic */ Unit MO(BatchGetMedalRes r1, Long r2, String r3) {
        com.yy.base.logger.m.l("UserInfoService", "baBatchGetMedalReqtchGet doOnError code = " + r2 + " msg = " + r3, new Object[0]);
        return null;
    }

    private /* synthetic */ Unit NO(Page r18, com.yy.appbase.callback.b r19, GetUserHomePageAccessRecordsRsp r20) {
        this.l.myVisitUserList.combineList(r20.items, r20.page.snap.longValue(), r18.limit.longValue(), r20.page.total.longValue(), r18.offset.longValue(), r18.offset.longValue() + ((long) r20.items.size()));
        if (r19 == null) goto L7;
        r19.O1(r20, new Object[]{0});
        return null;
    L7:
        return null;
    }

    private static /* synthetic */ Unit OO(com.yy.appbase.callback.b r3, GetUserHomePageAccessRecordsRsp r4, Long r5, String r6) {
        com.yy.base.logger.m.d("UserInfoService", "doGetMyVisitList error: " + r5 + ", reason: " + r6, new Object[0]);
        if (r3 == null) goto L7;
        r3.W8(r5.intValue(), r6, new Object[0]);
        return null;
    L7:
        return null;
    }

    private /* synthetic */ com.yy.appbase.service.o PO() {
        return (com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class);
    }

    private /* synthetic */ void QO() {
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.h, this);
    }

    private /* synthetic */ void RO() {
        Object r0 = this.n;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(this.m);     // Catch: Throwable -> L13
        this.m.clear();     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        int r2 = r1.size();
        if (r2 > 100) goto L9;
        GO(r1);
        return;
    L9:
        int r3 = 0;
    L10:
        if (r3 >= r2) goto L19;
        int r4 = r3 + 100;
        GO(r1.subList(r3, Math.min(r4, r2)));
        r3 = r4;
        goto L10
    L19:
        return;
    L13:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void SO(com.yy.appbase.data.j r10, ArrayList r11) {
        if (r11 == null) goto L10;
        ArrayList r0 = new ArrayList();
        Iterator r1 = r11.iterator();
    L5:
        if (r1.hasNext() == false) goto L9;
        UserInfoBean r2 = (UserInfoBean) r1.next();
        UserInfoKS r3 = u3(r2.getUid());
        if (r3.ver > 0) goto L5;
        q2.f(r2, r3);
        r0.add(r3);
        goto L5
    L9:
        com.yy.base.logger.m.l("UserInfoService", "transferDataFromUserBeanToKS bean size: " + r11.size() + ", saved size: " + r0.size(), new Object[0]);
        this.f.l(r0);
    L10:
        r10.w();
    }

    private void TO() {
        final com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) ServiceManagerProxy.getService(com.yy.appbase.service.o.class)).Pk(UserInfoBean.class);
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("UserInfoService", "transferDataFromUserBeanToKS box is null", new Object[0]);
        return;
    L6:
        r0.F(new h3(this, r0));
    }

    private void VO(String r2, String r3, String r4, UserInfo.Builder r5, UserInfo.Builder r6, int r7) {
        if (com.yy.base.utils.p1.G(r2) == false) goto L8;
        if (com.yy.base.utils.p1.G(r3) == false) goto L8;
        return;
    L8:
        if (com.yy.base.utils.p1.E(r2) == false) goto L11;
        r2 = JO(r7);
    L11:
        if (com.yy.base.utils.p1.E(r3) == false) goto L14;
        r3 = KO(r7);
    L14:
        if (com.yy.base.utils.p1.E(r4) == false) goto L17;
        r4 = KO(r7);
    L17:
        if (com.yy.base.utils.p1.E(r2) == false) goto L19;
    L23:
        com.yy.base.logger.m.l("UserInfoService", "appeared some error avatar: %s , scene: %s", new Object[]{r2, r3});
        return;
    L19:
        if (com.yy.base.utils.p1.E(r3) == true) goto L23;
        r5.avatar3d("1").avatar_scene("1").scene3d("1");
        r6.avatar3d(r2).avatar_scene(r3).scene3d(r4);
    }

    private void WO(long r5, @NonNull UserInfoKS r7, boolean r8, @Nullable com.yy.appbase.service.callback.v r9) {
        UserInfo.Builder r0 = new UserInfo.Builder().flag_bit(1L);
        UserInfo.Builder r1 = new UserInfo.Builder();
        r1.flag_bit(Long.valueOf(r5));
        ar(r0.build(), r1.build(), new b(this, com.yy.base.utils.p1.o("update sync: %s , before flag bit: %s , after flag bit: %s", new Object[]{Boolean.valueOf(r8), Long.valueOf(r7.flatBit), Long.valueOf(r5)}), r9));
    }

    public static /* synthetic */ Unit tO(i3 r0, Page r1, com.yy.appbase.callback.b r2, GetUserHomePageAccessRecordsRsp r3) {
        return r0.NO(r1, r2, r3);
    }

    public static /* synthetic */ Unit uO(com.yy.appbase.callback.b r0, GetUserHomePageAccessRecordsRsp r1, Long r2, String r3) {
        return OO(r0, r1, r2, r3);
    }

    public static /* synthetic */ void vO(i3 r0) {
        r0.TO();
    }

    public static /* synthetic */ void wO(i3 r0, com.yy.appbase.data.j r1, ArrayList r2) {
        r0.SO(r1, r2);
    }

    public static /* synthetic */ void xO(i3 r0) {
        r0.RO();
    }

    public static /* synthetic */ Unit yO(BatchGetMedalRes r0) {
        return LO(r0);
    }

    public static /* synthetic */ void zO(i3 r0) {
        r0.QO();
    }

    @Override // com.yy.appbase.service.g0
    @NonNull
    public List<UserInfoKS> AC() {
        return this.f.u();
    }

    @Override // com.yy.appbase.service.g0
    public void AF(ArrayList<String> r2, com.yy.appbase.service.callback.i r3) {
        com.yy.base.taskexecutor.u.q(new f(this, r2, r3));
    }

    @Override // com.yy.appbase.service.g0
    public void BD(String r11, @NonNull String r12, int r13, int r14, @NonNull String r15, int r16, int r17, @Nullable com.yy.appbase.callback.b<UserInfoKS> r18) {
        this.f.K(r11, r12, r13, r14, r15, r16, r17, r18);
    }

    @Override // com.yy.appbase.service.g0
    @NonNull
    public List<UserInfoKS> Dz(@NonNull List<DiscoverUser> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<DiscoverUser> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        DiscoverUser r1 = r6.next();
        r0.add(q2.d(r1, u3(r1.user.uid.longValue())));
        goto L4
    L6:
        this.f.l(r0);
        return r0;
    }

    @Override // com.yy.appbase.service.g0
    public void EB(long r2, @Nullable com.yy.appbase.service.callback.t r4) {
        this.f.E(r2, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void Ec(long r2, com.yy.appbase.service.callback.o r4) {
        this.c.u(r2, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void Hm(List<Long> r3, com.yy.hiyo.proto.callback.k<GetUserStatusRes> r4) {
        GetUserStatusReq r5 = new GetUserStatusReq.Builder().uids(r3).build();
        com.yy.hiyo.proto.r.o().H(r5, new h(this, r4));
    }

    @Override // com.yy.appbase.service.g0
    @NonNull
    public List<UserInfoKS> K8(@NonNull List<LikeItem> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<LikeItem> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        LikeItem r1 = r6.next();
        r0.add(q2.e(r1, u3(r1.liked_user.uid.longValue())));
        goto L4
    L6:
        this.f.l(r0);
        return r0;
    }

    @Override // com.yy.appbase.service.g0
    public void Kl(String r2, com.yy.appbase.service.callback.c0 r3) {
        this.d.deletePhotoFromAlbum(r2, r3);
    }

    @Override // com.yy.appbase.service.g0
    public void Ks(long r2, com.yy.appbase.service.callback.s r4) {
        this.c.L(r2, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void Lc(Object r2, INetRespCallback r3) {
        this.g.i((List) r2, r3);
    }

    @Override // com.yy.appbase.service.g0
    public void Lk(@Nullable com.yy.hiyo.proto.callback.k<GetClientIPRes> r2) {
        this.j.l(r2);
    }

    @Override // com.yy.appbase.service.g0
    public void M5(String r11, String r12, int r13, com.yy.appbase.service.callback.c0 r14) {
        if (TextUtils.isEmpty(r11) == true) goto L12;
        String r0 = com.yy.base.utils.w1.L(r11);
        if (TextUtils.isEmpty(r0) == false) goto L7;
        r0 = ".jpg";
    L7:
        String r1 = "album/" + com.yy.appbase.account.b.n() + "_" + System.currentTimeMillis() + r0;
        if (r14 != null) goto L10;
        return;
    L10:
        ((com.yy.appbase.service.y) getServiceManager().U(com.yy.appbase.service.y.class)).bf(r1, r11, new e(this, r12, r13, r14, r1));
        return;
    }

    @Override // com.yy.appbase.service.g0
    public void O6(@NonNull List<Long> r2, @Nullable com.yy.appbase.service.callback.t r3) {
        this.f.F(r2, r3);
    }

    @Override // com.yy.appbase.service.g0
    public void PM(long r2, com.yy.appbase.service.callback.x r4) {
        ArrayList r0 = new ArrayList();
        r0.add(Long.valueOf(r2));
        this.c.H(r0, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void QB(@NonNull List<Long> r2, @Nullable com.yy.appbase.service.callback.t r3) {
        this.f.t(r2, r3);
    }

    @Override // com.yy.appbase.service.g0
    @NonNull
    public UserInfoKS QD(@NonNull DiscoverUser r3) {
        UserInfoKS r4 = q2.d(r3, u3(r3.user.uid.longValue()));
        this.f.G(r4);
        return r4;
    }

    @Override // com.yy.appbase.service.g0
    public void Qf(long r2, com.yy.appbase.service.callback.r r4) {
        this.c.y(r2, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void Qt(long r4, @Nullable com.yy.appbase.service.callback.d r6) {
        com.yy.base.logger.m.l("UserInfoService", "requestOfficialAccountAuth uid:" + r4, new Object[0]);
        this.i.k(r4, r6);
    }

    @Override // com.yy.appbase.service.g0
    public void RE(long r2, com.yy.hiyo.proto.callback.k<GetUserStatusRes> r4) {
        GetUserStatusReq r3 = new GetUserStatusReq.Builder().uids(Collections.singletonList(Long.valueOf(r2))).build();
        com.yy.hiyo.proto.r.o().H(r3, new g(this, r4));
    }

    @Override // com.yy.appbase.service.g0
    public void Sn(long r2, @Nullable com.yy.appbase.service.callback.t r4) {
        this.f.s(r2, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void TM(long r7, long r9, @Nullable com.yy.appbase.service.callback.t r11) {
        this.f.D(r7, r9, r11);
    }

    @Override // com.yy.appbase.service.g0
    public void Tm(long r2, com.yy.appbase.service.callback.p r4) {
        this.g.g(r2, r4);
    }

    public void UO(@NonNull UserInfoKS r13, boolean r14, int r15, @NonNull Map<String, String> r16, @Nullable com.yy.appbase.service.callback.v r17, boolean r18) {
        long r2 = 1;
        UserInfo.Builder r1 = new UserInfo.Builder().flag_bit(1L);
        UserInfo.Builder r4 = new UserInfo.Builder();
        long r6 = 0;
        if (r18 == false) goto L7;
        if (r14 == false) goto L6;
        r6 = 127;
    L6:
        long r3 = (r13.flatBit & (-32513)) | (r6 << 8);
    L11:
        r4.flag_bit(Long.valueOf(r3));
        if (r14 == true) goto L14;
    L26:
        ar(r1.build(), r4.build(), new j(this, com.yy.base.utils.p1.o("update sync: %s , before flag bit: %s , after flag bit: %s", new Object[]{Boolean.valueOf(r14), Long.valueOf(r13.flatBit), Long.valueOf(r3)}), r17, r14, r16));
        return;
    L14:
        if (com.yy.base.utils.p1.G(r13.avatar3d) == false) goto L16;
        String r7 = r13.avatar3d;
    L18:
        if (com.yy.base.utils.p1.G(r13.scene) == false) goto L20;
        String r8 = r13.scene;
    L22:
        if (com.yy.base.utils.p1.G(r13.shot3d) == false) goto L24;
        String r9 = r13.shot3d;
    L25:
        VO(r7, r8, r9, r1, r4, r15);
        goto L26
    L24:
        r9 = "";
        goto L25
    L20:
        r8 = "";
        goto L22
    L16:
        r7 = "";
        goto L18
    L7:
        if (r14 == true) goto L10;
        r2 = 0;
    L10:
        r3 = (r2 << 8) | (r13.flatBit & (-257));
        goto L11
    }

    @Override // com.yy.appbase.service.g0
    public void Un(@NonNull List<Integer> r4, @Nullable com.yy.hiyo.proto.callback.k<SetLabelRes> r5) {
        SetLabelReq r0 = new SetLabelReq.Builder().label_ids(r4).build();
        com.yy.hiyo.proto.r.o().H(r0, new i(this, r4, r5));
    }

    @Override // com.yy.appbase.service.g0
    public void V3(com.yy.appbase.service.callback.n r2) {
        this.c.K(r2);
    }

    @Override // com.yy.appbase.service.g0
    public void VF(com.yy.appbase.service.l0 r2) {
        this.c.w(r2);
    }

    @Override // com.yy.appbase.service.g0
    public void YM(com.yy.appbase.callback.b r4) {
        MyLikeListRes.Page r0 = new MyLikeListRes.Page();
        r0.limit = 20;
        r0.offset = 0;
        HO(0L, r0, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void Zt(long r3, com.yy.appbase.service.callback.w r5) {
        if (((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).Wk(r3).getBlacked() == false) goto L5;
        r5.l();
        return;
    L5:
        this.c.J(r3, r5);
    }

    @Override // com.yy.appbase.service.g0
    public com.yy.base.event.kvo.e a() {
        return this.l;
    }

    @Override // com.yy.appbase.service.g0
    public void an(long r2, com.yy.appbase.service.callback.r r4) {
        this.c.x(r2, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void ar(@Nullable UserInfo r2, @NonNull UserInfo r3, @Nullable com.yy.appbase.service.callback.v r4) {
        this.f.L(r2, r3, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void bA(@NonNull List<Long> r4, @Nullable com.yy.appbase.service.callback.e r5) {
        com.yy.base.logger.m.l("UserInfoService", "requestOfficialAccountListAuth", new Object[0]);
        this.i.l(r4, r5);
    }

    @Override // com.yy.appbase.service.g0
    public void di(String r5, com.yy.appbase.service.callback.c0 r6) {
        if (TextUtils.isEmpty(r5) == true) goto L12;
        String r0 = com.yy.base.utils.w1.L(r5);
        if (TextUtils.isEmpty(r0) == false) goto L7;
        r0 = ".jpg";
    L7:
        String r1 = "album/" + com.yy.appbase.account.b.n() + "_" + System.currentTimeMillis() + r0;
        if (r6 != null) goto L10;
        return;
    L10:
        com.yy.base.logger.m.l("UserInfoService", "updateAlbum start path: %s", new Object[]{r5});
        ((com.yy.appbase.service.y) getServiceManager().U(com.yy.appbase.service.y.class)).bf(r1, r5, new d(this, r6));
        return;
    }

    @Override // com.yy.appbase.service.g0
    public void eG(Context r10, int r11, long r12, com.yy.appbase.service.callback.g r14, boolean r15, int r16) {
        rK(r10, r11, r12, r14, r15, r16, null);
    }

    @Override // com.yy.appbase.service.g0
    public void fv(@NonNull List<UserInfoKS> r2) {
        this.f.l(r2);
    }

    @Override // com.yy.appbase.service.g0
    public void gH(com.yy.appbase.callback.b<GetUserHomePageAccessRecordsRsp> r4) {
        IO(1, new Page.Builder().limit(20L).offset(0L).snap(0L).total(0L).build(), r4);
    }

    @Override // com.yy.appbase.service.g0
    public void gr(long r8, long r10, int r12, com.yy.appbase.service.callback.b r13) {
        this.c.F(r8, r10, r12, r13);
    }

    @Override // com.yy.appbase.service.g0
    public void hv(@NonNull UserInfoKS r11, boolean r12, @Nullable com.yy.appbase.service.callback.v r13) {
        if (r12 == false) goto L4;
        long r0 = 1;
    L5:
        WO((r11.flatBit & (-4097)) | (r0 << 12), r11, r12, r13);
        return;
    L4:
        r0 = 0;
        goto L5
    }

    @Override // com.yy.appbase.service.g0
    public void io(long r2) {
        this.g.d(r2);
    }

    @Override // com.yy.appbase.service.g0
    public void kp(com.yy.appbase.callback.b<GetUserHomePageAccessRecordsRsp> r5) {
        KvoPageList<AccessInfo> r0 = this.l.myVisitUserList;
        IO(1, new Page.Builder().limit(20L).offset(Long.valueOf(r0.offset)).snap(Long.valueOf(r0.snapshot)).total(Long.valueOf(r0.total)).build(), r5);
    }

    @Override // com.yy.appbase.service.g0
    @Nullable
    public IPInfo m9() {
        return this.j.i();
    }

    @Override // com.yy.appbase.service.g0
    public void mD(@NonNull UserInfoKS r8, boolean r9, boolean r10, int r11, @NonNull Map<String, String> r12, @Nullable com.yy.appbase.service.callback.v r13) {
        UserInfo.Builder r0 = new UserInfo.Builder().flag_bit(1L);
        UserInfo.Builder r1 = new UserInfo.Builder();
        if (r10 == false) goto L8;
        if (r9 == false) goto L6;
        long r14 = 63;
    L7:
        long r15 = (r14 << 9) | (r8.flatBit & (-32257));
        r1.flag_bit(Long.valueOf(r15));
        ar(r0.build(), r1.build(), new k(this, com.yy.base.utils.p1.o("update sync: %s , before flag bit: %s , after flag bit: %s", new Object[]{Boolean.valueOf(r9), Long.valueOf(r8.flatBit), Long.valueOf(r15)}), r13));
        return;
    L6:
        r14 = 0;
        goto L7
    L8:
        UO(r8, r9, r11, r12, r13, true);
    }

    @Override // com.yy.appbase.service.g0
    public void mL(@NonNull UserInfoKS r11, boolean r12, @Nullable com.yy.appbase.service.callback.v r13) {
        if (r12 == false) goto L4;
        long r0 = 1;
    L5:
        WO((r11.flatBit & (-2049)) | (r0 << 11), r11, r12, r13);
        return;
    L4:
        r0 = 0;
        goto L5
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r2) {
        int r3 = r2.a;
        if (r3 != com.yy.framework.core.e.s) goto L6;
        com.yy.base.taskexecutor.u.q(new d3(this));
        return;
    L6:
        if (r3 != com.yy.framework.core.e.h) goto L10;
        o0 r4 = this.f;
        Objects.requireNonNull(r4);
        com.yy.base.taskexecutor.u.q(new e3(r4));
        return;
    }

    @Override // com.yy.appbase.service.g0
    public List<UserInfoKS> oB(@NonNull List<net.ihago.base.srv.strategy.DiscoverUser> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<net.ihago.base.srv.strategy.DiscoverUser> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        net.ihago.base.srv.strategy.DiscoverUser r1 = r6.next();
        r0.add(q2.c(r1, u3(r1.uid.longValue())));
        goto L4
    L6:
        this.f.l(r0);
        return r0;
    }

    @FWEventAnnotation(name = FWEventActionKey.FWAction_On_Visitor_Add)
    public void onVisitorIncrease(com.yy.base.event.core.d r4) {
        String r0 = "my_visitors_unread_" + com.yy.appbase.account.b.n();
        this.l.setValue("unreadCount", Integer.valueOf(com.yy.base.utils.d1.l(r0, 0) + ((Integer) r4.b()).intValue()));
        com.yy.base.utils.d1.w(r0, this.l.unreadCount);
    }

    @Override // com.yy.appbase.service.g0
    public HashMap<Long, Boolean> oy(ArrayList<Long> r2, com.yy.appbase.service.callback.h r3) {
        return this.b.oy(r2, r3);
    }

    @Override // com.yy.appbase.service.g0
    public boolean pf(long r2) {
        return this.i.m(r2);
    }

    @Override // com.yy.appbase.service.g0
    public void pt(Long... r4) {
        Object r0 = this.n;
        monitor-enter(r0);
        boolean r1 = this.m.isEmpty();     // Catch: Throwable -> L9
        this.m.addAll(Arrays.asList(r4));     // Catch: Throwable -> L9
        if (r1 == false) goto L7;
        com.yy.base.taskexecutor.u.r(this.o, 1000);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.service.g0
    public void q4() {
        String r0 = "my_visitors_unread_" + com.yy.appbase.account.b.n();
        this.l.setValue("unreadCount", 0);
        com.yy.base.utils.d1.w(r0, 0);
    }

    @Override // com.yy.appbase.service.g0
    public void qv(@NonNull UserInfoKS r2) {
        this.f.G(r2);
    }

    @Override // com.yy.appbase.service.g0
    public LiveData<Map<Long, UserOnlineDBBean>> r5(@NonNull List<Long> r2, boolean r3) {
        return this.h.B(r2, r3);
    }

    @Override // com.yy.appbase.service.g0
    public void rK(Context r7, int r8, long r9, com.yy.appbase.service.callback.g r11, boolean r12, int r13, Map<String, String> r14) {
        com.yy.hiyo.user.profile.profilecard.f r10 = com.yy.hiyo.user.profile.profilecard.f.h();
        com.yy.hiyo.user.profile.profilecard.e r15 = r10.f(this.mContext, r11, r8, r12, r13);
        r15.D = r14;
        r10.g(r9);
        this.mDialogLinkManager.x(r15);
    }

    @Override // com.yy.appbase.service.g0
    public void replaceAllAlbum(List<String> r2, com.yy.appbase.service.callback.c0 r3) {
        if (r2.isEmpty() == true) goto L6;
        this.d.replaceAllAlbum(r2, r3);
        return;
    }

    @Override // com.yy.appbase.service.g0
    public void requestAlbum(long r2, @Nullable com.yy.appbase.service.callback.k r4) {
        this.d.requestAlbum(r2, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void rs(@NonNull UserInfoKS r6, long r7, @Nullable com.yy.appbase.service.callback.v r9) {
        UserInfo.Builder r0 = new UserInfo.Builder().flag_bit(1L);
        UserInfo.Builder r1 = new UserInfo.Builder();
        r1.flag_bit(Long.valueOf(r7));
        ar(r0.build(), r1.build(), new a(this, com.yy.base.utils.p1.o("update sync, before flag bit: %s , after flag bit: %s", new Object[]{Long.valueOf(r6.flatBit), Long.valueOf(r7)}), r9));
    }

    @Override // com.yy.appbase.service.g0
    public void ss(@NonNull UserInfoKS r11, boolean r12, @Nullable com.yy.appbase.service.callback.v r13) {
        if (r12 == false) goto L4;
        long r0 = 1;
    L5:
        WO((r11.flatBit & (-65537)) | (r0 << 16), r11, r12, r13);
        return;
    L4:
        r0 = 0;
        goto L5
    }

    @Override // com.yy.appbase.service.g0
    public void sz(@NonNull UserInfoKS r8, boolean r9, int r10, @NonNull Map<String, String> r11, @Nullable com.yy.appbase.service.callback.v r12) {
        UO(r8, r9, r10, r11, r12, false);
    }

    @Override // com.yy.appbase.service.g0
    public void tG(@NonNull UserInfoKS r11, boolean r12, @Nullable com.yy.appbase.service.callback.v r13) {
        if (r12 == false) goto L4;
        long r0 = 1;
    L5:
        WO((r11.flatBit & (-1025)) | (r0 << 10), r11, r12, r13);
        return;
    L4:
        r0 = 0;
        goto L5
    }

    @Override // com.yy.appbase.service.g0
    @NonNull
    public UserInfoKS tr(@Nullable UserInfoKS r1, @NonNull UserInfoKS r2) {
        return q2.i(r1, r2);
    }

    @Override // com.yy.appbase.service.g0
    public void tt(long r2, int r4, com.yy.appbase.service.callback.n r5) {
        this.c.G(r2, r4, r5);
    }

    @Override // com.yy.appbase.service.g0
    @NonNull
    public UserInfoKS u3(long r2) {
        return this.f.v(r2);
    }

    @Override // com.yy.appbase.service.g0
    @NonNull
    public UserInfoKS uK(@NonNull TeammateInfo r3) {
        UserInfoKS r4 = q2.h(r3, u3(r3.uid.longValue()));
        this.f.G(r4);
        return r4;
    }

    @Override // com.yy.appbase.service.g0
    public void updateAvatar(String r3, com.yy.appbase.service.callback.c0 r4) {
        this.d.putPhoto(r3, 2, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void vM(com.yy.appbase.callback.b r5) {
        KvoPageList<MyLikeUserInfo> r0 = this.l.myLikeUserList;
        MyLikeListRes.Page r1 = new MyLikeListRes.Page();
        r1.limit = 20;
        r1.offset = r0.offset;
        HO(Long.valueOf(this.k), r1, r5);
    }

    @Override // com.yy.appbase.service.g0
    public void vz(com.yy.appbase.service.callback.q r2) {
        this.g.f(r2);
    }

    @Override // com.yy.appbase.service.g0
    public void xs(long r2, com.yy.appbase.service.callback.c r4) {
        this.c.z(r2, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void y5(long r2, com.yy.appbase.service.callback.x r4) {
        ArrayList r0 = new ArrayList();
        r0.add(Long.valueOf(r2));
        this.c.I(r0, r4);
    }

    @Override // com.yy.appbase.service.g0
    public void yx(long r3, com.yy.appbase.service.callback.n r5) {
        this.c.G(r3, 0, r5);
    }
}
