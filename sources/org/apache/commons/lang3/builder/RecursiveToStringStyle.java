package org.apache.commons.lang3.builder;

import java.util.Collection;
import org.apache.commons.lang3.ClassUtils;

/* JADX INFO: loaded from: classes10.dex */
public class RecursiveToStringStyle extends ToStringStyle {
    private static final long serialVersionUID = 1;

    public RecursiveToStringStyle() {
    }

    protected boolean accept(Class<?> r1) {
        return true;
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer r3, String r4, Object r5) {
        if (ClassUtils.g(r5.getClass()) == false) goto L5;
    L9:
        super.appendDetail(r3, r4, r5);
        return;
    L5:
        if (String.class.equals(r5.getClass()) == true) goto L9;
        if (accept(r5.getClass()) == false) goto L9;
        r3.append(c.q(r5, this));
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    protected void appendDetail(StringBuffer r1, String r2, Collection<?> r3) {
        appendClassName(r1, r3);
        appendIdentityHashCode(r1, r3);
        appendDetail(r1, r2, r3.toArray());
    }
}
