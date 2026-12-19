package io.objectbox.query;

import io.objectbox.Property;
import java.util.Date;

/* JADX INFO: loaded from: classes10.dex */
public abstract class PropertyQueryConditionImpl<T> extends h<T> implements b<T> {
    public final Property<T> a;

    public static class ByteArrayCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;
        private final byte[] c;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation EQUAL = null;
            public static final Operation GREATER = null;
            public static final Operation GREATER_OR_EQUAL = null;
            public static final Operation LESS = null;
            public static final Operation LESS_OR_EQUAL = null;

            static {
                Operation r0 = new Operation("EQUAL", 0);
                EQUAL = r0;
                Operation r1 = new Operation("GREATER", 1);
                GREATER = r1;
                Operation r3 = new Operation("GREATER_OR_EQUAL", 2);
                GREATER_OR_EQUAL = r3;
                Operation r5 = new Operation("LESS", 3);
                LESS = r5;
                Operation r7 = new Operation("LESS_OR_EQUAL", 4);
                LESS_OR_EQUAL = r7;
                $VALUES = new Operation[]{r0, r1, r3, r5, r7};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public ByteArrayCondition(Property<T> r1, Operation r2, byte[] r3) {
            super(r1);
            this.b = r2;
            this.c = r3;
        }
    }

    public static class DoubleCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;
        private final double c;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation GREATER = null;
            public static final Operation GREATER_OR_EQUAL = null;
            public static final Operation LESS = null;
            public static final Operation LESS_OR_EQUAL = null;

            static {
                Operation r0 = new Operation("GREATER", 0);
                GREATER = r0;
                Operation r1 = new Operation("GREATER_OR_EQUAL", 1);
                GREATER_OR_EQUAL = r1;
                Operation r3 = new Operation("LESS", 2);
                LESS = r3;
                Operation r5 = new Operation("LESS_OR_EQUAL", 3);
                LESS_OR_EQUAL = r5;
                $VALUES = new Operation[]{r0, r1, r3, r5};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public DoubleCondition(Property<T> r1, Operation r2, double r3) {
            super(r1);
            this.b = r2;
            this.c = r3;
        }
    }

    public static class DoubleDoubleCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;
        private final double c;
        private final double d;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation BETWEEN = null;

            static {
                Operation r0 = new Operation("BETWEEN", 0);
                BETWEEN = r0;
                $VALUES = new Operation[]{r0};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public DoubleDoubleCondition(Property<T> r1, Operation r2, double r3, double r5) {
            super(r1);
            this.b = r2;
            this.c = r3;
            this.d = r5;
        }
    }

    public static class IntArrayCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;
        private final int[] c;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation IN = null;
            public static final Operation NOT_IN = null;

            static {
                Operation r0 = new Operation("IN", 0);
                IN = r0;
                Operation r1 = new Operation("NOT_IN", 1);
                NOT_IN = r1;
                $VALUES = new Operation[]{r0, r1};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public IntArrayCondition(Property<T> r1, Operation r2, int[] r3) {
            super(r1);
            this.b = r2;
            this.c = r3;
        }
    }

    public static class LongArrayCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;
        private final long[] c;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation IN = null;
            public static final Operation NOT_IN = null;

            static {
                Operation r0 = new Operation("IN", 0);
                IN = r0;
                Operation r1 = new Operation("NOT_IN", 1);
                NOT_IN = r1;
                $VALUES = new Operation[]{r0, r1};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public LongArrayCondition(Property<T> r1, Operation r2, long[] r3) {
            super(r1);
            this.b = r2;
            this.c = r3;
        }
    }

    public static class LongCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;
        private final long c;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation EQUAL = null;
            public static final Operation GREATER = null;
            public static final Operation GREATER_OR_EQUAL = null;
            public static final Operation LESS = null;
            public static final Operation LESS_OR_EQUAL = null;
            public static final Operation NOT_EQUAL = null;

            static {
                Operation r0 = new Operation("EQUAL", 0);
                EQUAL = r0;
                Operation r1 = new Operation("NOT_EQUAL", 1);
                NOT_EQUAL = r1;
                Operation r3 = new Operation("GREATER", 2);
                GREATER = r3;
                Operation r5 = new Operation("GREATER_OR_EQUAL", 3);
                GREATER_OR_EQUAL = r5;
                Operation r7 = new Operation("LESS", 4);
                LESS = r7;
                Operation r9 = new Operation("LESS_OR_EQUAL", 5);
                LESS_OR_EQUAL = r9;
                $VALUES = new Operation[]{r0, r1, r3, r5, r7, r9};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public LongCondition(Property<T> r1, Operation r2, long r3) {
            super(r1);
            this.b = r2;
            this.c = r3;
        }

        public LongCondition(Property<T> r3, Operation r4, Date r5) {
            this(r3, r4, r5.getTime());
        }

        public LongCondition(Property<T> r3, Operation r4, boolean r5) {
            if (r5 == false) goto L4;
            long r0 = 1;
        L5:
            this(r3, r4, r0);
            return;
        L4:
            r0 = 0;
            goto L5
        }
    }

    public static class LongLongCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;
        private final long c;
        private final long d;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation BETWEEN = null;

            static {
                Operation r0 = new Operation("BETWEEN", 0);
                BETWEEN = r0;
                $VALUES = new Operation[]{r0};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public LongLongCondition(Property<T> r1, Operation r2, long r3, long r5) {
            super(r1);
            this.b = r2;
            this.c = r3;
            this.d = r5;
        }

        public LongLongCondition(Property<T> r8, Operation r9, Date r10, Date r11) {
            this(r8, r9, r10.getTime(), r11.getTime());
        }
    }

    public static class NullCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation IS_NULL = null;
            public static final Operation NOT_NULL = null;

            static {
                Operation r0 = new Operation("IS_NULL", 0);
                IS_NULL = r0;
                Operation r1 = new Operation("NOT_NULL", 1);
                NOT_NULL = r1;
                $VALUES = new Operation[]{r0, r1};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public NullCondition(Property<T> r1, Operation r2) {
            super(r1);
            this.b = r2;
        }
    }

    public static class StringArrayCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;
        private final String[] c;
        private final QueryBuilder.StringOrder d;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation IN = null;

            static {
                Operation r0 = new Operation("IN", 0);
                IN = r0;
                $VALUES = new Operation[]{r0};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public StringArrayCondition(Property<T> r2, Operation r3, String[] r4) {
            this(r2, r3, r4, QueryBuilder.StringOrder.CASE_SENSITIVE);
        }

        public StringArrayCondition(Property<T> r1, Operation r2, String[] r3, QueryBuilder.StringOrder r4) {
            super(r1);
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }
    }

    public static class StringCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;
        private final String c;
        private final QueryBuilder.StringOrder d;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation CONTAINS = null;
            public static final Operation CONTAINS_ELEMENT = null;
            public static final Operation ENDS_WITH = null;
            public static final Operation EQUAL = null;
            public static final Operation GREATER = null;
            public static final Operation GREATER_OR_EQUAL = null;
            public static final Operation LESS = null;
            public static final Operation LESS_OR_EQUAL = null;
            public static final Operation NOT_EQUAL = null;
            public static final Operation STARTS_WITH = null;

            static {
                Operation r0 = new Operation("EQUAL", 0);
                EQUAL = r0;
                Operation r1 = new Operation("NOT_EQUAL", 1);
                NOT_EQUAL = r1;
                Operation r3 = new Operation("GREATER", 2);
                GREATER = r3;
                Operation r5 = new Operation("GREATER_OR_EQUAL", 3);
                GREATER_OR_EQUAL = r5;
                Operation r7 = new Operation("LESS", 4);
                LESS = r7;
                Operation r9 = new Operation("LESS_OR_EQUAL", 5);
                LESS_OR_EQUAL = r9;
                Operation r11 = new Operation("CONTAINS", 6);
                CONTAINS = r11;
                Operation r13 = new Operation("CONTAINS_ELEMENT", 7);
                CONTAINS_ELEMENT = r13;
                Operation r15 = new Operation("STARTS_WITH", 8);
                STARTS_WITH = r15;
                Operation r14 = new Operation("ENDS_WITH", 9);
                ENDS_WITH = r14;
                $VALUES = new Operation[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public StringCondition(Property<T> r2, Operation r3, String r4) {
            this(r2, r3, r4, QueryBuilder.StringOrder.CASE_SENSITIVE);
        }

        public StringCondition(Property<T> r1, Operation r2, String r3, QueryBuilder.StringOrder r4) {
            super(r1);
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }
    }

    public static class StringStringCondition<T> extends PropertyQueryConditionImpl<T> {
        private final Operation b;
        private final String c;
        private final String d;
        private final QueryBuilder.StringOrder e;

        public static final enum Operation extends Enum<Operation> {
            private static final /* synthetic */ Operation[] $VALUES = null;
            public static final Operation CONTAINS_KEY_VALUE = null;

            static {
                Operation r0 = new Operation("CONTAINS_KEY_VALUE", 0);
                CONTAINS_KEY_VALUE = r0;
                $VALUES = new Operation[]{r0};
            }

            private Operation(String r1, int r2) {
                super(r1, r2);
            }

            public static Operation valueOf(String r1) {
                return (Operation) Enum.valueOf(Operation.class, r1);
            }

            public static Operation[] values() {
                return (Operation[]) $VALUES.clone();
            }
        }

        public StringStringCondition(Property<T> r1, Operation r2, String r3, String r4, QueryBuilder.StringOrder r5) {
            super(r1);
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }
    }

    PropertyQueryConditionImpl(Property<T> r1) {
        this.a = r1;
    }
}
