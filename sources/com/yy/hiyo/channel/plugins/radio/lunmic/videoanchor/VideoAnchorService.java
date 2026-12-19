package com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor;

import android.os.Bundle;
import android.os.Message;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.carousel.AddAnchorReq;
import net.ihago.channel.srv.carousel.AddAnchorRes;
import net.ihago.channel.srv.carousel.DelAnchorReq;
import net.ihago.channel.srv.carousel.DelAnchorRes;
import net.ihago.channel.srv.carousel.GetAnchorsReq;
import net.ihago.channel.srv.carousel.GetAnchorsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class VideoAnchorService implements f, com.yy.framework.core.t {

    @NotNull
    public static final a f = null;

    @NotNull
    private Page a;
    private int b;

    @NotNull
    private Set<Long> c;

    @NotNull
    private final kotlin.j d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<AddAnchorRes> {
        final /* synthetic */ VideoAnchorService g;
        final /* synthetic */ UserInfoKS h;
        final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e i;

        b(VideoAnchorService r1, UserInfoKS r2, com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((AddAnchorRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r0 = this.i;
            if (r0 == null) goto L6;
            r0.onError(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((AddAnchorRes) r1, r2, r4);
        }

        public void x(@NotNull AddAnchorRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            com.yy.base.logger.m.l("VideoAnchorService", "requestAddVideoAnchor, code=" + r4 + ", msg=" + r6, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r4) == true) goto L5;
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r5 = this.i;
            if (r5 == null) goto L16;
            r5.onError((int) r4, r6);
            return;
        L16:
            return;
        L5:
            if (VideoAnchorService.e(this.g).contains(Long.valueOf(this.h.uid)) == true) goto L7;
            VideoAnchorService.e(this.g).add(Long.valueOf(this.h.uid));
            VideoAnchorService.b(this.g).getVideoAnchorList().add(this.h);
        L7:
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r7 = this.i;
            if (r7 == null) goto L14;
            r7.onSuccess();
            return;
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.k<DelAnchorRes> {
        final /* synthetic */ VideoAnchorService g;
        final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e h;
        final /* synthetic */ long i;

        c(VideoAnchorService r1, com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((DelAnchorRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r0 = this.h;
            if (r0 == null) goto L6;
            r0.onError(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((DelAnchorRes) r1, r2, r4);
        }

        public void x(@NotNull DelAnchorRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            com.yy.base.logger.m.l("VideoAnchorService", "requestDeleteVideoAnchor, code=" + r6 + ", msg=" + r8, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r6) == false) goto L15;
            UserInfoKS r7 = null;
            com.yy.base.event.kvo.list.a<UserInfoKS> r9 = VideoAnchorService.b(this.g).getVideoAnchorList();
            long r10 = this.i;
            Iterator<UserInfoKS> r11 = r9.iterator();
        L6:
            if (r11.hasNext() == false) goto L10;
            UserInfoKS r0 = r11.next();
            if (r0.uid != r10) goto L6;
            r7 = r0;
            goto L6
        L10:
            if (r7 == null) goto L12;
            VideoAnchorService r12 = this.g;
            VideoAnchorService.e(r12).remove(Long.valueOf(r7.uid));
            VideoAnchorService.b(r12).getVideoAnchorList().remove(r7);
        L12:
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r13 = this.h;
            if (r13 == null) goto L24;
            r13.onSuccess();
            return;
        L24:
            return;
        L15:
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r14 = this.h;
            if (r14 == null) goto L26;
            r14.onError((int) r6, r8);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<BaseResponseBean<com.yy.hiyo.im.session.base.interfaces.e>> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e a;
        final /* synthetic */ VideoAnchorService b;
        final /* synthetic */ boolean c;
        final /* synthetic */ String d;

        d(com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r1, VideoAnchorService r2, boolean r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(BaseResponseBean<com.yy.hiyo.im.session.base.interfaces.e> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r4 = this.a;
            if (r4 == null) goto L5;
            r4.onError(-1, "search error");
        L5:
            com.yy.base.logger.m.d("VideoAnchorService", "searchUser failed, search content: " + this.d, new Object[0]);
        }

        public void a(@Nullable BaseResponseBean<com.yy.hiyo.im.session.base.interfaces.e> r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            if (r6 != null) goto L10;
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r8 = this.a;
            if (r8 == null) goto L7;
            r8.onError(-2, "data is null");
        L7:
            com.yy.base.logger.m.d("VideoAnchorService", "requestSearchUser result is null", new Object[0]);
            return;
        L10:
            if (r6.isSuccess() == false) goto L29;
            com.yy.hiyo.im.session.base.interfaces.e r9 = r6.data;
            if (r9 != null) goto L14;
        L26:
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r10 = this.a;
            if (r10 == null) goto L37;
            r10.onError(r6.code, r6.message);
            return;
        L37:
            return;
        L14:
            if (r9.getList() == null) goto L26;
            ArrayList r11 = new ArrayList();
            g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
            List<com.yy.hiyo.im.session.base.interfaces.d> r12 = r6.data.getList();
            Intrinsics.checkNotNullExpressionValue(r12, "data.data.list");
            Iterator<T> r13 = r12.iterator();
        L17:
            if (r13.hasNext() == false) goto L19;
            com.yy.hiyo.im.session.base.interfaces.d r1 = (com.yy.hiyo.im.session.base.interfaces.d) r13.next();
            UserInfoKS r2 = r0.u3(r1.getUid());
            r2.setValue("avatar", r1.getAvatarUrl());
            r2.setValue("nick", r1.getName());
            r2.setValue("sex", Integer.valueOf(r1.getSex()));
            r2.setValue("birthday", r1.getBirthday());
            Intrinsics.checkNotNullExpressionValue(r2, "userInfoService.getUserI…                        }");
            r11.add(r2);
            goto L17
        L19:
            r0.fv(r11);
            VideoAnchorService r14 = this.b;
            VideoAnchorService.h(r14, VideoAnchorService.c(r14) + r11.size());
            if (this.c == false) goto L22;
            VideoAnchorService.b(this.b).getSearchUserResult().d(r11);
        L23:
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r15 = this.a;
            if (r15 == null) goto L35;
            r15.onSuccess();
            return;
        L35:
            return;
        L22:
            VideoAnchorService.b(this.b).getSearchUserResult().addAll(r11);
            goto L23
        L29:
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r3 = this.a;
            if (r3 == null) goto L32;
            r3.onError(r6.code, r6.message);
        L32:
            com.yy.base.logger.m.l("VideoAnchorService", "searchUser failed code: " + r6.code + ",msg:" + r6.message, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class e extends com.yy.hiyo.proto.callback.k<GetAnchorsRes> {
        final /* synthetic */ VideoAnchorService g;
        final /* synthetic */ boolean h;
        final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d i;

        e(VideoAnchorService r1, boolean r2, com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetAnchorsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d r0 = this.i;
            if (r0 == null) goto L6;
            r0.onError(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetAnchorsRes) r1, r2, r4);
        }

        public void x(@NotNull GetAnchorsRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            boolean r1 = false;
            com.yy.base.logger.m.l("VideoAnchorService", "requestVideoAnchorList, code=" + r6 + ", msg=" + r8 + ", list size:" + com.yy.base.utils.r.t(r5.anchors), new Object[0]);
            if (com.yy.hiyo.proto.r.u(r6) == false) goto L22;
            VideoAnchorService r7 = this.g;
            Page r9 = r5.page;
            Intrinsics.checkNotNullExpressionValue(r9, "res.page");
            VideoAnchorService.i(r7, r9);
            ArrayList r10 = new ArrayList();
            List<UserInfo> r11 = r5.anchors;
            if (r11 == null) goto L12;
            VideoAnchorService r12 = this.g;
            Iterator<T> r13 = r11.iterator();
        L8:
            if (r13.hasNext() == false) goto L12;
            UserInfo r14 = (UserInfo) r13.next();
            if (VideoAnchorService.e(r12).contains(r14.uid) == true) goto L8;
            Set r0 = VideoAnchorService.e(r12);
            Long r2 = r14.uid;
            Intrinsics.checkNotNullExpressionValue(r2, "it.uid");
            r0.add(r2);
            Intrinsics.checkNotNullExpressionValue(r14, "it");
            r10.add(VideoAnchorService.f(r12, r14));
        L12:
            ((g0) ServiceManagerProxy.getService(g0.class)).fv(r10);
            if (this.h == false) goto L15;
            VideoAnchorService.b(this.g).getVideoAnchorList().d(r10);
        L16:
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d r15 = this.i;
            if (r15 == null) goto L31;
            Long r16 = VideoAnchorService.d(this.g).offset;
            Intrinsics.checkNotNullExpressionValue(r16, "mPage.offset");
            long r17 = r16.longValue();
            Long r18 = VideoAnchorService.d(this.g).total;
            Intrinsics.checkNotNullExpressionValue(r18, "mPage.total");
            if (r17 >= r18.longValue()) goto L21;
            r1 = true;
        L21:
            r15.a(r1);
            return;
        L31:
            return;
        L15:
            VideoAnchorService.b(this.g).getVideoAnchorList().addAll(r10);
            goto L16
        L22:
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d r19 = this.i;
            if (r19 == null) goto L33;
            r19.onError((int) r6, r8);
            return;
        }
    }

    static {
        f = new a(null);
    }

    public VideoAnchorService() {
        this.a = new Page(0L, 0L, 0L, 0L);
        this.c = new LinkedHashSet();
        z.i().p(com.yy.framework.core.e.r, this);
        this.d = kotlin.k.a(LazyThreadSafetyMode.NONE, VideoAnchorService$mData$2.INSTANCE);
    }

    public static final /* synthetic */ VideoAnchorModuleData b(VideoAnchorService r0) {
        return r0.n();
    }

    public static final /* synthetic */ int c(VideoAnchorService r0) {
        return r0.b;
    }

    public static final /* synthetic */ Page d(VideoAnchorService r0) {
        return r0.a;
    }

    public static final /* synthetic */ Set e(VideoAnchorService r0) {
        return r0.c;
    }

    public static final /* synthetic */ UserInfoKS f(VideoAnchorService r0, UserInfo r1) {
        return r0.p(r1);
    }

    public static final /* synthetic */ void h(VideoAnchorService r0, int r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void i(VideoAnchorService r0, Page r1) {
        r0.a = r1;
    }

    private final VideoAnchorModuleData n() {
        return (VideoAnchorModuleData) this.d.getValue();
    }

    private final UserInfoKS p(UserInfo r4) {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r1 = r4.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "userInfo.uid");
        UserInfoKS r2 = r0.u3(r1.longValue());
        Intrinsics.checkNotNullExpressionValue(r2, "userInfoService.getUserInfo(userInfo.uid)");
        r2.setValue("avatar", r4.avatar);
        r2.setValue("nick", r4.nick);
        r2.setValue("sex", Integer.valueOf((int) r4.sex.longValue()));
        r2.setValue("birthday", r4.birthday);
        r2.setValue("lastLoginLocation", r4.last_login_location);
        r2.setValue("hideLocation", r4.hide_location);
        return r2;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f
    public void WA() {
        n().getSearchUserResult().clear();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f
    public void X5(@NotNull String r4, @NotNull UserInfoKS r5, @Nullable com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "userInfo");
        com.yy.base.logger.m.l("VideoAnchorService", "requestAddVideoAnchor, cid=" + r4 + ", uid=" + r5.uid, new Object[0]);
        com.yy.hiyo.proto.r.o().H(new AddAnchorReq.Builder().cid(r4).uid(Long.valueOf(r5.uid)).build(), new b(this, r5, r6));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f
    @NotNull
    public VideoAnchorModuleData a() {
        return n();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f
    public void jG(@NotNull String r5, long r6, @Nullable com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r8) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        com.yy.base.logger.m.l("VideoAnchorService", "requestDeleteVideoAnchor, cid=" + r5 + ", uid=" + r6, new Object[0]);
        com.yy.hiyo.proto.r.o().H(new DelAnchorReq.Builder().cid(r5).uids(kotlin.collections.r.r(new Long[]{Long.valueOf(r6)})).build(), new c(this, r8, r6));
    }

    public void l() {
        n().getSearchUserResult().clear();
        n().getVideoAnchorList().clear();
        this.c.clear();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        l();
        return;
    L10:
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.r) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f
    public void px() {
        n().getVideoAnchorList().clear();
        this.c.clear();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f
    public void x5(boolean r5, @NotNull String r6, @Nullable com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e r7) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CONTENT);
        if (r5 == false) goto L5;
        this.b = 0;
    L5:
        Bundle r1 = new Bundle();
        r1.putInt("index", this.b);
        r1.putString(RemoteMessageConst.Notification.CONTENT, kotlin.text.h.f1(r6).toString());
        r1.putInt("plimit", 15);
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.SEARCH_USER;
        r0.setData(r1);
        r0.obj = new d(r7, this, r5, r6);
        v.r().n(r0);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f
    public void zy(boolean r7, @NotNull String r8, @Nullable com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        com.yy.base.logger.m.l("VideoAnchorService", "requestVideoAnchorList, offset=" + this.a.offset + ", limit=" + this.a.limit + ", snap=" + this.a.snap + "total=" + this.a.total + ", cid=" + r8 + ", isFirstPage=" + r7, new Object[0]);
        if (r7 == false) goto L5;
        this.a = new Page(0L, 0L, 0L, 0L);
        this.c.clear();
    L5:
        com.yy.hiyo.proto.r.o().H(new GetAnchorsReq.Builder().cid(r8).page(this.a).build(), new e(this, r7, r9));
    }
}
