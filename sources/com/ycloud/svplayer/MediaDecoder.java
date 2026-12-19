package com.ycloud.svplayer;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.ycloud.api.config.h;
import com.ycloud.common.d;
import com.ycloud.toolbox.log.c;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public abstract class MediaDecoder {
    protected static final String TAG = "MediaDecoder";
    private MediaCodec.BufferInfo mBufferInfo;
    protected ICodec mCodec;
    CodecBufferCompatWrapper mCodecBufferCompatWrapper;
    protected FrameInfo mCurrentFrameInfo;
    private long mDecodingPTS;
    private boolean mEnableRotate;
    protected MediaExtractor mExtractor;
    private FrameInfoPool mFrameInfoPool;
    private boolean mInputEos;
    protected long mLastExtractorSampleTime;
    private boolean mOutputEos;
    private boolean mRepresentationChanged;
    private boolean mRepresentationChanging;
    private int mTrackIndex;
    private LinkedHashMap<Long, Integer> mVideoChangedStamp;

    public static final enum CodecType extends Enum<CodecType> {
        private static final /* synthetic */ CodecType[] $VALUES = null;
        public static final CodecType AUDIO = null;
        public static final CodecType VIDEO = null;

        static {
            CodecType r0 = new CodecType("VIDEO", 0);
            VIDEO = r0;
            CodecType r1 = new CodecType("AUDIO", 1);
            AUDIO = r1;
            $VALUES = new CodecType[]{r0, r1};
        }

        private CodecType(String r1, int r2) {
            super(r1, r2);
        }

        public static CodecType valueOf(String r1) {
            return (CodecType) Enum.valueOf(CodecType.class, r1);
        }

        public static CodecType[] values() {
            return (CodecType[]) $VALUES.clone();
        }
    }

    private class FrameInfoPool {
        private ConcurrentLinkedQueue<FrameInfo> mEmptyFrameInfos;
        final /* synthetic */ MediaDecoder this$0;

        FrameInfoPool(MediaDecoder r1) {
            this.this$0 = r1;
            this.mEmptyFrameInfos = new ConcurrentLinkedQueue();
        }

        public void freeByteBuffer(FrameInfo r2) {
            if (r2 == null) goto L5;
            r2.clear();
            this.mEmptyFrameInfos.offer(r2);
            return;
        }

        public FrameInfo newFrameInfo() {
            if (this.mEmptyFrameInfos.isEmpty() == true) goto L7;
            return this.mEmptyFrameInfos.poll();
        L7:
            return new FrameInfo();
        }
    }

    static {
    }

    public MediaDecoder(MediaExtractor r4, int r5, CodecType r6) throws IllegalStateException, IOException {
        this.mVideoChangedStamp = new LinkedHashMap();
        String r0 = TAG;
        c.l(r0, "MediaDecoder construct begin:trackIndex=" + r5 + ",codecType=" + r6);
        if (r4 == null) goto L17;
        if (r5 == (-1)) goto L17;
        this.mExtractor = r4;
        this.mTrackIndex = r5;
        d.d().e();
        if (h.L == false) goto L13;
        MediaExtractor r7 = this.mExtractor;
        if ((r7 instanceof MediaExtractorCompositor) == false) goto L13;
        if ((this instanceof VideoDecoderWithEGL) == false) goto L13;
        initCodecCompositor((MediaExtractorCompositor) r7, r6);
    L14:
        this.mDecodingPTS = Long.MIN_VALUE;
        this.mFrameInfoPool = new FrameInfoPool(this);
        this.mLastExtractorSampleTime = -2;
        c.l(r0, "MediaDecoder construct end");
        return;
    L13:
        this.mCodec = DecoderFactory.createDecoderByType(getFormat().getString("mime"), r6);
    L17:
        throw new IllegalArgumentException("no track specified");
    }

    protected void awaitNewImage() {
    }

    protected void configureCodec(ICodec r3, MediaFormat r4) {
        r3.configure(r4, null, null, 0);
    }

    public final FrameInfo decodeFrame(boolean r5, boolean r6) {
        int r0 = 0;
    L4:
        if (this.mOutputEos == true) goto L17;
        FrameInfo r1 = dequeueDecodedFrame();
    L7:
        if (queueSampleToCodec(r5) == true) goto L7;
        if (r1 != null) goto L10;
        r0 = r0 + 1;
        if (r6 == false) goto L16;
        if (r0 <= 100) goto L4;
    L16:
        return null;
    L10:
        this.mCurrentFrameInfo = r1;
        return r1;
    L17:
        c.l(TAG, "EOS NULL");
        return null;
    }

    public final FrameInfo dequeueDecodedFrame() {
        if (this.mOutputEos == false) goto L5;
        return null;
    L5:
        int r0 = this.mCodec.dequeueOutputBuffer(this.mBufferInfo, 0);
        if (r0 >= 0) goto L8;
    L10:
        boolean r4 = false;
    L11:
        this.mOutputEos = r4;
        if (r4 == false) goto L17;
        if (this.mRepresentationChanging == false) goto L17;
        reinitCodec();
        this.mOutputEos = false;
        this.mRepresentationChanging = false;
        this.mRepresentationChanged = true;
    L54:
        if (this.mOutputEos == false) goto L56;
        this.mVideoChangedStamp.clear();
    L56:
        return null;
    L17:
        if (r0 < 0) goto L42;
        ByteBuffer r1 = this.mCodecBufferCompatWrapper.getOutputBuffer(r0);
        if (r1 == null) goto L23;
        MediaCodec.BufferInfo r5 = this.mBufferInfo;
        if (r5.size == 0) goto L23;
        r1.position(r5.offset);
        MediaCodec.BufferInfo r6 = this.mBufferInfo;
        r1.limit(r6.offset + r6.size);
    L23:
        FrameInfo r7 = this.mFrameInfoPool.newFrameInfo();
        r7.bufferIndex = r0;
        r7.data = r1;
        long r2 = this.mDecodingPTS;
        long r8 = this.mBufferInfo.presentationTimeUs;
        if (r2 == r8) goto L26;
        r7.presentationTimeUs = r8;
    L27:
        r7.unityPtsUs = r8;
        boolean r3 = this.mOutputEos;
        r7.endOfStream = r3;
        r7.drawWithTwoSurface = false;
        r7.needDrawImage = false;
        if (this.mRepresentationChanged == false) goto L30;
        this.mRepresentationChanged = false;
        r7.representationChanged = true;
    L30:
        if (r3 == false) goto L32;
        c.l(TAG, "EOS output");
    L33:
        int r9 = getVideoChangedStampIndex(this.mDecodingPTS);
        if (r9 == (-1)) goto L37;
        onVideoChanged(this.mDecodingPTS, 0, ((Integer) this.mVideoChangedStamp.values().toArray()[r9]).intValue());
        LinkedHashMap<Long, Integer> r10 = this.mVideoChangedStamp;
        r10.remove(r10.keySet().toArray()[r9]);
    L37:
        if (this.mOutputEos == false) goto L39;
        this.mVideoChangedStamp.clear();
    L39:
        awaitNewImage();
        return r7;
    L32:
        this.mDecodingPTS = r7.presentationTimeUs;
        goto L33
    L26:
        r7.presentationTimeUs = 2000 + r8;
        goto L27
    L42:
        if (r0 != (-3)) goto L51;
        this.mCodecBufferCompatWrapper = new CodecBufferCompatWrapper(this.mCodec);
        c.l(TAG, "output buffers have changed. mDecodingPTS " + this.mDecodingPTS);
        int r11 = getVideoChangedStampIndex(this.mDecodingPTS);
        if (r11 == (-1)) goto L46;
    L48:
        if (r11 == (-1)) goto L54;
        onVideoChanged(this.mDecodingPTS, 0, ((Integer) this.mVideoChangedStamp.values().toArray()[r11]).intValue());
        LinkedHashMap<Long, Integer> r12 = this.mVideoChangedStamp;
        r12.remove(r12.keySet().toArray()[r11]);
        goto L54
    L46:
        if (this.mVideoChangedStamp.isEmpty() == true) goto L48;
        r11 = 0;
        goto L48
    L51:
        if (r0 != (-2)) goto L54;
        MediaFormat r13 = this.mCodec.getOutputFormat();
        this.mCodecBufferCompatWrapper = new CodecBufferCompatWrapper(this.mCodec);
        c.l(TAG, "output format has changed to " + r13);
        onOutputFormatChanged(r13);
        goto L54
    L8:
        if ((this.mBufferInfo.flags & 4) == 0) goto L10;
        r4 = true;
        goto L11
    }

    public void dismissFrame() {
        FrameInfo r0 = this.mCurrentFrameInfo;
        if (r0 == null) goto L6;
        dismissFrame(r0);
        return;
    }

    public void dismissFrame(FrameInfo r1) {
        releaseFrame(r1);
    }

    protected final ICodec getCodec() {
        return this.mCodec;
    }

    public long getCurrentDecodingPTS() {
        return this.mDecodingPTS;
    }

    protected final MediaFormat getFormat() {
        return this.mExtractor.getTrackFormat(this.mTrackIndex);
    }

    int getVideoChangedStampIndex(long r7) {
        LinkedHashMap<Long, Integer> r0 = this.mVideoChangedStamp;
        if (r0 != null) goto L5;
        return -1;
    L5:
        int r2 = 0;
        Iterator<Long> r1 = r0.keySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        if (r7 > r1.next().longValue()) goto L10;
        r2 = r2 + 1;
        goto L7
    L10:
        return r2;
    L12:
        return -1;
    }

    protected void initCodecCompositor(MediaExtractorCompositor r4, CodecType r5) throws IllegalStateException, IOException {
        MediaCodecWrapperCompositor r0 = new MediaCodecWrapperCompositor(r4.getTrackFormat(this.mTrackIndex).getString("mime"), r5);
        this.mCodec = r0;
        r0.initCodecs((MediaExtractorCompositor) this.mExtractor);
        r4.setListener((MediaCodecWrapperCompositor) this.mCodec);
    }

    protected final boolean isInputEos() {
        return this.mInputEos;
    }

    protected final boolean isOutputEos() {
        return this.mOutputEos;
    }

    public abstract boolean needSeekCorrect();

    protected void onCsdChanged(int r9, int r10, long r11, int r13) {
        if (r13 != 1) goto L6;
        this.mCodec.queueInputBuffer(r9, 0, r10, r11, 2);
        return;
    L6:
        if (r13 != 2) goto L10;
        this.mCodec.queueInputBuffer(r9, 0, 0, r11, 4);
        boolean r12 = this instanceof VideoDecoderWithEGL;
        return;
    }

    protected void onOutputFormatChanged(MediaFormat r1) {
    }

    protected void onVideoChanged(long r1, int r3, int r4) {
    }

    public final boolean queueSampleToCodec(boolean r13) {
        if (this.mInputEos == false) goto L5;
        return false;
    L5:
        if (shouldDecodeAnotherFrame() == true) goto L8;
        return false;
    L8:
        if (this.mExtractor.getSampleTrackIndex() != (-1)) goto L10;
    L15:
        int r5 = this.mCodec.dequeueInputBuffer(0);
        if (r5 < 0) goto L66;
        ByteBuffer r14 = this.mCodecBufferCompatWrapper.getInputBuffer(r5);
        if (this.mExtractor.hasTrackFormatChanged() == false) goto L20;
        this.mRepresentationChanging = true;
        this.mCodec.queueInputBuffer(r5, 0, 0, 0, 4);
        return false;
    L20:
        int r6 = this.mExtractor.readSampleData(r14, 0);
        int r9 = this.mExtractor.videoChangedType();
        long r7 = this.mExtractor.getSampleTime();
        if (r9 == 0) goto L23;
    L27:
        d.d().e();
        if (h.L == false) goto L50;
        if (r9 <= 0) goto L50;
        if ((this instanceof AudioDecoder) == false) goto L34;
        reinitCodec();
    L49:
        return false;
    L34:
        if (this.mVideoChangedStamp.containsKey(Long.valueOf(r7)) == true) goto L48;
        c.l(TAG, "mVideoChangedStamp add PTS " + r7);
        MediaExtractorCompositor r15 = (MediaExtractorCompositor) this.mExtractor;
        if (r15 == null) goto L48;
        MediaFormat r0 = r15.getFormat(r15.getCurrentKey());
        MediaFormat r16 = r15.getFormat(r15.getLastKey());
        if (r0 == null) goto L48;
        if (r16 == null) goto L48;
        if (r0.containsKey("width") == false) goto L48;
        if (r16.containsKey("width") == false) goto L48;
        int r3 = r0.getInteger("width");
        int r1 = r0.getInteger("height");
        int r2 = r16.getInteger("width");
        int r17 = r16.getInteger("height");
        if (r3 != r2) goto L47;
        if (r1 == r17) goto L48;
    L47:
        this.mVideoChangedStamp.put(Long.valueOf(r7), 1);
    L48:
        onCsdChanged(r5, r6, r7, r9);
    L50:
        if (r6 >= 0) goto L52;
    L55:
        c.l(TAG, "EOS input");
        this.mInputEos = true;
        long r8 = 0;
        boolean r18 = false;
        int r10 = 0;
    L56:
        ICodec r4 = this.mCodec;
        if (this.mInputEos == false) goto L59;
        int r11 = 4;
    L60:
        r4.queueInputBuffer(r5, 0, r10, r8, r11);
        if (this.mInputEos == true) goto L64;
        this.mExtractor.advance();
    L64:
        return r18;
    L59:
        r11 = 0;
        goto L60
    L52:
        if (r7 == (-1)) goto L55;
        r8 = r7;
        r18 = true;
        r10 = r6;
        goto L56
    L23:
        if ((this instanceof AudioDecoder) == true) goto L27;
        onVideoChanged(r7, r6, r9);
        if (this.mVideoChangedStamp.containsKey(Long.valueOf(r7)) == true) goto L27;
        c.l(TAG, "mVideoChangedStamp add PTS " + r7);
        this.mVideoChangedStamp.put(Long.valueOf(r7), 0);
        goto L27
    L66:
        return false;
    L10:
        if (this.mExtractor.getSampleTrackIndex() == this.mTrackIndex) goto L15;
        if (r13 == true) goto L13;
        return false;
    L13:
        return this.mExtractor.advance();
    }

    protected final void reinitCodec() {
        long r0 = SystemClock.elapsedRealtime();     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        String r2 = TAG;     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        c.l(r2, "reinitCodec getTrackFormat:" + this.mTrackIndex);     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        this.mCodec.stop();     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        configureCodec(this.mCodec, getFormat());     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        this.mCodec.start();     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        this.mCodecBufferCompatWrapper = new CodecBufferCompatWrapper(this.mCodec);     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        this.mBufferInfo = new MediaCodec.BufferInfo();     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        this.mInputEos = false;     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        this.mOutputEos = false;     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        c.l(r2, "reinitCodec " + (SystemClock.elapsedRealtime() - r0) + "ms");     // Catch: IllegalStateException -> L4 IllegalArgumentException -> L7
        return;
    L7:
        e = move-exception;
        this.mCodec.release();
        c.e(TAG, "reinitCodec: invalid surface or format:" + e.getMessage());
        throw e;
    L4:
        e = move-exception;
        this.mCodec.release();
        c.e(TAG, "reinitCodec: illegal state:" + e.getMessage());
        throw e;
    }

    public void reinitCodec(MediaExtractor r2, int r3) {
        if (r2 == null) goto L8;
        if (r3 == (-1)) goto L8;
        this.mExtractor = r2;
        this.mTrackIndex = r3;
        reinitCodec();
        return;
    L8:
        throw new IllegalArgumentException("no track specified");
    }

    public void release() {
        this.mCodec.stop();
        this.mCodec.release();
        this.mCodec = null;
        this.mExtractor = null;
        this.mFrameInfoPool = null;
        c.l(TAG, "decoder released");
    }

    public void releaseFrame(FrameInfo r4) {
        this.mCodec.releaseOutputBuffer(r4.bufferIndex, false);
        releaseFrameInfo(r4);
    }

    public final void releaseFrameInfo(FrameInfo r2) {
        r2.clear();
        this.mFrameInfoPool.freeByteBuffer(r2);
    }

    public void renderFrame() {
        FrameInfo r0 = this.mCurrentFrameInfo;
        if (r0 == null) goto L6;
        renderFrame(r0);
        return;
    }

    public void renderFrame(FrameInfo r1) {
        releaseFrame(r1);
    }

    public final FrameInfo seekTo(MediaPlayer.SeekMode r7, long r8) throws IOException {
        FrameInfo r9 = seekTo(r7, r8, this.mExtractor, this.mCodec);
        this.mCurrentFrameInfo = r9;
        return r9;
    }

    protected FrameInfo seekTo(MediaPlayer.SeekMode r6, long r7, MediaExtractor r9, ICodec r10) throws IOException {
        String r0 = TAG;
        c.l(r0, "seeking to:                 " + r7);
        c.l(r0, "extractor current position: " + r9.getSampleTime());
        if (this.mEnableRotate == false) goto L5;
        r9.seekTo(r7, 0);
    L6:
        c.l(r0, "extractor new position:     " + r9.getSampleTime());
        this.mInputEos = false;
        this.mOutputEos = false;
        r10.flush();
        if (r9.hasTrackFormatChanged() == false) goto L10;
        reinitCodec();
        this.mRepresentationChanged = true;
    L10:
        if ((this instanceof AudioDecoder) == false) goto L13;
        return null;
    L13:
        if (r9.getSampleTime() != this.mLastExtractorSampleTime) goto L16;
        c.v(r0, "extract sample is same as before:" + this.mLastExtractorSampleTime);
        return null;
    L16:
        this.mLastExtractorSampleTime = r9.getSampleTime();
        return decodeFrame(true, true);
    L5:
        r9.seekTo(r7, r6.getBaseSeekMode());
        goto L6
    }

    public void setCurrentDecodingPTS(long r1) {
        this.mDecodingPTS = r1;
    }

    public void setEnableRotate(boolean r1) {
        this.mEnableRotate = r1;
    }

    protected boolean shouldDecodeAnotherFrame() {
        return true;
    }

    public final void skipToNextSample() {
    L2:
        int r0 = this.mExtractor.getSampleTrackIndex();
        if (r0 == (-1)) goto L9;
        if (r0 == this.mTrackIndex) goto L13;
        if (this.mInputEos == true) goto L14;
        this.mExtractor.advance();
        goto L2
    L14:
        return;
    L13:
        return;
    }
}
