package org.apache.commons.lang3.exception;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.c;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultExceptionContext implements a, Serializable {
    private static final long serialVersionUID = 20110706;
    private final List<Pair<String, Object>> contextValues;

    public DefaultExceptionContext() {
        this.contextValues = new ArrayList();
    }

    @Override // org.apache.commons.lang3.exception.a
    public DefaultExceptionContext addContextValue(String r3, Object r4) {
        this.contextValues.add(new ImmutablePair(r3, r4));
        return this;
    }

    @Override // org.apache.commons.lang3.exception.a
    public /* bridge */ /* synthetic */ a addContextValue(String r1, Object r2) {
        return addContextValue(r1, r2);
    }

    @Override // org.apache.commons.lang3.exception.a
    public List<Pair<String, Object>> getContextEntries() {
        return this.contextValues;
    }

    @Override // org.apache.commons.lang3.exception.a
    public Set<String> getContextLabels() {
        HashSet r0 = new HashSet();
        Iterator<Pair<String, Object>> r1 = this.contextValues.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(r1.next().getKey());
        goto L4
    L6:
        return r0;
    }

    @Override // org.apache.commons.lang3.exception.a
    public List<Object> getContextValues(String r5) {
        ArrayList r0 = new ArrayList();
        Iterator<Pair<String, Object>> r1 = this.contextValues.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Pair<String, Object> r2 = r1.next();
        if (c.a(r5, r2.getKey()) == false) goto L4;
        r0.add(r2.getValue());
        goto L4
    L8:
        return r0;
    }

    @Override // org.apache.commons.lang3.exception.a
    public Object getFirstContextValue(String r4) {
        Iterator<Pair<String, Object>> r0 = this.contextValues.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        Pair<String, Object> r1 = r0.next();
        if (c.a(r4, r1.getKey()) == false) goto L4;
        return r1.getValue();
    L9:
        return null;
    }

    @Override // org.apache.commons.lang3.exception.a
    public String getFormattedExceptionMessage(String r6) {
        StringBuilder r0 = new StringBuilder(256);
        if (r6 == null) goto L6;
        r0.append(r6);
    L6:
        if (this.contextValues.size() <= 0) goto L24;
        if (r0.length() <= 0) goto L10;
        r0.append('\n');
    L10:
        r0.append("Exception Context:\n");
        int r7 = 0;
        Iterator<Pair<String, Object>> r1 = this.contextValues.iterator();
    L12:
        if (r1.hasNext() == false) goto L22;
        Pair<String, Object> r2 = r1.next();
        r0.append("\t[");
        r7 = r7 + 1;
        r0.append(r7);
        r0.append(':');
        r0.append(r2.getKey());
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        Object r3 = r2.getValue();
        if (r3 != null) goto L25;
        String r4 = "null";
    L16:
        r0.append(r4);
        r0.append("]\n");
        goto L12
    L25:
        r4 = r3.toString();     // Catch: Exception -> L19
    L19:
        e = move-exception;
        r4 = "Exception thrown on toString(): " + b.a(e);
        goto L16
    L22:
        r0.append("---------------------------------");
    L24:
        return r0.toString();
    }

    @Override // org.apache.commons.lang3.exception.a
    public DefaultExceptionContext setContextValue(String r3, Object r4) {
        Iterator<Pair<String, Object>> r0 = this.contextValues.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (c.a(r3, r0.next().getKey()) == false) goto L4;
        r0.remove();
        goto L4
    L8:
        addContextValue(r3, r4);
        return this;
    }

    @Override // org.apache.commons.lang3.exception.a
    public /* bridge */ /* synthetic */ a setContextValue(String r1, Object r2) {
        return setContextValue(r1, r2);
    }
}
