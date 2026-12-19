package com.yy.hiyo.bbs.bussiness.musicmaster;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.base.callback.q;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f extends k implements com.yy.hiyo.bbs.bussiness.musicmaster.a, q {

    @Nullable
    private MusicMasterWindow a;

    @NotNull
    private final String b;

    @Nullable
    private MusicMasterListVM c;

    @NotNull
    private final PageMvpContext d;
    private long f;
    private long g;
    private long h;

    public static final class a implements com.yy.hiyo.share.base.g {
        a() {
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull com.yy.hiyo.share.base.g.a r2) {
            Intrinsics.checkNotNullParameter(r2, "result");
        }
    }

    @SourceDebugExtension
    public static final class b implements t {
        final /* synthetic */ f a;

        public static final class a implements com.yy.hiyo.share.base.g {
            a() {
            }

            @Override // com.yy.hiyo.share.base.g
            public void a(@NotNull com.yy.hiyo.share.base.g.a r2) {
                Intrinsics.checkNotNullParameter(r2, "result");
            }
        }

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r27) {
            Intrinsics.checkNotNullParameter(r27, "userInfo");
            if (r27.size() != 0) goto L5;
            return;
        L5:
            HagoShareData.c r2 = HagoShareData.Companion;
            long r6 = com.yy.appbase.account.b.n();
            String r3 = x0.l(R.string.title_share_music_master, new Object[]{r27.get(0).nick});
            Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.title…master, userInfo[0].nick)");
            String r4 = x0.l(R.string.short_tips_share_music_master_subtitle, new Object[]{r27.get(0).nick});
            Intrinsics.checkNotNullExpressionValue(r4, "getString(\n             …                        )");
            String r5 = x0.l(R.string.short_tips_share_music_master_content, new Object[]{Long.valueOf(f.yO(this.a)), Long.valueOf(f.xO(this.a))});
            Intrinsics.checkNotNullExpressionValue(r5, "getString(\n             …                        )");
            String r12 = com.yy.base.env.a.a() + "bbs/musicMaster?likeCount=" + f.xO(this.a) + "&songCount=" + f.yO(this.a) + "&uid=" + f.zO(this.a);
            String r1 = r27.get(0).avatar;
            Intrinsics.checkNotNullExpressionValue(r1, "userInfo[0].avatar");
            HagoShareData.a r7 = new HagoShareData.a(5, "bbs", r6, "", r3, r4, r5, r12, r1, 0, null, null, null, null, null, null, 0, 0, 261632, null);
            r7.C(0);
            r7.H(true);
            ((com.yy.hiyo.share.base.c) this.a.getServiceManager().U(com.yy.hiyo.share.base.c.class)).IC(13, ShareData.builder().d(r7.a()).b(), new a());
        }
    }

    public f(@Nullable m r3) {
        super(r3);
        this.b = "MusicMasterController";
        PageMvpContext.b r4 = PageMvpContext.k;
        Context r0 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r0, "mContext");
        this.d = r4.b(r0, "MusicMaster");
    }

    private static final void AO(UserInfoKS r26, f r27) {
        Intrinsics.checkNotNullParameter(r26, "$info");
        Intrinsics.checkNotNullParameter(r27, "this$0");
        HagoShareData.c r2 = HagoShareData.Companion;
        long r6 = com.yy.appbase.account.b.n();
        String r3 = x0.l(R.string.title_share_music_master, new Object[]{r26.nick});
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.title…_music_master, info.nick)");
        String r4 = x0.l(R.string.short_tips_share_music_master_subtitle, new Object[]{r26.nick});
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.short…ster_subtitle, info.nick)");
        String r5 = x0.l(R.string.short_tips_share_music_master_content, new Object[]{Long.valueOf(r27.h), Long.valueOf(r27.g)});
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.short…nt, songCount, likeCount)");
        String r12 = com.yy.base.env.a.a() + "bbs/musicMaster?likeCount=" + r27.g + "&songCount=" + r27.h + "&uid=" + r27.f;
        String r0 = r26.avatar;
        Intrinsics.checkNotNullExpressionValue(r0, "info.avatar");
        HagoShareData.a r1 = new HagoShareData.a(5, "bbs", r6, "", r3, r4, r5, r12, r0, 0, null, null, null, null, null, null, 0, 0, 261632, null);
        r1.C(0);
        r1.H(true);
        ((com.yy.hiyo.share.base.c) r27.getServiceManager().U(com.yy.hiyo.share.base.c.class)).IC(13, ShareData.builder().d(r1.a()).b(), new a());
    }

    private static final void BO(f r1, u r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L11;
        MusicMasterWindow r3 = r1.a;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r2.a().isEmpty() == false) goto L9;
        r3.showNoData();
        com.yy.hiyo.bbs.base.a.a.s();
        return;
    L9:
        r3.Jc(r2.a(), r2.b().e());
        return;
    }

    private static final void CO(f r1, u r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L8;
        MusicMasterWindow r3 = r1.a;
        if (r3 == null) goto L9;
        r3.Ec(r2.a(), r2.b().e());
        return;
    L9:
        return;
    }

    private static final void DO(f r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L8;
        MusicMasterWindow r3 = r1.a;
        if (r3 == null) goto L9;
        r3.showError();
        return;
    L9:
        return;
    }

    private final void hideWindow() {
        MusicMasterWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        this.c = null;
        this.f = 0;
        return;
    }

    private final void requestData() {
        if (this.c != null) goto L5;
        MusicMasterListVM r0 = new MusicMasterListVM();
        r0.i().j(this.d.G2(), new com.yy.hiyo.bbs.bussiness.musicmaster.b(this));
        r0.f().j(this.d.G2(), new c(this));
        r0.e().j(this.d.G2(), new d(this));
        this.c = r0;
    L5:
        MusicMasterWindow r1 = this.a;
        if (r1 == null) goto L8;
        r1.showLoading();
    L8:
        MusicMasterListVM r2 = this.c;
        if (r2 == null) goto L12;
        r2.h(this.f);
        return;
    }

    private final void showWindow() {
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        MusicMasterWindow r0 = new MusicMasterWindow(r1, this, "MusicMasterWindow", this);
        this.a = r0;
        r0.setRefreshCallback(this);
        this.mWindowMgr.r(this.a, true);
    }

    public static /* synthetic */ void tO(f r0, Boolean r1) {
        DO(r0, r1);
    }

    public static /* synthetic */ void uO(f r0, u r1) {
        BO(r0, r1);
    }

    public static /* synthetic */ void vO(UserInfoKS r0, f r1) {
        AO(r0, r1);
    }

    public static /* synthetic */ void wO(f r0, u r1) {
        CO(r0, r1);
    }

    public static final /* synthetic */ long xO(f r2) {
        return r2.g;
    }

    public static final /* synthetic */ long yO(f r2) {
        return r2.h;
    }

    public static final /* synthetic */ long zO(f r2) {
        return r2.f;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void C() {
        q.a.b(this);
        MusicMasterListVM r0 = this.c;
        if (r0 == null) goto L6;
        r0.h(this.f);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.musicmaster.a
    public void N2() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_click").p("hago_share_enter", "2"));
        final UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(this.f);
        Intrinsics.checkNotNullExpressionValue(r1, "userinfoService.getUserInfo(uid)");
        if (r1.ver <= 0) goto L5;
        com.yy.base.taskexecutor.u.W(new e(r1, this));
        return;
    L5:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(this.f, new b(this));
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void T() {
        q.a.d(this);
        MusicMasterListVM r0 = this.c;
        if (r0 == null) goto L6;
        r0.h(this.f);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void h() {
        q.a.a(this);
        MusicMasterListVM r0 = this.c;
        if (r0 == null) goto L6;
        r0.k();
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        if (r4.getData() == null) goto L11;
        Bundle r5 = r4.getData();
        this.f = r5.getLong("uid");
        this.g = r5.getLong("likeCount");
        this.h = r5.getLong("songCount");
    L11:
        showWindow();
        requestData();
        return;
    L5:
        if (r4.what != com.yy.appbase.a.C0726a.h) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void i() {
        q.a.c(this);
        MusicMasterListVM r0 = this.c;
        if (r0 == null) goto L6;
        r0.h(this.f);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.musicmaster.a
    public void onBack() {
        hideWindow();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        MusicMasterWindow r0 = this.a;
        if (r0 == null) goto L6;
        r0.Fc();
    L6:
        if (Intrinsics.c(this.a, r2) == false) goto L9;
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        MusicMasterWindow r2 = this.a;
        if (r2 == null) goto L6;
        r2.Ic();
        return;
    }
}
