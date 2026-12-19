package com.google.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class UninitializedMessageException extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    private final List<String> missingFields;

    public UninitializedMessageException(m0 r1) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public UninitializedMessageException(List<String> r2) {
        super(buildDescription(r2));
        this.missingFields = r2;
    }

    private static String buildDescription(List<String> r4) {
        StringBuilder r0 = new StringBuilder("Message missing required fields: ");
        Iterator<String> r5 = r4.iterator();
        boolean r1 = true;
    L4:
        if (r5.hasNext() == false) goto L11;
        String r2 = r5.next();
        if (r1 == false) goto L8;
        r1 = false;
    L9:
        r0.append(r2);
        goto L4
    L8:
        r0.append(", ");
        goto L9
    L11:
        return r0.toString();
    }

    public InvalidProtocolBufferException asInvalidProtocolBufferException() {
        return new InvalidProtocolBufferException(getMessage());
    }

    public List<String> getMissingFields() {
        return Collections.unmodifiableList(this.missingFields);
    }
}
