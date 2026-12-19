package tv.athena.live.api.report;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.base.arch.b;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface ReportApi extends b {

    @Metadata
    public static final enum AuditType extends Enum<AuditType> {
        private static final /* synthetic */ AuditType[] $VALUES = null;
        public static final AuditType AUDIO_AND_LIVE_REPORT = null;
        public static final AuditType AUDIO_REPORT = null;
        public static final AuditType LIVE_REPORT = null;
        private final int value;

        static {
            AuditType r2 = new AuditType("AUDIO_REPORT", 0, 1);
            AUDIO_REPORT = r2;
            AuditType r3 = new AuditType("LIVE_REPORT", 1, 2);
            LIVE_REPORT = r3;
            AuditType r4 = new AuditType("AUDIO_AND_LIVE_REPORT", 2, 3);
            AUDIO_AND_LIVE_REPORT = r4;
            $VALUES = new AuditType[]{r2, r3, r4};
        }

        private AuditType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static AuditType valueOf(String r1) {
            return (AuditType) Enum.valueOf(AuditType.class, r1);
        }

        public static AuditType[] values() {
            return (AuditType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void report$default(ReportApi r9, Context r10, long r11, AuditType r13, int r14, OnReportListener r15, String r16, int r17, Object r18) {
            if (r18 != null) goto L10;
            if ((r17 & 32) == 0) goto L6;
            String r8 = "";
        L7:
            r9.report(r10, r11, r13, r14, r15, r8);
            return;
        L6:
            r8 = r16;
            goto L7
        L10:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report");
        }
    }

    @Metadata
    public interface OnReportListener {
        void onFailed(int r1, @NotNull String r2);

        void onSuccess(@NotNull String r1);
    }

    @Override // tv.athena.live.base.arch.b
    /* synthetic */ Class<? extends b> getApiKey();

    void report(@NotNull Context r1, long r2, @NotNull AuditType r4, int r5, @NotNull OnReportListener r6, @NotNull String r7);
}
