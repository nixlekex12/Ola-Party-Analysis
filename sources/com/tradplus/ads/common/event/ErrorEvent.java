package com.tradplus.ads.common.event;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes4.dex */
public class ErrorEvent extends BaseEvent {
    private final String mErrorClassName;
    private final String mErrorExceptionClassName;
    private final String mErrorFileName;
    private final Integer mErrorLineNumber;
    private final String mErrorMessage;
    private final String mErrorMethodName;
    private final String mErrorStackTrace;

    /* JADX INFO: renamed from: com.tradplus.ads.common.event.ErrorEvent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder extends BaseEvent.Builder {
        private String mErrorClassName;
        private String mErrorExceptionClassName;
        private String mErrorFileName;
        private Integer mErrorLineNumber;
        private String mErrorMessage;
        private String mErrorMethodName;
        private String mErrorStackTrace;

        public Builder(BaseEvent.Name r7, BaseEvent.Category r8, double r9) {
            super(BaseEvent.ScribeCategory.EXCHANGE_CLIENT_ERROR, r7, r8, r9);
        }

        static /* synthetic */ String access$000(Builder r0) {
            return r0.mErrorExceptionClassName;
        }

        static /* synthetic */ String access$100(Builder r0) {
            return r0.mErrorMessage;
        }

        static /* synthetic */ String access$200(Builder r0) {
            return r0.mErrorStackTrace;
        }

        static /* synthetic */ String access$300(Builder r0) {
            return r0.mErrorFileName;
        }

        static /* synthetic */ String access$400(Builder r0) {
            return r0.mErrorClassName;
        }

        static /* synthetic */ String access$500(Builder r0) {
            return r0.mErrorMethodName;
        }

        static /* synthetic */ Integer access$600(Builder r0) {
            return r0.mErrorLineNumber;
        }

        @Override // com.tradplus.ads.common.event.BaseEvent.Builder
        public /* bridge */ /* synthetic */ BaseEvent build() {
            return build();
        }

        @Override // com.tradplus.ads.common.event.BaseEvent.Builder
        public ErrorEvent build() {
            return new ErrorEvent(this, null);
        }

        public Builder withErrorClassName(String r1) {
            this.mErrorClassName = r1;
            return this;
        }

        public Builder withErrorExceptionClassName(String r1) {
            this.mErrorExceptionClassName = r1;
            return this;
        }

        public Builder withErrorFileName(String r1) {
            this.mErrorFileName = r1;
            return this;
        }

        public Builder withErrorLineNumber(Integer r1) {
            this.mErrorLineNumber = r1;
            return this;
        }

        public Builder withErrorMessage(String r1) {
            this.mErrorMessage = r1;
            return this;
        }

        public Builder withErrorMethodName(String r1) {
            this.mErrorMethodName = r1;
            return this;
        }

        public Builder withErrorStackTrace(String r1) {
            this.mErrorStackTrace = r1;
            return this;
        }

        public Builder withException(Exception r3) {
            this.mErrorExceptionClassName = r3.getClass().getName();
            this.mErrorMessage = r3.getMessage();
            StringWriter r0 = new StringWriter();
            r3.printStackTrace(new PrintWriter(r0));
            this.mErrorStackTrace = r0.toString();
            if (r3.getStackTrace().length <= 0) goto L5;
            this.mErrorFileName = r3.getStackTrace()[0].getFileName();
            this.mErrorClassName = r3.getStackTrace()[0].getClassName();
            this.mErrorMethodName = r3.getStackTrace()[0].getMethodName();
            this.mErrorLineNumber = Integer.valueOf(r3.getStackTrace()[0].getLineNumber());
        L5:
            return this;
        }
    }

    private ErrorEvent(Builder r2) {
        super(r2);
        this.mErrorExceptionClassName = Builder.access$000(r2);
        this.mErrorMessage = Builder.access$100(r2);
        this.mErrorStackTrace = Builder.access$200(r2);
        this.mErrorFileName = Builder.access$300(r2);
        this.mErrorClassName = Builder.access$400(r2);
        this.mErrorMethodName = Builder.access$500(r2);
        this.mErrorLineNumber = Builder.access$600(r2);
    }

    /* synthetic */ ErrorEvent(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public String getErrorClassName() {
        return this.mErrorClassName;
    }

    public String getErrorExceptionClassName() {
        return this.mErrorExceptionClassName;
    }

    public String getErrorFileName() {
        return this.mErrorFileName;
    }

    public Integer getErrorLineNumber() {
        return this.mErrorLineNumber;
    }

    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public String getErrorMethodName() {
        return this.mErrorMethodName;
    }

    public String getErrorStackTrace() {
        return this.mErrorStackTrace;
    }

    @Override // com.tradplus.ads.common.event.BaseEvent
    public String toString() {
        return super.toString() + "ErrorEvent\nErrorExceptionClassName: " + getErrorExceptionClassName() + "\nErrorMessage: " + getErrorMessage() + "\nErrorStackTrace: " + getErrorStackTrace() + "\nErrorFileName: " + getErrorFileName() + "\nErrorClassName: " + getErrorClassName() + "\nErrorMethodName: " + getErrorMethodName() + "\nErrorLineNumber: " + getErrorLineNumber() + "\n";
    }
}
