package tv.athena.live.api;

import android.app.Application;

/* JADX INFO: loaded from: classes12.dex */
public class ChannelSDKConfig {
    private long appId;
    private String chatRoomRegion;
    private Application context;
    private boolean needInitHMR;
    private String openRegion;
    private String token;

    public static class Builder {
        ChannelSDKConfig config;

        public Builder() {
            this.config = new ChannelSDKConfig();
        }

        public ChannelSDKConfig build() {
            return this.config;
        }

        public Builder setAppId(long r2) {
            ChannelSDKConfig.access$102(this.config, r2);
            return this;
        }

        public Builder setChatRoomRegion(String r2) {
            ChannelSDKConfig.access$302(this.config, r2);
            return this;
        }

        public Builder setContext(Application r2) {
            ChannelSDKConfig.access$002(this.config, r2);
            return this;
        }

        public Builder setNeedInitHMR(boolean r2) {
            ChannelSDKConfig.access$502(this.config, r2);
            return this;
        }

        public Builder setOpenRegion(String r2) {
            ChannelSDKConfig.access$202(this.config, r2);
            return this;
        }

        public Builder setToken(String r2) {
            ChannelSDKConfig.access$402(this.config, r2);
            return this;
        }
    }

    public ChannelSDKConfig() {
        this.needInitHMR = true;
    }

    static /* synthetic */ Application access$002(ChannelSDKConfig r0, Application r1) {
        r0.context = r1;
        return r1;
    }

    static /* synthetic */ long access$102(ChannelSDKConfig r0, long r1) {
        r0.appId = r1;
        return r1;
    }

    static /* synthetic */ String access$202(ChannelSDKConfig r0, String r1) {
        r0.openRegion = r1;
        return r1;
    }

    static /* synthetic */ String access$302(ChannelSDKConfig r0, String r1) {
        r0.chatRoomRegion = r1;
        return r1;
    }

    static /* synthetic */ String access$402(ChannelSDKConfig r0, String r1) {
        r0.token = r1;
        return r1;
    }

    static /* synthetic */ boolean access$502(ChannelSDKConfig r0, boolean r1) {
        r0.needInitHMR = r1;
        return r1;
    }

    public long getAppId() {
        return this.appId;
    }

    public String getChatRoomRegion() {
        return this.chatRoomRegion;
    }

    public Application getContext() {
        return this.context;
    }

    public boolean getNeedInitHMR() {
        return this.needInitHMR;
    }

    public String getOpenRegion() {
        return this.openRegion;
    }

    public String getToken() {
        return this.token;
    }
}
