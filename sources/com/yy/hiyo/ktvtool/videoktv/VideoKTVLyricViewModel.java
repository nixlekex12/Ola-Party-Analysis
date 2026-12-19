package com.yy.hiyo.ktvtool.videoktv;

import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.NonNullService;
import com.yy.base.logger.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.hiyo.ktvtool.base.common.g;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class VideoKTVLyricViewModel extends g implements t {
    static final /* synthetic */ l<Object>[] j = null;

    @NotNull
    private final j c;

    @NotNull
    private final NonNullService d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> f;
    private boolean g;
    private boolean h;
    private long i;

    public static final class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ VideoKTVLyricViewModel a;
        final /* synthetic */ long b;

        a(VideoKTVLyricViewModel r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r5, long r6) {
            boolean r7 = false;
            m.d("VideoKTVLyricViewModel", "hasLyricPermission onError " + r5 + ", " + r6, new Object[0]);
            VideoKTVLyricViewModel r8 = this.a;
            if (com.yy.appbase.account.b.n() != this.b) goto L5;
            r7 = true;
        L5:
            VideoKTVLyricViewModel.r(r8, r7);
            VideoKTVLyricViewModel.m(this.a).n(Boolean.valueOf(VideoKTVLyricViewModel.l(this.a)));
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r10) {
            Intrinsics.checkNotNullParameter(r10, "userInfo");
            boolean r0 = false;
            UserInfoKS r1 = (UserInfoKS) r.k0(r10, 0);
            UserInfoKS r11 = (UserInfoKS) r.k0(r10, 1);
            VideoKTVLyricViewModel r3 = this.a;
            List r4 = VideoKTVLyricViewModel.o(r3);
            String r5 = null;
            if (r1 == null) goto L5;
            String r6 = r1.country;
        L6:
            if (r6 != null) goto L8;
            r6 = "";
        L8:
            Locale r7 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(r7, "ENGLISH");
            String r8 = r6.toUpperCase(r7);
            Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).toUpperCase(locale)");
            if (r4.contains(r8) == true) goto L27;
            if (r11 == null) goto L12;
            String r9 = r11.region;
        L13:
            if (r1 == null) goto L15;
            String r12 = r1.region;
        L17:
            if (Intrinsics.c(r9, r12) == true) goto L27;
            if (r11 == null) goto L20;
            String r13 = r11.country;
        L21:
            if (r1 == null) goto L24;
            r5 = r1.country;
        L24:
            if (Intrinsics.c(r13, r5) == true) goto L27;
            boolean r14 = false;
        L28:
            VideoKTVLyricViewModel.r(r3, r14);
            m.l("VideoKTVLyricViewModel", "hasLyricPermission onUISuccess hasLyricPermission " + VideoKTVLyricViewModel.l(this.a) + ", isLinkMic " + VideoKTVLyricViewModel.p(this.a) + ", owner " + r1 + ", me " + r11, new Object[0]);
            if (this.b != com.yy.appbase.account.b.n()) goto L32;
            com.yy.appbase.safelivedata.a r15 = VideoKTVLyricViewModel.m(this.a);
            r0 = VideoKTVLyricViewModel.l(this.a);
        L31:
            r15.n(Boolean.valueOf(r0));
            return;
        L32:
            r15 = VideoKTVLyricViewModel.m(this.a);
            if (VideoKTVLyricViewModel.l(this.a) == false) goto L31;
            if (VideoKTVLyricViewModel.p(this.a) == true) goto L31;
            r0 = true;
            goto L31
        L20:
            r13 = null;
            goto L21
        L15:
            r12 = null;
            goto L17
        L12:
            r9 = null;
        L27:
            r14 = true;
            goto L28
        L5:
            r6 = null;
            goto L6
        }
    }

    static {
        j = new l[]{z.i(new PropertyReference1Impl(VideoKTVLyricViewModel.class, "userService", "getUserService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    public VideoKTVLyricViewModel(@NotNull com.yy.hiyo.ktvtool.base.common.b r2) {
        Intrinsics.checkNotNullParameter(r2, "handler");
        super(r2);
        this.c = k.b(VideoKTVLyricViewModel$lyricCountries$2.INSTANCE);
        this.d = new NonNullService(z.b(g0.class));
        this.f = com.yy.appbase.safelivedata.a.m.a(Boolean.FALSE);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.N0, this);
    }

    public static final /* synthetic */ boolean l(VideoKTVLyricViewModel r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a m(VideoKTVLyricViewModel r0) {
        return r0.f;
    }

    public static final /* synthetic */ List o(VideoKTVLyricViewModel r0) {
        return r0.u();
    }

    public static final /* synthetic */ boolean p(VideoKTVLyricViewModel r0) {
        return r0.h;
    }

    public static final /* synthetic */ void r(VideoKTVLyricViewModel r0, boolean r1) {
        r0.g = r1;
    }

    private final List<String> u() {
        return (List) this.c.getValue();
    }

    private final g0 v() {
        return (g0) this.d.c(this, j[0]);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.NOTIFICATION);
        if (r7.a != com.yy.appbase.notify.a.N0) goto L30;
        Object r8 = r7.b;
        Boolean r1 = null;
        if ((r8 instanceof HashMap) == false) goto L7;
        HashMap r9 = (HashMap) r8;
    L8:
        if (r9 == null) goto L31;
        boolean r2 = false;
        m.l("VideoKTVLyricViewModel", "CHANNEL_LINK_MIC_CHANGED " + r9 + ", hasLyricPermission " + this.g, new Object[0]);
        Object r10 = r9.get("is_link_mic");
        if ((r10 instanceof Boolean) == false) goto L12;
        r1 = (Boolean) r10;
    L12:
        boolean r11 = com.yy.appbase.extension.a.a(r1);
        this.h = r11;
        if (r11 == true) goto L15;
        this.f.n(Boolean.valueOf(this.g));
        return;
    L15:
        if (this.i != 0) goto L17;
    L21:
        boolean r0 = false;
    L22:
        com.yy.appbase.safelivedata.a<Boolean> r3 = this.f;
        if (r0 == true) goto L25;
    L27:
        r3.n(Boolean.valueOf(r2));
        return;
    L25:
        if (this.g == false) goto L27;
        r2 = true;
        goto L27
    L17:
        if (com.yy.appbase.account.b.n() == this.i) goto L21;
        if (this.h == true) goto L21;
        r0 = true;
        goto L22
    L31:
        return;
    L7:
        r9 = null;
        goto L8
    }

    @NotNull
    public final LiveData<Boolean> w(long r6) {
        m.l("VideoKTVLyricViewModel", "hasLyricPermission owner " + r6 + ", me " + com.yy.appbase.account.b.n() + ", isLinkMic " + this.h, new Object[0]);
        this.i = r6;
        v().O6(r.p(new Long[]{Long.valueOf(r6), Long.valueOf(com.yy.appbase.account.b.n())}), new a(this, r6));
        return this.f;
    }
}
