package tv.athena.live.api;

import android.app.Application;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.thunder.livesdk.IThunderLogCallback;
import java.util.List;
import tv.athena.service.transport.g;

/* JADX INFO: loaded from: classes12.dex */
public class MediaSDKConfig {
    private String appId;
    private int areaType;
    private String cacheDirectory;
    private Application context;
    private IThunderLogCallback mLogCallback;
    private Looper mLooper;
    private MediaLoadNativeListener mMediaLoadNativeListener;
    private g mRtcTransport;
    private int mThunderLogLevel;
    private int remotePlayType;
    private long sceneId;

    public static class Builder {
        private MediaSDKConfig config;

        public Builder() {
            this.config = new MediaSDKConfig();
        }

        public MediaSDKConfig build() {
            return this.config;
        }

        public Builder setATHCustomTransport(g r2) {
            MediaSDKConfig.access$1002(this.config, r2);
            return this;
        }

        public Builder setAppId(String r2) {
            MediaSDKConfig.access$102(this.config, r2);
            return this;
        }

        public Builder setAreaType(int r2) {
            MediaSDKConfig.access$302(this.config, r2);
            return this;
        }

        public Builder setCacheDirectory(String r2) {
            MediaSDKConfig.access$902(this.config, r2);
            return this;
        }

        public Builder setContext(Application r2) {
            MediaSDKConfig.access$002(this.config, r2);
            return this;
        }

        public Builder setLooper(Looper r2) {
            MediaSDKConfig.access$802(this.config, r2);
            return this;
        }

        public Builder setMediaLoadNativeListener(MediaLoadNativeListener r2) {
            MediaSDKConfig.access$602(this.config, r2);
            return this;
        }

        @Deprecated
        public Builder setRemotePlayType(int r2) {
            MediaSDKConfig.access$702(this.config, r2);
            return this;
        }

        public Builder setSceneId(long r2) {
            MediaSDKConfig.access$202(this.config, r2);
            return this;
        }

        public Builder setThunderLogCallback(IThunderLogCallback r2) {
            MediaSDKConfig.access$502(this.config, r2);
            return this;
        }

        public Builder setThunderLogLevel(int r2) {
            MediaSDKConfig.access$402(this.config, r2);
            return this;
        }
    }

    public interface MediaLoadNativeListener {
        void onLoadMediaNatviceSo(List<String> r1);
    }

    public MediaSDKConfig() {
    }

    static /* synthetic */ Application access$002(MediaSDKConfig r0, Application r1) {
        r0.context = r1;
        return r1;
    }

    static /* synthetic */ g access$1002(MediaSDKConfig r0, g r1) {
        r0.mRtcTransport = r1;
        return r1;
    }

    static /* synthetic */ String access$102(MediaSDKConfig r0, String r1) {
        r0.appId = r1;
        return r1;
    }

    static /* synthetic */ long access$202(MediaSDKConfig r0, long r1) {
        r0.sceneId = r1;
        return r1;
    }

    static /* synthetic */ int access$302(MediaSDKConfig r0, int r1) {
        r0.areaType = r1;
        return r1;
    }

    static /* synthetic */ int access$402(MediaSDKConfig r0, int r1) {
        r0.mThunderLogLevel = r1;
        return r1;
    }

    static /* synthetic */ IThunderLogCallback access$502(MediaSDKConfig r0, IThunderLogCallback r1) {
        r0.mLogCallback = r1;
        return r1;
    }

    static /* synthetic */ MediaLoadNativeListener access$602(MediaSDKConfig r0, MediaLoadNativeListener r1) {
        r0.mMediaLoadNativeListener = r1;
        return r1;
    }

    static /* synthetic */ int access$702(MediaSDKConfig r0, int r1) {
        r0.remotePlayType = r1;
        return r1;
    }

    static /* synthetic */ Looper access$802(MediaSDKConfig r0, Looper r1) {
        r0.mLooper = r1;
        return r1;
    }

    static /* synthetic */ String access$902(MediaSDKConfig r0, String r1) {
        r0.cacheDirectory = r1;
        return r1;
    }

    public String getAppId() {
        return this.appId;
    }

    public int getAreaType() {
        return this.areaType;
    }

    public String getCacheDirectory() {
        return this.cacheDirectory;
    }

    public Application getContext() {
        return this.context;
    }

    @Nullable
    public IThunderLogCallback getLogCallback() {
        return this.mLogCallback;
    }

    public Looper getLooper() {
        return this.mLooper;
    }

    public MediaLoadNativeListener getMediaLoadNativeListener() {
        return this.mMediaLoadNativeListener;
    }

    public int getRemotePlayType() {
        return this.remotePlayType;
    }

    public g getRtcTransport() {
        return this.mRtcTransport;
    }

    public long getSceneId() {
        return this.sceneId;
    }

    @Nullable
    public int getThunderLogLevel() {
        return this.mThunderLogLevel;
    }
}
