package org.jsoup.select;

import org.jsoup.nodes.j;

/* JADX INFO: loaded from: classes12.dex */
public interface NodeFilter {

    public static final enum FilterResult extends Enum<FilterResult> {
        private static final /* synthetic */ FilterResult[] $VALUES = null;
        public static final FilterResult CONTINUE = null;
        public static final FilterResult REMOVE = null;
        public static final FilterResult SKIP_CHILDREN = null;
        public static final FilterResult SKIP_ENTIRELY = null;
        public static final FilterResult STOP = null;

        static {
            FilterResult r0 = new FilterResult("CONTINUE", 0);
            CONTINUE = r0;
            FilterResult r1 = new FilterResult("SKIP_CHILDREN", 1);
            SKIP_CHILDREN = r1;
            FilterResult r3 = new FilterResult("SKIP_ENTIRELY", 2);
            SKIP_ENTIRELY = r3;
            FilterResult r5 = new FilterResult("REMOVE", 3);
            REMOVE = r5;
            FilterResult r7 = new FilterResult("STOP", 4);
            STOP = r7;
            $VALUES = new FilterResult[]{r0, r1, r3, r5, r7};
        }

        private FilterResult(String r1, int r2) {
            super(r1, r2);
        }

        public static FilterResult valueOf(String r1) {
            return (FilterResult) Enum.valueOf(FilterResult.class, r1);
        }

        public static FilterResult[] values() {
            return (FilterResult[]) $VALUES.clone();
        }
    }

    FilterResult a(j r1, int r2);

    FilterResult b(j r1, int r2);
}
