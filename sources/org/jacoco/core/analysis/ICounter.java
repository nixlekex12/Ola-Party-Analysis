package org.jacoco.core.analysis;

/* JADX INFO: loaded from: classes12.dex */
public interface ICounter {

    public static final enum CounterValue extends Enum<CounterValue> {
        private static final /* synthetic */ CounterValue[] $VALUES = null;
        public static final CounterValue COVEREDCOUNT = null;
        public static final CounterValue COVEREDRATIO = null;
        public static final CounterValue MISSEDCOUNT = null;
        public static final CounterValue MISSEDRATIO = null;
        public static final CounterValue TOTALCOUNT = null;

        static {
            CounterValue r0 = new CounterValue("TOTALCOUNT", 0);
            TOTALCOUNT = r0;
            CounterValue r1 = new CounterValue("MISSEDCOUNT", 1);
            MISSEDCOUNT = r1;
            CounterValue r3 = new CounterValue("COVEREDCOUNT", 2);
            COVEREDCOUNT = r3;
            CounterValue r5 = new CounterValue("MISSEDRATIO", 3);
            MISSEDRATIO = r5;
            CounterValue r7 = new CounterValue("COVEREDRATIO", 4);
            COVEREDRATIO = r7;
            $VALUES = new CounterValue[]{r0, r1, r3, r5, r7};
        }

        private CounterValue(String r1, int r2) {
            super(r1, r2);
        }

        public static CounterValue valueOf(String r1) {
            return (CounterValue) Enum.valueOf(CounterValue.class, r1);
        }

        public static final CounterValue[] values() {
            return (CounterValue[]) $VALUES.clone();
        }
    }

    double a(CounterValue r1);
}
