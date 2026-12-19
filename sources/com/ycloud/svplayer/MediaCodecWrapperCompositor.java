package com.ycloud.svplayer;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.ycloud.svplayer.surface.InputSurface;
import com.ycloud.toolbox.log.c;
import com.yy.base.taskexecutor.hook.f;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public class MediaCodecWrapperCompositor implements ICodec, MediaExtractorCompositorListener {
    private ReInitCodecRunnable mCachedCodecRunnable;
    private boolean mCodecSwitching;
    private MediaDecoder.CodecType mCodecType;
    protected LinkedHashMap<String, ICodec> mCodecs;
    protected String mCurrInputCodecKey;
    protected String mCurrOutputCodecKey;
    private boolean mDisableCacheCodec;
    private MediaExtractorCompositor mExtractorCompositor;
    private boolean mFlagBufferCodecConfig;
    private MediaFormat mFormatNext;
    private MediaFormat mFormatToSwitch;
    private LinkedHashMap<String, InputSurface> mInputSurfaces;
    private long mLastPresentTimeUs;
    private boolean mNeedSwitchOutputCodec;
    private InputSurface mOwnerInputSurface;
    private TextureSwitchListener mTextureSwitchListener;

    class ReInitCodecRunnable implements Runnable {
        ICodec mCodec;
        MediaFormat mFormat;
        InputSurface mInputSurface;
        String mUrl;
        final /* synthetic */ MediaCodecWrapperCompositor this$0;

        public ReInitCodecRunnable(MediaCodecWrapperCompositor r2, MediaFormat r3) {
            this.this$0 = r2;
            this.mFormat = r3;
            this.mInputSurface = new InputSurface();
            String r4 = r3.getString("mime");
            this.mUrl = MediaCodecWrapperCompositor.access$000(r2).getNextKey();
            this.mCodec = DecoderFactory.createDecoderByType(r4, MediaCodecWrapperCompositor.access$100(r2));     // Catch: IOException -> L5
            return;
        L5:
            e = move-exception;
            c.d("MediaCodecWrapperCompositor", "MediaCodecWrapperCompositor ReInitCodecRunnable error mCurrInputCodecKey: message " + e.getMessage());
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaCodecWrapperCompositor.access$200(this.this$0, this.mCodec, this.mInputSurface, this.mFormat, false);
        }
    }

    public interface TextureSwitchListener {
        void onTextureSwitched(InputSurface r1);
    }

    public MediaCodecWrapperCompositor() throws IOException {
        this.mCodecs = new LinkedHashMap();
        this.mCurrInputCodecKey = null;
        this.mCurrOutputCodecKey = null;
        this.mInputSurfaces = new LinkedHashMap();
        this.mExtractorCompositor = null;
        this.mLastPresentTimeUs = -1;
        this.mNeedSwitchOutputCodec = false;
        this.mDisableCacheCodec = false;
        this.mFlagBufferCodecConfig = false;
        this.mCodecSwitching = false;
        this.mFormatToSwitch = null;
        this.mFormatNext = null;
    }

    public MediaCodecWrapperCompositor(String r4, MediaDecoder.CodecType r5) throws IOException {
        this.mCodecs = new LinkedHashMap();
        this.mCurrInputCodecKey = null;
        this.mCurrOutputCodecKey = null;
        this.mInputSurfaces = new LinkedHashMap();
        this.mExtractorCompositor = null;
        this.mLastPresentTimeUs = -1;
        this.mNeedSwitchOutputCodec = false;
        this.mDisableCacheCodec = false;
        this.mFlagBufferCodecConfig = false;
        this.mCodecSwitching = false;
        this.mFormatToSwitch = null;
        this.mFormatNext = null;
        this.mCurrInputCodecKey = r4;
        this.mCurrOutputCodecKey = r4;
        this.mCodecType = r5;
        insertCodec(r4);
    }

    static /* synthetic */ MediaExtractorCompositor access$000(MediaCodecWrapperCompositor r0) {
        return r0.mExtractorCompositor;
    }

    static /* synthetic */ MediaDecoder.CodecType access$100(MediaCodecWrapperCompositor r0) {
        return r0.mCodecType;
    }

    static /* synthetic */ void access$200(MediaCodecWrapperCompositor r0, ICodec r1, InputSurface r2, MediaFormat r3, boolean r4) {
        r0.reInitCodec(r1, r2, r3, r4);
    }

    private static void configureCodec(ICodec r0, MediaFormat r1, InputSurface r2, MediaCrypto r3, int r4) {
        configureInputSurface(r1, r2);
        r0.configure(r1, r2.getSurface(), r3, r4);
    }

    private static void configureInputSurface(MediaFormat r5, InputSurface r6) {
        int r1 = (int) (r5.getInteger("height") * r5.getFloat("mpx-dar"));
        int r0 = r5.getInteger("height");
        if (r5.containsKey("rotation-degrees") == false) goto L5;
        int r7 = r5.getInteger("rotation-degrees");
    L7:
        if (r7 != 90) goto L9;
    L10:
        r1 = r0;
        r0 = r1;
    L11:
        r6.getSurfaceTexture().setDefaultBufferSize(r1, r0);
        return;
    L9:
        if (r7 != 270) goto L11;
    L5:
        r7 = 0;
        goto L7
    }

    private void initCachedCodecAsync() {
        if (this.mDisableCacheCodec == false) goto L5;
        return;
    L5:
        String r0 = this.mExtractorCompositor.getNextKey();
        reInitCodecAsync(this.mExtractorCompositor.getFormat(r0));
    }

    private void reInitCodec(ICodec r3, InputSurface r4, MediaFormat r5, boolean r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r4 == null) goto L6;
        if (r6 == true) goto L6;
    L7:
        r4.setup();
        r4.getSurfaceTexture().setOnFrameAvailableListener(new AnonymousClass3(this));
        String r0 = r5.getString("mime");
        if (r3 == null) goto L10;
        if (r6 == true) goto L10;
    L12:
        configureCodec(r3, r5, r4, null, 0);
        r3.start();
        return;
    L10:
        if (r3 != null) goto L12;
        this.mInputSurfaces.get(r0).reset(r4);     // Catch: IOException -> L14
        this.mCodecs.get(r0).stop();     // Catch: IOException -> L14
        this.mCodecs.get(r0).release();     // Catch: IOException -> L14
        r3 = DecoderFactory.createDecoderByType(r0, this.mCodecType);     // Catch: IOException -> L14
        this.mCodecs.put(r0, r3);     // Catch: IOException -> L14
    L6:
        r4 = new InputSurface();
        goto L7
    }

    private void reInitCodecAsync(MediaFormat r4) {
        ReInitCodecRunnable r0 = this.mCachedCodecRunnable;
        if (r0 != null) goto L5;
    L7:
        if (r4 != null) goto L9;
        return;
    L9:
        this.mCachedCodecRunnable = new ReInitCodecRunnable(this, r4);
        f.h(new f(this.mCachedCodecRunnable, "\u200bcom.ycloud.svplayer.MediaCodecWrapperCompositor", "com.ycloud.svplayer.MediaCodecWrapperCompositor#reInitCodecAsync"), "\u200bcom.ycloud.svplayer.MediaCodecWrapperCompositor").start();
        return;
    L5:
        if (r0.mCodec == null) goto L7;
    }

    private void restartCurCodec(MediaFormat r5) {
        InputSurface r0 = new InputSurface();
        r0.setup();
        r0.getSurfaceTexture().setOnFrameAvailableListener(new AnonymousClass2(this));
        this.mInputSurfaces.get(this.mCurrInputCodecKey).reset(r0);
        this.mCodecs.get(this.mCurrInputCodecKey).stop();
        configureCodec(this.mCodecs.get(this.mCurrInputCodecKey), r5, r0, null, 0);
        this.mCodecs.get(this.mCurrInputCodecKey).start();
        InputSurface r6 = this.mOwnerInputSurface;
        if (r6 == null) goto L6;
        r6.reset(this.mInputSurfaces.get(this.mCurrInputCodecKey));
        return;
    }

    private boolean switchCachedCodec(String r3) {
        ReInitCodecRunnable r0 = this.mCachedCodecRunnable;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.mInputSurface == null) goto L16;
        this.mInputSurfaces.get(r3).reset(this.mCachedCodecRunnable.mInputSurface);
        this.mCodecs.get(r3).stop();     // Catch: Exception -> L9
    L10:
        this.mCodecs.get(r3).release();
        this.mCodecs.put(r3, this.mCachedCodecRunnable.mCodec);
        ReInitCodecRunnable r4 = this.mCachedCodecRunnable;
        r4.mInputSurface = null;
        r4.mCodec = null;
        r4.mFormat = null;
        this.mCachedCodecRunnable = null;
        return true;
    L9:
        this.mCodecs.get(r3).reset();
        c.l("MediaCodecWrapperCompositor", "MediaCodecWrapperCompositor switchCachedCodec newKey " + r3 + " stop crash ");
        goto L10
    L16:
        return false;
    }

    public int codecCount() {
        return this.mCodecs.size();
    }

    @Override // com.ycloud.svplayer.ICodec
    public void configure(MediaFormat r3, Surface r4, MediaCrypto r5, int r6) {
        if (isValidate() == true) goto L5;
        return;
    L5:
        this.mCodecs.get(this.mCurrInputCodecKey).configure(r3, r4, r5, r6);
    }

    public void configure(MediaFormat r2, InputSurface r3, MediaCrypto r4, int r5) {
        if (isValidate() == true) goto L5;
        return;
    L5:
        this.mOwnerInputSurface = r3;
        configureCodecWithNewInputSurface(this.mCodecs.get(this.mCurrInputCodecKey), r2, r4, r5);
        this.mOwnerInputSurface.reset(this.mInputSurfaces.get(this.mCurrInputCodecKey));
    }

    public InputSurface configureCodecWithNewInputSurface(ICodec r5, MediaFormat r6, MediaCrypto r7, int r8) {
        String r0 = r6.getString("mime");
        InputSurface r1 = new InputSurface();
        r1.setup();
        r1.getSurfaceTexture().setOnFrameAvailableListener(new AnonymousClass1(this));
        this.mInputSurfaces.put(r0, r1);
        configureCodec(r5, r6, r1, r7, r8);
        return r1;
    }

    @Override // com.ycloud.svplayer.ICodec
    public int dequeueInputBuffer(long r3) {
        if (isValidate() == true) goto L6;
        return -1;
    L6:
        if (this.mFormatToSwitch == null) goto L9;
        return -1;
    L9:
        return this.mCodecs.get(this.mCurrInputCodecKey).dequeueInputBuffer(r3);
    }

    @Override // com.ycloud.svplayer.ICodec
    public int dequeueOutputBuffer(MediaCodec.BufferInfo r8, long r9) {
        if (isValidate() == true) goto L6;
        return -1;
    L6:
        int r10 = this.mCodecs.get(this.mCurrOutputCodecKey).dequeueOutputBuffer(r8, r9);
        long r0 = r8.presentationTimeUs;
        if (r0 != this.mLastPresentTimeUs) goto L10;
        this.mNeedSwitchOutputCodec = false;
    L14:
        if (this.mFormatToSwitch != null) goto L18;
        if (this.mFormatNext != null) goto L18;
    L20:
        if (this.mFlagBufferCodecConfig == false) goto L37;
        if (r10 != (-2)) goto L37;
        if (this.mCodecs.size() <= 1) goto L37;
    L24:
        int r1 = r8.flags;
        if ((r1 & 4) == 0) goto L27;
        r8.flags = r1 & (-5);
        this.mNeedSwitchOutputCodec = true;
    L35:
        if (r8.presentationTimeUs != 0) goto L37;
        r8.presentationTimeUs = this.mLastPresentTimeUs;
        goto L37
    L27:
        if (r10 != (-2)) goto L35;
        if (this.mCodecs.size() <= 1) goto L35;
        if (this.mDisableCacheCodec == true) goto L33;
        this.mNeedSwitchOutputCodec = true;
    L33:
        this.mFlagBufferCodecConfig = false;
    L37:
        long r2 = this.mLastPresentTimeUs;
        long r3 = r8.presentationTimeUs;
        if (r2 == r3) goto L40;
        this.mLastPresentTimeUs = r3;
    L40:
        return r10;
    L18:
        if ((r8.flags & 4) != 0) goto L24;
    L10:
        if (r0 == 0) goto L14;
        if (r10 <= 0) goto L14;
        this.mCodecSwitching = false;
        goto L14
    }

    public void disableCacheCodec(boolean r1) {
        this.mDisableCacheCodec = r1;
    }

    @Override // com.ycloud.svplayer.ICodec
    public void flush() {
        if (isValidate() == true) goto L5;
        return;
    L5:
        this.mCodecs.get(this.mCurrInputCodecKey).flush();
    }

    @Override // com.ycloud.svplayer.ICodec
    @TargetApi(21)
    public MediaCodecInfo getCodecInfo() {
        if (isValidate() == true) goto L7;
        return null;
    L7:
        return this.mCodecs.get(this.mCurrInputCodecKey).getCodecInfo();
    }

    @Override // com.ycloud.svplayer.ICodec
    @TargetApi(21)
    public ByteBuffer getInputBuffer(int r3) {
        if (isValidate() == true) goto L7;
        return null;
    L7:
        return this.mCodecs.get(this.mCurrInputCodecKey).getInputBuffer(r3);
    }

    @Override // com.ycloud.svplayer.ICodec
    public ByteBuffer[] getInputBuffers() {
        if (isValidate() == true) goto L7;
        return null;
    L7:
        return this.mCodecs.get(this.mCurrInputCodecKey).getInputBuffers();
    }

    @Override // com.ycloud.svplayer.ICodec
    @TargetApi(18)
    public String getName() {
        if (isValidate() == true) goto L7;
        return null;
    L7:
        return this.mCodecs.get(this.mCurrInputCodecKey).getName();
    }

    @Override // com.ycloud.svplayer.ICodec
    @TargetApi(21)
    public ByteBuffer getOutputBuffer(int r3) {
        if (isValidate() == true) goto L7;
        return null;
    L7:
        return this.mCodecs.get(this.mCurrOutputCodecKey).getOutputBuffer(r3);
    }

    @Override // com.ycloud.svplayer.ICodec
    public ByteBuffer[] getOutputBuffers() {
        if (isValidate() == true) goto L7;
        return null;
    L7:
        return this.mCodecs.get(this.mCurrOutputCodecKey).getOutputBuffers();
    }

    @Override // com.ycloud.svplayer.ICodec
    public MediaFormat getOutputFormat() {
        if (isValidate() == true) goto L7;
        return null;
    L7:
        return this.mCodecs.get(this.mCurrInputCodecKey).getOutputFormat();
    }

    public TextureSwitchListener getTextureSwitchListener() {
        return this.mTextureSwitchListener;
    }

    public void initCodecs(MediaExtractorCompositor r2) throws IllegalStateException, IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        ArrayList<MediaFormat> r0 = r2.getFormats();
        this.mExtractorCompositor = r2;
        Iterator<MediaFormat> r3 = r0.iterator();
    L6:
        if (r3.hasNext() == false) goto L8;
        insertCodecWithInputSurface(r3.next());
        goto L6
    }

    public ICodec insertCodec(String r4) throws IOException {
        ICodec r0 = DecoderFactory.createDecoderByType(r4, this.mCodecType);
        this.mCodecs.put(r4, r0);
        c.l("MediaCodecWrapperCompositor", "MediaCodecWrapperCompositor insertCodec mCurrInputCodecKey:" + this.mCurrInputCodecKey + " keyMime " + r4);
        return r0;
    }

    public ICodec insertCodecWithInputSurface(MediaFormat r5) {
        ICodec r0 = null;
        if (r5 != null) goto L5;
        return null;
    L5:
        String r1 = r5.getString("mime");
        if (this.mCodecs.containsKey(r1) == true) goto L8;
        ICodec r2 = insertCodec(r1);     // Catch: IllegalArgumentException -> L17 IOException -> L19
    L24:
        configureCodecWithNewInputSurface(r2, r5, null, 0);     // Catch: Throwable -> L13 IOException -> L15
        this.mCodecs.get(r1).start();     // Catch: Throwable -> L13 IOException -> L15
        return r2;
    L13:
        e = e;
        r0 = r2;
    L20:
        e.printStackTrace();
        return r0;
    L19:
        e = e;
    L17:
        e = e;
        goto L20
    L8:
        return this.mCodecs.get(r1);
    }

    public boolean isCodecSwitching() {
        return this.mCodecSwitching;
    }

    public boolean isMediaCodecWrapper() {
        if (isValidate() == false) goto L11;
        LinkedHashMap<String, ICodec> r0 = this.mCodecs;
        if (r0 == null) goto L11;
        if (r0.values().toArray()[0] == null) goto L11;
        return this.mCodecs.values().toArray()[0] instanceof MediaCodecWrapper;
    L11:
        return false;
    }

    protected boolean isValidate() {
        String r0 = this.mCurrInputCodecKey;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (this.mCodecs.containsKey(r0) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void makeCurrent(String r1) {
        this.mCurrInputCodecKey = r1;
        this.mCurrOutputCodecKey = r1;
    }

    @Override // com.ycloud.svplayer.MediaExtractorCompositorListener
    public void onExtractorAdd(String r1, MediaExtractor r2, MediaFormat r3) {
        if (r3 == null) goto L10;
        if (r2 == null) goto L11;
        String r4 = r3.getString("mime");
        if (this.mCodecs.containsKey(r4) == false) goto L8;
        return;
    L8:
        insertCodecWithInputSurface(r3);
        return;
    L11:
        return;
    }

    @Override // com.ycloud.svplayer.MediaExtractorCompositorListener
    public void onExtractorChanged(MediaFormat r4, MediaFormat r5, MediaFormat r6, MediaExtractor r7, boolean r8) {
        if (r5 == null) goto L31;
        if (r4 == null) goto L36;
        String r1 = r5.getString("mime");
        String r9 = r4.getString("mime");
        this.mFormatNext = r6;
        if (r7 == null) goto L8;
        String r10 = r6.getString("mime");
    L9:
        if (r8 == false) goto L20;
        this.mCachedCodecRunnable = null;
        if (r1.equals(r9) == true) goto L14;
        this.mCurrInputCodecKey = r1;
        this.mCurrOutputCodecKey = r1;
        reInitCodec(null, null, r5, true);
    L14:
        if (r1.equals(r10) == false) goto L16;
    L18:
        this.mCodecSwitching = true;
        this.mFormatToSwitch = null;
        return;
    L16:
        if (this.mFormatNext == null) goto L18;
        initCachedCodecAsync();
        goto L18
    L20:
        if (r1.equals(r9) == false) goto L27;
        if (r1.equals(r10) == false) goto L24;
        return;
    L24:
        if (this.mFormatNext == null) goto L34;
        initCachedCodecAsync();
        return;
    L34:
        return;
    L27:
        if (r1.equals(r10) == false) goto L29;
        this.mFormatNext = null;
    L29:
        this.mFormatToSwitch = r5;
        return;
    L8:
        r10 = null;
        goto L9
    L36:
        return;
    }

    @Override // com.ycloud.svplayer.ICodec
    public void queueInputBuffer(int r10, int r11, int r12, long r13, int r15) {
        MediaFormat r0 = this.mFormatToSwitch;
        if (r0 == null) goto L10;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r15 != 4) goto L17;
        MediaExtractorCompositor r1 = this.mExtractorCompositor;
        String r2 = r1.getFormat(r1.getCurrentKey()).getString("mime");
        this.mCodecs.get(this.mCurrInputCodecKey).queueInputBuffer(r10, r11, r12, r13, r15);
        this.mCurrInputCodecKey = r2;
        return;
    L17:
        return;
    L10:
        if (r15 == 2) goto L12;
    L14:
        this.mCodecs.get(this.mCurrInputCodecKey).queueInputBuffer(r10, r11, r12, r13, r15);
        return;
    L12:
        if (this.mDisableCacheCodec == false) goto L14;
        this.mFlagBufferCodecConfig = true;
        goto L14
    }

    @Override // com.ycloud.svplayer.ICodec
    public void release() {
        if (isValidate() == true) goto L5;
        return;
    L5:
        Iterator<ICodec> r0 = this.mCodecs.values().iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        r0.next().release();
        c.l("MediaCodecWrapperCompositor", "MediaCodecWrapperCompositor release mCurrInputCodecKey:" + this.mCurrInputCodecKey);
        goto L7
    L9:
        this.mCodecs = null;
        ReInitCodecRunnable r1 = this.mCachedCodecRunnable;
        if (r1 == null) goto L15;
        r1.mFormat = null;
        ICodec r2 = r1.mCodec;
        if (r2 == null) goto L14;
        r2.stop();
        this.mCachedCodecRunnable.mCodec.release();
    L14:
        this.mCachedCodecRunnable = null;
    L15:
        this.mOwnerInputSurface = null;
        this.mInputSurfaces = null;
        this.mFormatToSwitch = null;
        this.mFormatNext = null;
        this.mExtractorCompositor = null;
        this.mTextureSwitchListener = null;
    }

    @Override // com.ycloud.svplayer.ICodec
    public void releaseOutputBuffer(int r3, boolean r4) {
        if (isValidate() == true) goto L5;
        return;
    L5:
        this.mCodecs.get(this.mCurrOutputCodecKey).releaseOutputBuffer(r3, r4);
        switchCodecIfNeed(this.mNeedSwitchOutputCodec);
        this.mNeedSwitchOutputCodec = false;
    }

    @Override // com.ycloud.svplayer.ICodec
    public void reset() {
        if (isValidate() == true) goto L5;
        return;
    L5:
        this.mCodecs.get(this.mCurrInputCodecKey).reset();
    }

    public void setTextureSwitchListener(TextureSwitchListener r1) {
        this.mTextureSwitchListener = r1;
    }

    @Override // com.ycloud.svplayer.ICodec
    public void start() {
        if (isValidate() == true) goto L5;
        return;
    L5:
        this.mCodecs.get(this.mCurrInputCodecKey).start();
    }

    @Override // com.ycloud.svplayer.ICodec
    public void stop() {
        if (isValidate() == true) goto L5;
        return;
    L5:
        this.mCodecs.get(this.mCurrInputCodecKey).stop();
        c.l("MediaCodecWrapperCompositor", "MediaCodecWrapperCompositor stop mCurrInputCodecKey:" + this.mCurrInputCodecKey);
    }

    public void switchCodecIfNeed(boolean r5) {
        String r0 = this.mCurrOutputCodecKey;
        MediaFormat r1 = this.mFormatToSwitch;
        if (r1 != null) goto L5;
        if (r5 == true) goto L5;
        return;
    L5:
        MediaExtractorCompositor r2 = this.mExtractorCompositor;
        if (r2 != null) goto L8;
        return;
    L8:
        if (r1 == null) goto L11;
    L9:
        String r3 = r1.getString("mime");
        if (r5 == false) goto L33;
        this.mCurrOutputCodecKey = this.mCurrInputCodecKey;
        if (r0.equals(r3) == false) goto L18;
    L25:
        MediaExtractorCompositor r6 = this.mExtractorCompositor;
        reInitCodec(null, null, r6.getFormat(r6.getCurrentKey()), true);
    L27:
        if (getTextureSwitchListener() == null) goto L31;
        LinkedHashMap<String, InputSurface> r7 = this.mInputSurfaces;
        if (r7 == null) goto L31;
        this.mTextureSwitchListener.onTextureSwitched(r7.get(r3));
    L32:
        this.mFormatToSwitch = null;
        this.mCodecSwitching = true;
        return;
    L31:
        this.mOwnerInputSurface.reset(this.mInputSurfaces.get(r3));
        goto L32
    L18:
        if (this.mDisableCacheCodec == true) goto L25;
        switchCachedCodec(r3);
        if (this.mFormatToSwitch == null) goto L23;
    L24:
        initCachedCodecAsync();
        goto L27
    L23:
        if (this.mFormatNext == null) goto L27;
    L33:
        this.mCurrInputCodecKey = r3;
        return;
    L11:
        if (r2.getFormat(r2.getCurrentKey()) != null) goto L13;
        return;
    L13:
        MediaExtractorCompositor r4 = this.mExtractorCompositor;
        r1 = r4.getFormat(r4.getCurrentKey());
        goto L9
    }
}
