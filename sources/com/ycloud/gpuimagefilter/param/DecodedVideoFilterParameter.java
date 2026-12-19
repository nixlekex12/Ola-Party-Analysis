package com.ycloud.gpuimagefilter.param;

import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class DecodedVideoFilterParameter extends c {
    public String mEffectPath;
    public boolean mIsSeek;
    public long mSeekToTime;
    private String mVideoInfoJson;
    public List<VideoInfo> mVideoInfoList;

    public static class VideoInfo {
        public boolean loop;
        public long startTime;
        public String videoPath;

        public VideoInfo() {
        }
    }

    public DecodedVideoFilterParameter() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r3) {
        super.assign(r3);
        DecodedVideoFilterParameter r4 = (DecodedVideoFilterParameter) r3;
        this.mVideoInfoJson = r4.mVideoInfoJson;
        this.mEffectPath = r4.mEffectPath;
        this.mVideoInfoList = r4.mVideoInfoList;
        this.mIsSeek = r4.mIsSeek;
        this.mSeekToTime = r4.mSeekToTime;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: Exception -> L6
        r3.put("key_decodedvideo_effectpath", this.mEffectPath);     // Catch: Exception -> L6
        String r0 = this.mVideoInfoJson;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r3.put("key_decodedvideo_info", r0);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PressedDecodedVideoFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r3) throws JSONException {
        super.unmarshall(r3);
        this.mEffectPath = r3.getString("key_decodedvideo_effectpath");
        if (r3.isNull("key_decodedvideo_info") == true) goto L6;
        this.mVideoInfoJson = r3.getString("key_decodedvideo_info");
        this.mVideoInfoList = (List) new com.google.gson.e().m(this.mVideoInfoJson, new AnonymousClass2(this).getType());
        return;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r4) {
        super.updateWithConf(r4);
        int r0 = r4.getKey().intValue();
        if (r0 != 1) goto L5;
        this.mEffectPath = (String) r4.getValue();
        return;
    L5:
        if (r0 != 32) goto L7;
        this.mIsSeek = true;
        this.mSeekToTime = ((Long) r4.getValue()).longValue();
        return;
    L7:
        if (r0 != 64) goto L15;
        this.mVideoInfoJson = (String) r4.getValue();
        this.mVideoInfoList = (List) new com.google.gson.e().m(this.mVideoInfoJson, new AnonymousClass1(this).getType());
        return;
    }
}
