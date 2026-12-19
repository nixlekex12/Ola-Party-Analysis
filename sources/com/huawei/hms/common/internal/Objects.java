package com.huawei.hms.common.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Objects {

    public static final class ToStringHelper {
        public final List<String> a;
        public final Object b;

        public ToStringHelper(Object r1) {
            this.b = Preconditions.checkNotNull(r1);
            this.a = new ArrayList();
        }

        public /* synthetic */ ToStringHelper(Object r1, a r2) {
            this(r1);
        }

        public final ToStringHelper add(String r4, Object r5) {
            String r6 = (String) Preconditions.checkNotNull(r4);
            String r7 = String.valueOf(r5);
            StringBuilder r0 = new StringBuilder((r6.length() + r7.length()) + 1);
            r0.append(r6);
            r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
            r0.append(r7);
            String r8 = r0.toString();
            this.a.add(r8);
            return this;
        }

        public final String toString() {
            String r0 = this.b.getClass().getSimpleName();
            StringBuilder r1 = new StringBuilder(100);
            r1.append(r0);
            r1.append('{');
            int r2 = this.a.size();
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L8;
            r1.append(this.a.get(r3));
            if (r3 >= (r2 - 1)) goto L7;
            r1.append(", ");
        L7:
            r3 = r3 + 1;
            goto L3
        L8:
            r1.append('}');
            return r1.toString();
        }
    }

    public static /* synthetic */ class a {
    }

    public Objects() {
        throw new AssertionError("Uninstantiable");
    }

    public static boolean equal(Object r1, Object r2) {
        if (r1 != r2) goto L5;
        return true;
    L5:
        if (r1 != null) goto L7;
    L9:
        return false;
    L7:
        if (r1.equals(r2) == false) goto L9;
        return true;
    }

    public static int hashCode(Object... r0) {
        return Arrays.hashCode(r0);
    }

    public static ToStringHelper toStringHelper(Object r2) {
        return new ToStringHelper(r2, null);
    }
}
