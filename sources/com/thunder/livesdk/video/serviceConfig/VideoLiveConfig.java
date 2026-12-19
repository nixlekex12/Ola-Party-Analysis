package com.thunder.livesdk.video.serviceConfig;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class VideoLiveConfig {
    public int bframeswitch;
    public int entEncode;
    public int intervalSecs;
    public int playType;
    public List<ResolutionInfo> resolutions;

    public class DecodeType {
        final /* synthetic */ VideoLiveConfig this$0;

        public DecodeType(VideoLiveConfig r1) {
            this.this$0 = r1;
        }
    }

    public class EncodeType {
        final /* synthetic */ VideoLiveConfig this$0;

        public EncodeType(VideoLiveConfig r1) {
            this.this$0 = r1;
        }
    }

    public class ModifyInfo {
        public int encode_id;
        public String encode_param;
        public int height;
        public int maxCodeRate;
        public int maxFrameRate;
        public int minCodeRate;
        public int minFrameRate;
        final /* synthetic */ VideoLiveConfig this$0;
        public int width;

        public ModifyInfo(VideoLiveConfig r1) {
            this.this$0 = r1;
        }
    }

    public class PlayType {
        final /* synthetic */ VideoLiveConfig this$0;

        public PlayType(VideoLiveConfig r1) {
            this.this$0 = r1;
        }
    }

    class PreviewType {
        final /* synthetic */ VideoLiveConfig this$0;

        PreviewType(VideoLiveConfig r1) {
            this.this$0 = r1;
        }
    }

    public class ResolutionInfo {
        public int bframeNum;
        public int codeRate;
        public int currate;
        public String description;
        public int encode_id;
        public String encode_param;
        public int frameRate;
        public int height;
        public int isDefault;
        public int key;
        public int maxUsers;
        public int maxrate;
        public int minUsers;
        public int minrate;
        public List<ModifyInfo> modifyConfig;
        public int previewFrameRate;
        public int previewHeight;
        public int previewWidth;
        final /* synthetic */ VideoLiveConfig this$0;
        public int transcoding;
        public int width;

        public ResolutionInfo(VideoLiveConfig r1) {
            this.this$0 = r1;
        }
    }

    public class StreamType {
        final /* synthetic */ VideoLiveConfig this$0;

        public StreamType(VideoLiveConfig r1) {
            this.this$0 = r1;
        }
    }

    class UseClear {
        final /* synthetic */ VideoLiveConfig this$0;

        UseClear(VideoLiveConfig r1) {
            this.this$0 = r1;
        }
    }

    public VideoLiveConfig() {
    }
}
