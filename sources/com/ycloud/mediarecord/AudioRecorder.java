package com.ycloud.mediarecord;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Message;
import com.facebook.ads.AdError;
import com.ycloud.api.videorecord.j;
import com.ycloud.common.e;
import com.ycloud.mediarecord.audio.IPcmFrameListener;
import com.ycloud.toolbox.file.a;
import com.ycloud.toolbox.log.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class AudioRecorder {
    private static final String RAW_AUDIO_FILE = null;
    public static final String TAG = "AudioRecorder";
    private static int audioFormat = 2;
    private static int channelConfig = 12;
    private static int sampleRateInHz = 44100;
    private AudioRecord audioRecord;
    private int audioSource;
    private int bufferSizeInBytes;
    private boolean isRecording;
    private IPcmFrameListener mAudioDataListener;
    private String mAudioPath;
    private e mAudioRecordThread;
    private j mInfoErrorListener;
    private boolean mIsPaused;
    private j mrListener;
    private final Handler myHandler;

    private static class MyHandler extends Handler {
        private final WeakReference<AudioRecorder> mr;

        public MyHandler(AudioRecorder r2) {
            this.mr = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            r4.getData();
            int r0 = r4.what;
            AudioRecorder r1 = this.mr.get();
            if (r1 != null) goto L6;
            return;
        L6:
            if (r0 != 3000) goto L8;
            AudioRecorder.access$000(r1);
            j r2 = AudioRecorder.access$700(r1);
            int r3 = 5;
            String r5 = "error ";
        L12:
            r2.onVideoRecordError(r3, r5);
        L13:
            super.handleMessage(r4);
            return;
        L8:
            if (r0 != 3001) goto L13;
            AudioRecorder.access$102(r1, false);
            AudioRecorder.access$000(r1);
            r2 = AudioRecorder.access$700(r1);
            r3 = 4;
            r5 = "";
            goto L12
        }
    }

    static {
        RAW_AUDIO_FILE = a.l() + File.separator + "raw.wav";
    }

    public AudioRecorder() {
        this.audioSource = 1;
        this.mAudioPath = a.l() + File.separator + "audio.wav";
        this.mAudioRecordThread = null;
        this.mIsPaused = false;
        this.mInfoErrorListener = null;
        this.mAudioDataListener = null;
        this.mrListener = new AnonymousClass1(this);
        this.myHandler = new MyHandler(this);
        c.j(this, "[audio]AudioRecorder.AudioRecorder constructor!!!");
        this.bufferSizeInBytes = AudioRecord.getMinBufferSize(sampleRateInHz, channelConfig, audioFormat);
    }

    static /* synthetic */ void access$000(AudioRecorder r0) {
        r0.releaseRecorder();
    }

    static /* synthetic */ boolean access$102(AudioRecorder r0, boolean r1) {
        r0.isRecording = r1;
        return r1;
    }

    static /* synthetic */ j access$200(AudioRecorder r0) {
        return r0.mInfoErrorListener;
    }

    static /* synthetic */ void access$300(AudioRecorder r0) {
        r0.writeDateTOFile();
    }

    static /* synthetic */ String access$400() {
        return RAW_AUDIO_FILE;
    }

    static /* synthetic */ String access$500(AudioRecorder r0) {
        return r0.mAudioPath;
    }

    static /* synthetic */ void access$600(AudioRecorder r0, String r1, String r2) {
        r0.copyWaveFile(r1, r2);
    }

    static /* synthetic */ j access$700(AudioRecorder r0) {
        return r0.mrListener;
    }

    private void close() {
        StringBuilder r0 = new StringBuilder();
        r0.append("[audio] AudioRecord close begin, audioRecord=null:");
        if (this.audioRecord != null) goto L5;
        String r1 = "y";
    L6:
        r0.append(r1);
        c.j(this, r0.toString());
        AudioRecord r2 = this.audioRecord;
        if (r2 == null) goto L10;
        this.isRecording = false;
        r2.stop();
        this.audioRecord.release();
        this.audioRecord = null;
        c.j(this, "[audio] AudioRecord close end");
    L10:
        if (this.mAudioRecordThread == null) goto L13;
        c.j(this, "[audio] mAudioRecordThread release begin");
        this.mAudioRecordThread.d();
        c.j(this, "[audio] mAudioRecordThread release end");
        return;
    L13:
        return;
    L5:
        r1 = "n";
        goto L6
    }

    private void copyWaveFile(String r14, String r15) {
        int r0 = sampleRateInHz;
        long r7 = r0;
        long r10 = ((r0 * 16) * 2) / 8;
        byte[] r1 = new byte[this.bufferSizeInBytes];
        FileInputStream r12 = new FileInputStream(r14);     // Catch: IOException -> L9 Throwable -> L11
        FileOutputStream r16 = new FileOutputStream(r15);     // Catch: IOException -> L9 Throwable -> L11
        long r3 = r12.getChannel().size();     // Catch: IOException -> L9 Throwable -> L11
        writeWaveFileHeader(r16, r3, r3 + 36, r7, 2, r10);     // Catch: IOException -> L9 Throwable -> L11
    L5:
        if (r12.read(r1) == (-1)) goto L7;
        r16.write(r1);     // Catch: IOException -> L9 Throwable -> L11
        goto L5
    L7:
        r12.close();     // Catch: IOException -> L9 Throwable -> L11
        r16.close();     // Catch: IOException -> L9 Throwable -> L11
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
    }

    private void releaseRecorder() {
        this.mAudioRecordThread = null;
        close();
    }

    private void writeDateTOFile() {
        byte[] r0 = new byte[this.bufferSizeInBytes];
        File r2 = new File(RAW_AUDIO_FILE);     // Catch: Exception -> L8
        if (r2.exists() == false) goto L6;
        r2.delete();     // Catch: Exception -> L8
    L6:
        FileOutputStream r3 = new FileOutputStream(r2);     // Catch: Exception -> L8
    L11:
        if (this.isRecording == false) goto L24;
        if (this.mIsPaused == true) goto L11;
        if ((-3) == this.audioRecord.read(r0, 0, this.bufferSizeInBytes)) goto L21;
        if (r3 == null) goto L21;
        r3.write(r0);     // Catch: IOException -> L19
    L19:
        e = move-exception;
        e.printStackTrace();
    L21:
        IPcmFrameListener r4 = this.mAudioDataListener;
        if (r4 == null) goto L11;
        r4.onGetPcmFrame(r0, this.bufferSizeInBytes);
        goto L11
    L24:
        if (r3 == null) goto L44;
        r3.close();     // Catch: IOException -> L27
        return;
    L27:
        e = move-exception;
        e.printStackTrace();
        this.myHandler.sendMessage(this.myHandler.obtainMessage(3000, e));
        return;
    L44:
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        Handler r5 = this.myHandler;
        r5.sendMessage(r5.obtainMessage(3000, e));
        r3 = null;
        goto L11
    }

    private void writeWaveFileHeader(FileOutputStream r16, long r17, long r19, long r21, int r23, long r24) throws IOException {
        r16.write(new byte[]{82, 73, 70, 70, (byte) (r19 & 255), (byte) ((r19 >> 8) & 255), (byte) ((r19 >> 16) & 255), (byte) ((r19 >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, (byte) r23, 0, (byte) (r21 & 255), (byte) ((r21 >> 8) & 255), (byte) ((r21 >> 16) & 255), (byte) ((r21 >> 24) & 255), (byte) (r24 & 255), (byte) ((r24 >> 8) & 255), (byte) ((r24 >> 16) & 255), (byte) ((r24 >> 24) & 255), 4, 0, 16, 0, 100, 97, 116, 97, (byte) (r17 & 255), (byte) ((r17 >> 8) & 255), (byte) ((r17 >> 16) & 255), (byte) ((r17 >> 24) & 255)}, 0, 44);
    }

    public boolean getRecordState() {
        return this.isRecording;
    }

    public void pauseRecord(boolean r2) {
        c.j(this, "[audio] pauseRecord");
        this.mIsPaused = r2;
    }

    public void setAudioRawDataListener(IPcmFrameListener r1) {
        this.mAudioDataListener = r1;
    }

    public void setInfoErrorListener(j r1) {
        this.mInfoErrorListener = r1;
    }

    public void setOutputFile(String r1) {
        this.mAudioPath = r1;
    }

    public boolean startRecord() {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
            	at java.base/java.util.Objects.checkIndex(Unknown Source)
            	at java.base/java.util.ArrayList.get(Unknown Source)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            this = this;
            java.lang.String r0 = "[audio] AudioRecorder.startRecord exception: "
            java.lang.String r1 = "[audio]AudioRecorder.startRecord begin!!!"
            com.ycloud.toolbox.log.c.j(r9, r1)
            r1 = 0
            android.media.AudioRecord r2 = r9.audioRecord     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            if (r2 != 0) goto L1e
            android.media.AudioRecord r2 = new android.media.AudioRecord     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            int r4 = r9.audioSource     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            int r5 = com.ycloud.mediarecord.AudioRecorder.sampleRateInHz     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            int r6 = com.ycloud.mediarecord.AudioRecorder.channelConfig     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            int r7 = com.ycloud.mediarecord.AudioRecorder.audioFormat     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            int r8 = r9.bufferSizeInBytes     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            r9.audioRecord = r2     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
        L1e:
            android.media.AudioRecord r2 = r9.audioRecord     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            r2.startRecording()     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            r2 = 1
            r9.isRecording = r2     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            com.ycloud.common.e r3 = new com.ycloud.common.e     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            java.lang.String r4 = "mVideoFramePushThread"
            r3.<init>(r4)     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            r9.mAudioRecordThread = r3     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            com.ycloud.mediarecord.AudioRecorder$2 r4 = new com.ycloud.mediarecord.AudioRecorder$2     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            r4.<init>(r9)     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            r3.c(r4)     // Catch: java.lang.Exception -> L3d java.lang.IllegalStateException -> L58
            java.lang.String r0 = "[audio]AudioRecorder.startRecord success!!!"
            com.ycloud.toolbox.log.c.j(r9, r0)
            return r2
        L3d:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
        L43:
            r3.append(r0)
            java.lang.String r0 = r2.toString()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.ycloud.toolbox.log.c.e(r9, r0)
            r2.printStackTrace()
            return r1
        L58:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ycloud.mediarecord.AudioRecorder.startRecord():boolean");
    }

    public boolean stopRecord() {
        c.j(this, "[audio] stopRecord begin");
        close();     // Catch: Exception -> L6 IllegalStateException -> L10
        this.myHandler.sendEmptyMessage(AdError.MEDIATION_ERROR_CODE);     // Catch: Exception -> L6 IllegalStateException -> L10
        c.j(this, "[audio] stopRecord end");
        return true;
    L10:
        e = e;
        StringBuilder r3 = new StringBuilder();
    L8:
        r3.append("[audio] stopRecord exeption: ");
        r3.append(e.toString());
        c.e(this, r3.toString());
        e.printStackTrace();
        return false;
    L6:
        e = e;
        r3 = new StringBuilder();
        goto L8
    }
}
