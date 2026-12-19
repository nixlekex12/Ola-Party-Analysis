package tv.athena.live.component.business.report.repository;

import com.google.gson.e;
import com.yy.liveplatform.proto.nano.LpfAudit;
import java.util.UUID;
import tv.athena.live.basesdk.liveroom.b;
import tv.athena.live.utils.g;
import tv.athena.live.utils.l;
import tv.athena.service.api.IMessageCallback;

/* JADX INFO: loaded from: classes12.dex */
public class a {
    private e a;

    public a() {
        this.a = new e();
    }

    public void a(long r2, long r4, long r6, int r8, int r9, String r10, int r11, boolean r12, String r13, IMessageCallback<LpfAudit.AuditReportResp> r14) {
        LpfAudit.AuditReportReq r0 = new LpfAudit.AuditReportReq();
        r0.sid = r2;
        r0.uid = r4;
        r0.reportUid = r6;
        r0.auditChannel = r8;
        r0.content = r10;
        r0.serial = UUID.randomUUID().toString().replace("-", "");
        r0.ssid = 0;
        r0.auditType = r9;
        r0.ip = g.a(b.k().h());
        r0.appId = b.k().g() + "";
        r0.reportType = r11;
        r0.audioDecode = r12;
        r0.ext = r13;
        r0.ext = this.a.u(r0);
        l.e r3 = new l.e();
        r3.b = "auditReport";
        r3.c = "lpfAudit";
        r3.d = r0;
        l.b(r3, r14);
    }
}
