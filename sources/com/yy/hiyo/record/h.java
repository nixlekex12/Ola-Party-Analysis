package com.yy.hiyo.record;

import android.media.MediaRecorder;
import android.os.FileObserver;
import android.text.TextUtils;
import com.ycloud.mediarecord.AudioRecorder;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s;
import com.yy.hiyo.record.base.AudioRecordInfo;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class h {
    private MediaRecorder a;
    private AudioRecordInfo b;
    private volatile boolean c;
    private volatile boolean d;
    private long e;
    private com.yy.base.taskexecutor.j f;
    private Runnable g;
    private Runnable h;
    private MediaRecorder.OnErrorListener i;
    private MediaRecorder.OnInfoListener j;

    class a implements Runnable {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.a(this.a) != null) goto L5;
            return;
        L5:
            if (h.a(this.a).isProgress == true) goto L7;
            return;
        L7:
            if (h.b(this.a) != null) goto L9;
            return;
        L9:
            if (h.a(this.a).getState() != AudioRecordInfo.State.START) goto L15;
            h.a(this.a).setDecibel(h.f(this.a));
            h.a(this.a).setTime(Math.abs(System.currentTimeMillis() - h.g(this.a)));
            h.i(this.a).execute(this, 500);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.j(this.a);
        }
    }

    class c implements MediaRecorder.OnErrorListener {
        final /* synthetic */ h a;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                h.n(this.a.a);
                h.b(this.a.a).release();
                h.o(this.a.a, false);
            }
        }

        c(h r1) {
            this.a = r1;
        }

        @Override // android.media.MediaRecorder.OnErrorListener
        public void onError(MediaRecorder r3, int r4, int r5) {
            com.yy.base.logger.m.d(AudioRecorder.TAG, "MediaRecorder.OnErrorListener#onError some error in MediaRecorder with what: %s, extra: %s, isRecording: %s", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Boolean.valueOf(h.k(this.a))});
            if (h.a(this.a) == null) goto L6;
            h.m(this.a, 150, "some error in MediaRecorder with what: " + r4);
        L6:
            if (h.k(this.a) == false) goto L9;
            h.i(this.a).execute(new a(this), 0);
            return;
        }
    }

    class d implements MediaRecorder.OnInfoListener {
        final /* synthetic */ h a;

        d(h r1) {
            this.a = r1;
        }

        @Override // android.media.MediaRecorder.OnInfoListener
        public void onInfo(MediaRecorder r4, int r5, int r6) {
            com.yy.base.logger.m.l(AudioRecorder.TAG, "MediaRecorder.OnInfoListener#onInfo, what: %s, extra: %s, isRecording: %s", new Object[]{Integer.valueOf(r5), Integer.valueOf(r6), Boolean.valueOf(h.k(this.a))});
            if (r5 == 800) goto L5;
            return;
        L5:
            if (h.a(this.a) == null) goto L9;
            com.yy.base.logger.m.l(AudioRecorder.TAG, "record max duration, auto stop and upload", new Object[0]);
            h.a(this.a).isUpload = true;
            this.a.z();
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ h a;

        e(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
        L15:
            e = e;
            com.yy.base.logger.m.c(AudioRecorder.TAG, "startRecord exception", e, new Object[0]);
            h r0 = this.a;
            int r1 = 152;
            StringBuilder r4 = new StringBuilder();
            String r5 = "IOException happen when start record, ";
        L17:
            r4.append(r5);
            r4.append(e.getMessage());
            h.m(r0, r1, r4.toString());
            h.l(this.a, false);
            return;
        L13:
            e = e;
            com.yy.base.logger.m.c(AudioRecorder.TAG, "startRecord exception", e, new Object[0]);
            r0 = this.a;
            r1 = 153;
            r4 = new StringBuilder();
            r5 = "IllegalStateException,  happen when start record, maybe is already recording in use by another app.";
        L11:
            e = e;
            com.yy.base.logger.m.c(AudioRecorder.TAG, "startRecord exception", e, new Object[0]);
            r0 = this.a;
            r1 = 154;
            r4 = new StringBuilder();
            r5 = "Exception happen when start record ";
            goto L17
        L4:
            if (h.a(this.a).getState() == AudioRecordInfo.State.NONE) goto L7;
            com.yy.base.logger.m.l(AudioRecorder.TAG, "startRecord isRecording: %s, state: %s", new Object[]{Boolean.valueOf(h.k(this.a)), h.a(this.a).getState()});     // Catch: Exception -> L11 IllegalStateException -> L13 IOException -> L15
            return;
        L7:
            h r3 = this.a;     // Catch: Exception -> L11 IllegalStateException -> L13 IOException -> L15
            h.c(r3, h.a(r3));     // Catch: Exception -> L11 IllegalStateException -> L13 IOException -> L15
            h.b(this.a).prepare();     // Catch: Exception -> L11 IllegalStateException -> L13 IOException -> L15
            h.b(this.a).start();     // Catch: Exception -> L11 IllegalStateException -> L13 IOException -> L15
            h.h(this.a, System.currentTimeMillis());     // Catch: Exception -> L11 IllegalStateException -> L13 IOException -> L15
            h.a(this.a).setState(AudioRecordInfo.State.START);     // Catch: Exception -> L11 IllegalStateException -> L13 IOException -> L15
            if (h.a(this.a).isProgress == false) goto L20;
            h.i(this.a).execute(h.d(this.a), 500);     // Catch: Exception -> L11 IllegalStateException -> L13 IOException -> L15
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ h a;

        f(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.k(this.a) == true) goto L5;
            return;
        L5:
            h.n(this.a);
            h.b(this.a).release();
            h.a(this.a).setState(AudioRecordInfo.State.RELEASED);
            h.o(this.a, false);
            if (TextUtils.isEmpty(h.a(this.a).getFilePath()) == true) goto L9;
            s.e(h.a(this.a).getFilePath());
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ h a;

        class a extends FileObserver {
            final /* synthetic */ g a;

            a(g r1, String r2) {
                this.a = r1;
                super(r2);
            }

            @Override // android.os.FileObserver
            public void onEvent(int r4, String r5) {
                com.yy.base.logger.m.l(AudioRecorder.TAG, "event: %s, path: %s", new Object[]{Integer.valueOf(r4), r5});
                if (h.a(this.a.a) != null) goto L7;
                stopWatching();
                return;
            L7:
                if (r4 != 8) goto L9;
            L10:
                stopWatching();
                h.j(this.a.a);
                return;
            L9:
                if (r4 == 512) goto L10;
            }
        }

        g(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.k(this.a) == true) goto L5;
            return;
        L5:
            a r0 = new a(this, h.a(this.a).getFilePath());
            h.i(this.a).execute(h.e(this.a), 500);
            r0.startWatching();
            h.n(this.a);
            h.b(this.a).release();
            h.a(this.a).setState(AudioRecordInfo.State.RELEASED);
            h.o(this.a, false);
        }
    }

    private h(AudioRecordInfo r2) {
        this.g = new a(this);
        this.h = new b(this);
        this.i = new c(this);
        this.j = new d(this);
        this.b = r2;
        this.f = u.k();
        this.a = new MediaRecorder();
    }

    private void A() {
        com.yy.base.logger.m.l(AudioRecorder.TAG, "stopSafe", new Object[0]);
        MediaRecorder r1 = this.a;     // Catch: Exception -> L7
        if (r1 == null) goto L12;
        r1.setOnErrorListener(null);     // Catch: Exception -> L7
        this.a.setOnInfoListener(null);     // Catch: Exception -> L7
        this.a.setPreviewDisplay(null);     // Catch: Exception -> L7
        this.a.stop();     // Catch: Exception -> L7
        this.a.reset();     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.c(AudioRecorder.TAG, "stopSafe, catch Exception", e, new Object[0]);
    }

    static /* synthetic */ AudioRecordInfo a(h r0) {
        return r0.b;
    }

    static /* synthetic */ MediaRecorder b(h r0) {
        return r0.a;
    }

    static /* synthetic */ void c(h r0, AudioRecordInfo r1) throws IllegalStateException {
        r0.u(r1);
    }

    static /* synthetic */ Runnable d(h r0) {
        return r0.g;
    }

    static /* synthetic */ Runnable e(h r0) {
        return r0.h;
    }

    static /* synthetic */ int f(h r0) {
        return r0.p();
    }

    static /* synthetic */ long g(h r2) {
        return r2.e;
    }

    static /* synthetic */ long h(h r0, long r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ com.yy.base.taskexecutor.j i(h r0) {
        return r0.f;
    }

    static /* synthetic */ void j(h r0) {
        r0.t();
    }

    static /* synthetic */ boolean k(h r0) {
        return r0.c;
    }

    static /* synthetic */ boolean l(h r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void m(h r0, int r1, String r2) {
        r0.w(r1, r2);
    }

    static /* synthetic */ void n(h r0) {
        r0.A();
    }

    static /* synthetic */ void o(h r0, boolean r1) {
        r0.x(r1);
    }

    private int p() {
        MediaRecorder r0 = this.a;
        if (r0 == null) goto L7;
        double r1 = ((double) r0.getMaxAmplitude()) / ((double) 1);
        if (r1 <= 1.0d) goto L7;
        return (int) (Math.log10(r1) * 20.0d);
    L7:
        return 0;
    }

    private void q() {
        int r1 = (int) Math.abs(System.currentTimeMillis() - this.e);
        com.yy.base.logger.m.l(AudioRecorder.TAG, "calculateDuration duration: %s", new Object[]{Integer.valueOf(r1)});
        this.b.setTotalTime(r1);
        this.b.setState(AudioRecordInfo.State.COMPLETE);
    }

    public static h s(AudioRecordInfo r3) throws IllegalArgumentException {
        com.yy.base.logger.m.l(AudioRecorder.TAG, "createRecorder info: %s", new Object[]{r3});
        if (r3 == null) goto L13;
        if (TextUtils.isEmpty(r3.getBusiness()) == true) goto L11;
        if (TextUtils.isEmpty(r3.getSubBusiness()) == true) goto L11;
        return new h(r3);
    L11:
        throw new IllegalArgumentException("business or subBusiness must not be empty!");
    L13:
        throw new IllegalArgumentException("AudioPlayInfo must not be empty!");
    }

    private void t() {
        com.yy.base.logger.m.l(AudioRecorder.TAG, "fileFinish isFileFinish: %s, isRecording: %s", new Object[]{Boolean.valueOf(this.d), Boolean.valueOf(this.c)});
        this.f.a(this.h);
        this.d = true;
        if (this.c == true) goto L5;
        q();
    L5:
        this.b.setState(AudioRecordInfo.State.UPLOADING);
    }

    private void u(AudioRecordInfo r4) throws IllegalStateException {
        com.yy.hiyo.record.base.c r0 = r4.getOption();
        this.a.setAudioSource(r0.a);
        this.a.setOutputFormat(r0.b);
        this.a.setAudioEncoder(r0.c);
        this.a.setAudioSamplingRate(r0.d);
        this.a.setAudioChannels(r0.e);
        this.a.setAudioEncodingBitRate(r0.f);
        this.a.setMaxDuration(r0.g);
        this.a.setOnErrorListener(this.i);
        this.a.setOnInfoListener(this.j);
        this.a.setOutputFile(r4.getFilePath());
    }

    private void w(int r3, String r4) {
        AudioRecordInfo r0 = this.b;
        r0.error = new com.yy.hiyo.record.base.a(r3, r4);
        this.b.setState(AudioRecordInfo.State.ERROR);
    }

    private void x(boolean r2) {
        if (this.c == false) goto L8;
        if (r2 == true) goto L8;
        if (this.d == false) goto L8;
        q();
    L8:
        this.c = r2;
    }

    public void r() {
        com.yy.base.logger.m.l(AudioRecorder.TAG, "cancelRecord isRecording: %s， state: %s", new Object[]{Boolean.valueOf(this.c), this.b.getState()});
        if (this.c == true) goto L5;
        return;
    L5:
        if (this.b.getState() != AudioRecordInfo.State.START) goto L7;
    L9:
        long r2 = 1000;
        if (Math.abs(System.currentTimeMillis() - this.e) < 1000) goto L13;
        r2 = 0;
    L13:
        this.b.setState(AudioRecordInfo.State.CANCEL);
        this.f.execute(new f(this), r2);
        return;
    L7:
        if (this.b.getState() == AudioRecordInfo.State.NONE) goto L9;
    }

    public boolean v() {
        return this.c;
    }

    public void y() {
        com.yy.base.logger.m.l(AudioRecorder.TAG, "startRecord isRecording: %s", new Object[]{Boolean.valueOf(this.c)});
        if (TextUtils.isEmpty(this.b.getFilePath()) == false) goto L6;
        w(110, "filePath can not be empty");
        return;
    L6:
        x(true);
        this.e = System.currentTimeMillis();
        this.f.execute(new e(this), 0);
    }

    public void z() {
        com.yy.base.logger.m.l(AudioRecorder.TAG, "stopRecord isRecording: %s, state: %s", new Object[]{Boolean.valueOf(this.c), this.b.getState()});
        if (this.c == true) goto L5;
        return;
    L5:
        if (this.b.getState() != AudioRecordInfo.State.START) goto L7;
    L9:
        long r4 = Math.abs(System.currentTimeMillis() - this.e);
        if (r4 >= 1000) goto L13;
        com.yy.base.logger.m.l(AudioRecorder.TAG, "recording duration less then 1000ms， cancelStop, duration: %s", new Object[]{Long.valueOf(r4)});
        r();
        return;
    L13:
        this.b.setState(AudioRecordInfo.State.STOP);
        this.f.execute(new g(this), 0);
        return;
    L7:
        if (this.b.getState() == AudioRecordInfo.State.NONE) goto L9;
    }
}
