package com.tp.ads.adx;

import android.content.Context;
import com.tp.adx.open.TPAdOptions;
import com.tp.adx.open.TPInnerBannerAd;
import com.tradplus.ads.base.adapter.banner.TPBannerAdImpl;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdxBannerAdapter extends TPBannerAdapter {
    private TPBannerAdImpl tpBannerAd;
    private TPInnerBannerAd tpInnerBannerAd;

    public AdxBannerAdapter() {
    }

    public static /* synthetic */ void access$000(AdxBannerAdapter r0, Context r1, Map r2, Map r3) {
        r0.requestAd(r1, r2, r3);
    }

    public static /* synthetic */ TPBannerAdImpl access$100(AdxBannerAdapter r0) {
        return r0.tpBannerAd;
    }

    public static /* synthetic */ TPBannerAdImpl access$102(AdxBannerAdapter r0, TPBannerAdImpl r1) {
        r0.tpBannerAd = r1;
        return r1;
    }

    public static /* synthetic */ TPInnerBannerAd access$200(AdxBannerAdapter r0) {
        return r0.tpInnerBannerAd;
    }

    private void requestAd(Context r11, Map<String, String> r12, Map<String, Object> r13) {
        String r0 = r12.get("placementId");
        String r1 = r12.get("ADX-Payload");
        String r2 = r12.get("is_closable");
        String r3 = r12.get("ADX-Payload_Start_time");
        String r4 = r12.get("ad_size_info_x" + r0);
        String r14 = r12.get("ad_size_info_y" + r0);
        boolean r5 = false;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        if (r14 != null) goto L8;
        int r15 = 0;
    L10:
        if (r13.containsKey("adx_provicy_icon") == true) goto L12;
    L14:
        boolean r16 = true;
    L15:
        long r7 = 0;
        if (r3 != null) goto L28;
    L21:
        TPInnerBannerAd r8 = new TPInnerBannerAd(r11, r0, r1);
        this.tpInnerBannerAd = r8;
        TPAdOptions.Builder r17 = new TPAdOptions.Builder().setBannerSize(r6, r15);
        if (r2 != null) goto L24;
    L26:
        r8.setAdOptions(r17.setShowCloseBtn(r5).setPayloadStartTime(r7).build());
        this.tpInnerBannerAd.needPrivacyIcon(r16);
        this.tpInnerBannerAd.setAdListener(new AnonymousClass2(this));
        this.tpInnerBannerAd.loadAd();
        return;
    L24:
        if ("1".equals(r2) == false) goto L26;
        r5 = true;
        goto L26
    L28:
        r7 = Long.parseLong(r3);     // Catch: Exception -> L20
        goto L21
    L12:
        if (((String) r13.get("adx_provicy_icon")).equals("1") == false) goto L14;
        r16 = false;
        goto L15
    L8:
        r15 = Integer.valueOf(r14).intValue();
        goto L10
    L5:
        r6 = Integer.valueOf(r4).intValue();
        goto L6
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        TPInnerBannerAd r0 = this.tpInnerBannerAd;
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        return InnerInitManager.getInstance().getNetworkVersionName();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return InnerInitManager.getInstance().getNetworkVersionCode();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r3, final Map<String, Object> r4, final Map<String, String> r5) {
        InnerInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this, r3, r5, r4));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void showBannerAd() {
        TPInnerBannerAd r0 = this.tpInnerBannerAd;
        if (r0 == null) goto L5;
        r0.showAd();
        return;
    L5:
        TPBannerAdImpl r1 = this.tpBannerAd;
        if (r1 == null) goto L10;
        r1.onAdShowFailed(new TPError("Didn't find valid adv.Show Failed"));
        return;
    }
}
