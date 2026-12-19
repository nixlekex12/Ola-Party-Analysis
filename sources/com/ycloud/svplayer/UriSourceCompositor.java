package com.ycloud.svplayer;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.ycloud.gpuimagefilter.filter.h;
import com.ycloud.gpuimagefilter.filter.j;
import com.ycloud.gpuimagefilter.param.s;
import com.ycloud.gpuimagefilter.utils.n;
import com.ycloud.mediaprocess.b;
import com.ycloud.toolbox.log.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class UriSourceCompositor extends UriSource {
    private static final Boolean ENABLE_LOG = null;
    private MediaExtractorCompositor mAudioExtractorCompositor;
    private String mCurrentJson;
    private Handler mFilterHandler;
    private j mFilterMonitor;
    private Handler mHandler;
    int mSessionID;
    private MediaExtractorCompositor mVideoExtractorCompositor;
    private ArrayList<String> mVideoPaths;

    static {
        ENABLE_LOG = Boolean.TRUE;
    }

    public UriSourceCompositor(Context r1, Uri r2, int r3) {
        super(r1, r2);
        this.mSessionID = -1;
        init(r3);
    }

    public UriSourceCompositor(Context r1, Uri r2, Uri r3, int r4) {
        super(r1, r2, r3);
        this.mSessionID = -1;
        init(r4);
    }

    public UriSourceCompositor(Context r1, Uri r2, Map<String, String> r3, int r4) {
        super(r1, r2, r3);
        this.mSessionID = -1;
        init(r4);
    }

    public UriSourceCompositor(Context r1, Uri r2, Map<String, String> r3, Uri r4, Map<String, String> r5, int r6) {
        super(r1, r2, r3, r4, r5);
        this.mSessionID = -1;
        init(r6);
    }

    static /* synthetic */ MediaExtractorCompositor access$000(UriSourceCompositor r0) {
        return r0.mVideoExtractorCompositor;
    }

    static /* synthetic */ Boolean access$100() {
        return ENABLE_LOG;
    }

    static /* synthetic */ Handler access$200(UriSourceCompositor r0) {
        return r0.mFilterHandler;
    }

    static /* synthetic */ Handler access$202(UriSourceCompositor r0, Handler r1) {
        r0.mFilterHandler = r1;
        return r1;
    }

    static /* synthetic */ void access$300(UriSourceCompositor r0, n r1) {
        r0.updateParameters(r1);
    }

    static /* synthetic */ String access$400(UriSourceCompositor r0) {
        return r0.mCurrentJson;
    }

    static /* synthetic */ String access$402(UriSourceCompositor r0, String r1) {
        r0.mCurrentJson = r1;
        return r1;
    }

    static /* synthetic */ Handler access$500(UriSourceCompositor r0) {
        return r0.mHandler;
    }

    private void init(int r3) {
        this.mSessionID = r3;
        if (Looper.myLooper() != null) goto L5;
        Looper.prepare();
    L5:
        Handler r4 = new Handler(new AnonymousClass1(this));
        this.mHandler = r4;
        this.mFilterMonitor = new j(r4.getLooper(), Integer.valueOf(this.mSessionID));
        getFilterMonitor().g(23, new AnonymousClass2(this));
    }

    private MediaExtractor insertMediaExtractor(Uri r4, MediaExtractorCompositor r5) throws IOException {
        if (ENABLE_LOG.booleanValue() == false) goto L5;
        c.l("SwitchSource", "UriSourceCompositor insertMediaExtractor uri " + r4.toString());
    L5:
        if (r5 != null) goto L7;
        return null;
    L7:
        if (r5.contain(r4.toString()) == true) goto L13;
        MediaExtractor r0 = new MediaExtractor(3);
        r0.setDataSource(this.mContext, r4, this.mHeaders);
        r5.addCompositorExtractor(r4.toString(), r0);
        return r0;
    L13:
        return null;
    }

    private void refreshTimeRangeByTransitionDuration(Integer r7, String r8, MediaExtractorCompositor r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        TimeRange r0 = r9.getTimeRange(r8);
        if (r0 != null) goto L8;
        return;
    L8:
        if ((((long) r7.intValue()) + r9.getDuration(r8)) == r9.getPhysicDuration(r8)) goto L11;
        r0.mEndDts -= (long) r7.intValue();
        r9.setTimeRange(r8, r0);
        return;
    }

    private void updateParameters(n r12) {
        if (r12 != null) goto L4;
        return;
    L4:
        List<com.ycloud.gpuimagefilter.param.c> r0 = r12.e();
        if (ENABLE_LOG.booleanValue() == false) goto L7;
        c.l("SwitchSource", "UriSourceCompositor updateParamters params begin size  " + r0.size() + " mHandler " + this.mHandler + " filterID " + r12.c);
    L7:
        Iterator<com.ycloud.gpuimagefilter.param.c> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L28;
        com.ycloud.gpuimagefilter.param.c r5 = r1.next();
        s r6 = (s) r5;
        if (r6 == null) goto L9;
        ArrayList<String> r7 = r6.a;     // Catch: IOException -> L23
        if (r7 == null) goto L25;
        Iterator<String> r8 = r7.iterator();     // Catch: IOException -> L23
    L17:
        if (r8.hasNext() == false) goto L25;
        String r9 = r8.next();     // Catch: IOException -> L23
        if (ENABLE_LOG.booleanValue() == false) goto L21;
        c.l("SwitchSource", "UriSourceCompositor updateParamters params begin path  " + r9);     // Catch: IOException -> L23
    L21:
        insertMediaExtractor(Uri.parse(r9), this.mVideoExtractorCompositor);     // Catch: IOException -> L23
        insertMediaExtractor(Uri.parse(r9), this.mAudioExtractorCompositor);     // Catch: IOException -> L23
    L25:
        r6.e(this.mHandler);
        r6.d(this.mUri.toString());
        h.r().L(r12.c, r6.mParameterID, r6, this.mSessionID);
        if (ENABLE_LOG.booleanValue() == false) goto L9;
        c.l("SwitchSource", "UriSourceCompositor updateParamters end params hashcode " + r6.hashCode() + " " + r5.hashCode() + " size " + r0.size() + " mHandler " + this.mHandler + " filterID " + r12.c);
    L23:
        e = move-exception;
        e.printStackTrace();
        goto L25
    }

    public void destroy() {
        j r0 = this.mFilterMonitor;
        if (r0 == null) goto L5;
        r0.h();
        this.mFilterMonitor = null;
    L5:
        Handler r1 = this.mFilterHandler;
        if (r1 == null) goto L8;
        r1.removeCallbacksAndMessages(null);
        this.mFilterHandler = null;
    L8:
        Handler r2 = this.mHandler;
        if (r2 == null) goto L11;
        r2.removeCallbacksAndMessages(null);
        this.mHandler = null;
    L11:
        this.mCurrentJson = null;
        Handler r3 = this.mFilterHandler;
        if (r3 == null) goto L14;
        r3.removeCallbacksAndMessages(null);
    L14:
        this.mFilterHandler = null;
        this.mVideoPaths = null;
        this.mVideoExtractorCompositor = null;
        this.mAudioExtractorCompositor = null;
    }

    public boolean exportAudio(String r23) {
        MediaExtractorCompositor r2 = this.mVideoExtractorCompositor;
        if (r2 != null) goto L5;
        return false;
    L5:
        if (this.mAudioExtractorCompositor == null) goto L22;
        LinkedHashMap<String, TimeRange> r3 = r2.getTimeRanges();
        String r4 = r23.substring(0, r23.lastIndexOf(47)) + "/";
        b r12 = new b();
        Iterator<String> r13 = r3.keySet().iterator();
        String r14 = "ffmpeg -y -vn ";
        String r15 = " -filter_complex '";
        int r10 = 0;
    L9:
        if (r13.hasNext() == false) goto L15;
        String r5 = r13.next();
        if (r10 >= (r3.size() - 1)) goto L14;
        Long r6 = Long.valueOf((this.mVideoExtractorCompositor.getDuration(r5) / 1000) / 1000);
        String r7 = r4 + "tTempA" + r10 + ".wav";
        String r8 = this.mVideoPaths.get(r10);
        double r9 = r6.longValue();
        b r11 = r12;
        int r16 = r10;
        r11.g(r8, r7, 0.0d, r9);
        r10 = r16 + 1;
        r15 = r15 + "[" + r16 + ":0]";
        r14 = r14 + " -i \"" + r7 + "\"";
    L14:
        r12 = r12;
        r4 = r4;
        r3 = r3;
        r13 = r13;
        goto L9
    L15:
        b r17 = r12;
        int r18 = r10;
        r17.executeCmd((r14 + " -i \"" + this.mVideoPaths.get(r18) + "\"") + (r15 + "[" + r18 + ":a] concat=n=" + this.mVideoPaths.size() + ":v=0:a=1[out]' -map '[out]' \"" + r23 + "\""));
        return false;
    L22:
        return false;
    }

    @Override // com.ycloud.svplayer.UriSource, com.ycloud.svplayer.MediaSource
    public MediaExtractor getAudioExtractor() throws IOException {
        MediaExtractorCompositor r0 = this.mAudioExtractorCompositor;
        if (r0 == null) goto L5;
        r0.release();
        this.mAudioExtractorCompositor = null;
    L5:
        MediaExtractorCompositor r1 = new MediaExtractorCompositor(1);
        this.mAudioExtractorCompositor = r1;
        insertMediaExtractor(this.mUri, r1);
        this.mAudioExtractorCompositor.makeCurrent(this.mUri.toString());
        return this.mAudioExtractorCompositor;
    }

    public int getCompositorSize() {
        ArrayList<String> r0 = this.mVideoPaths;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.size();
    }

    public j getFilterMonitor() {
        return this.mFilterMonitor;
    }

    @Override // com.ycloud.svplayer.UriSource, com.ycloud.svplayer.MediaSource
    public MediaExtractor getVideoExtractor() throws IOException {
        MediaExtractorCompositor r0 = this.mVideoExtractorCompositor;
        if (r0 == null) goto L5;
        r0.release();
        this.mVideoExtractorCompositor = null;
    L5:
        MediaExtractorCompositor r1 = new MediaExtractorCompositor(0);
        this.mVideoExtractorCompositor = r1;
        insertMediaExtractor(this.mUri, r1);
        this.mVideoExtractorCompositor.makeCurrent(this.mUri.toString());
        return this.mVideoExtractorCompositor;
    }

    protected boolean refreshMediaExtractors(ArrayList<String> r4, ArrayList<Integer> r5, boolean r6) {
        int r7 = 0;
        if (r4 != null) goto L5;
        return false;
    L5:
        this.mVideoPaths = r4;
        Iterator<String> r8 = r4.iterator();     // Catch: IOException -> L24
    L7:
        if (r8.hasNext() == false) goto L35;
        String r0 = r8.next();     // Catch: IOException -> L24
        if (this.mVideoExtractorCompositor == null) goto L17;
        insertMediaExtractor(Uri.parse(r0), this.mVideoExtractorCompositor);     // Catch: IOException -> L24
        if (r5 == null) goto L17;
        if (r7 >= r5.size()) goto L17;
        refreshTimeRangeByTransitionDuration(r5.get(r7), r0, this.mVideoExtractorCompositor);     // Catch: IOException -> L24
    L17:
        if (this.mAudioExtractorCompositor == null) goto L23;
        insertMediaExtractor(Uri.parse(r0), this.mAudioExtractorCompositor);     // Catch: IOException -> L24
        if (r5 == null) goto L23;
        if (r7 >= r5.size()) goto L23;
        refreshTimeRangeByTransitionDuration(r5.get(r7), r0, this.mAudioExtractorCompositor);     // Catch: IOException -> L24
    L23:
        r7 = r7 + 1;
        goto L7
    L35:
        return true;
    L24:
        e = move-exception;
        e.printStackTrace();
        return true;
    }
}
