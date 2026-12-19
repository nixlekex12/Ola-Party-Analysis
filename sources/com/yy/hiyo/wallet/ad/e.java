package com.yy.hiyo.wallet.ad;

import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.location.LocationRequest;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.AdModuleData;
import com.yy.socialplatformbase.data.AdShowConfigData;
import com.yy.socialplatformbase.data.AdvertiseType;
import com.yy.yylite.commonbase.crash.CrashSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.matrix.advert.api.admin.CacheTimingType;

/* JADX INFO: loaded from: classes9.dex */
public class e extends com.yy.framework.core.k implements com.yy.hiyo.wallet.base.h {
    private final AdModuleData a;
    private ArrayList<com.yy.socialplatformbase.callback.f> b;
    com.yy.hiyo.game.service.protocol.c c;

    class a implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;
        final /* synthetic */ e c;

        a(e r1, int r2, com.yy.socialplatformbase.callback.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r4) {
            e.uO(this.c, this.a, this.b, false);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r2, String r3) {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(r2, r3);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ boolean[] a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.socialplatformbase.callback.c c;
        final /* synthetic */ e d;

        b(e r1, boolean[] r2, int r3, com.yy.socialplatformbase.callback.c r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r3) {
            boolean[] r4 = this.a;
            if (r4[0] == true) goto L6;
            r4[0] = true;
            this.d.cx(this.b, this.c);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r2, String r3) {
            boolean[] r4 = this.a;
            if (r4[0] == true) goto L6;
            r4[0] = true;
            this.d.cx(this.b, this.c);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    class c extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(com.yy.hiyo.game.service.bean.j r5, int r6) {
            if (r5 != null) goto L4;
            return;
        L4:
            if (r5.getGameInfo() == null) goto L32;
            String r7 = r5.getGameInfo().getGid();
            com.yy.base.featurelog.d.b("FTAdv", "onGameExited gid=%s", new Object[]{r7});
            AdConfigureManager r1 = AdConfigureManager.INSTANCE;
            r1.setGameEndTime(System.currentTimeMillis());
            if (e.vO(this.a, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r7) == false) goto L8;
            return;
        L8:
            if (e.vO(this.a, 103, r7) == false) goto L11;
            return;
        L11:
            if (r5.getGameInfo().getGameMode() != 3) goto L28;
            int r8 = 100;
            if (r1.canShowAdByGameConsumedTime(100) == true) goto L15;
            r8 = 201;
            if (r1.canShowAdByGameConsumedTime(201) == true) goto L23;
            return;
        L23:
            if (this.a.z6(201) == true) goto L25;
            return;
        L25:
            if (r1.isNativeFullScreenAd(201) == true) goto L18;
        L19:
            this.a.cx(r8, null);
            return;
        L18:
            e.wO(this.a, r8, true);
            return;
        L15:
            if (this.a.z6(100) == true) goto L17;
            return;
        L17:
            if (r1.isNativeFullScreenAd(100) == false) goto L19;
        L28:
            if (r5.getGameInfo().getGameMode() != 1) goto L39;
            r1.addPkGameConsumedTotalTime();
            return;
        L39:
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPlayGameStart(com.yy.hiyo.game.service.bean.j r7) {
            if (r7 != null) goto L4;
        L16:
            AdManagerAdapter.a.n(CacheTimingType.CacheTimingTypeOpenGame);
            return;
        L4:
            if (r7.getGameInfo() == null) goto L16;
            String r0 = r7.getGameInfo().getGid();
            boolean r1 = true;
            boolean r3 = false;
            com.yy.base.featurelog.d.b("FTAdv", "onPlayGameStart gid=%s", new Object[]{r0});
            AdConfigureManager.INSTANCE.setGameStartTime(System.currentTimeMillis());
            if (r7.getGameInfo().getGameMode() != 3) goto L16;
            if (e.vO(this.a, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r0) == false) goto L11;
            this.a.YC(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, null);
            r3 = true;
        L11:
            if (e.vO(this.a, 103, r0) == false) goto L13;
            this.a.YC(103, null);
        L14:
            if (r1 == true) goto L16;
            this.a.YC(100, null);
            this.a.YC(201, null);
            goto L16
        L13:
            r1 = r3;
            goto L14
        }
    }

    class d implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void a() {
            e.xO(this.a).a();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r1) {
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r1, String r2) {
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.e$e, reason: collision with other inner class name */
    class C2447e implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ com.yy.socialplatformbase.callback.c a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ long d;
        final /* synthetic */ e e;

        C2447e(e r1, com.yy.socialplatformbase.callback.c r2, int r3, int r4, long r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r11) {
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L5;
            r0.n(r11);
        L5:
            HashMap r7 = new HashMap();
            r7.put("adType", String.valueOf(this.b));
            r7.put("adPlatform", String.valueOf(r11.c()));
            r7.put("biddingType", String.valueOf(r11.d()));
            e.yO(this.e, this.c, "ad_cache/" + this.c, System.currentTimeMillis() - this.d, "0", r7);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r8, String r9) {
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L5;
            r0.onError(r8, r9);
        L5:
            if (r8 != 0) goto L8;
            r8 = 200000;
        L8:
            if (r8 == 99999998) goto L11;
            e.zO(this.e, this.c, "ad_cache/" + this.c, System.currentTimeMillis() - this.d, r8 + "");
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    class f implements com.yy.socialplatformbase.callback.c {
        boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.socialplatformbase.callback.c c;
        final /* synthetic */ long d;
        final /* synthetic */ e e;

        f(e r1, int r2, com.yy.socialplatformbase.callback.c r3, long r4) {
            this.e = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void a() {
            com.yy.socialplatformbase.callback.c r0 = this.c;
            if (r0 == null) goto L5;
            r0.a();
        L5:
            e.CO(this.e);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void b(@NonNull com.yy.socialplatformbase.data.a r4) {
            if (e.AO(this.e) == null) goto L8;
            Iterator r0 = e.AO(this.e).iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            ((com.yy.socialplatformbase.callback.f) r0.next()).g(this.b, r4);
        L8:
            com.yy.socialplatformbase.callback.c r1 = this.c;
            if (r1 == null) goto L13;
            r1.b(r4);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        @Nullable
        public Map<String, String> g() {
            com.yy.socialplatformbase.callback.c r0 = this.c;
            if (r0 == null) goto L6;
            return r0.g();
        L6:
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void h() {
            if (e.AO(this.e) == null) goto L8;
            Iterator r0 = e.AO(this.e).iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            ((com.yy.socialplatformbase.callback.f) r0.next()).a(this.b);
        L8:
            com.yy.socialplatformbase.callback.c r1 = this.c;
            if (r1 == null) goto L11;
            r1.h();
        L11:
            this.a = true;
            e.zO(this.e, this.b, "ad_play/" + this.b, System.currentTimeMillis() - this.d, "0");
            e.BO(this.e, this.b);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public String i() {
            com.yy.socialplatformbase.callback.c r0 = this.c;
            if (r0 != null) goto L5;
            return "";
        L5:
            return r0.i();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void j() {
            com.yy.socialplatformbase.callback.c r0 = this.c;
            if (r0 == null) goto L6;
            r0.j();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public int l() {
            com.yy.socialplatformbase.callback.c r0 = this.c;
            if (r0 != null) goto L5;
            return 0;
        L5:
            return r0.l();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void m() {
            if (e.AO(this.e) == null) goto L8;
            Iterator r0 = e.AO(this.e).iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            ((com.yy.socialplatformbase.callback.f) r0.next()).f(this.b);
        L8:
            com.yy.socialplatformbase.callback.c r1 = this.c;
            if (r1 == null) goto L13;
            r1.m();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r4) {
            if (e.AO(this.e) == null) goto L8;
            Iterator r0 = e.AO(this.e).iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            ((com.yy.socialplatformbase.callback.f) r0.next()).c(this.b, r4);
        L8:
            com.yy.socialplatformbase.callback.c r1 = this.c;
            if (r1 == null) goto L13;
            r1.n(r4);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onAdClicked() {
            com.yy.socialplatformbase.callback.c r0 = this.c;
            if (r0 == null) goto L6;
            r0.onAdClicked();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r14, String r15) {
            if (e.AO(this.e) == null) goto L8;
            Iterator r0 = e.AO(this.e).iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            ((com.yy.socialplatformbase.callback.f) r0.next()).onError(this.b, r14, r15);
        L8:
            com.yy.socialplatformbase.callback.c r1 = this.c;
            if (r1 == null) goto L11;
            r1.onError(r14, r15);
        L11:
            if (r14 != 0) goto L14;
            r14 = 200000;
        L14:
            if (this.a == false) goto L16;
            e.zO(this.e, this.b, "ad_play_result/" + this.b, System.currentTimeMillis() - this.d, r14 + "");
            return;
        L16:
            e.zO(this.e, this.b, "ad_play/" + this.b, System.currentTimeMillis() - this.d, r14 + "");
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onInterstitialDismissed() {
            if (e.AO(this.e) == null) goto L8;
            Iterator r0 = e.AO(this.e).iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            ((com.yy.socialplatformbase.callback.f) r0.next()).e(this.b);
        L8:
            com.yy.socialplatformbase.callback.c r1 = this.c;
            if (r1 == null) goto L11;
            r1.onInterstitialDismissed();
        L11:
            e.CO(this.e);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            if (e.AO(this.e) == null) goto L8;
            Iterator r0 = e.AO(this.e).iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            ((com.yy.socialplatformbase.callback.f) r0.next()).b(this.b);
        L8:
            com.yy.socialplatformbase.callback.c r1 = this.c;
            if (r1 == null) goto L11;
            r1.onRewardedVideoClosed();
        L11:
            this.a = false;
            e.zO(this.e, this.b, "ad_play_result/" + this.b, System.currentTimeMillis() - this.d, "0");
            e.CO(this.e);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoCompleted() {
            if (e.AO(this.e) == null) goto L8;
            Iterator r0 = e.AO(this.e).iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            ((com.yy.socialplatformbase.callback.f) r0.next()).d(this.b);
        L8:
            com.yy.socialplatformbase.callback.c r1 = this.c;
            if (r1 == null) goto L13;
            r1.onRewardedVideoCompleted();
            return;
        }
    }

    public e(com.yy.framework.core.m r2) {
        super(r2);
        this.a = new AdModuleData();
        this.b = new ArrayList();
        this.c = new c(this);
        AdManagerAdapter.a.j();
        u.W(new com.yy.hiyo.wallet.ad.d(this));
        AdConfigureManager.INSTANCE.getPkGameConsumedTotalTimeFromPref();
        z.i().p(com.yy.framework.core.e.k, this);
        z.i().p(com.yy.framework.core.e.e, this);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.r, this);
        z.i().p(com.yy.appbase.notify.a.H, this);
        registerMessage(com.yy.framework.core.d.OPEN_ADMOB_TESTSUITE);
        registerMessage(com.yy.framework.core.d.OPEN_ADMOB_TESTTOOL);
    }

    static /* synthetic */ ArrayList AO(e r0) {
        return r0.b;
    }

    static /* synthetic */ void BO(e r0, int r1) {
        r0.QO(r1);
    }

    static /* synthetic */ void CO(e r0) {
        r0.OO();
    }

    private void DO(int r8, String r9, long r10, String r12) {
        EO(r8, r9, r10, r12, null);
    }

    private void EO(int r2, String r3, long r4, String r6, HashMap<String, String> r7) {
        if (r2 > 300) goto L5;
        return;
    L5:
        if (r7 == null) goto L7;
        com.yy.yylite.commonbase.hiido.i.T(r3, r4, r6, r7);
        return;
    L7:
        com.yy.yylite.commonbase.hiido.i.S(r3, r4, r6);
    }

    private void FO(int r14, int r15, boolean r16, com.yy.socialplatformbase.callback.c r17) {
        long r5 = System.currentTimeMillis();
        AdManagerAdapter.a.a(r14, r15, true, r16, new C2447e(this, r17, r15, r14, r5));
    }

    private String GO(int r2) {
        if (r2 != 5) goto L5;
        return "fb";
    L5:
        if (r2 != 6) goto L7;
        return "gp";
    L7:
        if (r2 != 31) goto L9;
        return "pg";
    L9:
        if (r2 == 41) goto L21;
        switch(r2) {
            case 101: goto L19;
            case 102: goto L17;
            case 103: goto L15;
            case 104: goto L13;
            default: goto L11;
        };
    L11:
        return "unknown";
    L13:
        return "lif";
    L15:
        return "tp";
    L17:
        return "uni";
    L19:
        return "vun";
    L21:
        return "top";
    }

    private String HO(int r2) {
        if (r2 != AdvertiseType.AppOpen.getValue()) goto L7;
        return "appo";
    L7:
        if (r2 != AdvertiseType.interstitial.getValue()) goto L11;
        return "inte";
    L11:
        if (r2 != AdvertiseType.motivation.getValue()) goto L14;
        return "moti";
    L14:
        return "";
    }

    @NonNull
    private com.yy.socialplatformbase.callback.c IO(int r8, com.yy.socialplatformbase.callback.c r9) {
        return new f(this, r8, r9, System.currentTimeMillis());
    }

    private /* synthetic */ void JO() {
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.c);
    }

    private void MO(int r4, com.yy.socialplatformbase.callback.c r5, boolean r6) {
        if (r4 != (-1)) goto L5;
        if (r5 == null) goto L18;
        r5.onError(-1, "param error" + r4);
        return;
    L18:
        return;
    L5:
        if (z6(r4) == true) goto L8;
        if (r6 == false) goto L8;
        el(r4, AdvertiseType.motivation.getValue(), new a(this, r4, r5));
        return;
    L8:
        boolean[] r1 = {false};
        if (r6 == false) goto L11;
        G6(r4, AdvertiseType.motivation.getValue(), true, new b(this, r1, r4, r5));
        return;
    L11:
        cx(r4, r5);
    }

    private boolean NO(int r3, String r4) {
        if (r3 != 0) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L19;
        com.yy.hiyo.wallet.ad.config.e r5 = com.yy.hiyo.wallet.ad.config.a.s().n(r3);
        if (r5 != null) goto L10;
        return false;
    L10:
        if (r5.d() != null) goto L12;
        return false;
    L12:
        if (r5.d().contains(r4) == false) goto L18;
        return true;
    L18:
        return false;
    L19:
        return false;
    }

    private void OO() {
        CrashSdk.INSTANCE.addExtend("ads", "");
    }

    private void PO(int r4) {
        com.yy.hiyo.wallet.base.bean.a r5 = AdManagerAdapter.a.e(r4);
        if (r5 == null) goto L8;
        String r0 = HO(r5.b());
        if (TextUtils.isEmpty(r0) == true) goto L9;
        CrashSdk.INSTANCE.addExtend("ads", "p#" + GO(r5.d()) + ";t#" + r0 + ";load");
        return;
    L9:
        return;
    }

    private void QO(int r4) {
        com.yy.hiyo.wallet.base.bean.a r5 = AdManagerAdapter.a.e(r4);
        if (r5 == null) goto L8;
        String r0 = HO(r5.b());
        if (TextUtils.isEmpty(r0) == true) goto L9;
        CrashSdk.INSTANCE.addExtend("ads", "p#" + GO(r5.d()) + ";t#" + r0 + ";show");
        return;
    L9:
        return;
    }

    private void RO(int r2, boolean r3) {
        com.yy.hiyo.wallet.ad.ui.b r0 = new com.yy.hiyo.wallet.ad.ui.b();
        r0.b(r3);
        com.yy.framework.core.ui.dialog.frame.h r4 = this.mDialogLinkManager;
        if (r4 == null) goto L6;
        r4.x(r0);
        s5(r2, r0.a(), new d(this));
        return;
    }

    public static /* synthetic */ void tO(e r0) {
        r0.JO();
    }

    static /* synthetic */ void uO(e r0, int r1, com.yy.socialplatformbase.callback.c r2, boolean r3) {
        r0.MO(r1, r2, r3);
    }

    static /* synthetic */ boolean vO(e r0, int r1, String r2) {
        return r0.NO(r1, r2);
    }

    static /* synthetic */ void wO(e r0, int r1, boolean r2) {
        r0.RO(r1, r2);
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h xO(e r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ void yO(e r0, int r1, String r2, long r3, String r5, HashMap r6) {
        r0.EO(r1, r2, r3, r5, r6);
    }

    static /* synthetic */ void zO(e r0, int r1, String r2, long r3, String r5) {
        r0.DO(r1, r2, r3, r5);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void G6(int r1, int r2, boolean r3, com.yy.socialplatformbase.callback.c r4) {
        FO(r1, r2, r3, r4);
    }

    public void KO(int r9, ViewGroup r10, int r11, com.yy.socialplatformbase.callback.c r12, boolean r13, boolean r14) {
        LO(r9, r10, r11, r12, r13, r14, null);
    }

    public void LO(int r9, ViewGroup r10, int r11, com.yy.socialplatformbase.callback.c r12, boolean r13, boolean r14, AdShowConfigData r15) {
        com.yy.socialplatformbase.callback.c r4 = IO(r9, r12);
        PO(r9);
        AdManagerAdapter.a.k(r9, r10, r11, r4, r13, r14, r15);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public int Mb(int r2) {
        return AdManagerAdapter.a.g(r2);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void Mj(int r2, com.yy.socialplatformbase.callback.c r3) {
        MO(r2, r3, true);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void Mt(int r5, com.yy.socialplatformbase.callback.c r6) {
        if (com.yy.base.g.f == true) goto L5;
    L7:
        AdConfigureManager r1 = AdConfigureManager.INSTANCE;
        if (r1.isShowPkGameAd(r5) == false) goto L16;
        if (r1.canShowGameAd(r5) == true) goto L16;
        if (r6 == null) goto L13;
        r6.onError(100000003, "");
    L13:
        com.yy.base.featurelog.d.b("FTAdv", "AdController loadAd canShowGameAd=no, localAdId=%s", new Object[]{Integer.valueOf(r5)});
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).uJ(false);
        return;
    L16:
        if (z6(r5) == true) goto L18;
        return;
    L18:
        if (r1.isNativeFullScreenAd(r5) == false) goto L20;
        RO(r5, false);
    L21:
        r1.setPkGameConsumedTotalTime(0);
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).uJ(false);
        return;
    L20:
        cx(r5, null);
        goto L21
    L5:
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L7;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public boolean Pm(int r2) {
        return AdConfigureManager.INSTANCE.canAdvertiseTypeCache(r2);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void YC(int r3, com.yy.socialplatformbase.callback.c r4) {
        if (com.yy.base.g.f == true) goto L5;
    L9:
        FO(r3, -1, false, r4);
        return;
    L5:
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L9;
        if (r4 == null) goto L11;
        r4.onError(-1, "");
        return;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void Za(int r8, ViewGroup r9, com.yy.socialplatformbase.callback.c r10, boolean r11) {
        if (com.yy.base.g.f == true) goto L5;
    L9:
        KO(r8, r9, -1, r10, false, r11);
        return;
    L5:
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L9;
        if (r10 == null) goto L11;
        r10.onError(-1, "");
        return;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public int Zv(int r2) {
        if (com.yy.base.g.f == false) goto L9;
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L9;
        return -1;
    L9:
        return AdManager.INSTANCE.getAdLineNumber(r2);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void b4(int r8, ViewGroup r9, int r10, com.yy.socialplatformbase.callback.c r11) {
        if (com.yy.base.g.f == true) goto L5;
    L9:
        KO(r8, r9, r10, r11, false, false);
        return;
    L5:
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L9;
        if (r11 == null) goto L11;
        r11.onError(-1, "");
        return;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void bB(int r2) {
        AdManagerAdapter.a.p(r2);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void cx(int r9, com.yy.socialplatformbase.callback.c r10) {
        if (com.yy.base.g.f == true) goto L5;
    L9:
        KO(r9, null, -1, r10, false, false);
        return;
    L5:
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L9;
        if (r10 == null) goto L11;
        r10.onError(-1, "环境设置没打开广告开关");
        return;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void el(int r2, int r3, com.yy.socialplatformbase.callback.c r4) {
        if (com.yy.base.g.f == true) goto L5;
    L9:
        FO(r2, r3, false, r4);
        return;
    L5:
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L9;
        if (r4 == null) goto L11;
        r4.onError(-1, "");
        return;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public AdModuleData getData() {
        return this.a;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r4 = r3.what;
        if (r4 != com.yy.framework.core.d.OPEN_ADMOB_TESTTOOL) goto L6;
        com.yy.socialplatformbase.c.c().d(6).w();
        return;
    L6:
        if (r4 != com.yy.framework.core.d.OPEN_ADMOB_TESTSUITE) goto L10;
        com.yy.socialplatformbase.c.c().d(6).v();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        super.notify(r5);
        int r0 = r5.a;
        if (r0 != com.yy.framework.core.e.e) goto L30;
        if (((Boolean) r5.b).booleanValue() == true) goto L7;
        AdConfigureManager.INSTANCE.setAppBackgroundTime(SystemClock.elapsedRealtime());
        return;
    L7:
        if (getCurrentWindow() != null) goto L10;
        return;
    L10:
        if (AdConfigureManager.INSTANCE.canShowBackToFrontInterstitialAd() == true) goto L13;
        com.yy.base.featurelog.d.b("FTAdv", "isForeground canShowBackToFrontInterstitialAd=no", new Object[0]);
        return;
    L13:
        int r6 = getCurrentWindow().getWindowType();
        if (r6 != 103) goto L16;
        return;
    L16:
        if (r6 != 110) goto L18;
        return;
    L18:
        if (r6 != 111) goto L20;
        return;
    L20:
        if (r6 != 113) goto L22;
        return;
    L22:
        if (r6 != 112) goto L24;
        return;
    L24:
        if (r6 != 107) goto L26;
        return;
    L26:
        if (r6 == 114) goto L50;
        os(101, null, true);
        return;
    L50:
        return;
    L30:
        if (r0 != com.yy.framework.core.e.k) goto L35;
        if (com.yy.base.env.a.e() == true) goto L53;
        YC(101, null);
        return;
    L53:
        return;
    L35:
        if (r0 != com.yy.framework.core.e.q) goto L38;
        AdConfigureManager.INSTANCE.getPkGameConsumedTotalTimeFromPref();
        AdManagerAdapter.a.o();
        return;
    L38:
        if (r0 != com.yy.framework.core.e.r) goto L41;
        AdManagerAdapter.a.b();
        return;
    L41:
        if (r0 != com.yy.appbase.notify.a.H) goto L57;
        AdManagerAdapter.a.n(CacheTimingType.CacheTimingTypeEnterRoom);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void nu(int r2) {
        AdManagerAdapter.a.s(r2);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void oq(int r2) {
        AdManagerAdapter.a.c(r2);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void os(int r9, ViewGroup r10, boolean r11) {
        if (com.yy.base.g.f == true) goto L5;
    L7:
        KO(r9, r10, -1, null, r11, false);
        return;
    L5:
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L7;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void s5(int r8, ViewGroup r9, com.yy.socialplatformbase.callback.c r10) {
        if (com.yy.base.g.f == true) goto L5;
    L9:
        KO(r8, r9, -1, r10, false, false);
        return;
    L5:
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L9;
        if (r10 == null) goto L11;
        r10.onError(-1, "");
        return;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public com.yy.hiyo.wallet.base.bean.a se(int r2) {
        return AdManagerAdapter.a.e(r2);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void uJ(boolean r2) {
        AdConfigureManager.INSTANCE.setBackFromImAndGamePage(r2);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public boolean wN() {
        return AdConfigureManager.INSTANCE.isBackFromImAndGamePage();
    }

    @Override // com.yy.hiyo.wallet.base.h
    public long wm(int r3) {
        return AdManagerAdapter.a.h(r3);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void x9(int r7, ViewGroup r8, com.yy.socialplatformbase.callback.c r9) {
        com.yy.socialplatformbase.callback.c r4 = IO(r7, r9);
        PO(r7);
        AdManagerAdapter.a.l(r7, r8, -1, r4, null);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void xc(int r9, ViewGroup r10, com.yy.socialplatformbase.callback.c r11, boolean r12, AdShowConfigData r13) {
        if (com.yy.base.g.f == true) goto L5;
    L9:
        LO(r9, r10, -1, r11, false, r12, r13);
        return;
    L5:
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L9;
        if (r11 == null) goto L11;
        r11.onError(-1, "");
        return;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void yp(int r2) {
        AdConfigureManager.INSTANCE.setGameWinStreakTime(r2);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public boolean z6(int r2) {
        if (com.yy.base.g.f == false) goto L9;
        if (com.yy.appbase.envsetting.a.j().c() == true) goto L9;
        return false;
    L9:
        return AdManagerAdapter.a.i(r2);
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void zD(com.yy.socialplatformbase.callback.f r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.b.contains(r2) == true) goto L8;
        this.b.add(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.h
    public void zx(int r2) {
        AdManagerAdapter.a.r(r2);
    }
}
