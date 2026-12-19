package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.so.so;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.Gp;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NB;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.sUS;
import com.bytedance.sdk.openadsdk.core.nativeexpress.yiw;
import com.bytedance.sdk.openadsdk.core.ny;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.cRf;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.rCZ;
import com.com.bytedance.overseas.sdk.pvs.Jd;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends PAGBannerAd implements dyT.pvs {
    private ny.pvs IP;
    protected AdSlot Jd;
    private dyT Ju;
    private int Mxy;
    TTDislikeDialogAbstract NB;
    private int Wyp;
    private final Queue<Long> bNS;
    private String cR;
    protected final Context icD;
    private com.com.bytedance.overseas.sdk.pvs.vG kj;
    private boolean mnm;
    protected BannerExpressView pvs;
    private com.bytedance.sdk.openadsdk.dislike.icD qh;
    private boolean rCZ;
    protected final View.OnAttachStateChangeListener sUS;
    private PAGBannerAdWrapperListener so;
    private final AtomicBoolean uc;
    private boolean vA;
    protected cR vG;
    private final boolean yiw;
    private NativeExpressView zM;

    private static class icD extends so {
        cR icD;
        boolean pvs;
        WeakReference<pvs> vG;

        icD(boolean r2, cR r3, pvs r4) {
            super("ReportWindowFocusChangedAdShow");
            this.pvs = r2;
            this.icD = r3;
            this.vG = new WeakReference(r4);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<pvs> r0 = this.vG;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.get() == null) goto L9;
            pvs.icD(this.vG.get(), this.pvs, this.icD);
            return;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.bannerexpress.pvs$pvs, reason: collision with other inner class name */
    public interface InterfaceC0237pvs {
        void pvs();
    }

    public pvs(Context r3, cR r4, AdSlot r5) {
        this.bNS = new LinkedList();
        this.cR = "banner_ad";
        this.uc = new AtomicBoolean(false);
        this.sUS = new AnonymousClass1(this);
        this.icD = r3;
        this.vG = r4;
        this.Jd = r5;
        pvs(r3, r4, r5);
        this.yiw = false;
        this.rCZ = false;
    }

    static /* synthetic */ PAGBannerAdWrapperListener Jd(pvs r0) {
        return r0.so;
    }

    private void Jd() {
        NB.pvs(this.icD).pvs(this.Jd, 1, null, new AnonymousClass6(this), AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
    }

    static /* synthetic */ void Mxy(pvs r0) {
        r0.NB();
    }

    private void NB() {
        dyT r0 = this.Ju;
        if (r0 == null) goto L6;
        r0.removeCallbacksAndMessages(null);
        return;
    }

    static /* synthetic */ void NB(pvs r0) {
        r0.vG();
    }

    static /* synthetic */ int Wyp(pvs r0) {
        return r0.Mxy;
    }

    static /* synthetic */ com.com.bytedance.overseas.sdk.pvs.vG icD(pvs r0) {
        return r0.kj;
    }

    static /* synthetic */ void icD(pvs r0, boolean r1, cR r2) {
        r0.icD(r1, r2);
    }

    private void icD(cR r6) {
        Queue<Long> r0 = this.bNS;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L22;
        if (r6 == null) goto L23;
        long r1 = this.bNS.poll().longValue();     // Catch: Exception -> L14
        if (r1 > 0) goto L11;
        return;
    L11:
        if (this.zM == null) goto L20;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(String.valueOf(System.currentTimeMillis() - r1), r6, this.cR, this.zM.getAdShowTime());     // Catch: Exception -> L14
        return;
    L20:
        return;
    L14:
        e = move-exception;
        Ju.pvs("PAGBannerAdImpl", e.getMessage());
        return;
    L23:
        return;
    }

    private void icD(@NonNull NativeExpressView r4, @NonNull cR r5) {
        if (r4 == null) goto L12;
        if (r5 != null) goto L6;
        return;
    L6:
        if (this.IP == null) goto L8;
        this.qh.pvs(r5.HWd(), r5.Ayu());
        r4.setDislike(this.qh);
    L8:
        TTDislikeDialogAbstract r0 = this.NB;
        if (r0 == null) goto L13;
        r0.setMaterialMeta(r5.HWd(), r5.Ayu());
        r4.setOuterDislike(this.NB);
        return;
    L13:
        return;
    }

    private void icD(boolean r5, cR r6) {
        if (r5 == false) goto L6;
        this.bNS.offer(Long.valueOf(System.currentTimeMillis()));     // Catch: Exception -> L13
        return;
    L6:
        if (this.bNS.size() > 0) goto L8;
        return;
    L8:
        if (this.zM == null) goto L18;
        Long r7 = this.bNS.poll();     // Catch: Exception -> L13
        if (r7 == null) goto L19;
        long r0 = r7.longValue();     // Catch: Exception -> L13
        com.bytedance.sdk.openadsdk.icD.vG.pvs(String.valueOf(System.currentTimeMillis() - r0), r6, this.cR, this.zM.getAdShowTime());     // Catch: Exception -> L13
        return;
    L19:
        return;
    L18:
        return;
    L13:
        e = move-exception;
        Ju.pvs("PAGBannerAdImpl", e.getMessage());
    }

    static /* synthetic */ void kj(pvs r0) {
        r0.sUS();
    }

    private EmptyView pvs(ViewGroup r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        int r1 = 0;
    L15:
        if (r1 >= r5.getChildCount()) goto L13;
        View r2 = r5.getChildAt(r1);     // Catch: Exception -> L14
        if ((r2 instanceof EmptyView) == true) goto L10;
        r1 = r1 + 1;
        goto L15
    L10:
        return (EmptyView) r2;
    L13:
        return null;
    }

    static /* synthetic */ EmptyView pvs(pvs r0, ViewGroup r1) {
        return r0.pvs(r1);
    }

    private com.com.bytedance.overseas.sdk.pvs.vG pvs(cR r3) {
        if (r3.jhZ() == 4) goto L5;
        return null;
    L5:
        return Jd.pvs(this.icD, r3, this.cR);
    }

    private void pvs(View r3, NativeExpressView r4, cR r5, String r6, InterfaceC0237pvs r7) {
        com.bytedance.sdk.openadsdk.core.so.icD().pvs(r6, r7);
        Queue<Long> r8 = this.bNS;
        if (r8 == null) goto L28;
        r8.offer(Long.valueOf(System.currentTimeMillis()));
    L28:
        JSONObject r9 = new JSONObject();     // Catch: JSONException -> L14
        if (r4 == null) goto L8;
        r9.put("dynamic_show_type", r4.getDynamicShowType());     // Catch: JSONException -> L14
        r4.pvs(r9, r5);     // Catch: JSONException -> L14
    L8:
        if (r3 == null) goto L12;
        JSONObject r10 = new JSONObject();     // Catch: JSONException -> L14
        r10.put("width", r3.getWidth());     // Catch: Throwable -> L27
        r10.put("height", r3.getHeight());     // Catch: Throwable -> L27
        r10.put("alpha", r3.getAlpha());     // Catch: Throwable -> L27
    L11:
        r9.put("root_view", r10.toString());     // Catch: JSONException -> L14
    L12:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r5, this.cR, r9);     // Catch: JSONException -> L14
    L15:
        PAGBannerAdWrapperListener r11 = this.so;
        if (r11 == null) goto L19;
        r11.onAdShow(r3, r5.jhZ());
    L19:
        if (r5.tCd() == false) goto L21;
        jlb.pvs(r5, r3);
    L21:
        sUS();
        BannerExpressView r12 = this.pvs;
        if (r12 != null) goto L24;
        return;
    L24:
        if (r12.getCurView() == null) goto L33;
        this.pvs.getCurView().Wyp();
        this.pvs.getCurView().so();
        return;
    L33:
        return;
    L14:
        Ju.pvs("PAGBannerAdImpl", "onShowFun json error");
        goto L15
    }

    private void pvs(EmptyView r2, boolean r3, cR r4) {
        BannerExpressView r0 = this.pvs;
        if (r0 == null) goto L11;
        if (r3 == true) goto L9;
        if (r2 == null) goto L9;
        if (r2 != pvs(r0.getCurView())) goto L9;
    L10:
        NB();
    L9:
        if (r3 == true) goto L10;
    L11:
        icD(r4);
    }

    static /* synthetic */ void pvs(pvs r0, View r1, NativeExpressView r2, cR r3, String r4, InterfaceC0237pvs r5) {
        r0.pvs(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void pvs(pvs r0, EmptyView r1, boolean r2, cR r3) {
        r0.pvs(r1, r2, r3);
    }

    static /* synthetic */ void pvs(pvs r0, cR r1) {
        r0.vG(r1);
    }

    static /* synthetic */ void pvs(pvs r0, boolean r1, cR r2) {
        r0.pvs(r1, r2);
    }

    private void pvs(boolean r4, cR r5) {
        if (r4 == true) goto L4;
        NB();
    L10:
        ae.icD(new icD(r4, r5, this), 10);
        return;
    L4:
        if (this.vG.fl() == true) goto L6;
    L8:
        sUS();
        goto L10
    L6:
        if (this.vG.wS() == true) goto L8;
        this.vG.yiw(true);
        cR r0 = this.vG;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r0, this.cR, r0.AMP());
        goto L8
    }

    static /* synthetic */ boolean pvs(pvs r0) {
        return r0.rCZ;
    }

    static /* synthetic */ boolean pvs(pvs r0, boolean r1) {
        r0.rCZ = r1;
        return r1;
    }

    static /* synthetic */ String qh(pvs r0) {
        return r0.cR;
    }

    static /* synthetic */ AtomicBoolean sUS(pvs r0) {
        return r0.uc;
    }

    private void sUS() {
        dyT r0 = this.Ju;
        if (r0 == null) goto L6;
        r0.removeCallbacksAndMessages(null);
        this.Ju.sendEmptyMessageDelayed(112202, 1000);
        return;
    }

    static /* synthetic */ boolean so(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.dislike.icD vG(pvs r0) {
        return r0.qh;
    }

    private void vG() {
        icD();
        sUS();
    }

    private void vG(@NonNull cR r2) {
        if (this.pvs.getNextView() != null) goto L5;
        return;
    L5:
        if (this.pvs.sUS() == false) goto L9;
        icD(this.pvs.getNextView(), r2);
        pvs(this.pvs.getNextView(), r2);
        return;
    }

    static /* synthetic */ NativeExpressView yiw(pvs r0) {
        return r0.zM;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        BannerExpressView r0 = this.pvs;
        if (r0 != null) goto L8;
    L5:
        NB();
        return;
    L8:
        r0.vG();     // Catch: Throwable -> L7
        this.pvs.removeOnAttachStateChangeListener(this.sUS);     // Catch: Throwable -> L7
        goto L5
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        com.bytedance.sdk.openadsdk.utils.icD.pvs(this.vG);
        return this.pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        cR r0 = this.vG;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Wby();
    }

    public void icD() {
        this.vG.pvs(SystemClock.elapsedRealtime());
        this.pvs.icD();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double r2, String r3, String r4) {
        if (this.vA == true) goto L6;
        com.bytedance.sdk.openadsdk.utils.dyT.pvs(this.vG, r2, r3, r4);
        this.vA = true;
        return;
    }

    public InterfaceC0237pvs pvs() {
        return new AnonymousClass5(this);
    }

    public void pvs(Context r2, cR r3, AdSlot r4) {
        BannerExpressView r0 = new BannerExpressView(r2, r3, r4);
        this.pvs = r0;
        r0.addOnAttachStateChangeListener(this.sUS);
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r3) {
        if (r3.what == 112202) goto L5;
        return;
    L5:
        if (Gp.pvs(this.pvs, 50, 1) == false) goto L8;
        this.Wyp += 1000;
    L8:
        if (this.Wyp < this.Mxy) goto L11;
        Jd();
        AdSlot r4 = this.Jd;
        r4.setRotateOrder(r4.getRotateOrder() + 1);
        this.Wyp = 0;
        NB();
        return;
    L11:
        sUS();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    protected void pvs(@NonNull final NativeExpressView r12, @NonNull final cR r13) {
        if (r12 == null) goto L22;
        if (r13 == null) goto L24;
        this.vG = r13;
        this.kj = pvs(r13);
        this.zM = r12;
        final String r0 = rCZ.pvs();
        final InterfaceC0237pvs r7 = pvs();
        r12.setClosedListenerKey(r0);
        r12.setBannerClickClosedListener(r7);
        r12.setBackupListener(new AnonymousClass2(this, r12, r0));
        final EmptyView r8 = null;
        if (this.yiw == true) goto L11;
        EmptyView r1 = pvs(r12);
        if (r1 != null) goto L10;
        r1 = new EmptyView(this.icD, r12);
        r12.addView(r1);
    L10:
        r8 = r1;
        r8.setCallback(new AnonymousClass3(this, r13, r8, r12, r0, r7));
    L12:
        Context r2 = com.bytedance.sdk.component.utils.icD.pvs(r12);
        if (r2 != null) goto L15;
        r2 = this.icD;
    L15:
        yiw r3 = new yiw(r2, r13, this.cR, 2);
        r3.pvs(r12);
        r3.pvs(this);
        r3.pvs(this.kj);
        r12.setClickListener(r3);
        sUS r4 = new sUS(this.icD, r13, this.cR, 2);
        r4.pvs(r12);
        r4.pvs(this);
        NativeExpressView r14 = this.zM;
        if ((r14 instanceof NativeExpressVideoView) == false) goto L18;
        r4.pvs(((NativeExpressVideoView) r14).getVideoController());
    L18:
        r4.pvs(this.kj);
        r12.setClickCreativeListener(r4);
        if (this.yiw == true) goto L23;
        r8.setNeedCheckingShow(true);
        return;
    L23:
        return;
    L11:
        cRf.pvs(r12, true, 1, new AnonymousClass4(this, r13, r12, r0, r7), null);
        goto L12
    L24:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback r2) {
        com.bytedance.sdk.openadsdk.core.bannerexpress.icD r0 = new com.bytedance.sdk.openadsdk.core.bannerexpress.icD(r2);
        this.so = r0;
        this.pvs.setExpressInteractionListener(r0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(PAGBannerAdInteractionListener r2) {
        com.bytedance.sdk.openadsdk.core.bannerexpress.icD r0 = new com.bytedance.sdk.openadsdk.core.bannerexpress.icD(r2);
        this.so = r0;
        this.pvs.setExpressInteractionListener(r0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double r2) {
        if (this.mnm == true) goto L6;
        com.bytedance.sdk.openadsdk.utils.dyT.pvs(this.vG, r2);
        this.mnm = true;
        return;
    }
}
