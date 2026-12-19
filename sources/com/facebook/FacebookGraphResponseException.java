package com.facebook;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class FacebookGraphResponseException extends FacebookException {

    @Nullable
    private final GraphResponse graphResponse;

    public FacebookGraphResponseException(@Nullable GraphResponse r1, @Nullable String r2) {
        super(r2);
        this.graphResponse = r1;
    }

    @Nullable
    public final GraphResponse getGraphResponse() {
        return this.graphResponse;
    }

    @Override // com.facebook.FacebookException, java.lang.Throwable
    @NotNull
    public String toString() {
        GraphResponse r0 = this.graphResponse;
        if (r0 != null) goto L5;
        FacebookRequestError r1 = null;
    L6:
        StringBuilder r2 = new StringBuilder();
        r2.append("{FacebookGraphResponseException: ");
        String r3 = getMessage();
        if (r3 == null) goto L9;
        r2.append(r3);
        r2.append(" ");
    L9:
        if (r1 == null) goto L11;
        r2.append("httpResponseCode: ");
        r2.append(r1.getRequestStatusCode());
        r2.append(", facebookErrorCode: ");
        r2.append(r1.getErrorCode());
        r2.append(", facebookErrorType: ");
        r2.append(r1.getErrorType());
        r2.append(", message: ");
        r2.append(r1.getErrorMessage());
        r2.append("}");
    L11:
        String r4 = r2.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "errorStringBuilder.toString()");
        return r4;
    L5:
        r1 = r0.b();
        goto L6
    }
}
