package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.bNS;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.dyT;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class so extends PAGNativeAd {
    protected pvs Jd;
    private boolean Mxy;
    protected int NB;
    protected final cR icD;
    protected bNS pvs;
    protected int sUS;
    private boolean so;
    protected final Context vG;
    protected String yiw;

    public so(@NonNull Context r8, @NonNull cR r9, int r10, boolean r11) {
        if (r9 != null) goto L5;
        Ju.icD("materialMeta can't been null");
    L5:
        this.icD = r9;
        this.vG = r8;
        this.NB = r10;
        this.sUS = r9.yTz();
        String r0 = jlb.vG(r10);
        this.yiw = r0;
        if (r11 == false) goto L9;
        this.Jd = new pvs(r8, r9, r0);
        this.pvs = new bNS(r8, this, r9, pvs(r10), this.Jd);
        return;
    }

    private String pvs(int r3) {
        if (r3 != 1) goto L5;
        return "banner_ad";
    L5:
        if (r3 != 2) goto L11;
        return "interaction";
    L11:
        return "embeded_ad";
    }

    private List<View> pvs(List<View> r6, List<View> r7) {
        LinkedList r0 = new LinkedList();
        int r1 = 0;
        if (r6 != null) goto L5;
    L9:
        if (r7 != null) goto L11;
    L15:
        return r0;
    L11:
        if (r7.isEmpty() == true) goto L15;
        int r8 = r7.size();
    L13:
        if (r1 >= r8) goto L15;
        r0.add(r7.get(r1));
        r1 = r1 + 1;
        goto L13
    L5:
        if (r6.isEmpty() == true) goto L9;
        int r2 = r6.size();
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r0.add(r6.get(r3));
        r3 = r3 + 1;
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        cR r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Wby();
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new Jd(so());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double r2, String r3, String r4) {
        if (this.Mxy == true) goto L6;
        dyT.pvs(this.icD, r2, r3, r4);
        this.Mxy = true;
        return;
    }

    public void pvs(@NonNull ViewGroup r8, @NonNull List<View> r9, @NonNull List<View> r10, @Nullable List<View> r11, @Nullable View r12, final sUS r13) {
        if (r8 != null) goto L5;
        Ju.icD("container can't been null");
        return;
    L5:
        if (r10 != null) goto L9;
        Ju.icD("clickView can't been null");
        return;
    L9:
        if (r10.size() > 0) goto L13;
        Ju.icD("clickViews size must been more than 1");
        return;
    L13:
        if (yiw() == false) goto L15;
        r11 = pvs(r10, r11);
    L15:
        List<View> r4 = r11;
        if (r12 == null) goto L21;
        if (r13 == null) goto L21;
        if (r13.icD() == false) goto L21;
        r12.setOnClickListener(new AnonymousClass1(this, r13));
    L21:
        this.pvs.pvs(r8, r9, r10, r4, r12, r13);
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(r8, this.icD, null);
    }

    protected void pvs(String r1) {
        this.yiw = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup r1, @NonNull List<View> r2, @Nullable List<View> r3, @Nullable View r4, PAGNativeAdInteractionCallback r5) {
        registerViewForInteraction(r1, r2, r3, r4, r5);
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup r8, @NonNull List<View> r9, @Nullable List<View> r10, @Nullable View r11, PAGNativeAdInteractionListener r12) {
        if (r8 != null) goto L5;
        Ju.icD("container can't been null");
        return;
    L5:
        if (r9 != null) goto L9;
        Ju.icD("clickView can't been null");
        return;
    L9:
        if (r9.size() > 0) goto L12;
        Ju.icD("clickViews size must been more than 1");
        return;
    L12:
        pvs(r8, null, r9, r10, r11, new yiw(r12));
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }

    public pvs so() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double r2) {
        if (this.so == true) goto L6;
        dyT.pvs(this.icD, r2);
        this.so = true;
        return;
    }

    protected boolean yiw() {
        cR r0 = this.icD;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.jhZ() != 5) goto L9;
        return false;
    L9:
        if (mnm.Jd().vG(this.sUS) != 1) goto L11;
        return true;
    L11:
        return false;
    }
}
