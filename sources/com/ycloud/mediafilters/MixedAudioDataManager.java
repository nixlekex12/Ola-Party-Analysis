package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.util.SparseArray;
import com.ycloud.datamanager.c;
import com.ycloud.mediarecord.audio.AudioRecordWrapper;
import com.ycloud.mediarecord.utils.MediaUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class MixedAudioDataManager {
    private static final byte[] SYNC_FLAG = null;
    private static MixedAudioDataManager mInstance;
    private int mAudioIndexToDelete;
    private MediaFormat mAudioMediaFormat;
    private int mAudioSegmentIndexToDelete;
    private LinkedList<AudioSegment> mAudioSegmentList;
    private int mCurReadSegIndex;
    private int mCurReadSegIndexForExport;
    private AudioSegment mCurReadSegment;
    private AudioSegment mCurReadSegmentForExport;
    private int mCurWriteSegIndex;
    private AudioSegment mCurWriteSegment;
    private long mDuration;
    private long mEndPTS;
    private AtomicBoolean mInited;
    private AudioSegment mLastWriteSegment;
    private int mReadIndex;
    private int mReadindexForExport;
    private long mStartPTS;
    private long mTimePointToDelete;
    private AudioSegment mToDeleteSegment;
    private int mTotalFrameCnt;
    private int mTotalSegmentCnt;
    private int mWriteIndex;

    /* JADX INFO: renamed from: com.ycloud.mediafilters.MixedAudioDataManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class AudioSegment {
        SparseArray<c> mAudioDataMap;
        int mEndIndex;
        long mEndPts;
        int mReadIndex;
        int mSegmentIndex;
        int mStartIndex;
        long mStartPts;
        final /* synthetic */ MixedAudioDataManager this$0;

        private AudioSegment(MixedAudioDataManager r1) {
            this.this$0 = r1;
        }

        /* synthetic */ AudioSegment(MixedAudioDataManager r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    static {
        SYNC_FLAG = new byte[1];
    }

    private MixedAudioDataManager() {
        this.mTimePointToDelete = -1;
        this.mAudioIndexToDelete = -1;
        this.mAudioSegmentIndexToDelete = -1;
        this.mInited = new AtomicBoolean(false);
        this.mAudioMediaFormat = null;
        this.mAudioSegmentList = null;
        this.mAudioSegmentList = new LinkedList();
    }

    private void adjustPts(AudioSegment r10) {
        long r0 = r10.mEndPts - r10.mStartPts;
        int r11 = r10.mSegmentIndex;
        Iterator<AudioSegment> r2 = this.mAudioSegmentList.iterator();
    L4:
        if (r2.hasNext() == false) goto L13;
        AudioSegment r3 = r2.next();
        if (r3.mSegmentIndex <= r11) goto L4;
        int r4 = r3.mStartIndex;
        int r5 = r3.mEndIndex;
    L8:
        if (r4 > r5) goto L4;
        c r6 = r3.mAudioDataMap.get(r4);
        if (r6 == null) goto L12;
        r6.e -= r0;
    L12:
        r4 = r4 + 1;
        goto L8
    }

    private void deleteToEndInSeg(AudioSegment r5, int r6) {
        int r0 = r5.mEndIndex;
        int r1 = r5.mSegmentIndex;
    L3:
        if (r0 < 0) goto L6;
        if (r0 < r6) goto L6;
        r5.mAudioDataMap.removeAt(r0);
        r0 = r0 - 1;
    L6:
        r5.mEndIndex = r0;
        if (r0 < 0) goto L9;
        r5.mEndPts = r5.mAudioDataMap.get(r0).e;
    L10:
        long r2 = calculateTotalDuration();
        this.mDuration = r2;
        this.mAudioMediaFormat.setLong("durationUs", r2);
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "doDeleteInSegment segIndex " + r1 + " new seg.mEndIndex " + r5.mEndIndex + " endPts " + r5.mEndPts);
        return;
    L9:
        removeSegmentByIndex(r1);
        goto L10
    }

    private int findAudioPacketByPts(AudioSegment r7, long r8) {
        if (r7 != null) goto L4;
        return -1;
    L4:
        if (r7.mAudioDataMap == null) goto L33;
        int r0 = 0;
        int r1 = r7.mEndIndex;
    L7:
        if (r0 > r1) goto L18;
        int r2 = ((r1 - r0) / 2) + r0;
        long r3 = r7.mAudioDataMap.get(r2).e;
        if (r3 == r8) goto L10;
        if (r3 > r8) goto L13;
        if (r3 >= r8) goto L7;
        r0 = r2 + 1;
        goto L7
    L13:
        r1 = r2 - 1;
        goto L7
    L10:
        return r2;
    L18:
        if (Math.abs(r7.mAudioDataMap.get(r0).e - r8) > Math.abs(r7.mAudioDataMap.get(r1).e - r8)) goto L20;
        return r0;
    L20:
        return r1;
    L33:
        return -1;
    }

    private AudioSegment findAudioSegmentByPts(long r6) {
        Iterator<AudioSegment> r0 = this.mAudioSegmentList.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        AudioSegment r1 = r0.next();
        if (r6 < r1.mStartPts) goto L4;
        if (r6 > r1.mEndPts) goto L4;
        return r1;
    L10:
        return null;
    }

    public static MixedAudioDataManager instance() {
        if (mInstance != null) goto L15;
        byte[] r0 = SYNC_FLAG;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new MixedAudioDataManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    private c readByIndex(int r9) {
        if (this.mCurReadSegment != null) goto L10;
        Iterator<AudioSegment> r0 = this.mAudioSegmentList.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        AudioSegment r1 = r0.next();
        if (r1.mSegmentIndex != this.mCurReadSegIndex) goto L6;
        this.mCurReadSegment = r1;
    L10:
        AudioSegment r2 = this.mCurReadSegment;
        if (r2 != null) goto L14;
        return null;
    L14:
        if (r9 >= 0) goto L16;
    L32:
        StringBuilder r3 = new StringBuilder();
        r3.append(" end of Audio segment [");
        r3.append(this.mCurReadSegIndex);
        r3.append("] index ");
        r3.append(r9);
        r3.append(" start index ");
        r3.append(0);
        r3.append(" end index ");
        int r10 = this.mCurReadSegment.mEndIndex;
    L28:
        r3.append(r10);
        com.ycloud.toolbox.log.c.v("MixedAudioDataManager", r3.toString());
        return null;
    L16:
        if (r9 > r2.mEndIndex) goto L32;
        SparseArray<c> r4 = r2.mAudioDataMap;
        if (r4 == null) goto L32;
        int r5 = this.mAudioSegmentIndexToDelete;
        if (r5 == (-1)) goto L31;
        int r7 = this.mAudioIndexToDelete;
        if (r7 == (-1)) goto L31;
        if (this.mCurReadSegIndex != r5) goto L31;
        if (r9 < r7) goto L31;
        r3 = new StringBuilder();
        r3.append(" end of Audio segment [");
        r3.append(this.mCurReadSegIndex);
        r3.append("] index ");
        r3.append(r9);
        r3.append(" mAudioSegmentIndexToDelete ");
        r3.append(this.mAudioSegmentIndexToDelete);
        r3.append(" mAudioIndexToDelete ");
        r10 = this.mAudioIndexToDelete;
    L31:
        return r4.get(r9);
    }

    private c readByIndexForExport(int r5) {
        if (this.mCurReadSegmentForExport != null) goto L10;
        Iterator<AudioSegment> r0 = this.mAudioSegmentList.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        AudioSegment r1 = r0.next();
        if (r1.mSegmentIndex != this.mCurReadSegIndexForExport) goto L6;
        this.mCurReadSegmentForExport = r1;
    L10:
        AudioSegment r2 = this.mCurReadSegmentForExport;
        if (r2 != null) goto L13;
        return null;
    L13:
        if (r5 >= 0) goto L15;
    L21:
        com.ycloud.toolbox.log.c.v("MixedAudioDataManager", " end of Audio segment [" + this.mCurReadSegIndexForExport + "] index " + r5 + " start index 0 end index " + this.mCurReadSegmentForExport.mEndIndex);
        return null;
    L15:
        if (r5 > r2.mEndIndex) goto L21;
        SparseArray<c> r3 = r2.mAudioDataMap;
        if (r3 == null) goto L21;
        return r3.get(r5);
    }

    public boolean advance() {
        if (this.mInited.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "Should init first !");
        return false;
    L6:
        int r0 = this.mReadIndex + 1;
        this.mReadIndex = r0;
        if (r0 <= this.mCurReadSegment.mEndIndex) goto L23;
        AudioSegment r1 = null;
    L9:
        int r4 = this.mCurReadSegIndex;
        if (r4 >= this.mTotalSegmentCnt) goto L19;
        this.mCurReadSegIndex = r4 + 1;
        Iterator<AudioSegment> r5 = this.mAudioSegmentList.iterator();
    L13:
        if (r5.hasNext() == false) goto L17;
        AudioSegment r6 = r5.next();
        if (r6.mSegmentIndex != this.mCurReadSegIndex) goto L13;
        r1 = r6;
    L17:
        if (r1 == null) goto L9;
    L19:
        if (r1 != null) goto L22;
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "end of Audio,mCurReadSegIndex " + this.mCurReadSegIndex + " mReadIndex " + this.mReadIndex);
        return false;
    L22:
        this.mCurReadSegment = r1;
        this.mReadIndex = 0;
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "new Read segment index " + this.mCurReadSegIndex + " mReadIndex " + this.mReadIndex);
    L23:
        return true;
    }

    public boolean advanceForExport() {
        int r0 = this.mReadindexForExport + 1;
        this.mReadindexForExport = r0;
        if (r0 <= this.mCurReadSegmentForExport.mEndIndex) goto L19;
        AudioSegment r1 = null;
    L5:
        int r2 = this.mCurReadSegIndexForExport;
        if (r2 >= this.mTotalSegmentCnt) goto L15;
        this.mCurReadSegIndexForExport = r2 + 1;
        Iterator<AudioSegment> r3 = this.mAudioSegmentList.iterator();
    L9:
        if (r3.hasNext() == false) goto L13;
        AudioSegment r4 = r3.next();
        if (r4.mSegmentIndex != this.mCurReadSegIndexForExport) goto L9;
        r1 = r4;
    L13:
        if (r1 == null) goto L5;
    L15:
        if (r1 != null) goto L18;
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "end of Audio,mCurReadSegIndexForExport " + this.mCurReadSegIndexForExport + " mReadIndexForExport " + this.mReadindexForExport);
        return false;
    L18:
        this.mCurReadSegmentForExport = r1;
        this.mReadindexForExport = 0;
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "new Read segment index " + this.mCurReadSegIndexForExport + " mReadIndexForExport " + this.mReadindexForExport);
    L19:
        return true;
    }

    public long calculateTotalDuration() {
        AudioSegment r0 = this.mAudioSegmentList.peekFirst();
        AudioSegment r1 = this.mAudioSegmentList.peekLast();
        if (r0 == null) goto L6;
        if (r1 == null) goto L6;
        return r1.mEndPts - r0.mStartPts;
    L6:
        return 0;
    }

    public void doDeleteInLastSegment() {
        if (this.mTimePointToDelete != (-1)) goto L5;
    L12:
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "Should init first !");
        return;
    L5:
        if (this.mInited.get() == false) goto L12;
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "doDeleteInSegment segIndex " + this.mAudioSegmentIndexToDelete + " videoIndex " + this.mAudioIndexToDelete);
        AudioSegment r0 = this.mToDeleteSegment;
        if (r0 == null) goto L10;
        deleteToEndInSeg(r0, this.mAudioIndexToDelete);
    L10:
        this.mTimePointToDelete = -1;
        this.mAudioSegmentIndexToDelete = -1;
        this.mAudioIndexToDelete = -1;
        this.mToDeleteSegment = null;
    }

    @TargetApi(18)
    public int exportAudioToMp4(String r15) {
        if (this.mAudioSegmentList.size() > 0) goto L7;
        String r16 = "No Audio Data in Memory !";
    L5:
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", r16);
        return -1;
    L7:
        if (r15 != null) goto L51;
        r16 = "path == null !";
        goto L5
    L51:
        long r4 = System.currentTimeMillis();     // Catch: IOException -> L41
        MediaMuxer r6 = new MediaMuxer(r15, 0);     // Catch: IOException -> L41
        MediaFormat r17 = this.mAudioMediaFormat;     // Catch: IOException -> L41
        if (r17 != null) goto L14;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "audioFormat == null ! ");     // Catch: IOException -> L41
        return -1;
    L14:
        int r18 = r6.addTrack(r17);     // Catch: IOException -> L41
        MediaCodec.BufferInfo r7 = new MediaCodec.BufferInfo();     // Catch: IOException -> L41
        r6.start();     // Catch: IllegalStateException -> L17 IOException -> L41
    L19:
        seekToForExport(0, 0);     // Catch: IOException -> L41
        int r8 = 0;
    L52:
        c r9 = readSampleDataForExport();     // Catch: IOException -> L39
        if (r9 == null) goto L47;
        r9.a.rewind();     // Catch: IOException -> L39
        ByteBuffer r10 = ByteBuffer.allocate(r9.c);     // Catch: IOException -> L39
        r10.clear();     // Catch: IOException -> L39
        r10.put(r9.a.array(), r9.b, r9.c);     // Catch: IOException -> L39
        r10.rewind();     // Catch: IOException -> L39
        r9.a.rewind();     // Catch: IOException -> L39
        r7.flags = r9.d;     // Catch: IOException -> L39
        r7.offset = r9.b;     // Catch: IOException -> L39
        r7.presentationTimeUs = r9.e;     // Catch: IOException -> L39
        r7.size = r9.c;     // Catch: IOException -> L39
        r6.writeSampleData(r18, r10, r7);     // Catch: IllegalArgumentException -> L26 IllegalStateException -> L29 IOException -> L39
    L31:
        advanceForExport();     // Catch: IOException -> L39
        r8 = r8 + 1;
        goto L52
    L26:
        e = move-exception;
        String r11 = "IllegalArgumentException " + e.toString() + " " + e.getMessage();     // Catch: IOException -> L39
    L28:
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", r11);     // Catch: IOException -> L39
    L29:
        e = move-exception;
        r11 = "IllegalStateException " + e.toString() + " " + e.getMessage();     // Catch: IOException -> L39
        goto L28
    L47:
        r6.stop();     // Catch: IllegalStateException -> L35 IOException -> L39
        r6.release();     // Catch: IllegalStateException -> L35 IOException -> L39
    L37:
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "exportAudioToMp4 cost " + (System.currentTimeMillis() - r4));     // Catch: IOException -> L39
    L44:
        if (r8 <= 0) goto L46;
        return 0;
    L46:
        return -1;
    L35:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "muxer.stop exception :" + e.getMessage());     // Catch: IOException -> L39
    L39:
        e = e;
    L43:
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "IOException : " + e.getMessage());
        goto L44
    L17:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "muxer.start exception : " + e.getMessage());     // Catch: IOException -> L41
    L41:
        e = e;
        r8 = 0;
        goto L43
    }

    public MediaFormat getAudioMediaFormat() {
        return this.mAudioMediaFormat;
    }

    public long getCachedDuration() {
        return -1;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public int getMarkDeleteSegIndex() {
        return this.mAudioSegmentIndexToDelete;
    }

    public long getPtsBySegIndex(int r6, boolean r7) {
        if (this.mInited.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "Should init first !");
        return -1;
    L6:
        Iterator<AudioSegment> r0 = this.mAudioSegmentList.iterator();
    L8:
        if (r0.hasNext() == false) goto L15;
        AudioSegment r3 = r0.next();
        if (r3.mSegmentIndex != r6) goto L8;
        if (r7 == false) goto L14;
        return r3.mStartPts;
    L14:
        return r3.mEndPts;
    L15:
        return -1;
    }

    public int getSampleFlags() {
        c r0 = readByIndex(this.mReadIndex);
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.d;
    }

    public int getSampleFlagsForExport() {
        c r0 = readByIndexForExport(this.mReadindexForExport);
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.d;
    }

    public long getSampleTime() {
        if (this.mInited.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "Should init first !");
        return 0;
    L6:
        int r0 = this.mReadIndex;
        if (r0 == 0) goto L9;
    L11:
        c r1 = readByIndex(r0);
        if (r1 != null) goto L16;
        return -1;
    L16:
        return r1.e;
    L9:
        if (this.mCurReadSegIndex != 0) goto L11;
        return 0;
    }

    public long getSampleTimeForExport() {
        if (this.mInited.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "Should init first !");
        return 0;
    L6:
        int r0 = this.mReadindexForExport;
        if (r0 == 0) goto L9;
    L11:
        c r1 = readByIndexForExport(r0);
        if (r1 != null) goto L16;
        return -1;
    L16:
        return r1.e;
    L9:
        if (this.mCurReadSegIndexForExport != 0) goto L11;
        return 0;
    }

    public long getTimePointToDelete() {
        return this.mTimePointToDelete;
    }

    public void markTimePointToDelete(int r6, long r7) {
        if (this.mInited.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "Should init first !");
        return;
    L6:
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "markTimePointToDelete segIndex " + r6 + " timeMs " + r7);
        Iterator<AudioSegment> r0 = this.mAudioSegmentList.iterator();
    L8:
        if (r0.hasNext() == false) goto L20;
        AudioSegment r2 = r0.next();
        if (r2.mSegmentIndex != r6) goto L8;
        long r8 = (r7 * 1000) + r2.mStartPts;
        if (r8 > r2.mEndPts) goto L14;
        this.mTimePointToDelete = r8;
        this.mAudioSegmentIndexToDelete = r6;
        this.mAudioIndexToDelete = findAudioPacketByPts(r2, r8);
        this.mToDeleteSegment = r2;
        StringBuilder r9 = new StringBuilder();
        r9.append("markTimePointToDelete ");
        r9.append(this.mTimePointToDelete);
        r9.append(" mAudioIndexToDelete ");
        r9.append(this.mAudioIndexToDelete);
    L15:
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", r9.toString());
        return;
    L14:
        r9 = new StringBuilder();
        r9.append("markTimePointToDelete error ");
        r9.append(r8);
        r9.append("[");
        r9.append(r2.mStartPts);
        r9.append(",");
        r9.append(r2.mEndPts);
        r9.append("]");
        goto L15
    }

    public c readSampleData() {
        if (this.mInited.get() == true) goto L7;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "Should init first !");
        return null;
    L7:
        return readByIndex(this.mReadIndex);
    }

    public c readSampleDataForExport() {
        return readByIndexForExport(this.mReadindexForExport);
    }

    @TargetApi(16)
    public void removeSegmentByIndex(int r12) {
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "removeSegmentByIndex segIndex " + r12);
        if (r12 >= 0) goto L6;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "removeSegmentByIndex segIndex " + r12 + " error !");
        return;
    L6:
        Iterator<AudioSegment> r0 = this.mAudioSegmentList.iterator();
        AudioSegment r1 = null;
        AudioSegment r3 = null;
    L8:
        if (r0.hasNext() == false) goto L17;
        AudioSegment r4 = r0.next();
        int r5 = r12 - 1;
        if (r5 < 0) goto L15;
        if (r5 != r4.mSegmentIndex) goto L15;
        r3 = r4;
    L15:
        if (r12 != r4.mSegmentIndex) goto L8;
        r1 = r4;
    L17:
        if (r1 == null) goto L31;
        MediaFormat r2 = this.mAudioMediaFormat;
        if (r2 != null) goto L21;
    L23:
        adjustPts(r1);
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", " removeSegmentByIndex " + r12 + " OK.");
        if (r1 != this.mLastWriteSegment) goto L30;
        this.mLastWriteSegment = r3;
        if (r3 == null) goto L28;
        this.mCurWriteSegIndex = r3.mSegmentIndex + 1;
        String r13 = " new mLastWriteSegment index " + this.mLastWriteSegment.mSegmentIndex + " new writeSegIndex " + this.mCurWriteSegIndex;
    L29:
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", r13);
        goto L30
    L28:
        r13 = " new mLastWriteSegment index  -1. ";
    L30:
        this.mAudioSegmentList.remove(r1);
        return;
    L21:
        if (r2.containsKey("durationUs") == false) goto L23;
        this.mAudioMediaFormat.setLong("durationUs", this.mAudioMediaFormat.getLong("durationUs") - (r1.mEndPts - r1.mStartPts));
        goto L23
    L31:
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "removeSegmentByIndex not found segment for segIndex " + r12);
    }

    public void reset() {
        this.mStartPTS = 0;
        this.mEndPTS = 0;
        this.mCurWriteSegIndex = 0;
        this.mCurReadSegIndex = 0;
        this.mWriteIndex = 0;
        this.mReadIndex = 0;
        this.mTotalFrameCnt = 0;
        this.mCurWriteSegment = null;
        this.mLastWriteSegment = null;
        this.mCurReadSegment = null;
        this.mAudioMediaFormat = null;
        this.mAudioSegmentList.clear();
        this.mInited.set(false);
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "reset.");
    }

    public void resetMarkTimePoint() {
        this.mTimePointToDelete = -1;
        this.mAudioSegmentIndexToDelete = -1;
        this.mAudioIndexToDelete = -1;
        this.mToDeleteSegment = null;
    }

    public void seekTo(int r7) {
        int r0 = 0;
        if (r7 >= 0) goto L5;
        this.mReadIndex = 0;
    L8:
        AudioSegment r1 = null;
        Iterator<AudioSegment> r2 = this.mAudioSegmentList.iterator();
    L10:
        if (r2.hasNext() == false) goto L14;
        AudioSegment r3 = r2.next();
        r0 = r0 + ((r3.mEndIndex - r3.mStartIndex) + 1);
        if (r0 <= r7) goto L10;
        r1 = r3;
    L14:
        if (r1 != null) goto L16;
        return;
    L16:
        this.mCurReadSegment = r1;
        this.mCurReadSegIndex = r1.mSegmentIndex;
        this.mReadIndex = (r1.mEndIndex - (r0 - r7)) + 1;
        return;
    L5:
        int r4 = this.mTotalFrameCnt;
        if (r7 <= r4) goto L8;
        r7 = r4;
        goto L8
    }

    public void seekTo(long r6, int r8) {
        if (this.mInited.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "Should init first !");
        return;
    L6:
        long r2 = this.mStartPTS;
        if (r6 < r2) goto L13;
        r2 = this.mEndPTS;
        if (r6 > r2) goto L13;
        r2 = r6;
    L13:
        AudioSegment r0 = findAudioSegmentByPts(r2);
        if (r0 == null) goto L16;
        this.mCurReadSegment = r0;
        this.mCurReadSegIndex = r0.mSegmentIndex;
        this.mReadIndex = findAudioPacketByPts(r0, r2);
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", " seekto " + r6 + "segment index " + this.mCurReadSegIndex + " mReadIndex " + this.mReadIndex + " mStartPTS " + this.mStartPTS + " mEndPTS " + this.mEndPTS + " mode " + r8);
        return;
    L16:
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "seekTo " + r2 + " error! ");
    }

    public void seekToForExport(long r6, int r8) {
        long r0 = this.mStartPTS;
        if (r6 < r0) goto L9;
        r0 = this.mEndPTS;
        if (r6 > r0) goto L9;
        r0 = r6;
    L9:
        AudioSegment r2 = findAudioSegmentByPts(r0);
        if (r2 == null) goto L12;
        this.mCurReadSegmentForExport = r2;
        this.mCurReadSegIndexForExport = r2.mSegmentIndex;
        this.mReadindexForExport = findAudioPacketByPts(r2, r0);
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", " seekToForExport " + r6 + "segment index for Export " + this.mCurReadSegIndexForExport + " mReadIndexForExport " + this.mReadindexForExport + " mStartPTS " + this.mStartPTS + " mEndPTS " + this.mEndPTS + " mode " + r8);
        return;
    L12:
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "seekTo " + r0 + " error! ");
    }

    public void startRecord() {
        AudioSegment r0 = new AudioSegment(this, null);
        r0.mAudioDataMap = new SparseArray();
        r0.mStartIndex = 0;
        r0.mEndIndex = 0;
        r0.mReadIndex = 0;
        r0.mStartPts = -1;
        r0.mEndPts = -1;
        r0.mSegmentIndex = this.mCurWriteSegIndex;
        this.mCurWriteSegment = r0;
        this.mWriteIndex = 0;
        this.mInited.set(true);
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "Audio segment [" + this.mCurWriteSegIndex + "] record start.");
    }

    @TargetApi(16)
    public void stopRecord() {
        AudioSegment r0 = this.mCurWriteSegment;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.mWriteIndex != 0) goto L9;
        this.mCurWriteSegment = null;
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "Audio segment [" + this.mCurWriteSegIndex + "] record stop with no frame write, drop it.");
        return;
    L9:
        SparseArray<c> r1 = r0.mAudioDataMap;
        c r2 = r1.get(r0.mStartIndex);
        if (r2 == null) goto L12;
        this.mCurWriteSegment.mStartPts = r2.e;
    L12:
        AudioSegment r3 = this.mCurWriteSegment;
        int r5 = this.mWriteIndex - 1;
        r3.mEndIndex = r5;
        c r4 = r1.get(r5);
        if (r4 == null) goto L15;
        this.mCurWriteSegment.mEndPts = r4.e;
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "mCurWriteSegment [" + this.mCurWriteSegIndex + "] end  pts " + r4.e);
    L15:
        this.mAudioSegmentList.add(this.mCurWriteSegment);
        if (this.mAudioMediaFormat == null) goto L18;
        long r6 = calculateTotalDuration();
        this.mDuration = r6;
        this.mAudioMediaFormat.setLong("durationUs", r6);
        StringBuilder r7 = new StringBuilder();
        r7.append("Audio segment [");
        r7.append(this.mCurWriteSegIndex);
        r7.append("] end index ");
        r7.append(this.mCurWriteSegment.mEndIndex);
        r7.append(" duration ");
        AudioSegment r8 = this.mCurWriteSegment;
        r7.append(r8.mEndPts - r8.mStartPts);
        r7.append(" Total duration ");
        r7.append(this.mDuration);
        r7.append(" frame count ");
        r7.append(this.mTotalFrameCnt);
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", r7.toString());
    L18:
        this.mLastWriteSegment = this.mCurWriteSegment;
        int r9 = this.mCurWriteSegIndex + 1;
        this.mCurWriteSegIndex = r9;
        this.mCurWriteSegment = null;
        this.mTotalSegmentCnt = r9;
    }

    public int write(c r12) {
        if (this.mInited.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "Should init first !");
        return -1;
    L6:
        AudioSegment r0 = this.mCurWriteSegment;
        if (r0 != null) goto L10;
        return -1;
    L10:
        if (r12.c <= 0) goto L29;
        AudioSegment r1 = this.mLastWriteSegment;
        if (r1 == null) goto L16;
        long r5 = r1.mEndPts;
        if (r5 == (-1)) goto L16;
        r12.e += r5 + ((long) AudioRecordWrapper.US_PER_FRAME);
    L16:
        SparseArray<c> r2 = r0.mAudioDataMap;
        if (r2 == null) goto L20;
        r2.put(this.mWriteIndex, r12);
        this.mTotalFrameCnt++;
    L20:
        if (this.mStartPTS != 0) goto L22;
        this.mStartPTS = r12.e;
    L22:
        long r3 = r12.e;
        this.mEndPTS = r3;
        AudioSegment r6 = this.mCurWriteSegment;
        if (r6.mStartPts != (-1)) goto L25;
        r6.mStartPts = r3;
        com.ycloud.toolbox.log.c.l("MixedAudioDataManager", "mCurWriteSegment.mStartPts " + r12.e);
    L25:
        AudioSegment r4 = this.mCurWriteSegment;
        r4.mEndPts = r12.e;
        int r13 = this.mWriteIndex;
        r4.mEndIndex = r13;
        this.mWriteIndex = r13 + 1;
        this.mDuration = this.mEndPTS - this.mStartPTS;
        AudioSegment r14 = this.mAudioSegmentList.peekFirst();
        if (r14 == null) goto L29;
        this.mDuration = this.mEndPTS - r14.mStartPts;
    L29:
        return this.mWriteIndex - 1;
    }

    @TargetApi(16)
    public void writeMediaFormat(MediaFormat r3) {
        if (r3 != null) goto L6;
        com.ycloud.toolbox.log.c.e("MixedAudioDataManager", "writeMediaFormat error ! format == null");
        return;
    L6:
        if (this.mAudioMediaFormat != null) goto L9;
        this.mAudioMediaFormat = MediaUtils.createAacFormat(r3.getInteger("sample-rate"), r3.getInteger("channel-count"));
        return;
    }
}
