package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.yiw.Jd.vG;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.core.dyT;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.zM;

/* JADX INFO: loaded from: classes2.dex */
public final class PAGConfig implements InitConfig {
    private static String qh;
    private int Jd;
    private String Mxy;
    private int NB;
    private String Wyp;
    private boolean icD;
    private String pvs;
    private int sUS;
    private boolean so;
    private int vG;
    private int yiw;

    public static class Builder {
        private int Jd;
        private String[] Mxy;
        private int NB;
        private String Wyp;
        private boolean icD;
        private String pvs;
        private String qh;
        private int sUS;
        private boolean so;
        private int vG;
        private int yiw;

        public Builder() {
            this.Jd = -1;
            this.NB = -1;
            this.sUS = -1;
        }

        public Builder appIcon(int r1) {
            this.vG = r1;
            return this;
        }

        public Builder appId(String r1) {
            this.pvs = r1;
            return this;
        }

        public PAGConfig build() {
            PAGConfig r0 = new PAGConfig();
            PAGConfig.pvs(r0, this.pvs);
            PAGConfig.pvs(r0, this.Jd);
            PAGConfig.icD(r0, this.vG);
            PAGConfig.vG(r0, this.yiw);
            PAGConfig.pvs(r0, this.so);
            PAGConfig.Jd(r0, this.NB);
            PAGConfig.NB(r0, this.sUS);
            PAGConfig.icD(r0, this.icD);
            PAGConfig.icD(r0, this.Wyp);
            PAGConfig.vG(r0, this.qh);
            return r0;
        }

        public Builder debugLog(boolean r1) {
            this.icD = r1;
            return this;
        }

        public Builder needClearTaskReset(String... r1) {
            this.Mxy = r1;
            return this;
        }

        public Builder setChildDirected(@PAGConstant.PAGChildDirectedType int r1) {
            this.Jd = r1;
            return this;
        }

        public Builder setDoNotSell(@PAGConstant.PAGDoNotSellType int r1) {
            this.sUS = r1;
            return this;
        }

        public Builder setGDPRConsent(@PAGConstant.PAGGDPRConsentType int r1) {
            this.NB = r1;
            return this;
        }

        public Builder setPackageName(String r1) {
            this.Wyp = r1;
            return this;
        }

        public Builder setUserData(String r1) {
            this.qh = r1;
            return this;
        }

        public Builder supportMultiProcess(boolean r1) {
            this.so = r1;
            return this;
        }

        public Builder titleBarTheme(int r1) {
            this.yiw = r1;
            return this;
        }

        public Builder useTextureView(boolean r1) {
            return this;
        }
    }

    public PAGConfig() {
        this.Jd = -1;
        this.NB = -1;
        this.sUS = -1;
    }

    private void Jd(int r3) {
        if (r3 >= (-1)) goto L5;
    L6:
        r3 = -1;
    L7:
        this.sUS = r3;
        return;
    L5:
        if (r3 <= 1) goto L7;
        goto L6
    }

    static /* synthetic */ void Jd(PAGConfig r0, int r1) {
        r0.vG(r1);
    }

    private void NB(int r1) {
        this.yiw = r1;
    }

    static /* synthetic */ void NB(PAGConfig r0, int r1) {
        r0.Jd(r1);
    }

    public static void debugLog(boolean r1) {
        if (dyT.pvs() == null) goto L9;
        if (r1 == false) goto L7;
        dyT.pvs().NB(1);
        dyT.pvs().pvs();
        return;
    L7:
        dyT.pvs().NB(0);
        vG.pvs(vG.pvs.Jd);
        Ju.vG();
        com.bykv.vk.openvk.component.video.api.sUS.vG.icD();
        zM.icD();
        return;
    }

    public static int getChildDirected() {
        if (jlb.Mxy("getCoppa") == true) goto L7;
        return -1;
    L7:
        return dyT.pvs().icD();
    }

    public static int getDoNotSell() {
        if (jlb.Mxy("getCCPA") == true) goto L7;
        return -1;
    L7:
        return dyT.pvs().sUS();
    }

    public static int getGDPRConsent() {
        if (jlb.Mxy("getGdpr") == true) goto L6;
        return -1;
    L6:
        int r0 = dyT.pvs().vG();
        if (r0 != 1) goto L10;
        return 0;
    L10:
        if (r0 != 0) goto L12;
        return 1;
    L12:
        return r0;
    }

    private void icD(int r3) {
        if (r3 >= (-1)) goto L5;
    L6:
        r3 = -1;
    L7:
        this.Jd = r3;
        return;
    L5:
        if (r3 <= 1) goto L7;
        goto L6
    }

    static /* synthetic */ void icD(PAGConfig r0, int r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void icD(PAGConfig r0, String r1) {
        r0.vG(r1);
    }

    static /* synthetic */ void icD(PAGConfig r0, boolean r1) {
        r0.pvs(r1);
    }

    private void icD(String r1) {
        this.pvs = r1;
    }

    private void icD(boolean r1) {
        this.so = r1;
        com.bykv.vk.openvk.component.video.api.vG.pvs(r1);
    }

    private void pvs(int r1) {
        this.vG = r1;
    }

    static /* synthetic */ void pvs(PAGConfig r0, int r1) {
        r0.icD(r1);
    }

    static /* synthetic */ void pvs(PAGConfig r0, String r1) {
        r0.icD(r1);
    }

    static /* synthetic */ void pvs(PAGConfig r0, boolean r1) {
        r0.icD(r1);
    }

    private void pvs(String r1) {
        this.Wyp = r1;
    }

    private void pvs(boolean r1) {
        this.icD = r1;
    }

    public static void setAppIconId(int r1) {
        if (dyT.pvs() == null) goto L6;
        dyT.pvs().sUS(r1);
        return;
    }

    public static void setChildDirected(@PAGConstant.PAGChildDirectedType int r2) {
        if (jlb.Mxy("setCoppa") == true) goto L6;
        return;
    L6:
        if (r2 >= (-1)) goto L8;
    L9:
        r2 = -1;
    L10:
        dyT.pvs().icD(r2);
        return;
    L8:
        if (r2 <= 1) goto L10;
        goto L9
    }

    public static void setDoNotSell(@PAGConstant.PAGDoNotSellType int r2) {
        if (jlb.Mxy("setCCPA") == true) goto L6;
        return;
    L6:
        if (r2 >= (-1)) goto L8;
    L9:
        r2 = -1;
    L10:
        dyT.pvs().Jd(r2);
        return;
    L8:
        if (r2 <= 1) goto L10;
        goto L9
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int r2) {
        jlb.Mxy("setGdpr");
        if (r2 >= (-1)) goto L5;
    L6:
        r2 = -1;
    L7:
        dyT.pvs().vG(r2);
        return;
    L5:
        if (r2 <= 1) goto L7;
        goto L6
    }

    public static void setPackageName(String r0) {
        qh = r0;
    }

    public static void setUserData(String r1) {
        if (dyT.pvs() == null) goto L6;
        dyT.pvs().icD(r1);
        return;
    }

    private void vG(int r3) {
        if (r3 >= (-1)) goto L5;
    L6:
        r3 = -1;
    L7:
        this.NB = r3;
        return;
    L5:
        if (r3 <= 1) goto L7;
        goto L6
    }

    static /* synthetic */ void vG(PAGConfig r0, int r1) {
        r0.NB(r1);
    }

    static /* synthetic */ void vG(PAGConfig r0, String r1) {
        r0.pvs(r1);
    }

    private void vG(String r1) {
        this.Mxy = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getAppIconId() {
        return this.vG;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAppId() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getCcpa() {
        return this.sUS;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getCoppa() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getData() {
        return this.Wyp;
    }

    public boolean getDebugLog() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getGdpr() {
        return this.NB;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getPackageName() {
        if (TextUtils.isEmpty(this.Mxy) == false) goto L7;
        return qh;
    L7:
        return this.Mxy;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getTitleBarTheme() {
        return this.yiw;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isSupportMultiProcess() {
        return this.so;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isUseTextureView() {
        return true;
    }
}
