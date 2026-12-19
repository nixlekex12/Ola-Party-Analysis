package org.apache.commons.lang3.exception;

import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes10.dex */
public class ContextedRuntimeException extends RuntimeException implements a {
    private static final long serialVersionUID = 20110706;
    private final a exceptionContext;

    public ContextedRuntimeException() {
        this.exceptionContext = new DefaultExceptionContext();
    }

    public ContextedRuntimeException(String r1) {
        super(r1);
        this.exceptionContext = new DefaultExceptionContext();
    }

    public ContextedRuntimeException(String r1, Throwable r2) {
        super(r1, r2);
        this.exceptionContext = new DefaultExceptionContext();
    }

    public ContextedRuntimeException(String r1, Throwable r2, a r3) {
        super(r1, r2);
        if (r3 != null) goto L5;
        r3 = new DefaultExceptionContext();
    L5:
        this.exceptionContext = r3;
    }

    public ContextedRuntimeException(Throwable r1) {
        super(r1);
        this.exceptionContext = new DefaultExceptionContext();
    }

    @Override // org.apache.commons.lang3.exception.a
    public ContextedRuntimeException addContextValue(String r2, Object r3) {
        this.exceptionContext.addContextValue(r2, r3);
        return this;
    }

    @Override // org.apache.commons.lang3.exception.a
    public /* bridge */ /* synthetic */ a addContextValue(String r1, Object r2) {
        return addContextValue(r1, r2);
    }

    @Override // org.apache.commons.lang3.exception.a
    public List<Pair<String, Object>> getContextEntries() {
        return this.exceptionContext.getContextEntries();
    }

    @Override // org.apache.commons.lang3.exception.a
    public Set<String> getContextLabels() {
        return this.exceptionContext.getContextLabels();
    }

    @Override // org.apache.commons.lang3.exception.a
    public List<Object> getContextValues(String r2) {
        return this.exceptionContext.getContextValues(r2);
    }

    @Override // org.apache.commons.lang3.exception.a
    public Object getFirstContextValue(String r2) {
        return this.exceptionContext.getFirstContextValue(r2);
    }

    @Override // org.apache.commons.lang3.exception.a
    public String getFormattedExceptionMessage(String r2) {
        return this.exceptionContext.getFormattedExceptionMessage(r2);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return getFormattedExceptionMessage(super.getMessage());
    }

    public String getRawMessage() {
        return super.getMessage();
    }

    @Override // org.apache.commons.lang3.exception.a
    public ContextedRuntimeException setContextValue(String r2, Object r3) {
        this.exceptionContext.setContextValue(r2, r3);
        return this;
    }

    @Override // org.apache.commons.lang3.exception.a
    public /* bridge */ /* synthetic */ a setContextValue(String r1, Object r2) {
        return setContextValue(r1, r2);
    }
}
