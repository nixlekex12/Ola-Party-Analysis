package com.yy.videoplayer.decoder;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.view.Surface;
import com.yy.base.taskexecutor.hook.f;
import com.yy.videoplayer.utils.n;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class VP8DecRender extends HardDecRender {
    static String mCodecName = "";
    private static final String[] supportedHevcHwCodecPrefixes = null;
    private static final String[] unSupportedHevcHwCodecPrefixes = null;

    static class DecodeInfoThread implements Runnable {
        DecodeInfoThread() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaCodecInfo r1 = VP8DecRender.access$000("video/x-vnd.on2.vp8");     // Catch: Exception -> L7
            if (r1 == null) goto L12;
            VP8DecRender.mCodecName = r1.getName();     // Catch: Exception -> L7
            n.e(null, "[Decoder ]", "VP8DecRender mediaCodecInfo.getName() mCodecName:" + VP8DecRender.mCodecName);     // Catch: Exception -> L7
            return;
        L12:
            return;
        L7:
            e = move-exception;
            n.c(null, "[Stat    ]", "DecoderInfo Load exception:" + e.getMessage());
        }
    }

    static {
        supportedHevcHwCodecPrefixes = new String[]{"OMX.qcom.video.", "OMX.MTK."};
        unSupportedHevcHwCodecPrefixes = new String[0];
        getDecodeInfoAsync();
    }

    public VP8DecRender(Surface r1, int r2, int r3) {
        this.mSurface = r1;
        this.mWidth = r2;
        this.mHeight = r3;
        n.e(null, "[Stat    ]", "VP8DecRender init");
        InitFields();
        reset(this.mSurface, this.mWidth, this.mHeight);
    }

    public VP8DecRender(Surface r2, PlayNotify r3) {
        this.mSurface = r2;
        InitFields();
        reset(this.mSurface, this.mWidth, this.mHeight);
    }

    public static boolean IsAvailable() {
        return HardDecRender.IsAvailable(mCodecName);
    }

    static /* synthetic */ MediaCodecInfo access$000(String r0) {
        return selectCodec(r0);
    }

    public static String getCodecName() {
        return mCodecName;
    }

    public static void getDecodeInfoAsync() {
        f.h(new f(new DecodeInfoThread(), "\u200bcom.yy.videoplayer.decoder.VP8DecRender", "com.yy.videoplayer.decoder.VP8DecRender#getDecodeInfoAsync"), "\u200bcom.yy.videoplayer.decoder.VP8DecRender").start();
    }

    private static MediaCodecInfo selectCodec(String r9) {
        int r0 = MediaCodecList.getCodecCount();
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L16;
        MediaCodecInfo r4 = MediaCodecList.getCodecInfoAt(r2);
        if (r4.isEncoder() == true) goto L15;
        String[] r5 = r4.getSupportedTypes();
        int r6 = r5.length;
        int r7 = 0;
    L9:
        if (r7 >= r6) goto L15;
        if (r5[r7].equalsIgnoreCase(r9) == true) goto L12;
        r7 = r7 + 1;
        goto L9
    L12:
        n.e(null, "[Stat    ]", "SelectCodec:" + r4.getName());
        return r4;
    L15:
        r2 = r2 + 1;
        goto L4
    L16:
        return null;
    }

    public static boolean upDateCodecIgnoreCodecWhiteList() {
        String r0 = HardDecRender.findCodecName("video/x-vnd.on2.vp8", supportedHevcHwCodecPrefixes, unSupportedHevcHwCodecPrefixes, true);
        mCodecName = r0;
        if (r0 != null) goto L7;
        return false;
    L7:
        return true;
    }

    void InitFields() {
        this.mSecondTsWriten = new AtomicBoolean(false);
        this.mCrashTsFirst = "VP8DecRenderCrashTsFirst";
        this.mCrashTsSecond = "VP8DecRenderCrashTsSecond";
        this.mNoFrameCnt = 0;
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender
    public long PushFrame(Surface r10, byte[] r11, VideoConstant.ExtraData r12, long r13, boolean r15) {
        return PushFrame(r10, mCodecName, "video/x-vnd.on2.vp8", r11, r12, r13, r15);
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender
    public String getCodeType() {
        return "video/x-vnd.on2.vp8";
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender
    public int reset() {
        return reset(this.mSurface, this.mWidth, this.mHeight);
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender
    public int reset(Surface r7, int r8, int r9) {
        return reset(r7, mCodecName, "video/x-vnd.on2.vp8", r8, r9);
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender
    public void setOutputSurface(Surface r1) {
        this.mSurface = r1;
    }
}
