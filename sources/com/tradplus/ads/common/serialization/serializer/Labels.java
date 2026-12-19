package com.tradplus.ads.common.serialization.serializer;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class Labels {

    private static class DefaultLabelFilter implements LabelFilter {
        private String[] excludes;
        private String[] includes;

        public DefaultLabelFilter(String[] r4, String[] r5) {
            if (r4 == null) goto L5;
            String[] r1 = new String[r4.length];
            this.includes = r1;
            System.arraycopy(r4, 0, r1, 0, r4.length);
            Arrays.sort(this.includes);
        L5:
            if (r5 == null) goto L8;
            String[] r6 = new String[r5.length];
            this.excludes = r6;
            System.arraycopy(r5, 0, r6, 0, r5.length);
            Arrays.sort(this.excludes);
            return;
        }

        @Override // com.tradplus.ads.common.serialization.serializer.LabelFilter
        public boolean apply(String r4) {
            String[] r0 = this.excludes;
            if (r0 != null) goto L5;
            String[] r1 = this.includes;
            if (r1 != null) goto L12;
        L14:
            return false;
        L12:
            if (Arrays.binarySearch(r1, r4) < 0) goto L14;
            return true;
        L5:
            if (Arrays.binarySearch(r0, r4) < 0) goto L16;
            return false;
        L16:
            return true;
        }
    }

    public Labels() {
    }

    public static LabelFilter excludes(String... r2) {
        return new DefaultLabelFilter(null, r2);
    }

    public static LabelFilter includes(String... r2) {
        return new DefaultLabelFilter(r2, null);
    }
}
