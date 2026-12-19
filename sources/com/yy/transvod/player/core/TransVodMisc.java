package com.yy.transvod.player.core;

import android.os.Message;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.common.AudioSendStamp;
import com.yy.transvod.player.common.MixAudioExtraInfo;
import com.yy.transvod.player.common.MixVideoExtraInfo;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.mediacodec.SEIUtility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class TransVodMisc {
    TreeMap<String, AnchorStreamStats> mAnchorListStats;
    TreeMap<String, Long> mAnchorVolumeInfo;
    long mAudioIndInterval;
    long mAudioLessThanThd;
    long mAudioMixLogCnt;
    long mAudioMoreThanThd;
    ArrayList<AudioSendStamp> mAudioSendStampList;
    private boolean mDSESwitchOn;
    long mLastCallBackPlayVolumeStamp;
    CopyOnWriteArrayList<MixVideoExtraInfo> mLastMixVideoExtraInfo;
    private MediaStampBuffer mMediaCapStampBuffer;
    long mMixVideoExtraInfoCnt;
    long mSendStampLogCnt;
    boolean mVideoExrtraInfoEnable;
    private AtomicReference<TransVodProxy> mVodProxy;

    public static class AnchorStreamStats {
        public boolean mActive;
        public long mAudioCurrntPts;
        public long mCurrentVolume;
        public long mFrameCount;
        public long mLastUpdateVolueStamp;
        public String mStreamKey;
        public long mTotalLength;

        public AnchorStreamStats(String r1) {
            this.mStreamKey = r1;
        }

        public void addFrame(long r5) {
            this.mFrameCount++;
            this.mTotalLength += r5;
        }

        public long getCurrentVolume(long r6) {
            long r0 = this.mLastUpdateVolueStamp;
            if (r0 == 0) goto L8;
            if ((r6 - r0) <= 200) goto L8;
            this.mCurrentVolume = 0;
        L8:
            return this.mCurrentVolume;
        }

        public boolean isTimeout(long r6, long r8) {
            long r0 = this.mLastUpdateVolueStamp;
            if (r0 != 0) goto L5;
        L7:
            return false;
        L5:
            if ((r6 - r0) <= r8) goto L7;
            return true;
        }

        public boolean updateVolume(long r7, long r9, long r11, long r13) {
            long r0 = this.mCurrentVolume;
            this.mCurrentVolume = r7;
            this.mLastUpdateVolueStamp = r13;
            boolean r14 = this.mActive;
            if (r14 == true) goto L5;
        L12:
            if (r14 == false) goto L14;
        L21:
            return false;
        L14:
            if (r9 <= 0) goto L21;
            if (r0 >= r9) goto L21;
            if (r7 < r9) goto L21;
            this.mActive = true;
            return true;
        L5:
            if (r11 <= 0) goto L12;
            if (r0 < r11) goto L12;
            if (r7 >= r11) goto L12;
            this.mActive = false;
            return true;
        }
    }

    public TransVodMisc() {
        this.mVodProxy = new AtomicReference(null);
        this.mAudioSendStampList = new ArrayList();
        this.mAnchorVolumeInfo = new TreeMap();
        this.mLastMixVideoExtraInfo = new CopyOnWriteArrayList();
        this.mMediaCapStampBuffer = new MediaStampBuffer(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        this.mDSESwitchOn = false;
        this.mLastCallBackPlayVolumeStamp = 0;
        this.mAudioIndInterval = 0;
        this.mAudioMoreThanThd = 0;
        this.mAudioLessThanThd = 0;
        this.mSendStampLogCnt = 0;
        this.mAudioMixLogCnt = 0;
        this.mMixVideoExtraInfoCnt = 0;
        this.mVideoExrtraInfoEnable = false;
        this.mAnchorListStats = new TreeMap();
    }

    private void processAudioSEIInfo(String r5, byte[] r6, int r7, IVodMessageHandler r8, int r9) {
        if (r6 == null) goto L5;
        Message r1 = Message.obtain();
        r1.what = 61;
        r1.arg1 = r7;
        r1.obj = r6;
        r8.handleMessage(r1);
        if (r7 != 1) goto L26;
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        if (SEIUtility.decodeDSEPayLoadV1(r6, r2, r3) <= 0) goto L15;
        sendDseMessage(r7, r2, r8, r9);
        this.mDSESwitchOn = true;
    L17:
        ArrayList<AudioSendStamp> r10 = new ArrayList();
        if (r3.isEmpty() == true) goto L23;
        Iterator r11 = r3.iterator();
    L21:
        if (r11.hasNext() == false) goto L23;
        Long r12 = (Long) r11.next();
        r10.add(new AudioSendStamp(this.mMediaCapStampBuffer.pop(), r12.longValue()));
    L23:
        processSendStamp(r10);
        return;
    L15:
        if (this.mDSESwitchOn == false) goto L17;
        sendDseMessage(r7, null, r8, r9);
        this.mDSESwitchOn = false;
        goto L17
    L26:
        return;
    L5:
        if (this.mDSESwitchOn == false) goto L7;
        TLog.info(this, "[dse] send a empty dse message");
        sendDseMessage(r7, null, r8, r9);
    L7:
        this.mDSESwitchOn = false;
    }

    private void processMixAudioExtraInfo(List<MixAudioExtraInfo> r17, IVodMessageHandler r18) {
        long r2 = this.mAudioMixLogCnt;
        this.mAudioMixLogCnt = 1 + r2;
        if (r2 >= 2) goto L8;
        Iterator<MixAudioExtraInfo> r3 = r17.iterator();
    L6:
        if (r3.hasNext() == false) goto L8;
        TLog.info("ancdata", "======================" + r3.next().toString());
    L8:
        long r4 = 0;
        if (this.mAudioIndInterval > 0) goto L11;
        return;
    L11:
        long r5 = System.currentTimeMillis();
        if (this.mLastCallBackPlayVolumeStamp != 0) goto L14;
        this.mLastCallBackPlayVolumeStamp = r5;
    L14:
        monitor-enter(this);
        Iterator<MixAudioExtraInfo> r6 = r17.iterator();     // Catch: Throwable -> L50
    L17:
        if (r6.hasNext() == false) goto L40;
        MixAudioExtraInfo r14 = r6.next();     // Catch: Throwable -> L50
        AnchorStreamStats r7 = this.mAnchorListStats.get(r14.uid);     // Catch: Throwable -> L50
        if (r7 != null) goto L21;
        r7 = new AnchorStreamStats(r14.uid);     // Catch: Throwable -> L50
        this.mAnchorListStats.put(r14.uid, r7);     // Catch: Throwable -> L50
    L21:
        Iterator<MixAudioExtraInfo> r19 = r6;
        if (r7.updateVolume(r14.volume, this.mAudioMoreThanThd, this.mAudioLessThanThd, r5) == false) goto L28;
        this.mAnchorVolumeInfo.put(r14.uid, Long.valueOf(r14.volume));     // Catch: Throwable -> L50
        Long r8 = this.mAnchorVolumeInfo.put(r14.uid, Long.valueOf(r14.volume));     // Catch: Throwable -> L50
        int r9 = r14.volume;     // Catch: Throwable -> L50
        if (r4 > r9) goto L28;
        r4 = r9;
    L28:
        if ((r5 - this.mLastCallBackPlayVolumeStamp) <= this.mAudioIndInterval) goto L39;
        this.mLastCallBackPlayVolumeStamp = r5;     // Catch: Throwable -> L50
        Iterator<Map.Entry<String, AnchorStreamStats>> r10 = this.mAnchorListStats.entrySet().iterator();     // Catch: Throwable -> L50
    L31:
        if (r10.hasNext() == false) goto L39;
        Map.Entry<String, AnchorStreamStats> r11 = r10.next();     // Catch: Throwable -> L50
        AnchorStreamStats r12 = r11.getValue();     // Catch: Throwable -> L50
        if (r12.isTimeout(r5, 5000) == true) goto L34;
        long r13 = r12.getCurrentVolume(r5);     // Catch: Throwable -> L50
        Long r15 = this.mAnchorVolumeInfo.put(r11.getKey(), Long.valueOf(r13));     // Catch: Throwable -> L50
        if (r4 > r13) goto L31;
        r4 = r13;
        goto L31
    L34:
        r10.remove();     // Catch: Throwable -> L50
    L39:
        r6 = r19;
        goto L17
    L40:
        monitor-exit(this);     // Catch: Throwable -> L50
        if (this.mAnchorVolumeInfo.isEmpty() == true) goto L68;
        if (r18 == null) goto L69;
        Message r16 = Message.obtain();
        r16.what = 64;
        r16.arg1 = (int) r4;
        ArrayList r20 = new ArrayList();
        Iterator<String> r21 = this.mAnchorVolumeInfo.keySet().iterator();
    L46:
        if (r21.hasNext() == false) goto L48;
        String r22 = r21.next();
        MixAudioExtraInfo r23 = new MixAudioExtraInfo();
        r23.uid = r22;
        r23.volume = this.mAnchorVolumeInfo.get(r22).intValue();
        r20.add(r23);
        goto L46
    L48:
        r16.obj = r20;
        this.mAnchorVolumeInfo.clear();
        r18.handleMessage(r16);
        return;
    L69:
        return;
    L68:
        return;
    L50:
        th = move-exception;
        throw th;
    }

    private void processSendStamp(ArrayList<AudioSendStamp> r6) {
        long r0 = this.mSendStampLogCnt;
        this.mSendStampLogCnt = 1 + r0;
        if (r0 >= 2) goto L8;
        Iterator<AudioSendStamp> r1 = r6.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        TLog.info("ancdata", "===========send" + r1.next().toString());
    L8:
        TransVodProxy r2 = this.mVodProxy.get();
        if (r6.isEmpty() == true) goto L14;
        if (r2 == null) goto L15;
        r2.notifyAudioStamp(r6);
        return;
    L15:
        return;
    }

    private void processVideoSEIInfo(String r2, byte[] r3, int r4, IVodMessageHandler r5, int r6) {
        if (r3 == null) goto L21;
        if (r5 == null) goto L24;
        Message r7 = Message.obtain();
        r7.what = 60;
        r7.obj = r3;
        r5.handleMessage(r7);
        if (r4 != 1) goto L15;
        ArrayList r8 = new ArrayList();
        ArrayList r9 = new ArrayList();
        SEIUtility.decodeSEIPayload(r2, r3, r8, r9);
        if (r8.isEmpty() == true) goto L13;
        if (this.mVideoExrtraInfoEnable == false) goto L13;
        Message r10 = Message.obtain();
        r10.what = 62;
        r10.obj = r8;
        r5.handleMessage(r10);
    L13:
        if (this.mLastMixVideoExtraInfo.equals(r9) == true) goto L15;
        Message r11 = Message.obtain();
        r11.what = 63;
        r11.obj = r9;
        r5.handleMessage(r11);
        this.mLastMixVideoExtraInfo.clear();
        this.mLastMixVideoExtraInfo.addAll(r9);
    L15:
        long r12 = this.mMixVideoExtraInfoCnt;
        this.mMixVideoExtraInfoCnt = 1 + r12;
        if ((r12 % 500) != 0) goto L23;
        Iterator<MixVideoExtraInfo> r13 = this.mLastMixVideoExtraInfo.iterator();
    L19:
        if (r13.hasNext() == false) goto L25;
        TLog.info(this, "==mixVideoExtraInfo: " + r13.next().toString());
        goto L19
    L25:
        return;
    L23:
        return;
    L24:
        return;
    }

    private void sendDseMessage(int r3, Object r4, IVodMessageHandler r5, int r6) {
        Message r7 = Message.obtain();
        if (r3 != 1) goto L5;
        r7.what = 64;
    L5:
        if (r4 != null) goto L10;
        if (r3 != 1) goto L8;
        ArrayList r8 = new ArrayList();
    L9:
        r7.obj = r8;
    L11:
        r5.handleMessage(r7);
        return;
    L8:
        r8 = new ArrayList();
        goto L9
    L10:
        r7.obj = r4;
        goto L11
    }

    public void init(TransVodProxy r2) {
        this.mVodProxy.set(r2);
    }

    public final void processAVExtraInfo(MediaSample r7, IVodMessageHandler r8, String r9) {
        AVframe r0 = r7.avFrame;
        if (r0 == null) goto L19;
        if (r9 == null) goto L19;
        if (r8 == null) goto L19;
        if (r7.isAudio == false) goto L16;
        byte[] r10 = r0.sei;
        int r1 = r0.seiType;
        int r2 = r0.playTaskID;
        if (r10 == null) goto L11;
        Message r3 = Message.obtain();
        r3.what = 61;
        r3.arg1 = r1;
        r3.obj = r10;
        r8.handleMessage(r3);
        processMixAudioExtraInfo(r7.mAudioExtraInfoList, r8);
        goto L19
    L11:
        if (this.mDSESwitchOn == false) goto L13;
        TLog.info(this, "[dse] send a empty dse message");
        sendDseMessage(r1, null, r8, r2);
    L13:
        this.mDSESwitchOn = false;
        return;
    L16:
        byte[] r4 = r0.sei;
        if (r4 == null) goto L19;
        processVideoSEIInfo(r9, r4, r0.seiType, r8, r0.playTaskID);
    L19:
        ArrayList<AudioSendStamp> r11 = r7.mSendStampsList;
        if (r11 != null) goto L22;
        return;
    L22:
        if (r11.isEmpty() == true) goto L26;
        processSendStamp(r7.mSendStampsList);
        return;
    }

    public void reset() {
        this.mLastCallBackPlayVolumeStamp = 0;
        this.mMixVideoExtraInfoCnt = 0;
        this.mAnchorListStats.clear();
        this.mAudioSendStampList.clear();
        this.mLastMixVideoExtraInfo.clear();
        this.mDSESwitchOn = false;
    }

    public void setAudioIndInterval(long r1) {
        this.mAudioIndInterval = r1;
    }

    public void setAudioLessThanThd(long r1) {
        this.mAudioLessThanThd = r1;
    }

    public void setAudioMoreThanThd(long r1) {
        this.mAudioMoreThanThd = r1;
    }

    public synchronized void setAudioVolumeIndication(int r3, int r4, int r5, int r6) {
        monitor-enter(this);
        setAudioIndInterval(r3);     // Catch: Throwable -> L7
        setAudioMoreThanThd(r4);     // Catch: Throwable -> L7
        setAudioLessThanThd(r5);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void setVideoExtrasInfoEnable(boolean r1) {
        monitor-enter(this);
        this.mVideoExrtraInfoEnable = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
