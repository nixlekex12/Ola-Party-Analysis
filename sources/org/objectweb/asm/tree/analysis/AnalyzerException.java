package org.objectweb.asm.tree.analysis;

/* JADX INFO: loaded from: classes12.dex */
public class AnalyzerException extends Exception {
    private static final long serialVersionUID = 3154190448018943333L;
    public final transient org.objectweb.asm.tree.a node;

    public AnalyzerException(org.objectweb.asm.tree.a r1, String r2) {
        super(r2);
    }

    public AnalyzerException(org.objectweb.asm.tree.a r2, String r3, Object r4, a r5) {
        StringBuilder r6 = new StringBuilder();
        if (r3 != null) goto L5;
        String r7 = "Expected ";
    L6:
        r6.append(r7);
        r6.append(r4);
        r6.append(", but found ");
        r6.append(r5);
        super(r6.toString());
        return;
    L5:
        r7 = r3 + ": expected ";
        goto L6
    }

    public AnalyzerException(org.objectweb.asm.tree.a r1, String r2, Throwable r3) {
        super(r2, r3);
    }
}
