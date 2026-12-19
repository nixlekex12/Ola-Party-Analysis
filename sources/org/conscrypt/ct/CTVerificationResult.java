package org.conscrypt.ct;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class CTVerificationResult {
    private final ArrayList<VerifiedSCT> invalidSCTs;
    private final ArrayList<VerifiedSCT> validSCTs;

    public CTVerificationResult() {
        this.validSCTs = new ArrayList();
        this.invalidSCTs = new ArrayList();
    }

    public void add(VerifiedSCT r3) {
        if (r3.status != VerifiedSCT.Status.VALID) goto L5;
        ArrayList<VerifiedSCT> r0 = this.validSCTs;
    L6:
        r0.add(r3);
        return;
    L5:
        r0 = this.invalidSCTs;
        goto L6
    }

    public List<VerifiedSCT> getInvalidSCTs() {
        return Collections.unmodifiableList(this.invalidSCTs);
    }

    public List<VerifiedSCT> getValidSCTs() {
        return Collections.unmodifiableList(this.validSCTs);
    }
}
