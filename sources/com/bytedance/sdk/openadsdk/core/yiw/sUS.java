package com.bytedance.sdk.openadsdk.core.yiw;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.yy.appbase.kvo.UserInfoKS;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class sUS {
    private yiw icD;
    final Set<Pair<View, FriendlyObstructionPurpose>> pvs;

    private sUS() {
        this.pvs = new HashSet();
        NB.pvs(mnm.pvs());
    }

    private Handler NB() {
        return com.bytedance.sdk.component.utils.so.icD();
    }

    private void icD(int r2) {
        yiw r0 = this.icD;
        if (r0 == null) goto L9;
        r0.icD(r2);     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    private void icD(@Nullable View r3, @Nullable FriendlyObstructionPurpose r4) {
        yiw r0 = this.icD;
        if (r0 != null) goto L8;
        if (r3 == null) goto L17;
        if (r4 == null) goto L18;
        this.pvs.add(new Pair(r3, r4));     // Catch: Throwable -> L15
        return;
    L18:
        return;
    L17:
        return;
    L8:
        if (r3 == null) goto L12;
        if (r4 == null) goto L12;
        r0.pvs(r3, r4);     // Catch: Throwable -> L15
    L12:
        if (this.pvs.size() <= 0) goto L19;
        r0.pvs(this.pvs);     // Catch: Throwable -> L15
        this.pvs.clear();     // Catch: Throwable -> L15
        return;
    L19:
        return;
    }

    private void icD(View r3, Set<Wyp> r4) {
    L6:
        th = move-exception;
        Ju.icD("createVideoSession failed : ".concat(String.valueOf(th)));
        HashMap r5 = new HashMap();
        r5.put(UserInfoKS.kvo_scene, "createVideoSession");
        r5.put(CrashHianalyticsData.MESSAGE, th.getMessage());
        NB.pvs(r5);
        return;
    L3:
        if (this.icD != null) goto L11;
        this.icD = so.pvs(r3, r4);     // Catch: Throwable -> L6
        return;
    }

    private void icD(WebView r4) {
    L6:
        th = move-exception;
        Ju.icD("createWebViewSession failed : ".concat(String.valueOf(th)));
        HashMap r0 = new HashMap();
        r0.put(UserInfoKS.kvo_scene, "createWebViewSession");
        r0.put(CrashHianalyticsData.MESSAGE, th.getMessage());
        NB.pvs(r0);
        return;
    L3:
        if (this.icD != null) goto L11;
        this.icD = so.pvs(r4);     // Catch: Throwable -> L6
        return;
    }

    static /* synthetic */ void icD(sUS r0) {
        r0.yiw();
    }

    private void icD(boolean r2) {
        yiw r0 = this.icD;
        if (r0 == null) goto L9;
        r0.pvs(r2);     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    private void icD(boolean r2, float r3) {
        if (this.icD != null) goto L8;
        return;
    L8:
        pvs(null, null);     // Catch: Throwable -> L7
        this.icD.pvs(r2, r3);     // Catch: Throwable -> L7
        return;
    }

    public static sUS pvs() {
        return new sUS();
    }

    static /* synthetic */ void pvs(sUS r0) {
        r0.sUS();
    }

    static /* synthetic */ void pvs(sUS r0, int r1) {
        r0.icD(r1);
    }

    static /* synthetic */ void pvs(sUS r0, View r1, FriendlyObstructionPurpose r2) {
        r0.icD(r1, r2);
    }

    static /* synthetic */ void pvs(sUS r0, View r1, Set r2) {
        r0.icD(r1, r2);
    }

    static /* synthetic */ void pvs(sUS r0, WebView r1) {
        r0.icD(r1);
    }

    static /* synthetic */ void pvs(sUS r0, boolean r1) {
        r0.icD(r1);
    }

    static /* synthetic */ void pvs(sUS r0, boolean r1, float r2) {
        r0.icD(r1, r2);
    }

    private void sUS() {
        if (this.icD != null) goto L8;
        return;
    L8:
        pvs(null, null);     // Catch: Throwable -> L7
        this.icD.icD();     // Catch: Throwable -> L7
        return;
    }

    private void so() {
        yiw r0 = this.icD;
        if (r0 == null) goto L9;
        r0.vG();     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    static /* synthetic */ void vG(sUS r0) {
        r0.so();
    }

    private void yiw() {
        yiw r0 = this.icD;
        if (r0 == null) goto L9;
        r0.Jd();     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    @UiThread
    public void Jd() {
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L6;
        so();
        return;
    L6:
        NB().post(new AnonymousClass8(this));
    }

    @UiThread
    public void icD() {
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L6;
        sUS();
        return;
    L6:
        NB().post(new AnonymousClass5(this));
    }

    public void icD(long r2, boolean r4) {
        yiw r0 = this.icD;
        if (r0 != null) goto L8;
        return;
    L8:
        r0.pvs(r2 / 1000.0f, r4);     // Catch: Throwable -> L7
        return;
    }

    @UiThread
    public void pvs(final int r3) {
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L6;
        icD(r3);
        return;
    L6:
        NB().post(new AnonymousClass3(this, r3));
    }

    @UiThread
    public void pvs(final long r3, final boolean r5) {
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L6;
        icD(r3, r5);
        return;
    L6:
        NB().post(new AnonymousClass10(this, r3, r5));
    }

    @UiThread
    public void pvs(@Nullable final View r3, @Nullable final FriendlyObstructionPurpose r4) {
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L6;
        icD(r3, r4);
        return;
    L6:
        NB().post(new AnonymousClass9(this, r3, r4));
    }

    public void pvs(final View r3, final Set<Wyp> r4) {
        if (this.icD == null) goto L5;
        return;
    L5:
        if (r3 == null) goto L14;
        if (r4 != null) goto L9;
        return;
    L9:
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L12;
        icD(r3, r4);
        return;
    L12:
        NB().post(new AnonymousClass4(this, r3, r4));
        return;
    }

    @UiThread
    public void pvs(final WebView r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (this.icD == null) goto L7;
        return;
    L7:
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L10;
        icD(r3);
        return;
    L10:
        NB().post(new AnonymousClass1(this, r3));
    }

    @UiThread
    public void pvs(final boolean r3) {
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L6;
        icD(r3);
        return;
    L6:
        NB().post(new AnonymousClass2(this, r3));
    }

    @UiThread
    public void pvs(final boolean r3, final float r4) {
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L6;
        icD(r3, r4);
        return;
    L6:
        NB().post(new AnonymousClass6(this, r3, r4));
    }

    @UiThread
    public void vG() {
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L6;
        yiw();
        return;
    L6:
        NB().post(new AnonymousClass7(this));
    }
}
