package tv.athena.live.component.business.report;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.report.ReportApi;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a implements ReportApi {
    private final ReportComponent a;

    public a(@Nullable ReportComponent r1) {
        this.a = r1;
    }

    @Override // tv.athena.live.api.report.ReportApi, tv.athena.live.base.arch.b
    @NotNull
    public Class<? extends tv.athena.live.base.arch.b> getApiKey() {
        return ReportApi.class;
    }

    @Override // tv.athena.live.api.report.ReportApi
    public void report(@NotNull Context r11, long r12, @NotNull ReportApi.AuditType r14, int r15, @NotNull ReportApi.OnReportListener r16, @NotNull String r17) {
        Intrinsics.g(r11, "context");
        Intrinsics.g(r14, "auditType");
        Intrinsics.g(r16, "listener");
        Intrinsics.g(r17, "ext");
        ReportComponent r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.f() == null) goto L9;
        this.a.f().m(r11, r12, r15, r14.getValue(), r16, r17);
        return;
    }
}
