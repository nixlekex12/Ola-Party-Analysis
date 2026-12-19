package com.xiaomi.mipush.sdk;

import android.text.TextUtils;
import com.xiaomi.push.service.module.PushChannelRegion;

/* JADX INFO: loaded from: classes4.dex */
public class PushConfiguration {
    private String mFCMSenderId;
    private boolean mGeoEnable;
    private boolean mOpenCOSPush;
    private boolean mOpenFCMPush;
    private boolean mOpenFTOSPush;
    private boolean mOpenHmsPush;
    private PushChannelRegion mRegion;

    public static class PushConfigurationBuilder {
        private String mFCMSenderId;
        private boolean mGeoEnable;
        private boolean mOpenCOSPush;
        private boolean mOpenFCMPush;
        private boolean mOpenFTOSPush;
        private boolean mOpenHmsPush;
        private PushChannelRegion mRegion;

        public PushConfigurationBuilder() {
        }

        static /* synthetic */ PushChannelRegion access$000(PushConfigurationBuilder r0) {
            return r0.mRegion;
        }

        static /* synthetic */ boolean access$100(PushConfigurationBuilder r0) {
            return r0.mOpenHmsPush;
        }

        static /* synthetic */ boolean access$200(PushConfigurationBuilder r0) {
            return r0.mOpenFCMPush;
        }

        static /* synthetic */ String access$300(PushConfigurationBuilder r0) {
            return r0.mFCMSenderId;
        }

        static /* synthetic */ boolean access$400(PushConfigurationBuilder r0) {
            return r0.mOpenCOSPush;
        }

        static /* synthetic */ boolean access$500(PushConfigurationBuilder r0) {
            return r0.mOpenFTOSPush;
        }

        public PushConfiguration build() {
            return new PushConfiguration(this, null);
        }

        public PushConfigurationBuilder openCOSPush(boolean r1) {
            this.mOpenCOSPush = r1;
            return this;
        }

        public PushConfigurationBuilder openFCMPush(boolean r1, String r2) {
            this.mOpenFCMPush = r1;
            if (r1 == true) goto L5;
        L9:
            this.mFCMSenderId = r2;
            return this;
        L5:
            if (TextUtils.isEmpty(r2) == false) goto L9;
            throw new IllegalArgumentException("senderId can`t be empty if you open fcm!");
        }

        public PushConfigurationBuilder openFTOSPush(boolean r1) {
            this.mOpenFTOSPush = r1;
            return this;
        }

        public PushConfigurationBuilder openHmsPush(boolean r1) {
            this.mOpenHmsPush = r1;
            return this;
        }

        public PushConfigurationBuilder region(PushChannelRegion r1) {
            this.mRegion = r1;
            return this;
        }
    }

    public PushConfiguration() {
        this.mRegion = PushChannelRegion.Global;
    }

    private PushConfiguration(PushConfigurationBuilder r2) {
        if (PushConfigurationBuilder.access$000(r2) != null) goto L5;
        PushChannelRegion r0 = PushChannelRegion.Global;
    L6:
        this.mRegion = r0;
        this.mOpenHmsPush = PushConfigurationBuilder.access$100(r2);
        this.mOpenFCMPush = PushConfigurationBuilder.access$200(r2);
        this.mFCMSenderId = PushConfigurationBuilder.access$300(r2);
        this.mOpenCOSPush = PushConfigurationBuilder.access$400(r2);
        this.mOpenFTOSPush = PushConfigurationBuilder.access$500(r2);
        return;
    L5:
        r0 = PushConfigurationBuilder.access$000(r2);
        goto L6
    }

    /* synthetic */ PushConfiguration(PushConfigurationBuilder r1, z r2) {
        this(r1);
    }

    private void setOpenCOSPush(boolean r1) {
        this.mOpenCOSPush = r1;
    }

    private void setOpenFCMPush(boolean r1) {
        this.mOpenFCMPush = r1;
    }

    private void setOpenFTOSPush(boolean r1) {
        this.mOpenFTOSPush = r1;
    }

    private void setOpenHmsPush(boolean r1) {
        this.mOpenHmsPush = r1;
    }

    private void setRegion(PushChannelRegion r1) {
        this.mRegion = r1;
    }

    public String getFCMSenderId() {
        return this.mFCMSenderId;
    }

    public boolean getOpenCOSPush() {
        return this.mOpenCOSPush;
    }

    public boolean getOpenFCMPush() {
        return this.mOpenFCMPush;
    }

    public boolean getOpenFTOSPush() {
        return this.mOpenFTOSPush;
    }

    public boolean getOpenHmsPush() {
        return this.mOpenHmsPush;
    }

    public PushChannelRegion getRegion() {
        return this.mRegion;
    }

    public String toString() {
        StringBuffer r0 = new StringBuffer("PushConfiguration{");
        r0.append("Region:");
        PushChannelRegion r1 = this.mRegion;
        if (r1 != null) goto L5;
        String r2 = "null";
    L6:
        r0.append(r2);
        r0.append(",mOpenHmsPush:" + this.mOpenHmsPush);
        r0.append(",mOpenFCMPush:" + this.mOpenFCMPush);
        r0.append(",mOpenCOSPush:" + this.mOpenCOSPush);
        r0.append(",mOpenFTOSPush:" + this.mOpenFTOSPush);
        r0.append('}');
        return r0.toString();
    L5:
        r2 = r1.name();
        goto L6
    }
}
