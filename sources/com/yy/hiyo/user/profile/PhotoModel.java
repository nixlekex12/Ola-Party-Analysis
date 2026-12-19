package com.yy.hiyo.user.profile;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.user.profile.bean.AvatarParamBean;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import net.ihago.base.srv.ualbum.GetReq;
import net.ihago.base.srv.ualbum.GetRes;
import net.ihago.base.srv.ualbum.UpdateReq;
import net.ihago.base.srv.ualbum.UpdateRes;
import net.ihago.uinfo.api.uinfo.ERet;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class PhotoModel extends com.yy.framework.core.k {

    @DontProguardClass
    public static class UidBean {
        public long uid;

        public UidBean() {
        }
    }

    class a implements com.yy.appbase.service.oos.b {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.appbase.service.callback.c0 b;
        final /* synthetic */ PhotoModel c;

        a(PhotoModel r1, int r2, com.yy.appbase.service.callback.c0 r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r2, int r3, Exception r4) {
            com.yy.base.logger.m.l("PhotoModel", "upload img onFailure：" + r4.toString(), new Object[0]);
            this.b.onError(null, r4, 123456);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r3) {
            String r4 = r3.mUrl;
            int r0 = this.a;
            if (r0 != 1) goto L5;
            this.c.addPhotoToAlbum(r4, this.b);
            return;
        L5:
            if (r0 != 2) goto L11;
            this.c.updateAvatar(r4, this.b);
            return;
        }
    }

    class b implements INetRespCallback<Object> {
        final /* synthetic */ com.yy.appbase.service.callback.c0 a;
        final /* synthetic */ String b;
        final /* synthetic */ PhotoModel c;

        b(PhotoModel r1, com.yy.appbase.service.callback.c0 r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ Unit a() {
            return d();
        }

        public static /* synthetic */ void b(b r0, String r1) {
            r0.c(r1);
        }

        private /* synthetic */ void c(String r5) {
            UserInfoKS r1 = ((com.yy.appbase.service.g0) this.c.getServiceManager().U(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
            r1.setValue("avatar", r5);
            ((com.yy.appbase.service.g0) this.c.getServiceManager().U(com.yy.appbase.service.g0.class)).qv(r1);
        }

        private static /* synthetic */ Unit d() {
            ToastUtils.r(com.yy.base.utils.x0.k(R.string.tips_function_banned_vip));
            return null;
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
            com.yy.base.logger.m.e("PhotoModel", r3);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r4, BaseResponseBean<Object> r5, int r6) {
            if (r5.code != 1) goto L5;
            com.yy.base.logger.m.l("PhotoModel", "uploading avatar url successfully", new Object[0]);
            this.a.c(this.b, r5.code);
            final String r7 = this.b;
            com.yy.base.taskexecutor.u.q(new k1(this, r7));
            return;
        L5:
            com.yy.base.logger.m.d("PhotoModel", r4, new Object[0]);
            if (r5.code != ERet.KRetUinfoAvatarLimit.getValue()) goto L8;
            ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).ME(com.yy.base.utils.x0.k(R.string.tips_function_banned_vip), new l1());
        L8:
            this.a.k(r5.code, r5.message, r4);
        }
    }

    class c implements Runnable {
        final /* synthetic */ Object a;
        final /* synthetic */ Map b;
        final /* synthetic */ String c;
        final /* synthetic */ INetRespCallback d;
        final /* synthetic */ int f;
        final /* synthetic */ PhotoModel g;

        c(PhotoModel r1, Object r2, Map r3, String r4, INetRespCallback r5, int r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r3 = com.yy.base.utils.json.a.o(this.a);
            Map r0 = this.b;
            if (r0 != null) goto L5;
            r0 = new HashMap();
        L5:
            Map r4 = r0;
            r4.put(RemoteMessageConst.DATA, r3);
            PhotoModel.access$000(this.g, this.c, r3, r4, this.d, this.f);
        }
    }

    public PhotoModel(com.yy.framework.core.m r1) {
        super(r1);
    }

    static /* synthetic */ void access$000(PhotoModel r0, String r1, String r2, Map r3, INetRespCallback r4, int r5) {
        r0.httpReq(r1, r2, r3, r4, r5);
    }

    private <T> void httpReq(String r2, String r3, Map<String, String> r4, INetRespCallback<T> r5, int r6) {
        int r0 = 1;
        if (r6 == 1) goto L10;
        r0 = 2;
        if (r6 != 2) goto L7;
        HttpUtil.httpReqPostString(r2, r3, null, r5);
        return;
    L7:
        if (r6 == 3) goto L10;
        return;
    L10:
        HttpUtil.httpReq(r2, r4, r0, r5);
    }

    private <T> void httpReqEx(String r9, Object r10, Map<String, String> r11, INetRespCallback<T> r12, int r13) {
        if (r10 == null) goto L4;
        com.yy.base.taskexecutor.u.q(new c(this, r10, r11, r9, r12, r13));
        return;
    L4:
        httpReq(r9, "", r11, r12, r13);
    }

    private static /* synthetic */ Unit lambda$requestAlbum$0(long r3, com.yy.appbase.service.callback.k r5, GetRes r6) {
        List<String> r7 = r6.pictures;
        UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r3);
        r1.setValue("album", r7);
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).qv(r1);
        if (r5 == null) goto L7;
        r5.o(r7, r3);
        return null;
    L7:
        return null;
    }

    private static /* synthetic */ Unit lambda$requestAlbum$1(com.yy.appbase.service.callback.k r2, GetRes r3, Long r4, String r5) {
        com.yy.base.logger.m.l("PhotoModel", "get album err：" + r5, new Object[0]);
        if (r2 == null) goto L5;
        r2.onError(null, new Exception(r5), r4.intValue());
    L5:
        return null;
    }

    private /* synthetic */ void lambda$updateAlbum$2(UpdateReq r3) {
        replaceInCache(com.yy.appbase.account.b.n(), r3.pictures);
    }

    private static /* synthetic */ void lambda$updateAlbum$3(com.yy.appbase.service.callback.c0 r1, String r2) {
        r1.c(r2, 0);
    }

    private /* synthetic */ Unit lambda$updateAlbum$4(final UpdateReq r5, final com.yy.appbase.service.callback.c0 r6, final String r7, UpdateRes r8) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("PhotoModel", "updateAlbum success response = " + r8, new Object[0]);
    L6:
        com.yy.base.taskexecutor.u.t(new e1(this, r5), new f1(r6, r7));
        return null;
    L5:
        com.yy.base.logger.m.l("PhotoModel", "updateAlbum success", new Object[0]);
        goto L6
    }

    private static /* synthetic */ Unit lambda$updateAlbum$5(com.yy.appbase.service.callback.c0 r4, UpdateRes r5, Long r6, String r7) {
        int r1 = 0;
        com.yy.base.logger.m.l("PhotoModel", "updateAlbum err：" + r7, new Object[0]);
        if (r6 == null) goto L5;
        r1 = r6.intValue();
    L5:
        if (r5 == null) goto L7;
        String r8 = r5.toString();
    L8:
        r4.k(r1, r7, r8);
        return null;
    L7:
        r8 = "";
        goto L8
    }

    private void replaceInCache(long r3, List<String> r5) {
        UserInfoKS r4 = ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(r3);
        if (r4 == null) goto L5;
        r4.setValue("album", r5);
    L5:
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).qv(r4);
    }

    public static /* synthetic */ Unit tO(PhotoModel r0, UpdateReq r1, com.yy.appbase.service.callback.c0 r2, String r3, UpdateRes r4) {
        return r0.lambda$updateAlbum$4(r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit uO(com.yy.appbase.service.callback.c0 r0, UpdateRes r1, Long r2, String r3) {
        return lambda$updateAlbum$5(r0, r1, r2, r3);
    }

    private void updateAlbum(final String r7, String r8, int r9, List<String> r10, final com.yy.appbase.service.callback.c0 r11) {
        com.yy.base.logger.m.l("PhotoModel", "updateAlbum start addUrl: %s", new Object[]{r7});
        UpdateReq.Builder r0 = new UpdateReq.Builder();
        if (r10 != null) goto L5;
    L6:
        r10 = getAlbumFromCache(com.yy.appbase.account.b.n());
    L7:
        if (r10 == null) goto L24;
        if (r10.size() <= 0) goto L24;
        Iterator<String> r3 = r10.iterator();
    L12:
        if (r3.hasNext() == false) goto L18;
        String r4 = r3.next();
        if (r4.equals(r8) == true) goto L12;
        r0.pictures.add(r4);
        goto L12
    L18:
        if (TextUtils.isEmpty(r7) == true) goto L27;
        if (r9 > r10.size()) goto L25;
        if (r9 < 0) goto L25;
        Collections.reverse(r0.pictures);
        r0.pictures.add(r9, r7);
        Collections.reverse(r0.pictures);
    L25:
        r0.pictures.add(r7);
    L27:
        if (TextUtils.isEmpty(r8) == true) goto L30;
        r0.deleted_pictures.add(r8);
    L30:
        if (TextUtils.isEmpty(r7) == true) goto L32;
        r0.add_pictures.add(r7);
    L32:
        if (r11 != null) goto L34;
        return;
    L34:
        final UpdateReq r12 = r0.build();
        com.yy.base.logger.m.l("PhotoModel", "updateAlbum start req", new Object[0]);
        ((net.ihago.base.srv.ualbum.a) com.yy.hiyo.proto.p0.a(net.ihago.base.srv.ualbum.a.class)).b(r12).a().a(new g1(this, r12, r11, r7)).a(new h1(r11));
        return;
    L24:
        if (TextUtils.isEmpty(r7) == true) goto L27;
    L5:
        if (r10.isEmpty() == false) goto L7;
        goto L6
    }

    public static /* synthetic */ void vO(com.yy.appbase.service.callback.c0 r0, String r1) {
        lambda$updateAlbum$3(r0, r1);
    }

    public static /* synthetic */ void wO(PhotoModel r0, UpdateReq r1) {
        r0.lambda$updateAlbum$2(r1);
    }

    public static /* synthetic */ Unit xO(com.yy.appbase.service.callback.k r0, GetRes r1, Long r2, String r3) {
        return lambda$requestAlbum$1(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit yO(long r0, com.yy.appbase.service.callback.k r2, GetRes r3) {
        return lambda$requestAlbum$0(r0, r2, r3);
    }

    public void addPhotoToAlbum(String r7, com.yy.appbase.service.callback.c0 r8) {
        updateAlbum(r7, "", -1, null, r8);
    }

    public void deletePhotoFromAlbum(String r7, com.yy.appbase.service.callback.c0 r8) {
        updateAlbum("", r7, -1, null, r8);
    }

    public List<String> getAlbumFromCache(long r3) {
        UserInfoKS r4 = ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.album;
    }

    public void putPhoto(String r7, int r8, com.yy.appbase.service.callback.c0 r9) {
        String r0 = com.yy.base.utils.w1.L(r7);
        if (r8 != 1) goto L5;
        StringBuilder r1 = new StringBuilder();
        r1.append("album/");
    L9:
        r1.append(r0);
        String r2 = r1.toString();
    L10:
        ((com.yy.appbase.service.y) getServiceManager().U(com.yy.appbase.service.y.class)).bf(r2, r7, new a(this, r8, r9));
        return;
    L5:
        if (r8 == 2) goto L7;
        r2 = "";
        goto L10
    L7:
        r1 = new StringBuilder();
        r1.append("uurl/");
        r1.append(com.yy.appbase.account.b.n());
        r1.append("_");
        r1.append(System.currentTimeMillis() / 1000);
        goto L9
    }

    public void replaceAllAlbum(List<String> r7, com.yy.appbase.service.callback.c0 r8) {
        updateAlbum("", "", -1, r7, r8);
    }

    public void replacePhotoFromAlbum(String r7, String r8, int r9, com.yy.appbase.service.callback.c0 r10) {
        updateAlbum(r7, r8, r9, null, r10);
    }

    public void requestAlbum(final long r3, @Nullable final com.yy.appbase.service.callback.k r5) {
        new UidBean().uid = r3;
        GetReq r0 = new GetReq.Builder().uid(Long.valueOf(r3)).build();
        ((net.ihago.base.srv.ualbum.a) com.yy.hiyo.proto.p0.a(net.ihago.base.srv.ualbum.a.class)).a(r0).a().a(new i1(r3, r5)).a(new j1(r5));
    }

    public void updateAvatar(String r10, com.yy.appbase.service.callback.c0 r11) {
        com.yy.base.logger.m.l("PhotoModel", "start uploading avatar url to server", new Object[0]);
        AvatarParamBean r5 = new AvatarParamBean();
        r5.avatarUrl = r10;
        if (r11 != null) goto L5;
        return;
    L5:
        httpReqEx(UriProvider.g0, r5, null, new b(this, r11, r10), 3);
    }
}
