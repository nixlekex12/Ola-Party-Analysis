package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public class ExecutionError extends Error {
    private static final long serialVersionUID = 0;

    protected ExecutionError() {
    }

    public ExecutionError(@CheckForNull Error r1) {
        super(r1);
    }

    protected ExecutionError(@CheckForNull String r1) {
        super(r1);
    }

    public ExecutionError(@CheckForNull String r1, @CheckForNull Error r2) {
        super(r1, r2);
    }
}
