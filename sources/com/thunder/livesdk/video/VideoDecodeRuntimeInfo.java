package com.thunder.livesdk.video;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.yy.videoplayer.VideoPlayer;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class VideoDecodeRuntimeInfo {
    private static VideoDecodeRuntimeInfo mInstance;
    private Map<Long, DecodeRuntimeInfo> mDecodeRuntimeInfoMap;

    private class DecodeRuntimeInfo {
        public int bitDepth;
        public int bitrate;
        public int decode_frame;
        public int decoderType;
        public int fps;
        public int renderRendType;
        public int resolution;
        public String strUid;
        final /* synthetic */ VideoDecodeRuntimeInfo this$0;

        public DecodeRuntimeInfo(VideoDecodeRuntimeInfo r1, String r2) {
            this.this$0 = r1;
            this.strUid = r2;
        }
    }

    public VideoDecodeRuntimeInfo() {
        this.mDecodeRuntimeInfoMap = new ConcurrentHashMap();
    }

    private String getDecodeTypeName(int r2) {
        if (r2 != 0) goto L4;
        return "DEC_TYPE_H264_HW_OFFSCREEEN";
    L4:
        if (r2 != 1) goto L6;
        return "DEC_TYPE_H265_HW_OFFSCREEEN";
    L6:
        if (r2 != 2) goto L8;
        return "DEC_TYPE_H264_SW_FFMPEG";
    L8:
        if (r2 != 3) goto L10;
        return "DEC_TYPE_H265_SW_ITTIAM";
    L10:
        if (r2 == 4) goto L12;
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L12:
        return "DEC_TYPE_VP8_SW_DECVP8";
    }

    public static VideoDecodeRuntimeInfo instance() {
        if (mInstance != null) goto L6;
        mInstance = new VideoDecodeRuntimeInfo();
    L6:
        return mInstance;
    }

    public void addVideoStream(long r3, String r5) {
        if (this.mDecodeRuntimeInfoMap.containsKey(Long.valueOf(r3)) == true) goto L6;
        this.mDecodeRuntimeInfoMap.put(Long.valueOf(r3), new DecodeRuntimeInfo(this, r5));
        return;
    }

    public String getDecodeRuntimeInfoString() {
        Iterator<Map.Entry<Long, DecodeRuntimeInfo>> r0 = this.mDecodeRuntimeInfoMap.entrySet().iterator();
        String r1 = "";
    L4:
        if (r0.hasNext() == false) goto L14;
        Map.Entry<Long, DecodeRuntimeInfo> r2 = r0.next();
        Long r3 = r2.getKey();
        DecodeRuntimeInfo r4 = r2.getValue();
        if (r4 == null) goto L4;
        r4.fps = (int) VideoPlayer.c().d(r3.longValue(), VideoPlayer.VideoPlayerInfoEnum.FRAME);
        r4.bitrate = ((int) VideoPlayer.c().d(r3.longValue(), VideoPlayer.VideoPlayerInfoEnum.BITRATE)) / 1000;
        r4.decoderType = (int) VideoPlayer.c().d(r3.longValue(), VideoPlayer.VideoPlayerInfoEnum.DECODERTYPE);
        r4.resolution = (int) VideoPlayer.c().d(r3.longValue(), VideoPlayer.VideoPlayerInfoEnum.RESOLUTION);
        r4.decode_frame = (int) VideoPlayer.c().d(r3.longValue(), VideoPlayer.VideoPlayerInfoEnum.DECODE_FRAME);
        r4.bitDepth = (int) VideoPlayer.c().d(r3.longValue(), VideoPlayer.VideoPlayerInfoEnum.BIT_DEPTH);
        r4.renderRendType = (int) VideoPlayer.c().d(r3.longValue(), VideoPlayer.VideoPlayerInfoEnum.RENDER_RENDTYPE);
        if (r4.fps == (-1)) goto L4;
        int r5 = r4.resolution;
        String r6 = r1 + "\r\nuid: " + r4.strUid + "\r\nrender fps: " + r4.fps + "\r\ndecode fps: " + r4.decode_frame + "\r\nbitrate: " + r4.bitrate + "kb/s \r\ndecoderType: " + getDecodeTypeName(r4.decoderType) + "\r\nresolution: " + (r5 >> 16) + "x" + (r5 & 65535) + "\r\nbitDepth: " + r4.bitDepth + "\r\nrenderRendType: " + r4.renderRendType + "\r\n";
        String r7 = VideoPlayer.c().b(r3.longValue());
        if (r7 != null) goto L12;
        r1 = r6;
        goto L4
    L12:
        r1 = r6 + "decoderFormatDes: " + r7 + "\r\n";
        goto L4
    L14:
        return r1;
    }

    public void removeVideoStream(long r3) {
        if (this.mDecodeRuntimeInfoMap.containsKey(Long.valueOf(r3)) == false) goto L6;
        this.mDecodeRuntimeInfoMap.remove(Long.valueOf(r3));
        return;
    }
}
