package org.jacoco.core.analysis;

/* JADX INFO: loaded from: classes12.dex */
public interface ICoverageNode {

    public static final enum CounterEntity extends Enum<CounterEntity> {
        private static final /* synthetic */ CounterEntity[] $VALUES = null;
        public static final CounterEntity BRANCH = null;
        public static final CounterEntity CLASS = null;
        public static final CounterEntity COMPLEXITY = null;
        public static final CounterEntity INSTRUCTION = null;
        public static final CounterEntity LINE = null;
        public static final CounterEntity METHOD = null;

        static {
            CounterEntity r0 = new CounterEntity("INSTRUCTION", 0);
            INSTRUCTION = r0;
            CounterEntity r1 = new CounterEntity("BRANCH", 1);
            BRANCH = r1;
            CounterEntity r3 = new CounterEntity("LINE", 2);
            LINE = r3;
            CounterEntity r5 = new CounterEntity("COMPLEXITY", 3);
            COMPLEXITY = r5;
            CounterEntity r7 = new CounterEntity("METHOD", 4);
            METHOD = r7;
            CounterEntity r9 = new CounterEntity("CLASS", 5);
            CLASS = r9;
            $VALUES = new CounterEntity[]{r0, r1, r3, r5, r7, r9};
        }

        private CounterEntity(String r1, int r2) {
            super(r1, r2);
        }

        public static CounterEntity valueOf(String r1) {
            return (CounterEntity) Enum.valueOf(CounterEntity.class, r1);
        }

        public static final CounterEntity[] values() {
            return (CounterEntity[]) $VALUES.clone();
        }
    }

    public static final enum ElementType extends Enum<ElementType> {
        private static final /* synthetic */ ElementType[] $VALUES = null;
        public static final ElementType BUNDLE = null;
        public static final ElementType CLASS = null;
        public static final ElementType GROUP = null;
        public static final ElementType METHOD = null;
        public static final ElementType PACKAGE = null;
        public static final ElementType SOURCEFILE = null;

        static {
            ElementType r0 = new ElementType("METHOD", 0);
            METHOD = r0;
            ElementType r1 = new ElementType("CLASS", 1);
            CLASS = r1;
            ElementType r3 = new ElementType("SOURCEFILE", 2);
            SOURCEFILE = r3;
            ElementType r5 = new ElementType("PACKAGE", 3);
            PACKAGE = r5;
            ElementType r7 = new ElementType("BUNDLE", 4);
            BUNDLE = r7;
            ElementType r9 = new ElementType("GROUP", 5);
            GROUP = r9;
            $VALUES = new ElementType[]{r0, r1, r3, r5, r7, r9};
        }

        private ElementType(String r1, int r2) {
            super(r1, r2);
        }

        public static ElementType valueOf(String r1) {
            return (ElementType) Enum.valueOf(ElementType.class, r1);
        }

        public static final ElementType[] values() {
            return (ElementType[]) $VALUES.clone();
        }
    }

    ICounter a(CounterEntity r1);
}
