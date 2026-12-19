package tv.athena.live.component.business.report;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.google.protobuf.nano.h;
import com.yy.liveplatform.proto.nano.LpfAudit;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.report.ReportApi;
import tv.athena.live.base.arch.d;
import tv.athena.live.component.business.report.cache.AudioCacheService;
import tv.athena.live.utils.x;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;

/* JADX INFO: loaded from: classes12.dex */
public class b extends tv.athena.live.basesdk.thunderblotwrapper.a implements d {
    private static final String d = "b";
    private tv.athena.live.component.business.report.repository.a a;
    private tv.athena.live.base.manager.d b;
    private tv.athena.live.basesdk.thunderblotwrapper.d c;

    class a implements x.c {
        final /* synthetic */ long a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ ReportApi.OnReportListener d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ b g;

        a(b r1, long r2, int r4, int r5, ReportApi.OnReportListener r6, String r7, String r8) {
            this.g = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r6;
            this.e = r7;
            this.f = r8;
        }

        @Override // tv.athena.live.utils.x.c
        public void a() {
            ReportApi.OnReportListener r0 = this.d;
            if (r0 == null) goto L5;
            r0.onFailed(-1, "failed to upload");
        L5:
            tv.athena.live.utils.a.f(b.g(), "upload failed url");
            tv.athena.util.common.a.d(this.f);
        }

        @Override // tv.athena.live.utils.x.c
        public void onSuccess(String r11) {
            tv.athena.live.utils.a.f(b.g(), "upload success url = " + r11);
            b.h(this.g, r11, this.a, this.b, this.c, this.d, this.e);
            tv.athena.util.common.a.d(this.f);
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.component.business.report.b$b, reason: collision with other inner class name */
    class C2862b implements IMessageCallback<LpfAudit.AuditReportResp> {
        final /* synthetic */ ReportApi.OnReportListener a;
        final /* synthetic */ b b;

        C2862b(b r1, ReportApi.OnReportListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @NotNull
        public LpfAudit.AuditReportResp a() {
            return new LpfAudit.AuditReportResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        @NotNull
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(ServiceFailResult r4, Exception r5) {
            String r6 = b.g();
            StringBuilder r0 = new StringBuilder();
            r0.append("senReport failed reason = ");
            String r1 = "";
            if (r4 == null) goto L5;
            String r2 = r4.toString();
        L6:
            r0.append(r2);
            tv.athena.live.utils.a.f(r6, r0.toString());
            ReportApi.OnReportListener r7 = this.a;
            if (r7 == null) goto L15;
            if (r4 == null) goto L10;
            int r3 = r4.getResultCode();
        L11:
            if (r4 == null) goto L13;
            r1 = r4.getDescription();
        L13:
            r7.onFailed(r3, r1);
            return;
        L10:
            r3 = -1;
            goto L11
        L15:
            return;
        L5:
            r2 = "";
            goto L6
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(MessageResponse<LpfAudit.AuditReportResp> r7) {
            if (r7 != null) goto L4;
        L6:
            int r0 = -1;
        L7:
            String r1 = "";
            if (r7 != null) goto L10;
        L14:
            String r2 = "";
        L15:
            tv.athena.live.utils.a.f(b.g(), "senReport success reason code = " + r0);
            if (r0 == 0) goto L20;
            ReportApi.OnReportListener r8 = this.a;
            if (r8 == null) goto L30;
            r8.onFailed(r0, r2);
            return;
        L30:
            return;
        L20:
            ReportApi.OnReportListener r3 = this.a;
            if (r3 == null) goto L32;
            if (r7 != null) goto L24;
        L28:
            r3.onSuccess(r1);
            return;
        L24:
            if (r7.getMessage() == null) goto L28;
            if (((LpfAudit.AuditReportResp) r7.getMessage()).data == null) goto L28;
            r1 = ((LpfAudit.AuditReportResp) r7.getMessage()).data;
            goto L28
        L32:
            return;
        L10:
            if (r7.getMessage() == null) goto L14;
            if (((LpfAudit.AuditReportResp) r7.getMessage()).message == null) goto L14;
            r2 = ((LpfAudit.AuditReportResp) r7.getMessage()).message;
            goto L15
        L4:
            if (r7.getMessage() == null) goto L6;
            r0 = ((LpfAudit.AuditReportResp) r7.getMessage()).code;
            goto L7
        }
    }

    static {
    }

    public b(tv.athena.live.base.manager.d r2) {
        this.a = new tv.athena.live.component.business.report.repository.a();
        this.b = r2;
        this.c = r2.e();
    }

    static /* synthetic */ String g() {
        return d;
    }

    static /* synthetic */ void h(b r0, String r1, long r2, int r4, int r5, ReportApi.OnReportListener r6, String r7) {
        r0.n(r1, r2, r4, r5, r6, r7);
    }

    private String j() {
        tv.athena.live.base.manager.d r0 = this.b;
        if (r0 != null) goto L5;
    L8:
        return "";
    L5:
        if (r0.b() == null) goto L8;
        return this.b.b().d() + "";
    }

    private boolean k() {
        if (ContextCompat.checkSelfPermission(tv.athena.live.basesdk.liveroom.b.k().h(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) goto L5;
        return true;
    L5:
        return false;
    }

    private void n(String r16, long r17, int r19, int r20, ReportApi.OnReportListener r21, String r22) {
        tv.athena.live.component.business.report.repository.a r1 = this.a;
        long r2 = Long.parseLong(j());
        long r6 = this.b.b().b().longValue();
        if (r20 != 2) goto L5;
        boolean r12 = false;
    L6:
        r1.a(r2, r17, r6, 8, r20, r16, r19, r12, r22, new C2862b(this, r21));
        return;
    L5:
        r12 = true;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.FileOutputStream] */
    private String o(byte[] r5) {
        ?? r0 = 0;
        if (r5 != null) goto L5;
    L46:
        return null;
    L5:
        if (r5.length == 0) goto L46;
        if (k() == false) goto L46;
        StringBuilder r1 = new StringBuilder();
        r1.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        String r2 = File.separator;
        r1.append(r2);
        r1.append(".audioOutput");
        String r3 = r1.toString();
        tv.athena.util.common.a.b(r3);
        String r4 = r3 + r2 + "report_" + System.currentTimeMillis();     // Catch: Throwable -> L21 IOException -> L23 FileNotFoundException -> L29
        FileOutputStream r6 = new FileOutputStream(r4);     // Catch: Throwable -> L21 IOException -> L23 FileNotFoundException -> L29
        r6.write(r5);     // Catch: IOException -> L17 FileNotFoundException -> L19 Throwable -> L38
        r6.flush();     // Catch: IOException -> L17 FileNotFoundException -> L19 Throwable -> L38
        r6.close();     // Catch: IOException -> L14
    L16:
        return r4;
    L14:
        e = move-exception;
        e.printStackTrace();
        goto L16
    L19:
        e = e;
    L31:
        e.printStackTrace();     // Catch: Throwable -> L38
        if (r6 == null) goto L37;
        r6.close();     // Catch: IOException -> L35
    L49:
    L37:
        return null;
    L17:
        e = e;
    L25:
        e.printStackTrace();     // Catch: Throwable -> L38
        if (r6 == null) goto L37;
        r6.close();     // Catch: IOException -> L35
        goto L49
    L35:
        e = move-exception;
        e.printStackTrace();
    L29:
        e = e;
        r6 = null;
    L23:
        e = e;
        r6 = null;
    L21:
        th = th;
    L40:
        if (r0 != 0) goto L52;
    L45:
        throw th;
    L52:
        r0.close();     // Catch: IOException -> L43
    L43:
        e = move-exception;
        e.printStackTrace();
    L38:
        th = th;
        r0 = r2;
        goto L40
    }

    public void i() {
        tv.athena.live.utils.a.f(d, "close");
        this.c.O0(this);
        AudioCacheService.INSTANCE.clearRoomCache(j());
    }

    public void l() {
        tv.athena.live.utils.a.f(d, "init");
        this.c.A(this);
        this.c.j(true);
    }

    public void m(Context r14, long r15, int r17, int r18, ReportApi.OnReportListener r19, String r20) {
        if (2 != r18) goto L5;
        n("", r15, r17, r18, r19, r20);
        return;
    L5:
        byte[] r0 = AudioCacheService.INSTANCE.getCachedUserAudio(j(), r15, System.currentTimeMillis() - 20000);
        if (r0 != null) goto L8;
    L16:
        tv.athena.live.utils.a.g(d, "audioData is empty");
        n("", r15, r17, 2, r19, r20);
        return;
    L8:
        if (r0.length <= 0) goto L16;
        String r10 = o(r0);
        if (r10 != null) goto L15;
        tv.athena.live.utils.a.f(d, "failed to save audio file");
        if (r19 == null) goto L18;
        r19.onFailed(-1, "failed to save audio file");
        return;
    L18:
        return;
    L15:
        x.d().h(r14, r10, new a(this, r15, r17, r18, r19, r20, r10));
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onAudioPlayData(byte[] r7, long r8, long r10, String r12, long r13) {
        super.onAudioPlayData(r7, r8, r10, r12, r13);
        if (TextUtils.isEmpty(j()) == false) goto L6;
        tv.athena.live.utils.a.f(d, "onAudioPlayData roomId is empty! ");
        return;
    L6:
        AudioCacheService.INSTANCE.cacheAudioData(j(), Long.valueOf(Long.parseLong(r12)), r7, r13);
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onJoinRoomSuccess(String r3, String r4, int r5) {
        tv.athena.live.utils.a.f(d, "onJoinRoomSuccess");
        super.onJoinRoomSuccess(r3, r4, r5);
    }
}
