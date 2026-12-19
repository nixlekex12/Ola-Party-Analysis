package com.ycloud.player;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class IjkMediaMeta {
    public IjkStreamMeta mAudioStream;
    public long mBitrate;
    public long mDurationUS;
    public String mFormat;
    public Bundle mMediaMeta;
    public long mStartUS;
    public ArrayList<IjkStreamMeta> mStreams;
    public IjkStreamMeta mVideoStream;

    public static class IjkStreamMeta {
        public long mBitrate;
        public long mChannelLayout;
        public String mCodecLongName;
        public String mCodecName;
        public String mCodecProfile;
        public int mFpsDen;
        public int mFpsNum;
        public int mHeight;
        public int mIndex;
        public Bundle mMeta;
        public int mSampleRate;
        public int mSarDen;
        public int mSarNum;
        public int mTbrDen;
        public int mTbrNum;
        public String mType;
        public int mWidth;

        public IjkStreamMeta(int r1) {
            this.mIndex = r1;
        }

        public String getBitrateInline() {
            long r0 = this.mBitrate;
            if (r0 > 0) goto L7;
            return "N/A";
        L7:
            if (r0 >= 1000) goto L11;
            return String.format(Locale.US, "%d bit/s", new Object[]{Long.valueOf(r0)});
        L11:
            return String.format(Locale.US, "%d kb/s", new Object[]{Long.valueOf(r0 / 1000)});
        }

        public String getChannelLayoutInline() {
            long r0 = this.mChannelLayout;
            if (r0 > 0) goto L7;
            return "N/A";
        L7:
            if (r0 != 4) goto L11;
            return "mono";
        L11:
            if (r0 != 3) goto L15;
            return "stereo";
        L15:
            return String.format(Locale.US, "%x", new Object[]{Long.valueOf(r0)});
        }

        public String getCodecLongNameInline() {
            if (TextUtils.isEmpty(this.mCodecLongName) == true) goto L7;
            return this.mCodecLongName;
        L7:
            if (TextUtils.isEmpty(this.mCodecName) == false) goto L9;
            return "N/A";
        L9:
            return this.mCodecName;
        }

        public String getFpsInline() {
            int r0 = this.mFpsNum;
            if (r0 <= 0) goto L9;
            int r1 = this.mFpsDen;
            if (r1 > 0) goto L8;
            return "N/A";
        L8:
            return String.valueOf(r0 / r1);
        L9:
            return "N/A";
        }

        public int getInt(String r2) {
            return getInt(r2, 0);
        }

        public int getInt(String r2, int r3) {
            String r4 = getString(r2);
            if (TextUtils.isEmpty(r4) == false) goto L8;
            return r3;
        L8:
            return Integer.parseInt(r4);
        L7:
            return r3;
        }

        public long getLong(String r3) {
            return getLong(r3, 0);
        }

        public long getLong(String r2, long r3) {
            String r4 = getString(r2);
            if (TextUtils.isEmpty(r4) == false) goto L8;
            return r3;
        L8:
            return Long.parseLong(r4);
        L7:
            return r3;
        }

        public String getResolutionInline() {
            int r0 = this.mWidth;
            if (r0 > 0) goto L5;
            return "N/A";
        L5:
            if (this.mHeight > 0) goto L8;
            return "N/A";
        L8:
            if (this.mSarNum <= 0) goto L15;
            if (this.mSarDen <= 0) goto L15;
            return String.format(Locale.US, "%d x %d [SAR %d:%d]", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.mHeight), Integer.valueOf(this.mSarNum), Integer.valueOf(this.mSarDen)});
        L15:
            return String.format(Locale.US, "%d x %d", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.mHeight)});
        }

        public String getSampleRateInline() {
            int r0 = this.mSampleRate;
            if (r0 > 0) goto L7;
            return "N/A";
        L7:
            return String.format(Locale.US, "%d Hz", new Object[]{Integer.valueOf(r0)});
        }

        public String getString(String r2) {
            return this.mMeta.getString(r2);
        }
    }

    public IjkMediaMeta() {
    }

    public static IjkMediaMeta parse(Bundle r11) {
        if (r11 != null) goto L5;
        return null;
    L5:
        IjkMediaMeta r0 = new IjkMediaMeta();
        r0.mMediaMeta = r11;
        r0.mFormat = r0.getString("format");
        r0.mDurationUS = r0.getLong("duration_us");
        r0.mStartUS = r0.getLong("start_us");
        r0.mBitrate = r0.getLong("bitrate");
        int r2 = -1;
        int r3 = r0.getInt("video", -1);
        int r5 = r0.getInt("audio", -1);
        ArrayList<Bundle> r6 = r0.getParcelableArrayList("streams");
        if (r6 != null) goto L8;
        return r0;
    L8:
        Iterator<Bundle> r7 = r6.iterator();
    L10:
        if (r7.hasNext() == false) goto L27;
        Bundle r8 = r7.next();
        r2 = r2 + 1;
        if (r8 == null) goto L10;
        IjkStreamMeta r9 = new IjkStreamMeta(r2);
        r9.mMeta = r8;
        String r10 = r9.getString("type");
        r9.mType = r10;
        if (TextUtils.isEmpty(r10) == true) goto L10;
        r9.mCodecName = r9.getString("codec_name");
        r9.mCodecProfile = r9.getString("codec_profile");
        r9.mCodecLongName = r9.getString("codec_long_name");
        r9.mBitrate = r9.getInt("bitrate");
        if (r9.mType.equalsIgnoreCase("video") == true) goto L19;
        if (r9.mType.equalsIgnoreCase("audio") == false) goto L10;
        r9.mSampleRate = r9.getInt("sample_rate");
        r9.mChannelLayout = r9.getLong("channel_layout");
        if (r5 != r2) goto L10;
        r0.mAudioStream = r9;
        goto L10
    L19:
        r9.mWidth = r9.getInt("width");
        r9.mHeight = r9.getInt("height");
        r9.mFpsNum = r9.getInt("fps_num");
        r9.mFpsDen = r9.getInt("fps_den");
        r9.mTbrNum = r9.getInt("tbr_num");
        r9.mTbrDen = r9.getInt("tbr_den");
        r9.mSarNum = r9.getInt("sar_num");
        r9.mSarDen = r9.getInt("sar_den");
        if (r3 != r2) goto L10;
        r0.mVideoStream = r9;
        goto L10
    L27:
        return r0;
    }

    public String getDurationInline() {
        long r0 = (this.mDurationUS + 5000) / 1000000;
        long r4 = r0 / 60;
        return String.format(Locale.US, "%02d:%02d:%02d", new Object[]{Long.valueOf(r4 / 60), Long.valueOf(r4 % 60), Long.valueOf(r0 % 60)});
    }

    public int getInt(String r2) {
        return getInt(r2, 0);
    }

    public int getInt(String r2, int r3) {
        String r4 = getString(r2);
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return r3;
    L8:
        return Integer.parseInt(r4);
    L7:
        return r3;
    }

    public long getLong(String r3) {
        return getLong(r3, 0);
    }

    public long getLong(String r2, long r3) {
        String r4 = getString(r2);
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return r3;
    L8:
        return Long.parseLong(r4);
    L7:
        return r3;
    }

    public ArrayList<Bundle> getParcelableArrayList(String r2) {
        return this.mMediaMeta.getParcelableArrayList(r2);
    }

    public String getString(String r2) {
        return this.mMediaMeta.getString(r2);
    }
}
