package com.yy.hiyo.record;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.mediation.MaxErrorCodes;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.service.y;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.f0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s;
import com.yy.base.utils.w1;
import com.yy.hiyo.record.base.AudioDownloadInfo;
import com.yy.hiyo.record.base.AudioPlayInfo;
import com.yy.hiyo.record.base.AudioRecordInfo;
import com.yy.hiyo.record.base.AudioUploadInfo;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class k extends com.yy.framework.core.k implements com.yy.hiyo.record.base.b, o.c {
    private AudioRecordInfo a;
    private h b;
    private AudioPlayInfo c;
    private b d;
    private final l f;
    private final o g;
    private final LruCache<String, String> h;
    private volatile Boolean i;
    private final com.yy.base.event.kvo.helper.a j;

    class a implements Runnable {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            k r0 = this.a;
            AudioUploadInfo r1 = r0.j2(k.tO(r0).getLocalId());
            k.tO(this.a).setUploadInfo(r1);
            k.vO(this.a).e(k.uO(this.a, r1), r1);
        }
    }

    public k(com.yy.framework.core.m r2) {
        super(r2);
        this.h = new LruCache(1000);
        this.i = null;
        this.j = new com.yy.base.event.kvo.helper.a(this);
        this.f = new l();
        this.g = new o(this);
    }

    static /* synthetic */ AudioRecordInfo tO(k r0) {
        return r0.a;
    }

    static /* synthetic */ String uO(k r0, Object r1) {
        return r0.yO(r1);
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a vO(k r0) {
        return r0.j;
    }

    private AudioPlayInfo wO(String r3) {
        AudioPlayInfo r0 = new AudioPlayInfo();
        r0.isProgress = true;
        r0.setRecordId(r3);
        if (r3.startsWith("http") == false) goto L5;
        r0.setRecordUrl(r3);
    L6:
        return r0;
    L5:
        r0.setLocalId(r3);
        goto L6
    }

    private AudioRecordInfo xO(String r3, String r4, int r5) {
        AudioRecordInfo r0 = new AudioRecordInfo();
        if (r5 <= 0) goto L5;
        com.yy.hiyo.record.base.c r1 = new com.yy.hiyo.record.base.c();
        r1.g = r5;
        r0.setOption(r1);
    L5:
        r0.setBusiness(r3);
        r0.setSubBusiness(r4);
        r0.setLocalId(com.yy.appbase.record.a.a(r3, r4));
        return r0;
    }

    private String yO(Object r3) {
        return r3.getClass().getName() + r3.hashCode();
    }

    private void zO(String r4) {
        com.yy.base.logger.m.l("RecordController", "playWithUrl url: %s", new Object[]{r4});
        File r0 = com.yy.hiyo.record.a.f(r4).d(r4);
        if (r0 != null) goto L5;
    L7:
        this.c.setState(AudioPlayInfo.State.DOWNLOADING);
        AudioDownloadInfo r5 = N0(r4);
        this.j.e(yO(r5), r5);
        return;
    L5:
        if (r0.exists() == false) goto L7;
        this.c.setFilePath(r0.getAbsolutePath());
        this.d.w();
    }

    @Override // com.yy.hiyo.record.base.b
    public int BI() {
        if (com.yy.appbase.permission.helper.e.z(getActivity()) == true) goto L7;
        return 2;
    L7:
        if (this.i != null) goto L9;
    L11:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AUDIO_RECORD_CONFIG);
        if ((r0 instanceof f0) == false) goto L23;
        f0 r1 = (f0) r0;
        if (r1.b() == true) goto L18;
    L15:
        this.i = Boolean.TRUE;
        return 3;
    L18:
        if (r1.c(com.yy.appbase.account.b.n()) == true) goto L15;
        if (r1.d(CommonHttpHeader.getDeviceType()) == true) goto L15;
    L23:
        this.i = Boolean.FALSE;
        return 1;
    L9:
        if (this.i.booleanValue() == false) goto L11;
        return 3;
    }

    @Override // com.yy.hiyo.record.base.b
    public void Er(@NonNull AudioPlayInfo r7) {
        com.yy.base.logger.m.l("RecordController", "resumePlayRecord AudioPlayInfo: %s", new Object[]{r7});
        AudioPlayInfo r1 = this.c;
        if (r7 == r1) goto L14;
        Object[] r4 = new Object[4];
        String r5 = "";
        if (r1 != null) goto L7;
        String r2 = "";
    L8:
        r4[0] = r2;
        AudioPlayInfo r3 = this.c;
        if (r3 == null) goto L12;
        r5 = r3.getLocalId();
    L12:
        r4[1] = r5;
        r4[2] = r7.getRecordUrl();
        r4[3] = r7.getLocalId();
        com.yy.base.logger.m.l("RecordController", "resumePlayRecord is not playing infoplaying's recordUrl: %s, playing's localId: %s, recordUrl: %s, localId: %s", r4);
        r7.error = new com.yy.hiyo.record.base.a(201, "can resume play, for the info is not current playing");
        r7.setState(AudioPlayInfo.State.ERROR);
        return;
    L7:
        r2 = r1.getRecordUrl();
        goto L8
    L14:
        b r8 = this.d;
        if (r8 == null) goto L18;
        r8.y();
        return;
    }

    @Override // com.yy.hiyo.record.base.b
    public AudioDownloadInfo N0(@NonNull String r4) {
        com.yy.base.logger.m.l("RecordController", "downloadRecord recordUrl: %s", new Object[]{r4});
        AudioDownloadInfo r0 = new AudioDownloadInfo();
        r0.setUrl(r4);
        this.f.h(r0);
        return r0;
    }

    @Override // com.yy.hiyo.record.o.c
    public y Pp() {
        return (y) getServiceManager().U(y.class);
    }

    @Override // com.yy.hiyo.record.base.b
    public void QH(@NonNull AudioRecordInfo r6) {
        com.yy.base.logger.m.l("RecordController", "cancelRecord AudioRecordInfo: %s", new Object[]{r6});
        AudioRecordInfo r1 = this.a;
        if (r6 == r1) goto L6;
        com.yy.base.logger.m.l("RecordController", "cancelRecord is not recording inforecording's business: %s, recording's subBusiness: %s, business: %s, subBusiness: %s", new Object[]{r1.getBusiness(), this.a.getSubBusiness(), r6.getBusiness(), r6.getSubBusiness()});
        r6.error = new com.yy.hiyo.record.base.a(100, "can not cancel record, for the info is not current recording");
        r6.setState(AudioRecordInfo.State.ERROR);
        return;
    L6:
        h r7 = this.b;
        if (r7 != null) goto L9;
    L11:
        com.yy.base.logger.m.l("RecordController", "cancelRecord,  is not recording can not cancel", new Object[0]);
        return;
    L9:
        if (r7.v() == false) goto L11;
        this.b.r();
    }

    @Override // com.yy.hiyo.record.base.b
    public void VN(@NonNull AudioRecordInfo r7, boolean r8) {
        com.yy.base.logger.m.l("RecordController", "stopRecord AudioRecordInfo: %s, upload: %s", new Object[]{r7, Boolean.valueOf(r8)});
        AudioRecordInfo r1 = this.a;
        if (r7 == r1) goto L6;
        com.yy.base.logger.m.l("RecordController", "stopRecord is not recording inforecording's business: %s, recording's subBusiness: %s, business: %s, subBusiness: %s", new Object[]{r1.getBusiness(), this.a.getSubBusiness(), r7.getBusiness(), r7.getSubBusiness()});
        r7.error = new com.yy.hiyo.record.base.a(101, "can not stop or upload record, for the info is not current recording");
        r7.setState(AudioRecordInfo.State.ERROR);
        return;
    L6:
        h r0 = this.b;
        if (r0 != null) goto L9;
    L11:
        com.yy.base.logger.m.l("RecordController", "stopRecord, is not recording can not stop", new Object[0]);
        return;
    L9:
        if (r0.v() == false) goto L11;
        r7.isUpload = r8;
        this.b.z();
    }

    @Override // com.yy.hiyo.record.base.b
    public void XM(@NonNull AudioPlayInfo r7) {
        com.yy.base.logger.m.l("RecordController", "stopPlayRecord AudioPlayInfo: %s", new Object[]{r7});
        AudioPlayInfo r1 = this.c;
        if (r7 == r1) goto L14;
        Object[] r4 = new Object[4];
        String r5 = "";
        if (r1 != null) goto L7;
        String r2 = "";
    L8:
        r4[0] = r2;
        AudioPlayInfo r3 = this.c;
        if (r3 == null) goto L12;
        r5 = r3.getLocalId();
    L12:
        r4[1] = r5;
        r4[2] = r7.getRecordUrl();
        r4[3] = r7.getLocalId();
        com.yy.base.logger.m.l("RecordController", "stopPlayRecord is not playing infoplaying's recordUrl: %s, playing's localId: %s, recordUrl: %s, localId: %s", r4);
        r7.error = new com.yy.hiyo.record.base.a(201, "can stop play, for the info is not current playing");
        r7.setState(AudioPlayInfo.State.ERROR);
        return;
    L7:
        r2 = r1.getRecordUrl();
        goto L8
    L14:
        b r8 = this.d;
        if (r8 == null) goto L18;
        r8.A();
        return;
    }

    @Override // com.yy.hiyo.record.base.b
    @NonNull
    public AudioPlayInfo e0(String r7) throws IllegalArgumentException {
        com.yy.base.logger.m.l("RecordController", "playRecord recordId: %s", new Object[]{r7});
        if (TextUtils.isEmpty(r7) == true) goto L30;
        b r0 = this.d;
        AudioPlayInfo r3 = this.c;
        if (r0 != null) goto L7;
    L10:
        AudioPlayInfo r8 = wO(r7);
        h r1 = this.b;
        if (r1 != null) goto L13;
    L16:
        this.c = r8;
        this.d = b.m(r8);
        if (TextUtils.isEmpty(this.c.getRecordUrl()) == true) goto L20;
        String r9 = this.c.getRecordUrl();
    L19:
        zO(r9);
    L28:
        return this.c;
    L20:
        r9 = this.h.get(this.c.getLocalId());
        if (TextUtils.isEmpty(r9) == false) goto L19;
        String r10 = com.yy.appbase.record.a.d(this.c.getLocalId());
        if (w1.j0(r10) == false) goto L26;
        this.c.setFilePath(r10);
        this.d.w();
        goto L28
    L26:
        this.c.error = new com.yy.hiyo.record.base.a(210, "can not found audio for localId: " + this.c.getLocalId());
        this.c.setState(AudioPlayInfo.State.ERROR);
        goto L28
    L13:
        if (r1.v() == false) goto L16;
        com.yy.base.logger.m.d("RecordController", "is recording, can not play audio", new Object[0]);
        r8.error = new com.yy.hiyo.record.base.a(203, " is recording, can not play audio");
        r8.setState(AudioPlayInfo.State.ERROR);
        return r8;
    L7:
        if (r0.q() == false) goto L10;
        if (r3 == null) goto L10;
        r0.A();
        r3.error = new com.yy.hiyo.record.base.a(202, "be forced to stop by start play other record");
        r3.setState(AudioPlayInfo.State.ERROR);
        goto L10
    L30:
        throw new IllegalArgumentException("playRecord recordId must not be empty!");
    }

    @Override // com.yy.hiyo.record.base.b
    public AudioUploadInfo j2(String r4) {
        com.yy.base.logger.m.l("RecordController", "uploadRecord localId: %s", new Object[]{r4});
        AudioUploadInfo r0 = new AudioUploadInfo();
        r0.setLocalId(r4);
        r0.setUrlPath(com.yy.appbase.record.a.h(r4));
        r0.setFilePath(com.yy.appbase.record.a.d(r4));
        this.g.l(r0);
        this.j.e(yO(r0), r0);
        return r0;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r1) {
        super.notify(r1);
        int r2 = r1.a;
    }

    @Override // com.yy.hiyo.record.base.b
    public void oh(@NonNull AudioPlayInfo r8) {
        com.yy.base.logger.m.l("RecordController", "pausePlayRecord AudioPlayInfo: %s, mCurPlayInfo: %s", new Object[]{r8, this.c});
        AudioPlayInfo r1 = this.c;
        if (r8 == r1) goto L14;
        Object[] r5 = new Object[4];
        String r6 = "";
        if (r1 != null) goto L7;
        String r2 = "";
    L8:
        r5[0] = r2;
        AudioPlayInfo r3 = this.c;
        if (r3 == null) goto L12;
        r6 = r3.getLocalId();
    L12:
        r5[1] = r6;
        r5[2] = r8.getRecordUrl();
        r5[3] = r8.getLocalId();
        com.yy.base.logger.m.l("RecordController", "pausePlayRecord is not playing infoplaying's recordUrl: %s, playing's localId: %s, recordUrl: %s, localId: %s", r5);
        r8.error = new com.yy.hiyo.record.base.a(CrashConfig.DEFAULT_MAX_NO_OF_LINES, "can pause play, for the info is not current playing");
        r8.setState(AudioPlayInfo.State.ERROR);
        return;
    L7:
        r2 = r1.getRecordUrl();
        goto L8
    L14:
        b r9 = this.d;
        if (r9 == null) goto L18;
        r9.v();
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = AudioDownloadInfo.class, thread = 2)
    public void onAudioDownloadStateChanged(com.yy.base.event.kvo.b r4) {
        AudioDownloadInfo.State r0 = (AudioDownloadInfo.State) r4.o();
        AudioDownloadInfo r5 = (AudioDownloadInfo) r4.t();
        String r1 = r5.getUrl();
        if (r0 != AudioDownloadInfo.State.CANCEL) goto L5;
    L16:
        this.j.b(yO(r5));
        AudioPlayInfo r6 = this.c;
        if (r6 != null) goto L19;
        return;
    L19:
        if (r1.equals(r6.getRecordUrl()) == false) goto L28;
        AudioPlayInfo r7 = this.c;
        r7.error = new com.yy.hiyo.record.base.a(MaxErrorCodes.NO_FILL, "download record failed");
        AudioPlayInfo r8 = this.c;
        AudioPlayInfo.State r2 = AudioPlayInfo.State.DOWNLOAD_FAILED;
    L21:
        r8.setState(r2);
        return;
    L28:
        return;
    L5:
        if (r0 == AudioDownloadInfo.State.FAILED) goto L16;
        if (r0 != AudioDownloadInfo.State.COMPLETE) goto L23;
        this.j.b(yO(r5));
        if (this.d == null) goto L24;
        AudioPlayInfo r3 = this.c;
        if (r3 != null) goto L14;
        return;
    L14:
        if (r1.equals(r3.getRecordUrl()) == false) goto L26;
        this.c.setFilePath(r5.getFilePath());
        this.d.w();
        r8 = this.c;
        r2 = AudioPlayInfo.State.DOWNLOAD_SUCCESS;
        goto L21
    L26:
        return;
    L24:
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = AudioRecordInfo.class, thread = 2)
    public void onAudioRecordStateChanged(com.yy.base.event.kvo.b r3) {
        if (r3.i() == false) goto L5;
        return;
    L5:
        AudioRecordInfo.State r0 = (AudioRecordInfo.State) r3.o();
        AudioRecordInfo r4 = (AudioRecordInfo) r3.t();
        if (r0 == AudioRecordInfo.State.UPLOADING) goto L8;
        return;
    L8:
        if (r4.isUpload == false) goto L12;
        u.q(new a(this));
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = AudioUploadInfo.class)
    public void onAudioUploadStateChanged(com.yy.base.event.kvo.b r6) {
        AudioUploadInfo.State r0 = (AudioUploadInfo.State) r6.o();
        AudioUploadInfo r7 = (AudioUploadInfo) r6.t();
        String r1 = r7.getFilePath();
        com.yy.base.logger.m.l("RecordController", "onAudioUploadStateChanged AudioDownloadInfo: %s, state: %s", new Object[]{Integer.valueOf(r7.hashCode()), r0});
        if (r0 != AudioUploadInfo.State.CANCEL) goto L5;
    L14:
        this.j.b(yO(r7));
        AudioRecordInfo r8 = this.a;
        if (r8 != null) goto L17;
        return;
    L17:
        if (r1.equals(r8.getFilePath()) == false) goto L25;
        AudioRecordInfo r9 = this.a;
        AudioRecordInfo.State r2 = AudioRecordInfo.State.UPLOAD_FAILED;
    L19:
        r9.setState(r2);
        return;
    L25:
        return;
    L5:
        if (r0 == AudioUploadInfo.State.FAILED) goto L14;
        if (r0 != AudioUploadInfo.State.COMPLETE) goto L21;
        this.j.b(yO(r7));
        this.h.put(r7.getLocalId(), r7.getUrl());
        AudioRecordInfo r3 = this.a;
        if (r3 != null) goto L12;
        return;
    L12:
        if (r1.equals(r3.getFilePath()) == false) goto L23;
        this.a.setRecordUrl(r7.getUrl());
        r9 = this.a;
        r2 = AudioRecordInfo.State.UPLOAD_SUCCESS;
        goto L19
    L23:
        return;
    }

    @Override // com.yy.hiyo.record.base.b
    public void ru(@NonNull AudioDownloadInfo r4) {
        com.yy.base.logger.m.l("RecordController", "cancelDownloadRecord AudioDownloadInfo: %s", new Object[]{r4});
        this.f.g(r4);
    }

    @Override // com.yy.hiyo.record.base.b
    @Nullable
    public AudioRecordInfo zG(String r8, String r9, int r10) throws IllegalArgumentException {
        com.yy.base.logger.m.l("RecordController", "startRecord business: %s, subBusiness: %s, maxDuration: %s", new Object[]{r8, r9, Integer.valueOf(r10)});
        if (BI() == 1) goto L7;
        com.yy.base.logger.m.d("RecordController", "startRecord is not support to record", new Object[0]);
        return null;
    L7:
        if (TextUtils.isEmpty(r8) == true) goto L24;
        if (TextUtils.isEmpty(r9) == true) goto L24;
        h r1 = this.b;
        if (r1 == null) goto L19;
        if (r1.v() == false) goto L19;
        AudioRecordInfo r2 = this.a;
        if (r2 == null) goto L19;
        com.yy.base.logger.m.l("RecordController", "startRecord is recording and can not start anther recorder, recording's business: %s, recording's subBusiness: %s, business: %s, subBusiness: %s", new Object[]{r2.getBusiness(), this.a.getSubBusiness(), r8, r9});
        return null;
    L19:
        if (this.a == null) goto L21;
        this.j.b(AudioRecordInfo.class.getName());
    L21:
        AudioRecordInfo r11 = xO(r8, r9, r10);
        this.a = r11;
        r11.isProgress = true;
        this.j.d(r11);
        this.b = h.s(this.a);
        String r12 = com.yy.appbase.record.a.d(this.a.getLocalId());
        s.b(r12);
        this.a.setFilePath(r12);
        this.b.y();
        return this.a;
    L24:
        throw new IllegalArgumentException("business or subBusiness must not be empty!");
    }
}
