package com.duowan.hiyo.dress.innner.business.preview;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.duowan.hiyo.soloshow.base.e;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.c0;
import com.yy.appbase.service.callback.l;
import com.yy.appbase.service.callback.v;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import kotlin.text.h;
import net.ihago.uinfo.api.uinfo.ERet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class DressPreviewWindow extends DefaultWindow {

    @NotNull
    private final String a;

    @Nullable
    private Function1<? super Boolean, Unit> b;
    private boolean c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @Nullable
    private com.yy.appbase.dress.a f;

    public static final class a implements c0 {
        final /* synthetic */ DressPreviewWindow a;
        final /* synthetic */ String b;

        a(DressPreviewWindow r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.c0
        public void c(@Nullable String r5, int r6) {
            com.yy.base.featurelog.c.l("onChangeAvatarClick upload onUISuccess path = " + this.b + " imageUr = " + r5);
            m.l(DressPreviewWindow.wc(this.a), "onChangeAvatarClick upload onUISuccess path: " + this.b + " , imageUrl: " + r5, new Object[0]);
            DressPreviewWindow r7 = this.a;
            if (r5 != null) goto L5;
            r5 = "";
        L5:
            DressPreviewWindow.Ec(r7, r5);
            z.i().l(y.b(a0.A, Long.valueOf(com.yy.appbase.account.b.n())));
            ToastUtils.q(g.b, x0.k(R.string.upload_success), 0);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10015"));
        }

        @Override // com.yy.appbase.service.callback.b0
        public void k(int r3, @Nullable String r4, @Nullable String r5) {
            com.yy.base.featurelog.c.l("onChangeAvatarClick upload onResponseError response = " + r5);
            m.l(DressPreviewWindow.wc(this.a), "onChangeAvatarClick upload onResponseError response = " + r5, new Object[0]);
            if (r3 == ERet.KRetUinfoAvatarLimit.getValue()) goto L6;
            ToastUtils.q(g.b, x0.k(R.string.upload_failed), 0);
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(@Nullable com.hiyo.grace.g<?> r2, @Nullable Exception r3, int r4) {
            com.yy.base.featurelog.c.l("onChangeAvatarClick upload onError = " + r3);
            m.l(DressPreviewWindow.wc(this.a), "onChangeAvatarClick upload onError = " + r3, new Object[0]);
            ToastUtils.q(g.b, x0.k(R.string.upload_failed), 0);
        }
    }

    @SourceDebugExtension
    public static final class b implements v {
        final /* synthetic */ boolean a;
        final /* synthetic */ DressPreviewWindow b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DressPreviewWindow a;

            public a(DressPreviewWindow r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Function1<Boolean, Unit> r0 = this.a.getOnBackClicked();
                if (r0 == null) goto L6;
                r0.invoke(Boolean.FALSE);
                return;
            }
        }

        b(boolean r1, DressPreviewWindow r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(@Nullable String r1, long r2) {
            if (this.a == false) goto L6;
            ToastUtils.q(g.b, x0.k(R.string.check_network_and_retry), 0);
            return;
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NotNull UserInfoKS r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            z.i().l(new y(com.yy.appbase.notify.a.b1));
            if (this.a == false) goto L6;
            ToastUtils.q(g.b, x0.k(R.string.tips_restore_avatar_success), 0);
            u.X(new a(this.b), 2000);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("reuse_previous_avatar_click"));
            return;
        }
    }

    public static final class c implements com.yy.appbase.service.callback.m {
        final /* synthetic */ DressPreviewWindow a;

        c(DressPreviewWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(@Nullable String r3) {
            if (r3 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            ToastUtils.q(g.b, x0.k(R.string.upload_failed), 0);
            com.yy.base.featurelog.c.l("onChangeAvatarClick avatar path is null");
            m.l(DressPreviewWindow.wc(this.a), "onChangeAvatarClick avatar path is null", new Object[0]);
            return;
        L12:
            DressPreviewWindow.xc(this.a, r3);
            return;
        L5:
            if (h.C(r3) == true) goto L8;
            r1 = false;
            goto L9
        }

        @Override // com.yy.appbase.service.callback.m
        public void j8() {
            DressPreviewWindow.Bc(this.a, true);
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void onBackPress() {
            l.a(this);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ DressPreviewWindow a;

        public d(DressPreviewWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1<Boolean, Unit> r0 = this.a.getOnBackClicked();
            if (r0 == null) goto L6;
            r0.invoke(Boolean.FALSE);
            return;
        }
    }

    public static final /* synthetic */ void Ac(DressPreviewWindow r0) {
        r0.Ic();
    }

    public static final /* synthetic */ void Bc(DressPreviewWindow r0, boolean r1) {
        r0.Kc(r1);
    }

    public static final /* synthetic */ void Cc(DressPreviewWindow r0) {
        r0.Mc();
    }

    public static final /* synthetic */ void Ec(DressPreviewWindow r0, String r1) {
        r0.Nc(r1);
    }

    private final void Fc(String r5) {
        com.yy.base.featurelog.c.l("onChangeAvatarClick path = " + r5);
        m.l(this.a, "onChangeAvatarClick path = " + r5, new Object[0]);
        com.yy.base.featurelog.c.l("onChangeAvatarClick start upload image");
        m.l(this.a, "onChangeAvatarClick start upload image", new Object[0]);
        ((g0) ServiceManagerProxy.getService(g0.class)).updateAvatar(r5, new a(this, r5));
    }

    private final void Ic() {
        com.duowan.hiyo.soloshow.base.g r1 = new com.duowan.hiyo.soloshow.base.g(SoloShowType.OpenDressUp, com.yy.appbase.account.b.n(), "DressPreviewWindow");
        HashMap r2 = new HashMap();
        r2.put("source", 2);
        r1.w(r2);
        r1.s(SoloShowEntrance.ProfilePage);
        e r3 = (e) ServiceManagerProxy.getService(e.class);
        if (r3 == null) goto L5;
        r3.Rm(r1);
    L5:
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (this.c == false) goto L8;
        String r5 = "go_space_click";
    L9:
        i.O(r4.e(r5));
        ((e) ServiceManagerProxy.getService(e.class)).UN(com.yy.appbase.account.b.n(), new com.duowan.hiyo.dress.innner.business.preview.c());
        return;
    L8:
        r5 = "go_decoration_click";
        goto L9
    }

    private static final void Jc(long r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_ride_click");
        if (r5 != 0) goto L5;
        String r2 = "0";
    L6:
        i.O(r0.p("if_soloshow", r2).p("soloshow_page_source", "1").p("other_uid", com.yy.appbase.account.b.n() + "").p("subject_object", "1").p("soloshow_id", String.valueOf(r5)));
        return;
    L5:
        r2 = "1";
        goto L6
    }

    private final void Kc(boolean r11) {
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r5, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        Map<String, String> r8 = j0.e(o.a("cancel_type", "2"));
        ((g0) ServiceManagerProxy.getService(g0.class)).sz(r5, false, -1, r8, new b(r11, this));
    }

    private final void Mc() {
        com.yy.hiyo.camera.base.d r0 = new com.yy.hiyo.camera.base.d(1, 1.0f);
        r0.j(true);
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).zt("FTEditAvatarProfile", new c(this), r0);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("customize_avatar_click"));
    }

    private final void Nc(String r7) {
        String r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).nick;
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…ccountUtil.getUid()).nick");
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putLong("uid", com.yy.appbase.account.b.n());
        r2.putInt("index", 0);
        ArrayList<String> r3 = new ArrayList();
        r3.add(r7);
        r2.putStringArrayList("photo_list", r3);
        r2.putBoolean("add_water_mark", true);
        r2.putInt("from_entrance", 5);
        r2.putString("watermark_nick", r0);
        r2.putBoolean("use_3d_avatar", true);
        r1.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
        r1.setData(r2);
        com.yy.framework.core.v.r().v(r1);
        u.X(new d(this), 2000);
        Kc(false);
    }

    public static /* synthetic */ void uc(long r0) {
        Jc(r0);
    }

    public static final /* synthetic */ String wc(DressPreviewWindow r0) {
        return r0.a;
    }

    public static final /* synthetic */ void xc(DressPreviewWindow r0, String r1) {
        r0.Fc(r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        throw null;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnBackClicked() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.f = null;
        this.d.a();
    }

    @KvoMethodAnnotation(name = "shot3d", sourceClass = UserInfoKS.class, thread = 1)
    public final void onSceneChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        Object r4 = r3.n("");
        Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.caseNewValue(\"\")");
        String r5 = (String) r4;
        if ((!h.C(r5)) == false) goto L12;
        com.yy.appbase.dress.a r0 = this.f;
        if (r0 == null) goto L7;
        String r1 = r0.a();
    L9:
        if (Intrinsics.c(r5, r1) == true) goto L13;
        throw null;
    L13:
        return;
    L7:
        r1 = null;
        goto L9
    }

    public final void setData(@NotNull com.yy.appbase.dress.a r2) {
        Intrinsics.checkNotNullParameter(r2, "enterParams");
        this.f = r2;
        this.c = r2.c();
        throw null;
    }

    public final void setOnBackClicked(@Nullable Function1<? super Boolean, Unit> r1) {
        this.b = r1;
    }
}
