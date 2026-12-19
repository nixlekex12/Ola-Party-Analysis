package com.ycloud.mediacodec.utils;

import android.annotation.TargetApi;
import android.media.MediaExtractor;
import android.media.MediaFormat;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class MediaExtractorUtils {

    /* JADX INFO: renamed from: com.ycloud.mediacodec.utils.MediaExtractorUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class TrackResult {
        public MediaFormat mAudioTrackFormat;
        public int mAudioTrackIndex;
        public String mAudioTrackMime;
        public MediaFormat mVideoTrackFormat;
        public int mVideoTrackIndex;
        public String mVideoTrackMime;

        private TrackResult() {
        }

        /* synthetic */ TrackResult(AnonymousClass1 r1) {
            this();
        }
    }

    private MediaExtractorUtils() {
    }

    public static int getFirstAudioTrack(MediaExtractor r6) {
        TrackResult r0 = new TrackResult(null);
        r0.mAudioTrackIndex = -1;
        int r1 = r6.getTrackCount();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L13;
        MediaFormat r3 = r6.getTrackFormat(r2);
        String r4 = r3.getString("mime");
        if (r0.mAudioTrackIndex >= 0) goto L10;
        if (r4.startsWith("audio/") == false) goto L10;
        r0.mAudioTrackIndex = r2;
        r0.mAudioTrackMime = r4;
        r0.mAudioTrackFormat = r3;
    L10:
        if (r0.mAudioTrackIndex >= 0) goto L13;
        r2 = r2 + 1;
    L13:
        int r7 = r0.mAudioTrackIndex;
        if (r7 < 0) goto L17;
        return r7;
    L17:
        throw new IllegalArgumentException("extractor does not contain audio tracks.");
    }

    public static TrackResult getFirstVideoAndAudioTrack(MediaExtractor r6) {
        TrackResult r0 = new TrackResult(null);
        r0.mVideoTrackIndex = -1;
        r0.mAudioTrackIndex = -1;
        int r1 = r6.getTrackCount();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L20;
        MediaFormat r3 = r6.getTrackFormat(r2);
        String r4 = r3.getString("mime");
        if (r0.mVideoTrackIndex >= 0) goto L10;
        if (r4.startsWith("video/") == false) goto L10;
        r0.mVideoTrackIndex = r2;
        r0.mVideoTrackMime = r4;
        r0.mVideoTrackFormat = r3;
    L15:
        if (r0.mVideoTrackIndex < 0) goto L19;
        if (r0.mAudioTrackIndex >= 0) goto L20;
    L19:
        r2 = r2 + 1;
    L10:
        if (r0.mAudioTrackIndex >= 0) goto L15;
        if (r4.startsWith("audio/") == false) goto L15;
        r0.mAudioTrackIndex = r2;
        r0.mAudioTrackMime = r4;
        r0.mAudioTrackFormat = r3;
    L20:
        return r0;
    }

    public static int getFirstVideoTrack(MediaExtractor r6) {
        TrackResult r0 = new TrackResult(null);
        r0.mVideoTrackIndex = -1;
        int r1 = r6.getTrackCount();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L13;
        MediaFormat r3 = r6.getTrackFormat(r2);
        String r4 = r3.getString("mime");
        if (r0.mVideoTrackIndex >= 0) goto L10;
        if (r4.startsWith("video/") == false) goto L10;
        r0.mVideoTrackIndex = r2;
        r0.mVideoTrackMime = r4;
        r0.mVideoTrackFormat = r3;
    L10:
        if (r0.mVideoTrackIndex >= 0) goto L13;
        r2 = r2 + 1;
    L13:
        int r7 = r0.mVideoTrackIndex;
        if (r7 < 0) goto L17;
        return r7;
    L17:
        throw new IllegalArgumentException("extractor does not contain video tracks.");
    }
}
