package com.tradplus.crosspro.network.banner.views;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tradplus.ads.base.common.TPImageLoader;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.util.ResourceUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class NativeBannerFactory {
    private ImageView bannerCloseImageView;
    private boolean bannerSize_300_250;
    private ArrayList<View> clickViews;
    private boolean isShowClose;

    public NativeBannerFactory() {
        this.isShowClose = true;
        this.clickViews = new ArrayList();
    }

    public String calculateAdLayout(String r2) {
        if ("8".equals(r2) == false) goto L7;
        return "cp_layout_banner_320_90";
    L7:
        if ("9".equals(r2) == false) goto L11;
        this.bannerSize_300_250 = true;
        return "cp_layout_banner_300_250";
    L11:
        if ("10".equals(r2) == false) goto L14;
        return "cp_layout_banner_728_90";
    L14:
        return "cp_layout_banner_320_50";
    }

    public ViewGroup createNativeBanner(Context r6, CPAdResponse r7, String r8, String r9) {
        if (r6 != null) goto L5;
        return null;
    L5:
        String r10 = calculateAdLayout(r9);
        ViewGroup r11 = (ViewGroup) ((LayoutInflater) r6.getSystemService("layout_inflater")).inflate(ResourceUtils.getLayoutIdByName(r6, r10), null);
        if (r11 != null) goto L9;
        return null;
    L9:
        if (r11.getParent() == null) goto L11;
        ((ViewGroup) r11.getParent()).removeView(r11);
    L11:
        Resources r0 = r6.getResources();
        String r12 = r6.getPackageName();
        int r1 = r0.getIdentifier("cp_banner_title", "id", r12);
        if (r1 <= 0) goto L17;
        TextView r2 = (TextView) r11.findViewById(r1);
        String r3 = r7.getTitle();
        if (TextUtils.isEmpty(r3) == true) goto L16;
        r2.setText(r3);
    L16:
        this.clickViews.add(r2);
    L17:
        int r4 = r0.getIdentifier("cp_banner_text", "id", r12);
        if (r4 <= 0) goto L23;
        TextView r5 = (TextView) r11.findViewById(r4);
        String r13 = r7.getDescription();
        if (TextUtils.isEmpty(r13) == true) goto L22;
        r5.setText(r13);
    L22:
        this.clickViews.add(r5);
    L23:
        int r14 = r0.getIdentifier("cp_banner_cta_btn", "id", r12);
        if (r14 <= 0) goto L29;
        TextView r15 = (TextView) r11.findViewById(r14);
        String r16 = r7.getButton();
        if (TextUtils.isEmpty(r16) == true) goto L28;
        r15.setText(r16);
    L28:
        this.clickViews.add(r15);
    L29:
        int r17 = r0.getIdentifier("cp_banner_icon_image", "id", r12);
        if (r17 <= 0) goto L36;
        ImageView r18 = (ImageView) r11.findViewById(r17);
        String r19 = r7.getIcon();
        if (TextUtils.isEmpty(r19) == true) goto L34;
        TPImageLoader.getInstance().loadImage(r18, r19);
    L34:
        this.clickViews.add(r18);
    L36:
        if (this.bannerSize_300_250 == false) goto L43;
        int r20 = r0.getIdentifier("cp_banner_main_image", "id", r12);
        if (r20 <= 0) goto L43;
        ImageView r21 = (ImageView) r11.findViewById(r20);
        if (TextUtils.isEmpty(r8) == true) goto L42;
        TPImageLoader.getInstance().loadImage(r21, r8);
    L42:
        this.clickViews.add(r21);
    L43:
        int r22 = r0.getIdentifier("cp_banner_ad", "id", r12);
        if (r22 <= 0) goto L47;
        ImageView r23 = (ImageView) r11.findViewById(r22);
        this.clickViews.add(r23);
    L47:
        if (this.isShowClose == false) goto L51;
        int r24 = r0.getIdentifier("cp_banner_close", "id", r12);
        if (r24 <= 0) goto L51;
        ImageView r25 = (ImageView) r11.findViewById(r24);
        this.bannerCloseImageView = r25;
        r25.setVisibility(0);
    L51:
        return r11;
    }

    public ArrayList<View> getClickViews() {
        return this.clickViews;
    }

    public ImageView getCloseImageView() {
        return this.bannerCloseImageView;
    }

    public void setShowClose(boolean r1) {
        this.isShowClose = r1;
    }
}
