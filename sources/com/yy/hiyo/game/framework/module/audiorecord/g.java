package com.yy.hiyo.game.framework.module.audiorecord;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.record.base.AudioDownloadInfo;
import com.yy.hiyo.record.base.AudioPlayInfo;
import com.yy.hiyo.record.base.AudioRecordInfo;
import com.yy.hiyo.record.base.AudioUploadInfo;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class g extends k implements i {
    private j a;
    private AudioRecordInfo b;
    private AudioPlayInfo c;
    private final ConcurrentHashMap<String, AudioUploadInfo> d;
    private final ConcurrentHashMap<String, AudioDownloadInfo> f;
    com.yy.hiyo.game.framework.msg.controller.a g;
    private final com.yy.base.event.kvo.helper.a h;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ g b;

        a(g r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = g.zO(this.b, this.a);
            if (r0 == null) goto L9;
            String r1 = r0.optString("localId");
            if (TextUtils.isEmpty(r1) == false) goto L8;
            g.AO(this.b, "", 0, new Object[]{"errorCode", -1, "reason", "param of reqJson is illegal"});
            return;
        L8:
            g.BO(this.b, r1, ((com.yy.hiyo.record.base.b) this.b.getServiceManager().U(com.yy.hiyo.record.base.b.class)).j2(r1));
            return;
        L9:
            g.AO(this.b, "", 0, new Object[]{"errorCode", -1, "reason", "param of reqJson is illegal"});
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ g b;

        b(g r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = g.zO(this.b, this.a);
            if (r0 == null) goto L9;
            String r1 = r0.optString("recordId");
            if (g.CO(this.b) == null) goto L7;
            g.EO(this.b).b(AudioPlayInfo.class.getName());
        L7:
            g r2 = this.b;
            g.DO(r2, ((com.yy.hiyo.record.base.b) r2.getServiceManager().U(com.yy.hiyo.record.base.b.class)).e0(r1));
            g.EO(this.b).d(g.CO(this.b));
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ AudioPlayInfo b;
        final /* synthetic */ g c;

        c(g r1, String r2, AudioPlayInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = g.zO(this.c, this.a);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.optString("recordId").equals(this.b.getRecordId()) == false) goto L9;
            ((com.yy.hiyo.record.base.b) this.c.getServiceManager().U(com.yy.hiyo.record.base.b.class)).oh(this.b);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ AudioPlayInfo b;
        final /* synthetic */ g c;

        d(g r1, String r2, AudioPlayInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = g.zO(this.c, this.a);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.optString("recordId").equals(this.b.getRecordId()) == false) goto L9;
            ((com.yy.hiyo.record.base.b) this.c.getServiceManager().U(com.yy.hiyo.record.base.b.class)).Er(this.b);
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ AudioPlayInfo b;
        final /* synthetic */ g c;

        e(g r1, String r2, AudioPlayInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = g.zO(this.c, this.a);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.optString("recordId").equals(this.b.getRecordId()) == false) goto L9;
            ((com.yy.hiyo.record.base.b) this.c.getServiceManager().U(com.yy.hiyo.record.base.b.class)).XM(this.b);
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ Object[] a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ g d;

        f(g r1, Object[] r2, String r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = g.FO(this.d, this.a);
            this.d.g.b(g.GO(this.d, new Object[]{"localId", this.b, "code", Integer.valueOf(this.c), "result", r0}), AppNotifyGameDefine.OnRecordStatusChangeNotify);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.audiorecord.g$g, reason: collision with other inner class name */
    class RunnableC1834g implements Runnable {
        final /* synthetic */ Object[] a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ g d;

        RunnableC1834g(g r1, Object[] r2, String r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = g.FO(this.d, this.a);
            this.d.g.b(g.GO(this.d, new Object[]{"recordUrl", this.b, "code", Integer.valueOf(this.c), "result", r0}), AppNotifyGameDefine.OnDownLoadStatusChangeNotify);
        }
    }

    class h implements Runnable {
        final /* synthetic */ Object[] a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ g d;

        h(g r1, Object[] r2, String r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = g.FO(this.d, this.a);
            this.d.g.b(g.GO(this.d, new Object[]{"localId", this.b, "code", Integer.valueOf(this.c), "result", r0}), AppNotifyGameDefine.OnUpLoadStatusChangeNotify);
        }
    }

    public g(m r1, com.yy.hiyo.game.framework.msg.controller.a r2) {
        super(r1);
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.a = u.k();
        this.d = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.g = r2;
    }

    static /* synthetic */ void AO(g r0, String r1, int r2, Object[] r3) {
        r0.WO(r1, r2, r3);
    }

    static /* synthetic */ void BO(g r0, String r1, AudioUploadInfo r2) {
        r0.IO(r1, r2);
    }

    static /* synthetic */ AudioPlayInfo CO(g r0) {
        return r0.c;
    }

    static /* synthetic */ AudioPlayInfo DO(g r0, AudioPlayInfo r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a EO(g r0) {
        return r0.h;
    }

    static /* synthetic */ JSONObject FO(g r0, Object[] r1) {
        return r0.LO(r1);
    }

    static /* synthetic */ String GO(g r0, Object[] r1) {
        return r0.KO(r1);
    }

    private void HO(String r3, AudioDownloadInfo r4) {
        if (TextUtils.isEmpty(r3) == true) goto L7;
        if (r4 == null) goto L8;
        this.h.e(MO(r4), r4);
        this.f.put(r3, r4);
        return;
    L8:
        return;
    }

    private void IO(String r3, AudioUploadInfo r4) {
        if (TextUtils.isEmpty(r3) == true) goto L7;
        if (r4 == null) goto L8;
        this.h.e(MO(r4), r4);
        this.d.put(r3, r4);
        return;
    L8:
        return;
    }

    private void JO(Runnable r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.a.execute(r4, 0);
    }

    private String KO(Object... r7) {
        if (r7 != null) goto L5;
    L21:
        return "{}";
    L5:
        if (r7.length == 0) goto L21;
        if ((r7.length % 2) != 0) goto L20;
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L16
        int r3 = 0;
    L12:
        if (r3 >= (r7.length - 1)) goto L14;
        r2.put(String.valueOf(r7[r3]), r7[r3 + 1]);     // Catch: JSONException -> L16
        r3 = r3 + 2;     // Catch: JSONException -> L16
        goto L12
    L14:
        return r2.toString();
    L16:
        e = move-exception;
        com.yy.base.logger.m.c("GameAudioRecordController", "formatJson", e, new Object[0]);
        return "{}";
    L20:
        throw new IllegalArgumentException("format json params is illegal");
    }

    private JSONObject LO(Object... r7) {
        if (r7 != null) goto L5;
    L21:
        return null;
    L5:
        if (r7.length == 0) goto L21;
        if ((r7.length % 2) != 0) goto L20;
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L16
        int r3 = 0;
    L12:
        if (r3 >= (r7.length - 1)) goto L15;
        r2.put(String.valueOf(r7[r3]), r7[r3 + 1]);     // Catch: JSONException -> L16
        r3 = r3 + 2;
        goto L12
    L15:
        return r2;
    L16:
        e = move-exception;
        com.yy.base.logger.m.c("GameAudioRecordController", "formatJson", e, new Object[0]);
        return null;
    L20:
        throw new IllegalArgumentException("format json params is illegal");
    }

    private String MO(Object r3) {
        return r3.getClass().getName() + r3.hashCode();
    }

    private /* synthetic */ void NO(String r3) {
        JSONObject r4 = XO(r3);
        if (r4 == null) goto L8;
        String r5 = r4.optString("recordUrl");
        AudioDownloadInfo r6 = this.f.get(r5);
        if (r6 == null) goto L9;
        ((com.yy.hiyo.record.base.b) getServiceManager().U(com.yy.hiyo.record.base.b.class)).ru(r6);
        return;
    L9:
        return;
    }

    private /* synthetic */ void OO(String r3) {
        if (this.b != null) goto L5;
        return;
    L5:
        JSONObject r0 = XO(r3);
        if (r0 == null) goto L14;
        String r1 = r0.optString("localId");
        if (TextUtils.isEmpty(r1) == false) goto L10;
    L12:
        com.yy.base.logger.m.l("GameAudioRecordController", "cancelRecord reqJson： %s, mRecordInfo.getLocalId: %s", new Object[]{r3, this.b.getLocalId()});
        return;
    L10:
        if (r1.equals(this.b.getLocalId()) == false) goto L12;
        ((com.yy.hiyo.record.base.b) getServiceManager().U(com.yy.hiyo.record.base.b.class)).QH(this.b);
        return;
    }

    private /* synthetic */ void PO(String r3) {
        JSONObject r4 = XO(r3);
        if (r4 == null) goto L6;
        String r5 = r4.optString("recordUrl");
        HO(r5, ((com.yy.hiyo.record.base.b) getServiceManager().U(com.yy.hiyo.record.base.b.class)).N0(r5));
        return;
    }

    private /* synthetic */ void QO(Object[] r4, String r5, int r6) {
        this.g.b(KO(new Object[]{"recordId", r5, "code", Integer.valueOf(r6), "result", LO(r4)}), AppNotifyGameDefine.OnPlayRecordStatusChangeNotify);
    }

    private /* synthetic */ void RO(String r5, IComGameCallAppCallBack r6) {
        JSONObject r7 = XO(r5);
        String r0 = "roomId";
        String r1 = "gameId";
        if (r7 == null) goto L5;
        r1 = r7.optString("gameId");
        r0 = r7.optString("roomId");
        int r8 = r7.optInt("maxDuration");
    L7:
        if (this.b == null) goto L9;
        this.h.b(AudioRecordInfo.class.getName());
    L9:
        AudioRecordInfo r9 = ((com.yy.hiyo.record.base.b) getServiceManager().U(com.yy.hiyo.record.base.b.class)).zG(r1, r0, r8);
        this.b = r9;
        if (r9 == null) goto L13;
        this.h.d(r9);
        r6.callGame(KO(new Object[]{"localId", this.b.getLocalId()}));
        return;
    L13:
        return;
    L5:
        r8 = -1;
        goto L7
    }

    private /* synthetic */ void SO(String r4) {
        if (this.b != null) goto L5;
        return;
    L5:
        JSONObject r0 = XO(r4);
        if (r0 == null) goto L14;
        String r1 = r0.optString("localId");
        boolean r2 = r0.optBoolean("isUpload");
        if (TextUtils.isEmpty(r1) == false) goto L10;
    L12:
        com.yy.base.logger.m.l("GameAudioRecordController", "cancelRecord reqJson： %s, mRecordInfo.getLocalId: %s", new Object[]{r4, this.b.getLocalId()});
        return;
    L10:
        if (r1.equals(this.b.getLocalId()) == false) goto L12;
        ((com.yy.hiyo.record.base.b) getServiceManager().U(com.yy.hiyo.record.base.b.class)).VN(this.b, r2);
        return;
    }

    private void TO(String r2, int r3, Object... r4) {
        JO(new RunnableC1834g(this, r4, r2, r3));
    }

    private void UO(final String r2, final int r3, final Object... r4) {
        JO(new com.yy.hiyo.game.framework.module.audiorecord.e(this, r4, r2, r3));
    }

    private void VO(String r2, int r3, Object... r4) {
        JO(new f(this, r4, r2, r3));
    }

    private void WO(String r2, int r3, Object... r4) {
        JO(new h(this, r4, r2, r3));
    }

    @Nullable
    private JSONObject XO(String r4) {
        return com.yy.base.utils.json.a.f(r4);
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("GameAudioRecordController", "parseJson ", e, new Object[0]);
        return null;
    }

    private boolean YO(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L8;
        AudioDownloadInfo r3 = this.f.remove(r2);
        if (r3 == null) goto L10;
        this.h.b(MO(r3));
        return true;
    L10:
        return false;
    L8:
        return false;
    }

    private boolean ZO(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L8;
        AudioUploadInfo r3 = this.d.remove(r2);
        if (r3 == null) goto L10;
        this.h.b(MO(r3));
        return true;
    L10:
        return false;
    L8:
        return false;
    }

    public static /* synthetic */ void tO(g r0, String r1) {
        r0.OO(r1);
    }

    public static /* synthetic */ void uO(g r0, String r1) {
        r0.SO(r1);
    }

    public static /* synthetic */ void vO(g r0, String r1) {
        r0.NO(r1);
    }

    public static /* synthetic */ void wO(g r0, String r1, IComGameCallAppCallBack r2) {
        r0.RO(r1, r2);
    }

    public static /* synthetic */ void xO(g r0, String r1) {
        r0.PO(r1);
    }

    public static /* synthetic */ void yO(g r0, Object[] r1, String r2, int r3) {
        r0.QO(r1, r2, r3);
    }

    static /* synthetic */ JSONObject zO(g r0, String r1) {
        return r0.XO(r1);
    }

    @Override // com.yy.hiyo.game.framework.module.audiorecord.i
    public void EE(final String r4) {
        com.yy.base.logger.m.l("GameAudioRecordController", "cancelDownloadRecord reqJson： %s", new Object[]{r4});
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        JO(new com.yy.hiyo.game.framework.module.audiorecord.b(this, r4));
    }

    @Override // com.yy.hiyo.game.framework.module.audiorecord.i
    public void N0(final String r4) {
        com.yy.base.logger.m.l("GameAudioRecordController", "downloadRecord reqJson： %s", new Object[]{r4});
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        JO(new com.yy.hiyo.game.framework.module.audiorecord.f(this, r4));
    }

    @Override // com.yy.hiyo.game.framework.module.audiorecord.i
    public void Qo(String r4) {
        com.yy.base.logger.m.l("GameAudioRecordController", "pausePlayRecord reqJson： %s", new Object[]{r4});
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        AudioPlayInfo r0 = this.c;
        if (r0 != null) goto L8;
        return;
    L8:
        JO(new c(this, r4, r0));
    }

    @Override // com.yy.hiyo.game.framework.module.audiorecord.i
    public void Ys(final String r4) {
        com.yy.base.logger.m.l("GameAudioRecordController", "cancelRecord reqJson： %s, mRecordInfo: %s", new Object[]{r4, this.b});
        if (this.b != null) goto L5;
        return;
    L5:
        JO(new com.yy.hiyo.game.framework.module.audiorecord.c(this, r4));
    }

    @Override // com.yy.framework.core.b
    public void destroy() {
        com.yy.base.logger.m.l("GameAudioRecordController", "destory", new Object[0]);
        this.h.a();
    }

    @Override // com.yy.hiyo.game.framework.module.audiorecord.i
    public void e0(String r4) {
        com.yy.base.logger.m.l("GameAudioRecordController", "playRecord reqJson： %s", new Object[]{r4});
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        JO(new b(this, r4));
    }

    @Override // com.yy.hiyo.game.framework.module.audiorecord.i
    public void j2(String r6) {
        com.yy.base.logger.m.l("GameAudioRecordController", "uploadRecord reqJson： %s", new Object[]{r6});
        if (TextUtils.isEmpty(r6) == false) goto L6;
        WO("", 0, new Object[]{"errorCode", -1, "reason", "param of reqJson is empty"});
        return;
    L6:
        JO(new a(this, r6));
    }

    @Override // com.yy.hiyo.game.framework.module.audiorecord.i
    public String mk(final String r4, final IComGameCallAppCallBack r5) {
        com.yy.base.logger.m.l("GameAudioRecordController", "startRecord reqJson： %s", new Object[]{r4});
        JO(new com.yy.hiyo.game.framework.module.audiorecord.d(this, r4, r5));
        return "";
    }

    @Override // com.yy.hiyo.game.framework.module.audiorecord.i
    public void n5(String r4) {
        com.yy.base.logger.m.l("GameAudioRecordController", "stopPlayRecord reqJson： %s", new Object[]{r4});
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        AudioPlayInfo r0 = this.c;
        if (r0 != null) goto L8;
        return;
    L8:
        JO(new e(this, r4, r0));
    }

    @KvoMethodAnnotation(name = "currentSize", sourceClass = AudioDownloadInfo.class, thread = 2)
    public void onAudioDownloadProgress(com.yy.base.event.kvo.b r7) {
        if (r7.i() == false) goto L5;
        return;
    L5:
        AudioDownloadInfo r8 = (AudioDownloadInfo) r7.t();
        TO(r8.getUrl(), 100, new Object[]{"totalSize", Long.valueOf(r8.getTotalSize()), "currentSize", Long.valueOf(r8.getCurrentSize())});
    }

    @KvoMethodAnnotation(name = "state", sourceClass = AudioDownloadInfo.class)
    public void onAudioDownloadStateChanged(com.yy.base.event.kvo.b r8) {
        if (r8.i() == false) goto L5;
        return;
    L5:
        AudioDownloadInfo.State r0 = (AudioDownloadInfo.State) r8.o();
        AudioDownloadInfo r9 = (AudioDownloadInfo) r8.t();
        String r1 = r9.getUrl();
        if (r0 != AudioDownloadInfo.State.FAILED) goto L11;
        YO(r1);
        com.yy.hiyo.record.base.a r2 = r9.error;
        if (r2 == null) goto L17;
        TO(r1, 0, new Object[]{"errorCode", Integer.valueOf(r2.a), "reason", r9.error.b});
        return;
    L17:
        return;
    L11:
        if (r0 != AudioDownloadInfo.State.CANCEL) goto L14;
        YO(r1);
        return;
    L14:
        if (r0 != AudioDownloadInfo.State.COMPLETE) goto L20;
        YO(r1);
        TO(r9.getUrl(), 1, new Object[]{"totalSize", Long.valueOf(r9.getTotalSize())});
        return;
    }

    @KvoMethodAnnotation(name = CrashHianalyticsData.TIME, sourceClass = AudioPlayInfo.class, thread = 2)
    public void onAudioPlayProgress(com.yy.base.event.kvo.b r7) {
        AudioPlayInfo r8 = (AudioPlayInfo) r7.t();
        if (r8.getState() != AudioPlayInfo.State.START) goto L6;
        UO(r8.getRecordId(), 100, new Object[]{"totalTime", Long.valueOf(r8.getTotalTime()), "currentTime", Long.valueOf(r8.getTime())});
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = AudioPlayInfo.class, thread = 2)
    public void onAudioPlayStateChanged(com.yy.base.event.kvo.b r11) {
        AudioPlayInfo.State r0 = (AudioPlayInfo.State) r11.o();
        AudioPlayInfo r12 = (AudioPlayInfo) r11.t();
        if (r0 != AudioPlayInfo.State.ERROR) goto L8;
        if (r12.error == null) goto L17;
        UO(r12.getRecordId(), 0, new Object[]{"errorCode", Integer.valueOf(r12.error.a), "reason", r12.error.b});
        return;
    L17:
        return;
    L8:
        if (r0 != AudioPlayInfo.State.START) goto L11;
        UO(r12.getRecordId(), 1, new Object[]{"totalTime", Long.valueOf(r12.getTotalTime())});
        return;
    L11:
        if (r0 != AudioPlayInfo.State.COMPLETE) goto L14;
        UO(r12.getRecordId(), 2, new Object[]{"totalTime", Long.valueOf(r12.getTotalTime())});
        return;
    L14:
        if (r0 != AudioPlayInfo.State.DOWNLOAD_FAILED) goto L21;
        UO(r12.getRecordId(), 0, new Object[]{"errorCode", Integer.valueOf(r12.error.a), "reason", r12.error.b});
        return;
    }

    @KvoMethodAnnotation(name = CrashHianalyticsData.TIME, sourceClass = AudioRecordInfo.class, thread = 2)
    public void onAudioRecordProgress(com.yy.base.event.kvo.b r7) {
        if (r7.i() == false) goto L5;
        return;
    L5:
        AudioRecordInfo r8 = (AudioRecordInfo) r7.t();
        if (r8.getState() != AudioRecordInfo.State.START) goto L9;
        VO(r8.getLocalId(), 100, new Object[]{CrashHianalyticsData.TIME, Long.valueOf(r8.getTime()), "decibel", Integer.valueOf(r8.getDecibel())});
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = AudioRecordInfo.class, thread = 2)
    public void onAudioRecordStateChanged(com.yy.base.event.kvo.b r8) {
        if (r8.i() == false) goto L5;
        return;
    L5:
        AudioRecordInfo.State r1 = (AudioRecordInfo.State) r8.o();
        AudioRecordInfo r9 = (AudioRecordInfo) r8.t();
        if (r1 == AudioRecordInfo.State.ERROR) goto L21;
        if (r1 == AudioRecordInfo.State.CANCEL) goto L21;
        if (r1 != AudioRecordInfo.State.COMPLETE) goto L16;
        VO(r9.getLocalId(), 1, new Object[]{"totalTime", Long.valueOf(r9.getTotalTime())});
        if (r9.isUpload == true) goto L25;
    L23:
        this.h.b(AudioRecordInfo.class.getName());
        return;
    L25:
        return;
    L16:
        if (r1 == AudioRecordInfo.State.UPLOAD_FAILED) goto L23;
        if (r1 == AudioRecordInfo.State.UPLOAD_SUCCESS) goto L23;
        return;
    L21:
        if (r9.error == null) goto L23;
        VO(r9.getLocalId(), 0, new Object[]{"errorCode", Integer.valueOf(r9.error.a), "reason", r9.error.b});
        goto L23
    }

    @KvoMethodAnnotation(name = "uploadInfo", sourceClass = AudioRecordInfo.class, thread = 2)
    public void onAudioRecordUpload(com.yy.base.event.kvo.b r2) {
        if (r2.i() == false) goto L5;
        return;
    L5:
        AudioUploadInfo r3 = (AudioUploadInfo) r2.o();
        if (r3 == null) goto L9;
        IO(r3.getLocalId(), r3);
        return;
    }

    @KvoMethodAnnotation(name = "currentSize", sourceClass = AudioUploadInfo.class, thread = 2)
    public void onAudioUploadProgress(com.yy.base.event.kvo.b r7) {
        if (r7.i() == false) goto L5;
        return;
    L5:
        AudioUploadInfo r8 = (AudioUploadInfo) r7.t();
        WO(r8.getLocalId(), 100, new Object[]{"totalSize", Long.valueOf(r8.getTotalSize()), "currentSize", Long.valueOf(r8.getCurrentSize())});
    }

    @KvoMethodAnnotation(name = "state", sourceClass = AudioUploadInfo.class, thread = 2)
    public void onAudioUploadStateChanged(com.yy.base.event.kvo.b r9) {
        if (r9.i() == false) goto L5;
        return;
    L5:
        AudioUploadInfo r0 = (AudioUploadInfo) r9.t();
        AudioUploadInfo.State r10 = (AudioUploadInfo.State) r9.o();
        if (r10 != AudioUploadInfo.State.FAILED) goto L12;
        if (ZO(r0.getLocalId()) == true) goto L10;
        this.h.b(MO(r0));
    L10:
        WO(r0.getLocalId(), 0, new Object[]{"errorCode", Integer.valueOf(r0.error.a), "reason", r0.error.b});
        return;
    L12:
        if (r10 != AudioUploadInfo.State.CANCEL) goto L17;
        if (ZO(r0.getLocalId()) == true) goto L24;
        this.h.b(MO(r0));
        return;
    L24:
        return;
    L17:
        if (r10 == AudioUploadInfo.State.COMPLETE) goto L19;
        return;
    L19:
        if (ZO(r0.getLocalId()) == true) goto L21;
        this.h.b(MO(r0));
    L21:
        WO(r0.getLocalId(), 1, new Object[]{"totalSize", Long.valueOf(r0.getTotalSize()), "recordUrl", r0.getUrl()});
    }

    @Override // com.yy.hiyo.game.framework.module.audiorecord.i
    public void sK(String r4) {
        com.yy.base.logger.m.l("GameAudioRecordController", "resumePlayRecord reqJson： %s", new Object[]{r4});
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        AudioPlayInfo r0 = this.c;
        if (r0 != null) goto L8;
        return;
    L8:
        JO(new d(this, r4, r0));
    }

    @Override // com.yy.hiyo.game.framework.module.audiorecord.i
    public void sc(final String r4) {
        com.yy.base.logger.m.l("GameAudioRecordController", "stopRecord reqJson： %s, mRecordInfo: %s", new Object[]{r4, this.b});
        if (this.b != null) goto L5;
        return;
    L5:
        JO(new com.yy.hiyo.game.framework.module.audiorecord.a(this, r4));
    }
}
