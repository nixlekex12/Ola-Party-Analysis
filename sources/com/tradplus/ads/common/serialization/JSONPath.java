package com.tradplus.ads.common.serialization;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexerBase;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.parser.deserializer.FieldDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.JavaBeanDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.serializer.FieldSerializer;
import com.tradplus.ads.common.serialization.serializer.JavaBeanSerializer;
import com.tradplus.ads.common.serialization.serializer.ObjectSerializer;
import com.tradplus.ads.common.serialization.serializer.SerializeConfig;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import com.tradplus.ads.common.serialization.util.IOUtils;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class JSONPath implements JSONAware {
    private static ConcurrentMap<String, JSONPath> pathCache;
    private boolean hasRefSegment;
    private ParserConfig parserConfig;
    private final String path;
    private Segment[] segments;
    private SerializeConfig serializeConfig;

    /* JADX INFO: renamed from: com.tradplus.ads.common.serialization.JSONPath$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator = null;

        static {
            int[] r0 = new int[Operator.values().length];
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator = r0;
            r0[Operator.EQ.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[Operator.NE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[Operator.GE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[Operator.GT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[Operator.LE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[Operator.LT.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    static class ArrayAccessSegment implements Segment {
        private final int index;

        public ArrayAccessSegment(int r1) {
            this.index = r1;
        }

        static /* synthetic */ int access$200(ArrayAccessSegment r0) {
            return r0.index;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r1, Object r2, Object r3) {
            return r1.getArrayItem(r3, this.index);
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r2, DefaultJSONParser r3, Context r4) {
            if (((JSONLexerBase) r3.lexer).seekArrayToItem(this.index) == true) goto L5;
            return;
        L5:
            if (r4.eval == false) goto L9;
            r4.object = r3.parse();
            return;
        }

        public boolean remove(JSONPath r2, Object r3) {
            return r2.removeArrayItem(r2, r3, this.index);
        }

        public boolean setValue(JSONPath r2, Object r3, Object r4) {
            return r2.setArrayItem(r2, r3, this.index, r4);
        }
    }

    private static class Context {
        final boolean eval;
        Object object;
        final Context parent;

        public Context(Context r1, boolean r2) {
            this.parent = r1;
            this.eval = r2;
        }
    }

    static class DoubleOpSegement extends PropertyFilter {
        private final Operator op;
        private final double value;

        public DoubleOpSegement(String r1, boolean r2, double r3, Operator r5) {
            super(r1, r2);
            this.value = r3;
            this.op = r5;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r4, Object r5, Object r6, Object r7) {
            Object r8 = get(r4, r5, r7);
            if (r8 != null) goto L6;
            return false;
        L6:
            if ((r8 instanceof Number) == true) goto L8;
            return false;
        L8:
            double r9 = ((Number) r8).doubleValue();
            switch(AnonymousClass1.$SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[this.op.ordinal()]) {
                case 1: goto L32;
                case 2: goto L28;
                case 3: goto L24;
                case 4: goto L20;
                case 5: goto L16;
                case 6: goto L12;
                default: goto L10;
            };
        L10:
            return false;
        L12:
            if (r9 >= this.value) goto L35;
            return true;
        L35:
            return false;
        L16:
            if (r9 > this.value) goto L36;
            return true;
        L36:
            return false;
        L20:
            if (r9 <= this.value) goto L37;
            return true;
        L37:
            return false;
        L24:
            if (r9 < this.value) goto L38;
            return true;
        L38:
            return false;
        L28:
            if (r9 == this.value) goto L39;
            return true;
        L39:
            return false;
        L32:
            if (r9 != this.value) goto L40;
            return true;
        L40:
            return false;
        }
    }

    interface Filter {
        boolean apply(JSONPath r1, Object r2, Object r3, Object r4);
    }

    static class FilterGroup implements Filter {
        private boolean and;
        private List<Filter> fitlers;

        public FilterGroup(Filter r3, Filter r4, boolean r5) {
            ArrayList r0 = new ArrayList(2);
            this.fitlers = r0;
            r0.add(r3);
            this.fitlers.add(r4);
            this.and = r5;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r5, Object r6, Object r7, Object r8) {
            if (this.and == false) goto L11;
            Iterator<Filter> r0 = this.fitlers.iterator();
        L6:
            if (r0.hasNext() == false) goto L10;
            if (r0.next().apply(r5, r6, r7, r8) == true) goto L6;
            return false;
        L10:
            return true;
        L11:
            Iterator<Filter> r1 = this.fitlers.iterator();
        L13:
            if (r1.hasNext() == false) goto L17;
            if (r1.next().apply(r5, r6, r7, r8) == false) goto L13;
            return true;
        L17:
            return false;
        }
    }

    public static class FilterSegment implements Segment {
        private final Filter filter;

        public FilterSegment(Filter r1) {
            this.filter = r1;
        }

        static /* synthetic */ Filter access$300(FilterSegment r0) {
            return r0.filter;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r5, Object r6, Object r7) {
            if (r7 != null) goto L5;
            return null;
        L5:
            JSONArray r1 = new JSONArray();
            if ((r7 instanceof Iterable) == false) goto L15;
            Iterator r0 = ((Iterable) r7).iterator();
        L9:
            if (r0.hasNext() == false) goto L13;
            Object r2 = r0.next();
            if (this.filter.apply(r5, r6, r7, r2) == false) goto L9;
            r1.add(r2);
            goto L9
        L13:
            return r1;
        L15:
            if (this.filter.apply(r5, r6, r7, r7) == false) goto L17;
            return r7;
        L17:
            return null;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r1, DefaultJSONParser r2, Context r3) {
            Object r4 = r2.parse();
            r3.object = eval(r1, r4, r4);
        }

        public boolean remove(JSONPath r4, Object r5, Object r6) {
            if (r6 != null) goto L6;
            return false;
        L6:
            if ((r6 instanceof Iterable) == false) goto L15;
            Iterator r0 = ((Iterable) r6).iterator();
        L9:
            if (r0.hasNext() == false) goto L13;
            Object r1 = r0.next();
            if (this.filter.apply(r4, r5, r6, r1) == false) goto L9;
            r0.remove();
            goto L9
        L13:
            return true;
        L15:
            return false;
        }
    }

    static class FloorSegment implements Segment {
        public static final FloorSegment instance = null;

        static {
            instance = new FloorSegment();
        }

        FloorSegment() {
        }

        private static Object floor(Object r2) {
            if (r2 != null) goto L6;
            return null;
        L6:
            if ((r2 instanceof Float) == false) goto L10;
            return Double.valueOf(Math.floor(((Float) r2).floatValue()));
        L10:
            if ((r2 instanceof Double) == false) goto L14;
            return Double.valueOf(Math.floor(((Double) r2).doubleValue()));
        L14:
            if ((r2 instanceof BigDecimal) == false) goto L18;
            return ((BigDecimal) r2).setScale(0, RoundingMode.FLOOR);
        L18:
            if ((r2 instanceof Byte) == false) goto L20;
        L30:
            return r2;
        L20:
            if ((r2 instanceof Short) == true) goto L30;
            if ((r2 instanceof Integer) == true) goto L30;
            if ((r2 instanceof Long) == true) goto L30;
            if ((r2 instanceof BigInteger) == true) goto L30;
            throw new UnsupportedOperationException();
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r2, Object r3, Object r4) {
            if ((r4 instanceof JSONArray) == false) goto L13;
            JSONArray r5 = (JSONArray) ((JSONArray) r4).clone();
            int r6 = 0;
        L6:
            if (r6 >= r5.size()) goto L11;
            Object r7 = r5.get(r6);
            Object r0 = floor(r7);
            if (r0 == r7) goto L10;
            r5.set(r6, r0);
        L10:
            r6 = r6 + 1;
            goto L6
        L11:
            return r5;
        L13:
            return floor(r4);
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r1, DefaultJSONParser r2, Context r3) {
            throw new UnsupportedOperationException();
        }
    }

    static class IntBetweenSegement extends PropertyFilter {
        private final long endValue;
        private final boolean not;
        private final long startValue;

        public IntBetweenSegement(String r1, boolean r2, long r3, long r5, boolean r7) {
            super(r1, r2);
            this.startValue = r3;
            this.endValue = r5;
            this.not = r7;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r2, Object r3, Object r4, Object r5) {
            Object r6 = get(r2, r3, r5);
            if (r6 != null) goto L7;
            return false;
        L7:
            if ((r6 instanceof Number) == false) goto L15;
            long r7 = TypeUtils.longExtractValue((Number) r6);
            if (r7 < this.startValue) goto L15;
            if (r7 > this.endValue) goto L15;
            return !this.not;
        L15:
            return this.not;
        }
    }

    static class IntInSegement extends PropertyFilter {
        private final boolean not;
        private final long[] values;

        public IntInSegement(String r1, boolean r2, long[] r3, boolean r4) {
            super(r1, r2);
            this.values = r3;
            this.not = r4;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r5, Object r6, Object r7, Object r8) {
            Object r9 = get(r5, r6, r8);
            int r10 = 0;
            if (r9 != null) goto L6;
            return false;
        L6:
            if ((r9 instanceof Number) == false) goto L15;
            long r11 = TypeUtils.longExtractValue((Number) r9);
            long[] r12 = this.values;
            int r0 = r12.length;
        L8:
            if (r10 >= r0) goto L15;
            if (r12[r10] == r11) goto L12;
            r10 = r10 + 1;
            goto L8
        L12:
            return !this.not;
        L15:
            return this.not;
        }
    }

    static class IntObjInSegement extends PropertyFilter {
        private final boolean not;
        private final Long[] values;

        public IntObjInSegement(String r1, boolean r2, Long[] r3, boolean r4) {
            super(r1, r2);
            this.values = r3;
            this.not = r4;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r5, Object r6, Object r7, Object r8) {
            Object r9 = get(r5, r6, r8);
            int r10 = 0;
            if (r9 != null) goto L14;
            Long[] r11 = this.values;
            int r12 = r11.length;
        L5:
            if (r10 >= r12) goto L12;
            if (r11[r10] == null) goto L9;
            r10 = r10 + 1;
        L9:
            return !this.not;
        L12:
            return this.not;
        L14:
            if ((r9 instanceof Number) == false) goto L25;
            long r13 = TypeUtils.longExtractValue((Number) r9);
            Long[] r14 = this.values;
            int r0 = r14.length;
        L16:
            if (r10 >= r0) goto L25;
            Long r1 = r14[r10];
            if (r1 == null) goto L23;
            if (r1.longValue() == r13) goto L9;
        L23:
            r10 = r10 + 1;
        L25:
            return this.not;
        }
    }

    static class IntOpSegement extends PropertyFilter {
        private final Operator op;
        private final long value;
        private BigDecimal valueDecimal;
        private Double valueDouble;
        private Float valueFloat;

        public IntOpSegement(String r1, boolean r2, long r3, Operator r5) {
            super(r1, r2);
            this.value = r3;
            this.op = r5;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r5, Object r6, Object r7, Object r8) {
            Object r9 = get(r5, r6, r8);
            if (r9 != null) goto L6;
            return false;
        L6:
            if ((r9 instanceof Number) == true) goto L9;
            return false;
        L9:
            if ((r9 instanceof BigDecimal) == false) goto L35;
            if (this.valueDecimal != null) goto L13;
            this.valueDecimal = BigDecimal.valueOf(this.value);
        L13:
            int r10 = this.valueDecimal.compareTo((BigDecimal) r9);
            switch(AnonymousClass1.$SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[this.op.ordinal()]) {
                case 1: goto L31;
                case 2: goto L28;
                case 3: goto L25;
                case 4: goto L22;
                case 5: goto L19;
                case 6: goto L16;
                default: goto L15;
            };
        L15:
            return false;
        L16:
            if (r10 <= 0) goto L113;
            return true;
        L113:
            return false;
        L19:
            if (r10 < 0) goto L114;
            return true;
        L114:
            return false;
        L22:
            if (r10 >= 0) goto L115;
            return true;
        L115:
            return false;
        L25:
            if (r10 > 0) goto L116;
            return true;
        L116:
            return false;
        L28:
            if (r10 == 0) goto L117;
            return true;
        L117:
            return false;
        L31:
            if (r10 != 0) goto L118;
            return true;
        L118:
            return false;
        L35:
            if ((r9 instanceof Float) == false) goto L61;
            if (this.valueFloat != null) goto L39;
            this.valueFloat = Float.valueOf(this.value);
        L39:
            int r11 = this.valueFloat.compareTo((Float) r9);
            switch(AnonymousClass1.$SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[this.op.ordinal()]) {
                case 1: goto L57;
                case 2: goto L54;
                case 3: goto L51;
                case 4: goto L48;
                case 5: goto L45;
                case 6: goto L42;
                default: goto L41;
            };
        L41:
            return false;
        L42:
            if (r11 <= 0) goto L119;
            return true;
        L119:
            return false;
        L45:
            if (r11 < 0) goto L120;
            return true;
        L120:
            return false;
        L48:
            if (r11 >= 0) goto L121;
            return true;
        L121:
            return false;
        L51:
            if (r11 > 0) goto L122;
            return true;
        L122:
            return false;
        L54:
            if (r11 == 0) goto L123;
            return true;
        L123:
            return false;
        L57:
            if (r11 != 0) goto L124;
            return true;
        L124:
            return false;
        L61:
            if ((r9 instanceof Double) == true) goto L63;
            long r0 = TypeUtils.longExtractValue((Number) r9);
            switch(AnonymousClass1.$SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[this.op.ordinal()]) {
                case 1: goto L110;
                case 2: goto L106;
                case 3: goto L102;
                case 4: goto L98;
                case 5: goto L94;
                case 6: goto L90;
                default: goto L88;
            };
        L88:
            return false;
        L90:
            if (r0 >= this.value) goto L131;
            return true;
        L131:
            return false;
        L94:
            if (r0 > this.value) goto L132;
            return true;
        L132:
            return false;
        L98:
            if (r0 <= this.value) goto L133;
            return true;
        L133:
            return false;
        L102:
            if (r0 < this.value) goto L134;
            return true;
        L134:
            return false;
        L106:
            if (r0 == this.value) goto L135;
            return true;
        L135:
            return false;
        L110:
            if (r0 != this.value) goto L136;
            return true;
        L136:
            return false;
        L63:
            if (this.valueDouble != null) goto L65;
            this.valueDouble = Double.valueOf(this.value);
        L65:
            int r12 = this.valueDouble.compareTo((Double) r9);
            switch(AnonymousClass1.$SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[this.op.ordinal()]) {
                case 1: goto L83;
                case 2: goto L80;
                case 3: goto L77;
                case 4: goto L74;
                case 5: goto L71;
                case 6: goto L68;
                default: goto L67;
            };
        L67:
            return false;
        L68:
            if (r12 <= 0) goto L125;
            return true;
        L125:
            return false;
        L71:
            if (r12 < 0) goto L126;
            return true;
        L126:
            return false;
        L74:
            if (r12 >= 0) goto L127;
            return true;
        L127:
            return false;
        L77:
            if (r12 > 0) goto L128;
            return true;
        L128:
            return false;
        L80:
            if (r12 == 0) goto L129;
            return true;
        L129:
            return false;
        L83:
            if (r12 != 0) goto L130;
            return true;
        L130:
            return false;
        }
    }

    static class JSONPathParser {
        private static final Pattern strArrayPatternx = null;
        private char ch;
        private boolean hasRefSegment;
        private int level;
        private final String path;
        private int pos;

        static {
            strArrayPatternx = Pattern.compile("'\\s*,\\s*'");
        }

        public JSONPathParser(String r1) {
            this.path = r1;
            next();
        }

        static /* synthetic */ boolean access$000(JSONPathParser r0) {
            return r0.hasRefSegment;
        }

        static boolean isDigitFirst(char r1) {
            if (r1 != '-') goto L5;
        L12:
            return true;
        L5:
            if (r1 == '+') goto L12;
            if (r1 >= '0') goto L9;
        L11:
            return false;
        L9:
            if (r1 > '9') goto L11;
            goto L11
        }

        void accept(char r4) {
            if (this.ch != ' ') goto L6;
            next();
        L6:
            if (this.ch != r4) goto L12;
            if (isEOF() == true) goto L13;
            next();
            return;
        L13:
            return;
        L12:
            throw new JSONPathException("expect '" + r4 + ", but '" + this.ch + "'");
        }

        Segment buildArraySegement(String r10) {
            int r0 = r10.length();
            int r1 = 0;
            char r2 = r10.charAt(0);
            int r3 = 1;
            int r4 = r0 - 1;
            char r5 = r10.charAt(r4);
            int r6 = r10.indexOf(44);
            int r8 = -1;
            if (r10.length() > 2) goto L5;
        L16:
            int r7 = r10.indexOf(58);
            if (r6 != (-1)) goto L32;
            if (r7 != (-1)) goto L32;
            if (TypeUtils.isNumber(r10) == false) goto L26;
            return new ArrayAccessSegment(Integer.parseInt(r10));
        L24:
            return new PropertySegment(r10, false);
        L26:
            if (r10.charAt(0) != '\"') goto L31;
            if (r10.charAt(r10.length() - 1) != '\"') goto L31;
            r10 = r10.substring(1, r10.length() - 1);
        L31:
            return new PropertySegment(r10, false);
        L32:
            if (r6 == (-1)) goto L39;
            String[] r11 = r10.split(",");
            int[] r9 = new int[r11.length];
        L35:
            if (r1 >= r11.length) goto L38;
            r9[r1] = Integer.parseInt(r11[r1]);
            r1 = r1 + 1;
            goto L35
        L38:
            return new MultiIndexSegment(r9);
        L39:
            if (r7 == (-1)) goto L68;
            String[] r12 = r10.split(":");
            int r13 = r12.length;
            int[] r14 = new int[r13];
            int r15 = 0;
        L42:
            if (r15 >= r12.length) goto L51;
            String r16 = r12[r15];
            if (r16.length() != 0) goto L49;
            if (r15 != 0) goto L48;
            r14[r15] = 0;
        L50:
            r15 = r15 + 1;
            goto L42
        L48:
            throw new UnsupportedOperationException();
        L49:
            r14[r15] = Integer.parseInt(r16);
            goto L50
        L51:
            int r17 = r14[0];
            if (r13 <= 1) goto L55;
            r8 = r14[1];
        L55:
            if (r13 != 3) goto L57;
            r3 = r14[2];
        L57:
            if (r8 < 0) goto L62;
            if (r8 >= r17) goto L62;
            throw new UnsupportedOperationException("end must greater than or equals start. start " + r17 + ",  end " + r8);
        L62:
            if (r3 <= 0) goto L66;
            return new RangeSegment(r17, r8, r3);
        L66:
            throw new UnsupportedOperationException("step must greater than zero : " + r3);
        L68:
            throw new UnsupportedOperationException();
        L5:
            if (r2 != '\'') goto L16;
            if (r5 != '\'') goto L16;
            String r18 = r10.substring(1, r4);
            if (r6 == (-1)) goto L15;
            if (strArrayPatternx.matcher(r10).find() == false) goto L15;
            return new MultiPropertySegment(r18.split("'\\s*,\\s*'"));
        L15:
            return new PropertySegment(r18, false);
        }

        public Segment[] explain() {
            String r0 = this.path;
            if (r0 == null) goto L26;
            if (r0.length() == 0) goto L26;
            Segment[] r1 = new Segment[8];
        L7:
            Segment r2 = readSegement();
            if (r2 == null) goto L9;
            if ((r2 instanceof PropertySegment) == false) goto L21;
            PropertySegment r3 = (PropertySegment) r2;
            if (PropertySegment.access$100(r3) == true) goto L21;
            if (PropertySegment.access$400(r3).equals("*") == true) goto L7;
        L21:
            int r4 = this.level;
            if (r4 != r1.length) goto L24;
            Segment[] r5 = new Segment[(r4 * 3) / 2];
            System.arraycopy(r1, 0, r5, 0, r4);
            r1 = r5;
        L24:
            int r6 = this.level;
            this.level = r6 + 1;
            r1[r6] = r2;
            goto L7
        L9:
            int r7 = this.level;
            if (r7 != r1.length) goto L12;
            return r1;
        L12:
            Segment[] r8 = new Segment[r7];
            System.arraycopy(r1, 0, r8, 0, r7);
            return r8;
        L26:
            throw new IllegalArgumentException();
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0034 -> B:15:0x002b). Please report as a decompilation issue!!! */
        Filter filterRest(Filter r6) {
            char r0 = this.ch;
            boolean r1 = true;
            if (r0 != '&') goto L5;
            boolean r4 = true;
        L6:
            if (r0 != '&') goto L10;
            if (getNextChar() != '&') goto L10;
        L13:
            next();
            next();
            if (this.ch != '(') goto L16;
        L15:
            next();
        L18:
            if (this.ch == ' ') goto L15;
            FilterGroup r2 = new FilterGroup(r6, (Filter) parseArrayAccessFilter(false), r4);
            if (r1 == false) goto L26;
            if (this.ch != ')') goto L26;
            next();
        L26:
            return r2;
        L16:
            r1 = false;
        L10:
            if (this.ch == '|') goto L12;
            return r6;
        L12:
            if (getNextChar() == '|') goto L13;
            return r6;
        L5:
            r4 = false;
            goto L6
        }

        char getNextChar() {
            return this.path.charAt(this.pos);
        }

        boolean isEOF() {
            if (this.pos < this.path.length()) goto L5;
            return true;
        L5:
            return false;
        }

        void next() {
            String r0 = this.path;
            int r1 = this.pos;
            this.pos = r1 + 1;
            this.ch = r0.charAt(r1);
        }

        Segment parseArrayAccess(boolean r2) {
            Object r3 = parseArrayAccessFilter(r2);
            if ((r3 instanceof Segment) == false) goto L7;
            return (Segment) r3;
        L7:
            return new FilterSegment((Filter) r3);
        }

        Object parseArrayAccessFilter(boolean r27) {
            if (r27 == false) goto L6;
            accept('[');
        L6:
            if (this.ch != '?') goto L12;
            next();
            accept('(');
            int r1 = 1;
        L9:
            if (this.ch != '(') goto L11;
            next();
            r1 = r1 + 1;
            goto L9
        L11:
            boolean r2 = true;
        L13:
            skipWhitespace();
            if (r2 == true) goto L85;
            if (IOUtils.firstIdentifier(this.ch) == true) goto L85;
            if (Character.isJavaIdentifierStart(this.ch) == true) goto L85;
            char r3 = this.ch;
            if (r3 == '\\') goto L85;
            if (r3 == '@') goto L85;
            int r4 = this.pos - 1;
        L24:
            char r5 = this.ch;
            if (r5 == ']') goto L38;
            if (r5 == '/') goto L38;
            if (isEOF() == true) goto L38;
            char r6 = this.ch;
            if (r6 != '.') goto L35;
            if (r2 == true) goto L35;
            if (r2 == true) goto L35;
            if (r3 != '\'') goto L38;
        L35:
            if (r6 != '\\') goto L37;
            next();
        L37:
            next();
        L38:
            if (r27 == true) goto L45;
            char r7 = this.ch;
            if (r7 == '/') goto L45;
            if (r7 == '.') goto L45;
            int r8 = this.pos;
        L46:
            String r9 = this.path.substring(r4, r8);
            if (r9.indexOf(92) == 0) goto L64;
            StringBuilder r10 = new StringBuilder(r9.length());
            int r11 = 0;
        L50:
            if (r11 >= r9.length()) goto L62;
            char r12 = r9.charAt(r11);
            if (r12 == '\\') goto L54;
        L60:
            r10.append(r12);
        L61:
            r11 = r11 + 1;
            goto L50
        L54:
            if (r11 >= (r9.length() - 1)) goto L60;
            int r14 = r11 + 1;
            char r15 = r9.charAt(r14);
            if (r15 == '@') goto L59;
            if (r12 == '\\') goto L59;
            if (r12 != '\"') goto L60;
        L59:
            r10.append(r15);
            r11 = r14;
            goto L61
        L62:
            r9 = r10.toString();
        L64:
            if (r9.indexOf("\\.") == (-1)) goto L78;
            if (r3 == '\'') goto L67;
        L71:
            String r13 = r9.replaceAll("\\\\\\.", "\\.");
            if (r13.indexOf("\\-") == (-1)) goto L74;
            r13 = r13.replaceAll("\\\\-", "-");
        L74:
            if (r2 == false) goto L77;
            accept(')');
        L77:
            return new PropertySegment(r13, false);
        L67:
            if (r9.length() <= 2) goto L71;
            if (r9.charAt(r9.length() - 1) != r3) goto L71;
            r13 = r9.substring(1, r9.length() - 1);
            goto L74
        L78:
            Segment r16 = buildArraySegement(r9);
            if (r27 == true) goto L81;
        L83:
            return r16;
        L81:
            if (isEOF() == true) goto L83;
            accept(']');
        L45:
            r8 = this.pos - 1;
        L85:
            if (this.ch != '@') goto L87;
            next();
            accept('.');
        L87:
            String r17 = readName();
            skipWhitespace();
            if (r2 == false) goto L102;
            if (this.ch != ')') goto L102;
            next();
            Filter r18 = new NotNullSegement(r17, false);
        L92:
            char r19 = this.ch;
            if (r19 != ' ') goto L95;
            next();
            goto L92
        L95:
            if (r19 == '&') goto L97;
            if (r19 == '|') goto L97;
        L98:
            if (r27 == false) goto L100;
            accept(']');
        L100:
            return r18;
        L97:
            r18 = filterRest(r18);
        L102:
            if (r27 == true) goto L104;
        L118:
            skipWhitespace();
            if (this.ch != '(') goto L121;
            next();
            accept(')');
            skipWhitespace();
            boolean r110 = true;
        L122:
            Operator r111 = readOp();
            skipWhitespace();
            if (r111 == Operator.BETWEEN) goto L472;
            if (r111 == Operator.NOT_BETWEEN) goto L472;
            if (r111 == Operator.IN) goto L331;
            if (r111 == Operator.NOT_IN) goto L331;
            char r20 = this.ch;
            if (r20 == '\'') goto L267;
            if (r20 == '\"') goto L267;
            if (isDigitFirst(r20) == false) goto L162;
            long r21 = readLongValue();
            if (this.ch != '.') goto L141;
            double r22 = readDoubleValue(r21);
        L143:
            if (r22 != 0.0d) goto L145;
            Filter r23 = new IntOpSegement(r17, r110, r21, r111);
        L146:
            char r24 = this.ch;
            if (r24 != ' ') goto L149;
            next();
            goto L146
        L149:
            if (r1 > 1) goto L151;
        L153:
            char r25 = this.ch;
            if (r25 == '&') goto L156;
            if (r25 == '|') goto L156;
        L157:
            if (r2 == false) goto L159;
            accept(')');
        L159:
            if (r27 == false) goto L161;
            accept(']');
        L161:
            return r23;
        L156:
            r23 = filterRest(r23);
            goto L157
        L151:
            if (r24 != ')') goto L153;
            next();
            goto L153
        L145:
            r23 = new DoubleOpSegement(r17, r110, r22, r111);
            goto L146
        L141:
            r22 = 0.0d;
            goto L143
        L162:
            char r26 = this.ch;
            if (r26 != '$') goto L173;
            RefOpSegement r28 = new RefOpSegement(r17, r110, readSegement(), r111);
            this.hasRefSegment = true;
        L166:
            if (this.ch != ' ') goto L168;
            next();
            goto L166
        L168:
            if (r2 == false) goto L170;
            accept(')');
        L170:
            if (r27 == false) goto L172;
            accept(']');
        L172:
            return r28;
        L173:
            if (r26 != '/') goto L191;
            StringBuilder r29 = new StringBuilder();
        L175:
            next();
            char r30 = this.ch;
            if (r30 == '/') goto L177;
            if (r30 != '\\') goto L189;
            next();
            r30 = this.ch;
        L189:
            r29.append(r30);
            goto L175
        L177:
            next();
            if (this.ch != 'i') goto L180;
            next();
            int r31 = 2;
        L181:
            RegMatchSegement r32 = new RegMatchSegement(r17, r110, Pattern.compile(r29.toString(), r31), r111);
            if (r2 == false) goto L184;
            accept(')');
        L184:
            if (r27 == false) goto L186;
            accept(']');
        L186:
            return r32;
        L180:
            r31 = 0;
            goto L181
        L191:
            if (r26 != 'n') goto L216;
            if ("null".equals(readName()) == false) goto L266;
            if (r111 != Operator.EQ) goto L198;
            Filter r33 = new NullSegement(r17, r110);
        L201:
            if (r33 == null) goto L208;
        L202:
            char r34 = this.ch;
            if (r34 != ' ') goto L205;
            next();
            goto L202
        L205:
            if (r34 == '&') goto L207;
            if (r34 != '|') goto L208;
        L207:
            r33 = filterRest(r33);
        L208:
            if (r2 == false) goto L210;
            accept(')');
        L210:
            accept(']');
            if (r33 == null) goto L214;
            return r33;
        L214:
            throw new UnsupportedOperationException();
        L198:
            if (r111 != Operator.NE) goto L200;
            r33 = new NotNullSegement(r17, r110);
            goto L201
        L200:
            r33 = null;
        L266:
            throw new UnsupportedOperationException();
        L216:
            if (r26 != 't') goto L241;
            if ("true".equals(readName()) == false) goto L266;
            if (r111 != Operator.EQ) goto L223;
            Filter r35 = new ValueSegment(r17, r110, Boolean.TRUE, true);
        L226:
            if (r35 == null) goto L233;
        L227:
            char r36 = this.ch;
            if (r36 != ' ') goto L230;
            next();
            goto L227
        L230:
            if (r36 == '&') goto L232;
            if (r36 != '|') goto L233;
        L232:
            r35 = filterRest(r35);
        L233:
            if (r2 == false) goto L235;
            accept(')');
        L235:
            accept(']');
            if (r35 == null) goto L239;
            return r35;
        L239:
            throw new UnsupportedOperationException();
        L223:
            if (r111 != Operator.NE) goto L225;
            r35 = new ValueSegment(r17, r110, Boolean.TRUE, false);
            goto L226
        L225:
            r35 = null;
            goto L226
        L241:
            if (r26 != 'f') goto L266;
            if ("false".equals(readName()) == false) goto L266;
            if (r111 != Operator.EQ) goto L248;
            Filter r37 = new ValueSegment(r17, r110, Boolean.FALSE, true);
        L251:
            if (r37 == null) goto L258;
        L252:
            char r38 = this.ch;
            if (r38 != ' ') goto L255;
            next();
            goto L252
        L255:
            if (r38 == '&') goto L257;
            if (r38 != '|') goto L258;
        L257:
            r37 = filterRest(r37);
        L258:
            if (r2 == false) goto L260;
            accept(')');
        L260:
            accept(']');
            if (r37 == null) goto L264;
            return r37;
        L264:
            throw new UnsupportedOperationException();
        L248:
            if (r111 != Operator.NE) goto L250;
            r37 = new ValueSegment(r17, r110, Boolean.FALSE, false);
            goto L251
        L250:
            r37 = null;
        L267:
            String r39 = readString();
            if (r111 != Operator.RLIKE) goto L271;
            Filter r40 = new RlikeSegement(r17, r110, r39, false);
        L319:
            char r41 = this.ch;
            if (r41 != ' ') goto L322;
            next();
            goto L319
        L322:
            if (r41 == '&') goto L324;
            if (r41 == '|') goto L324;
        L325:
            if (r2 == false) goto L327;
            accept(')');
        L327:
            if (r27 == false) goto L329;
            accept(']');
        L329:
            return r40;
        L324:
            r40 = filterRest(r40);
            goto L325
        L271:
            if (r111 != Operator.NOT_RLIKE) goto L275;
            Filter r42 = new RlikeSegement(r17, r110, r39, true);
        L273:
            r40 = r42;
            goto L319
        L275:
            if (r111 == Operator.LIKE) goto L281;
            if (r111 == Operator.NOT_LIKE) goto L281;
            r40 = new StringOpSegement(r17, r110, r39, r111);
        L281:
            if (r39.indexOf("%%") == (-1)) goto L284;
            r39 = r39.replaceAll("%%", "%");
            goto L281
        L284:
            if (r111 != Operator.NOT_LIKE) goto L286;
            boolean r210 = true;
        L287:
            int r43 = r39.indexOf(37);
            if (r43 == (-1)) goto L290;
            String[] r44 = r39.split("%");
            if (r43 != 0) goto L304;
            if (r39.charAt(r39.length() - 1) != '%') goto L299;
            int r45 = r44.length - 1;
            String[] r46 = new String[r45];
            System.arraycopy(r44, 1, r46, 0, r45);
            String[] r211 = r46;
        L309:
            String r212 = null;
            String r213 = null;
        L318:
            r40 = new MatchSegement(r17, r110, r212, r213, r211, r210);
            goto L319
        L299:
            String r47 = r44[r44.length - 1];
            if (r44.length <= 2) goto L302;
            int r48 = r44.length - 2;
            String[] r112 = new String[r48];
            System.arraycopy(r44, 1, r112, 0, r48);
            r213 = r47;
            r211 = r112;
            r212 = null;
            goto L318
        L302:
            r213 = r47;
            r212 = null;
            r211 = null;
            goto L318
        L304:
            if (r39.charAt(r39.length() - 1) != '%') goto L311;
            if (r44.length != 1) goto L308;
            String r49 = r44[0];
        L313:
            r212 = r49;
            r213 = null;
            r211 = null;
            goto L318
        L308:
            r211 = r44;
            goto L309
        L311:
            if (r44.length != 1) goto L315;
            r49 = r44[0];
            goto L313
        L315:
            if (r44.length != 2) goto L317;
            r212 = r44[0];
            r213 = r44[1];
            r211 = null;
            goto L318
        L317:
            String r50 = r44[0];
            String r113 = r44[r44.length - 1];
            int r114 = r44.length - 2;
            String[] r51 = new String[r114];
            System.arraycopy(r44, 1, r51, 0, r114);
            r212 = r50;
            r211 = r51;
            r213 = r113;
            goto L318
        L290:
            if (r111 != Operator.LIKE) goto L292;
            Operator r52 = Operator.EQ;
        L293:
            r42 = new StringOpSegement(r17, r110, r39, r52);
            goto L273
        L292:
            r52 = Operator.NE;
            goto L293
        L286:
            r210 = false;
        L331:
            if (r111 != Operator.NOT_IN) goto L333;
            boolean r53 = true;
        L334:
            accept('(');
            JSONArray r54 = new JSONArray();
            r54.add(readValue());
        L335:
            skipWhitespace();
            if (this.ch != ',') goto L337;
            next();
            r54.add(readValue());
            goto L335
        L337:
            Iterator<Object> r55 = r54.iterator();
            boolean r56 = true;
            boolean r115 = true;
            boolean r116 = true;
        L339:
            if (r55.hasNext() == false) goto L360;
            Object r117 = r55.next();
            if (r117 == null) goto L342;
            Class<?> r118 = r117.getClass();
            if (r115 == true) goto L347;
        L355:
            if (r56 == false) goto L339;
            if (r118 == String.class) goto L339;
            r56 = false;
            goto L339
        L347:
            if (r118 == Byte.class) goto L355;
            if (r118 == Short.class) goto L355;
            if (r118 == Integer.class) goto L355;
            if (r118 == Long.class) goto L355;
            r115 = false;
            r116 = false;
            goto L355
        L342:
            if (r115 == false) goto L339;
            r115 = false;
            goto L339
        L360:
            if (r54.size() == 1) goto L362;
        L378:
            if (r115 == true) goto L380;
            if (r56 == true) goto L416;
            int r57 = 0;
            if (r116 == false) goto L469;
            int r58 = r54.size();
            Long[] r59 = new Long[r58];
        L450:
            if (r57 >= r58) goto L455;
            Number r119 = (Number) r54.get(r57);
            if (r119 == null) goto L454;
            r59[r57] = Long.valueOf(TypeUtils.longExtractValue(r119));
        L454:
            r57 = r57 + 1;
            goto L450
        L455:
            Filter r60 = new IntObjInSegement(r17, r110, r59, r53);
        L456:
            char r61 = this.ch;
            if (r61 != ' ') goto L459;
            next();
            goto L456
        L459:
            if (r61 == '&') goto L461;
            if (r61 == '|') goto L461;
        L462:
            accept(')');
            if (r2 == false) goto L465;
            accept(')');
        L465:
            if (r27 == false) goto L467;
            accept(']');
        L467:
            return r60;
        L461:
            r60 = filterRest(r60);
            goto L462
        L469:
            throw new UnsupportedOperationException();
        L416:
            if (r54.size() != 1) goto L434;
            String r62 = (String) r54.get(0);
            if (r53 == false) goto L420;
            Operator r63 = Operator.NE;
        L421:
            Filter r64 = new StringOpSegement(r17, r110, r62, r63);
        L422:
            char r65 = this.ch;
            if (r65 != ' ') goto L425;
            next();
            goto L422
        L425:
            if (r65 == '&') goto L427;
            if (r65 == '|') goto L427;
        L428:
            accept(')');
            if (r2 == false) goto L431;
            accept(')');
        L431:
            if (r27 == false) goto L433;
            accept(']');
        L433:
            return r64;
        L427:
            r64 = filterRest(r64);
            goto L428
        L420:
            r63 = Operator.EQ;
            goto L421
        L434:
            String[] r66 = new String[r54.size()];
            r54.toArray(r66);
            Filter r67 = new StringInSegement(r17, r110, r66, r53);
        L435:
            char r68 = this.ch;
            if (r68 != ' ') goto L438;
            next();
            goto L435
        L438:
            if (r68 == '&') goto L440;
            if (r68 == '|') goto L440;
        L441:
            accept(')');
            if (r2 == false) goto L444;
            accept(')');
        L444:
            if (r27 == false) goto L446;
            accept(']');
        L446:
            return r67;
        L440:
            r67 = filterRest(r67);
            goto L441
        L380:
            if (r54.size() != 1) goto L398;
            long r214 = TypeUtils.longExtractValue((Number) r54.get(0));
            if (r53 == false) goto L384;
            Operator r69 = Operator.NE;
        L385:
            Filter r70 = new IntOpSegement(r17, r110, r214, r69);
        L386:
            char r71 = this.ch;
            if (r71 != ' ') goto L389;
            next();
            goto L386
        L389:
            if (r71 == '&') goto L391;
            if (r71 == '|') goto L391;
        L392:
            accept(')');
            if (r2 == false) goto L395;
            accept(')');
        L395:
            if (r27 == false) goto L397;
            accept(']');
        L397:
            return r70;
        L391:
            r70 = filterRest(r70);
            goto L392
        L384:
            r69 = Operator.EQ;
            goto L385
        L398:
            int r72 = r54.size();
            long[] r73 = new long[r72];
            int r74 = 0;
        L399:
            if (r74 >= r72) goto L401;
            r73[r74] = TypeUtils.longExtractValue((Number) r54.get(r74));
            r74 = r74 + 1;
            goto L399
        L401:
            Filter r75 = new IntInSegement(r17, r110, r73, r53);
        L402:
            char r76 = this.ch;
            if (r76 != ' ') goto L405;
            next();
            goto L402
        L405:
            if (r76 == '&') goto L407;
            if (r76 == '|') goto L407;
        L408:
            accept(')');
            if (r2 == false) goto L411;
            accept(')');
        L411:
            if (r27 == false) goto L413;
            accept(']');
        L413:
            return r75;
        L407:
            r75 = filterRest(r75);
            goto L408
        L362:
            if (r54.get(0) != null) goto L378;
            if (r53 == false) goto L365;
            Filter r77 = new NotNullSegement(r17, r110);
        L366:
            char r78 = this.ch;
            if (r78 != ' ') goto L369;
            next();
            goto L366
        L369:
            if (r78 == '&') goto L371;
            if (r78 == '|') goto L371;
        L372:
            accept(')');
            if (r2 == false) goto L375;
            accept(')');
        L375:
            if (r27 == false) goto L377;
            accept(']');
        L377:
            return r77;
        L371:
            r77 = filterRest(r77);
            goto L372
        L365:
            r77 = new NullSegement(r17, r110);
            goto L366
        L333:
            r53 = false;
        L472:
            if (r111 != Operator.NOT_BETWEEN) goto L474;
            boolean r215 = true;
        L475:
            Object r79 = readValue();
            if ("and".equalsIgnoreCase(readName()) == false) goto L491;
            Object r80 = readValue();
            if (r79 == null) goto L489;
            if (r80 == null) goto L489;
            if (JSONPath.isInt(r79.getClass()) == false) goto L487;
            if (JSONPath.isInt(r80.getClass()) == false) goto L487;
            return new IntBetweenSegement(r17, r110, TypeUtils.longExtractValue((Number) r79), TypeUtils.longExtractValue((Number) r80), r215);
        L487:
            throw new JSONPathException(this.path);
        L489:
            throw new JSONPathException(this.path);
        L491:
            throw new JSONPathException(this.path);
        L474:
            r215 = false;
            goto L475
        L121:
            r110 = false;
            goto L122
        L104:
            if (this.ch != ']') goto L118;
            next();
            Filter r81 = new NotNullSegement(r17, false);
        L106:
            char r82 = this.ch;
            if (r82 != ' ') goto L109;
            next();
            goto L106
        L109:
            if (r82 == '&') goto L111;
            if (r82 == '|') goto L111;
        L112:
            accept(')');
            if (r2 == false) goto L115;
            accept(')');
        L115:
            if (r27 == false) goto L117;
            accept(']');
        L117:
            return r81;
        L111:
            r81 = filterRest(r81);
            goto L112
        L12:
            r1 = 0;
            r2 = false;
            goto L13
        }

        protected double readDoubleValue(long r4) {
            int r0 = this.pos - 1;
        L3:
            next();
            char r1 = this.ch;
            if (r1 < '0') goto L9;
            if (r1 <= '9') goto L3;
        L9:
            return Double.parseDouble(this.path.substring(r0, this.pos - 1)) + r4;
        }

        protected long readLongValue() {
            int r0 = this.pos - 1;
            char r1 = this.ch;
            if (r1 != '+') goto L5;
        L8:
            JSONPathParser r2 = this;
            r2.next();
        L10:
            char r3 = r2.ch;
            if (r3 < '0') goto L16;
            if (r3 > '9') goto L16;
            r2.next();
        L16:
            return Long.parseLong(r2.path.substring(r0, r2.pos - 1));
        L5:
            if (r1 == '-') goto L8;
            r2 = this;
            goto L10
        }

        String readName() {
            skipWhitespace();
            char r0 = this.ch;
            if (r0 != '\\') goto L5;
        L9:
            StringBuilder r1 = new StringBuilder();
        L11:
            if (isEOF() == true) goto L24;
            char r2 = this.ch;
            if (r2 != '\\') goto L19;
            next();
            r1.append(this.ch);
            if (isEOF() == false) goto L22;
            return r1.toString();
        L22:
            next();
            goto L11
        L19:
            if (Character.isJavaIdentifierPart(r2) == false) goto L24;
            r1.append(this.ch);
        L24:
            if (isEOF() == false) goto L29;
            if (Character.isJavaIdentifierPart(this.ch) == false) goto L29;
            r1.append(this.ch);
        L29:
            return r1.toString();
        L5:
            if (Character.isJavaIdentifierStart(r0) == true) goto L9;
            throw new JSONPathException("illeal jsonpath syntax. " + this.path);
        }

        protected Operator readOp() {
            char r0 = this.ch;
            if (r0 != '=') goto L11;
            next();
            char r1 = this.ch;
            if (r1 != '~') goto L7;
            next();
            Operator r2 = Operator.REG_MATCH;
        L26:
            if (r2 != null) goto L60;
            String r3 = readName();
            if ("not".equalsIgnoreCase(r3) == false) goto L44;
            skipWhitespace();
            String r4 = readName();
            if ("like".equalsIgnoreCase(r4) == false) goto L33;
            return Operator.NOT_LIKE;
        L33:
            if ("rlike".equalsIgnoreCase(r4) == false) goto L36;
            return Operator.NOT_RLIKE;
        L36:
            if ("in".equalsIgnoreCase(r4) == true) goto L64;
            if ("between".equalsIgnoreCase(r4) == false) goto L42;
            return Operator.NOT_BETWEEN;
        L42:
            throw new UnsupportedOperationException();
        L64:
            return Operator.NOT_IN;
        L44:
            if ("nin".equalsIgnoreCase(r3) == true) goto L64;
            if ("like".equalsIgnoreCase(r3) == false) goto L50;
            return Operator.LIKE;
        L50:
            if ("rlike".equalsIgnoreCase(r3) == false) goto L53;
            return Operator.RLIKE;
        L53:
            if ("in".equalsIgnoreCase(r3) == false) goto L56;
            return Operator.IN;
        L56:
            if ("between".equalsIgnoreCase(r3) == false) goto L59;
            return Operator.BETWEEN;
        L59:
            throw new UnsupportedOperationException();
        L60:
            return r2;
        L7:
            if (r1 != '=') goto L9;
            next();
        L9:
            r2 = Operator.EQ;
            goto L26
        L11:
            if (r0 != '!') goto L14;
            next();
            accept('=');
            r2 = Operator.NE;
            goto L26
        L14:
            if (r0 != '<') goto L20;
            next();
            if (this.ch != '=') goto L18;
            next();
            r2 = Operator.LE;
            goto L26
        L18:
            r2 = Operator.LT;
            goto L26
        L20:
            if (r0 != '>') goto L25;
            next();
            if (this.ch != '=') goto L24;
            next();
            r2 = Operator.GE;
            goto L26
        L24:
            r2 = Operator.GT;
            goto L26
        L25:
            r2 = null;
            goto L26
        }

        Segment readSegement() {
            boolean r1 = true;
            if (this.level != 0) goto L21;
            if (this.path.length() != 1) goto L21;
            if (isDigitFirst(this.ch) == true) goto L9;
            char r0 = this.ch;
            if (r0 < 'a') goto L15;
            if (r0 > 'z') goto L15;
        L19:
            return new PropertySegment(Character.toString(r0), false);
        L15:
            if (r0 < 'A') goto L21;
            if (r0 > 'Z') goto L21;
        L9:
            return new ArrayAccessSegment(this.ch - '0');
        L21:
            if (isEOF() == true) goto L114;
            skipWhitespace();
            char r2 = this.ch;
            if (r2 != '$') goto L29;
            next();
            skipWhitespace();
            if (this.ch != '?') goto L21;
            return new FilterSegment((Filter) parseArrayAccessFilter(false));
        L29:
            if (r2 != '.') goto L31;
        L45:
            next();
            if (r2 == '.') goto L48;
        L60:
            r1 = false;
        L61:
            char r3 = this.ch;
            if (r3 != '*') goto L71;
            if (isEOF() == true) goto L66;
            next();
        L66:
            if (r1 == false) goto L69;
            return WildCardSegment.instance_deep;
        L69:
            return WildCardSegment.instance;
        L71:
            if (isDigitFirst(r3) == true) goto L73;
            String r4 = readName();
            if (this.ch != '(') goto L113;
            next();
            if (this.ch != ')') goto L111;
            if (isEOF() == true) goto L82;
            next();
        L82:
            if ("size".equals(r4) == true) goto L109;
            if ("length".equals(r4) == true) goto L109;
            if ("max".equals(r4) == false) goto L91;
            return MaxSegment.instance;
        L91:
            if ("min".equals(r4) == false) goto L95;
            return MinSegment.instance;
        L95:
            if ("keySet".equals(r4) == false) goto L99;
            return KeySetSegment.instance;
        L99:
            if ("type".equals(r4) == false) goto L103;
            return TypeSegment.instance;
        L103:
            if ("floor".equals(r4) == false) goto L107;
            return FloorSegment.instance;
        L107:
            throw new JSONPathException("not support jsonpath : " + this.path);
        L109:
            return SizeSegment.instance;
        L111:
            throw new JSONPathException("not support jsonpath : " + this.path);
        L113:
            return new PropertySegment(r4, r1);
        L73:
            return parseArrayAccess(false);
        L48:
            if (this.ch != '.') goto L60;
            next();
            int r5 = this.path.length();
            int r7 = this.pos;
            if (r5 <= (r7 + 3)) goto L61;
            if (this.ch != '[') goto L61;
            if (this.path.charAt(r7) != '*') goto L61;
            if (this.path.charAt(this.pos + 1) != ']') goto L61;
            if (this.path.charAt(this.pos + 2) != '.') goto L61;
            next();
            next();
            next();
            next();
            goto L61
        L31:
            if (r2 == '/') goto L45;
            if (r2 != '[') goto L37;
            return parseArrayAccess(true);
        L37:
            if (this.level == 0) goto L39;
            if (r2 != '?') goto L44;
            return new FilterSegment((Filter) parseArrayAccessFilter(false));
        L44:
            throw new JSONPathException("not support jsonpath : " + this.path);
        L39:
            return new PropertySegment(readName(), false);
        L114:
            return null;
        }

        String readString() {
            char r0 = this.ch;
            next();
            int r1 = this.pos - 1;
        L4:
            if (this.ch == r0) goto L8;
            if (isEOF() == true) goto L8;
            next();
        L8:
            String r2 = this.path;
            if (isEOF() == false) goto L11;
            int r3 = this.pos;
        L12:
            String r4 = r2.substring(r1, r3);
            accept(r0);
            return r4;
        L11:
            r3 = this.pos - 1;
            goto L12
        }

        protected Object readValue() {
            skipWhitespace();
            if (isDigitFirst(this.ch) == true) goto L5;
            char r0 = this.ch;
            if (r0 == '\"') goto L22;
            if (r0 == '\'') goto L22;
            if (r0 != 'n') goto L20;
            if ("null".equals(readName()) == false) goto L18;
            return null;
        L18:
            throw new JSONPathException(this.path);
        L20:
            throw new UnsupportedOperationException();
        L22:
            return readString();
        L5:
            return Long.valueOf(readLongValue());
        }

        public final void skipWhitespace() {
        L2:
            char r0 = this.ch;
            if (r0 > ' ') goto L16;
            if (r0 == ' ') goto L15;
            if (r0 == '\r') goto L15;
            if (r0 == '\n') goto L15;
            if (r0 == '\t') goto L15;
            if (r0 == '\f') goto L15;
            if (r0 == '\b') goto L15;
            return;
        L15:
            next();
            goto L2
        }
    }

    static class KeySetSegment implements Segment {
        public static final KeySetSegment instance = null;

        static {
            instance = new KeySetSegment();
        }

        KeySetSegment() {
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r1, Object r2, Object r3) {
            return r1.evalKeySet(r3);
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r1, DefaultJSONParser r2, Context r3) {
            throw new UnsupportedOperationException();
        }
    }

    static class MatchSegement extends PropertyFilter {
        private final String[] containsValues;
        private final String endsWithValue;
        private final int minLength;
        private final boolean not;
        private final String startsWithValue;

        public MatchSegement(String r1, boolean r2, String r3, String r4, String[] r5, boolean r6) {
            super(r1, r2);
            this.startsWithValue = r3;
            this.endsWithValue = r4;
            this.containsValues = r5;
            this.not = r6;
            int r7 = 0;
            if (r3 == null) goto L5;
            int r8 = r3.length() + 0;
        L6:
            if (r4 == null) goto L8;
            r8 = r8 + r4.length();
        L8:
            if (r5 == null) goto L12;
            int r9 = r5.length;
        L10:
            if (r7 >= r9) goto L12;
            r8 = r8 + r5[r7].length();
            r7 = r7 + 1;
        L12:
            this.minLength = r8;
            return;
        L5:
            r8 = 0;
            goto L6
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r4, Object r5, Object r6, Object r7) {
            Object r8 = get(r4, r5, r7);
            int r9 = 0;
            if (r8 != null) goto L5;
            return false;
        L5:
            String r10 = r8.toString();
            if (r10.length() < this.minLength) goto L8;
            String r11 = this.startsWithValue;
            if (r11 != null) goto L12;
            int r12 = 0;
        L17:
            String[] r13 = this.containsValues;
            if (r13 == null) goto L26;
            int r0 = r13.length;
        L20:
            if (r9 >= r0) goto L26;
            String r1 = r13[r9];
            int r14 = r10.indexOf(r1, r12);
            if (r14 == (-1)) goto L24;
            r12 = r14 + r1.length();
            r9 = r9 + 1;
            goto L20
        L24:
            return this.not;
        L26:
            String r15 = this.endsWithValue;
            if (r15 == null) goto L33;
            if (r10.endsWith(r15) == true) goto L33;
            return this.not;
        L33:
            return !this.not;
        L12:
            if (r10.startsWith(r11) == false) goto L14;
            r12 = this.startsWithValue.length() + 0;
            goto L17
        L14:
            return this.not;
        L8:
            return this.not;
        }
    }

    static class MaxSegment implements Segment {
        public static final MaxSegment instance = null;

        static {
            instance = new MaxSegment();
        }

        MaxSegment() {
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r2, Object r3, Object r4) {
            if ((r4 instanceof Collection) == false) goto L17;
            Iterator r5 = ((Collection) r4).iterator();
            Object r6 = null;
        L6:
            if (r5.hasNext() == false) goto L15;
            Object r7 = r5.next();
            if (r7 == null) goto L6;
            if (r6 == null) goto L14;
            if (JSONPath.compare(r6, r7) >= 0) goto L6;
        L14:
            r6 = r7;
            goto L6
        L15:
            return r6;
        L17:
            throw new UnsupportedOperationException();
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r1, DefaultJSONParser r2, Context r3) {
            throw new UnsupportedOperationException();
        }
    }

    static class MinSegment implements Segment {
        public static final MinSegment instance = null;

        static {
            instance = new MinSegment();
        }

        MinSegment() {
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r2, Object r3, Object r4) {
            if ((r4 instanceof Collection) == false) goto L17;
            Iterator r5 = ((Collection) r4).iterator();
            Object r6 = null;
        L6:
            if (r5.hasNext() == false) goto L15;
            Object r7 = r5.next();
            if (r7 == null) goto L6;
            if (r6 == null) goto L14;
            if (JSONPath.compare(r6, r7) <= 0) goto L6;
        L14:
            r6 = r7;
            goto L6
        L15:
            return r6;
        L17:
            throw new UnsupportedOperationException();
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r1, DefaultJSONParser r2, Context r3) {
            throw new UnsupportedOperationException();
        }
    }

    static class MultiIndexSegment implements Segment {
        private final int[] indexes;

        public MultiIndexSegment(int[] r1) {
            this.indexes = r1;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r4, Object r5, Object r6) {
            JSONArray r7 = new JSONArray(this.indexes.length);
            int r0 = 0;
        L3:
            int[] r1 = this.indexes;
            if (r0 >= r1.length) goto L6;
            r7.add(r4.getArrayItem(r6, r1[r0]));
            r0 = r0 + 1;
            goto L3
        L6:
            return r7;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r4, DefaultJSONParser r5, Context r6) {
            if (r6.eval == false) goto L20;
            Object r7 = r5.parse();
            if ((r7 instanceof List) == false) goto L20;
            int[] r8 = this.indexes;
            int r0 = r8.length;
            int[] r1 = new int[r0];
            boolean r2 = false;
            System.arraycopy(r8, 0, r1, 0, r0);
            if (r1[0] < 0) goto L9;
            r2 = true;
        L9:
            List r9 = (List) r7;
            if (r2 == false) goto L20;
            int r10 = r9.size() - 1;
        L12:
            if (r10 < 0) goto L17;
            if (Arrays.binarySearch(r1, r10) >= 0) goto L16;
            r9.remove(r10);
        L16:
            r10 = r10 - 1;
            goto L12
        L17:
            r6.object = r9;
            return;
        L20:
            throw new UnsupportedOperationException();
        }
    }

    static class MultiPropertySegment implements Segment {
        private final String[] propertyNames;
        private final long[] propertyNamesHash;

        public MultiPropertySegment(String[] r5) {
            this.propertyNames = r5;
            this.propertyNamesHash = new long[r5.length];
            int r0 = 0;
        L3:
            long[] r1 = this.propertyNamesHash;
            if (r0 >= r1.length) goto L6;
            r1[r0] = TypeUtils.fnv1a_64(r5[r0]);
            r0 = r0 + 1;
            goto L3
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r6, Object r7, Object r8) {
            ArrayList r9 = new ArrayList(this.propertyNames.length);
            int r0 = 0;
        L3:
            String[] r1 = this.propertyNames;
            if (r0 >= r1.length) goto L6;
            r9.add(r6.getPropertyValue(r8, r1[r0], this.propertyNamesHash[r0]));
            r0 = r0 + 1;
            goto L3
        L6:
            return r9;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r6, DefaultJSONParser r7, Context r8) {
            JSONLexerBase r9 = (JSONLexerBase) r7.lexer;
            Object r0 = r8.object;
            if (r0 != null) goto L5;
            JSONArray r1 = new JSONArray();
            r8.object = r1;
        L6:
            int r10 = r1.size();
        L8:
            if (r10 >= this.propertyNamesHash.length) goto L10;
            r1.add(null);
            r10 = r10 + 1;
        L10:
            int r11 = r9.seekObjectToField(this.propertyNamesHash);
            if (r9.matchStat != 3) goto L25;
            int r2 = r9.token();
            if (r2 == 2) goto L20;
            if (r2 != 3) goto L16;
            Object r3 = r9.decimalValue();
        L21:
            r9.nextToken(16);
        L22:
            r1.set(r11, r3);
            if (r9.token() == 16) goto L10;
            return;
        L16:
            if (r2 == 4) goto L18;
            r3 = r7.parse();
            goto L22
        L18:
            r3 = r9.stringVal();
            goto L21
        L20:
            r3 = r9.integerValue();
            goto L21
        L25:
            return;
        L5:
            r1 = (JSONArray) r0;
            goto L6
        }
    }

    static class NotNullSegement extends PropertyFilter {
        public NotNullSegement(String r1, boolean r2) {
            super(r1, r2);
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r3, Object r4, Object r5, Object r6) {
            if (r3.getPropertyValue(r6, this.propertyName, this.propertyNameHash) == null) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static class NullSegement extends PropertyFilter {
        public NullSegement(String r1, boolean r2) {
            super(r1, r2);
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r1, Object r2, Object r3, Object r4) {
            if (get(r1, r2, r4) != null) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static final enum Operator extends Enum<Operator> {
        private static final /* synthetic */ Operator[] $VALUES = null;
        public static final Operator And = null;
        public static final Operator BETWEEN = null;
        public static final Operator EQ = null;
        public static final Operator GE = null;
        public static final Operator GT = null;
        public static final Operator IN = null;
        public static final Operator LE = null;
        public static final Operator LIKE = null;
        public static final Operator LT = null;
        public static final Operator NE = null;
        public static final Operator NOT_BETWEEN = null;
        public static final Operator NOT_IN = null;
        public static final Operator NOT_LIKE = null;
        public static final Operator NOT_RLIKE = null;
        public static final Operator Or = null;
        public static final Operator REG_MATCH = null;
        public static final Operator RLIKE = null;

        private static /* synthetic */ Operator[] $values() {
            return new Operator[]{EQ, NE, GT, GE, LT, LE, LIKE, NOT_LIKE, RLIKE, NOT_RLIKE, IN, NOT_IN, BETWEEN, NOT_BETWEEN, And, Or, REG_MATCH};
        }

        static {
            EQ = new Operator("EQ", 0);
            NE = new Operator("NE", 1);
            GT = new Operator("GT", 2);
            GE = new Operator("GE", 3);
            LT = new Operator("LT", 4);
            LE = new Operator("LE", 5);
            LIKE = new Operator("LIKE", 6);
            NOT_LIKE = new Operator("NOT_LIKE", 7);
            RLIKE = new Operator("RLIKE", 8);
            NOT_RLIKE = new Operator("NOT_RLIKE", 9);
            IN = new Operator("IN", 10);
            NOT_IN = new Operator("NOT_IN", 11);
            BETWEEN = new Operator("BETWEEN", 12);
            NOT_BETWEEN = new Operator("NOT_BETWEEN", 13);
            And = new Operator("And", 14);
            Or = new Operator("Or", 15);
            REG_MATCH = new Operator("REG_MATCH", 16);
            $VALUES = $values();
        }

        private Operator(String r1, int r2) {
            super(r1, r2);
        }

        public static Operator valueOf(String r1) {
            return (Operator) Enum.valueOf(Operator.class, r1);
        }

        public static Operator[] values() {
            return (Operator[]) $VALUES.clone();
        }
    }

    static abstract class PropertyFilter implements Filter {
        static long TYPE;
        protected final boolean function;
        protected Segment functionExpr;
        protected final String propertyName;
        protected final long propertyNameHash;

        static {
            TYPE = TypeUtils.fnv1a_64("type");
        }

        protected PropertyFilter(String r5, boolean r6) {
            this.propertyName = r5;
            long r0 = TypeUtils.fnv1a_64(r5);
            this.propertyNameHash = r0;
            this.function = r6;
            if (r6 == true) goto L5;
            return;
        L5:
            if (r0 != TYPE) goto L9;
            Segment r7 = TypeSegment.instance;
        L7:
            this.functionExpr = r7;
            return;
        L9:
            if (r0 != 5614464919154503228L) goto L12;
            r7 = SizeSegment.instance;
            goto L7
        L12:
            throw new JSONPathException("unsupported funciton : " + r5);
        }

        protected Object get(JSONPath r3, Object r4, Object r5) {
            Segment r0 = this.functionExpr;
            if (r0 == null) goto L7;
            return r0.eval(r3, r4, r5);
        L7:
            return r3.getPropertyValue(r5, this.propertyName, this.propertyNameHash);
        }
    }

    static class PropertySegment implements Segment {
        private final boolean deep;
        private final String propertyName;
        private final long propertyNameHash;

        public PropertySegment(String r3, boolean r4) {
            this.propertyName = r3;
            this.propertyNameHash = TypeUtils.fnv1a_64(r3);
            this.deep = r4;
        }

        static /* synthetic */ boolean access$100(PropertySegment r0) {
            return r0.deep;
        }

        static /* synthetic */ String access$400(PropertySegment r0) {
            return r0.propertyName;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r3, Object r4, Object r5) {
            if (this.deep == false) goto L7;
            ArrayList r6 = new ArrayList();
            r3.deepScan(r5, this.propertyName, r6);
            return r6;
        L7:
            return r3.getPropertyValue(r5, this.propertyName, this.propertyNameHash);
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r12, DefaultJSONParser r13, Context r14) {
            JSONLexerBase r0 = (JSONLexerBase) r13.lexer;
            if (this.deep == false) goto L8;
            if (r14.object != null) goto L8;
            r14.object = new JSONArray();
        L8:
            if (r0.token() == 14) goto L10;
            boolean r1 = this.deep;
            if (r1 == false) goto L63;
        L79:
            int r2 = r0.seekObjectToField(this.propertyNameHash, this.deep);
            if (r2 == (-1)) goto L81;
            if (r2 == 3) goto L84;
            if (r2 == 1) goto L108;
            if (r2 != 2) goto L79;
        L108:
            extract(r12, r13, r14);
            goto L79
        L84:
            if (r14.eval == false) goto L79;
            int r3 = r0.token();
            if (r3 == 2) goto L92;
            if (r3 == 3) goto L91;
            if (r3 == 4) goto L90;
            Object r4 = r13.parse();
        L95:
            if (r14.eval == false) goto L79;
            Object r5 = r14.object;
            if ((r5 instanceof List) == false) goto L104;
            List r6 = (List) r5;
            if (r6.size() != 0) goto L103;
            if ((r4 instanceof List) == true) goto L104;
        L103:
            r6.add(r4);
        L104:
            r14.object = r4;
            goto L79
        L90:
            r4 = r0.stringVal();
        L93:
            r0.nextToken(16);
            goto L95
        L91:
            r4 = r0.decimalValue();
            goto L93
        L92:
            r4 = r0.integerValue();
            goto L93
        L81:
            return;
        L63:
            if (r0.seekObjectToField(this.propertyNameHash, r1) == 3) goto L65;
            return;
        L65:
            if (r14.eval == false) goto L141;
            int r15 = r0.token();
            if (r15 == 2) goto L73;
            if (r15 == 3) goto L72;
            if (r15 == 4) goto L71;
            Object r16 = r13.parse();
        L76:
            if (r14.eval == false) goto L142;
            r14.object = r16;
            return;
        L142:
            return;
        L71:
            r16 = r0.stringVal();
        L74:
            r0.nextToken(16);
            goto L76
        L72:
            r16 = r0.decimalValue();
            goto L74
        L73:
            r16 = r0.integerValue();
            goto L74
        L141:
            return;
        L10:
            if ("*".equals(this.propertyName) == false) goto L12;
            return;
        L12:
            r0.nextToken();
            if (this.deep == false) goto L15;
            JSONArray r7 = (JSONArray) r14.object;
        L16:
            int r8 = r0.token();
            if (r8 != 12) goto L18;
            boolean r9 = this.deep;
            if (r9 == true) goto L27;
            int r10 = r0.seekObjectToField(this.propertyNameHash, r9);
            if (r10 == 3) goto L30;
            if (r10 == (-1)) goto L16;
            if (this.deep == true) goto L59;
        L44:
            r0.skipObject(false);
        L46:
            if (r0.token() == 15) goto L47;
            if (r0.token() != 16) goto L57;
        L55:
            r0.nextToken();
            goto L16
        L57:
            throw new JSONException("illegal json : " + r0.info());
        L47:
            r0.nextToken();
            if (this.deep == false) goto L50;
            return;
        L50:
            if (r7.size() <= 0) goto L139;
            r14.object = r7;
            return;
        L139:
            return;
        L59:
            throw new UnsupportedOperationException(r0.info());
        L30:
            int r11 = r0.token();
            if (r11 == 2) goto L35;
            if (r11 == 4) goto L34;
            Object r17 = r13.parse();
        L37:
            r7.add(r17);
            if (r0.token() != 13) goto L44;
        L34:
            r17 = r0.stringVal();
        L36:
            r0.nextToken();
            goto L37
        L35:
            r17 = r0.integerValue();
        L27:
            extract(r12, r13, r14);
            goto L46
        L18:
            if (r8 == 14) goto L23;
            switch(r8) {
                case 2: goto L21;
                case 3: goto L21;
                case 4: goto L21;
                case 5: goto L21;
                case 6: goto L21;
                case 7: goto L21;
                case 8: goto L21;
                default: goto L46;
            };
        L21:
            r0.nextToken();
            goto L46
        L23:
            if (this.deep == false) goto L44;
        L15:
            r7 = new JSONArray();
            goto L16
        }

        public boolean remove(JSONPath r3, Object r4) {
            return r3.removePropertyValue(r4, this.propertyName, this.deep);
        }

        public void setValue(JSONPath r13, Object r14, Object r15) {
            if (this.deep == false) goto L5;
            r13.deepSet(r14, this.propertyName, this.propertyNameHash, r15);
            return;
        L5:
            r13.setPropertyValue(r14, this.propertyName, this.propertyNameHash, r15);
        }
    }

    static class RangeSegment implements Segment {
        private final int end;
        private final int start;
        private final int step;

        public RangeSegment(int r1, int r2, int r3) {
            this.start = r1;
            this.end = r2;
            this.step = r3;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r5, Object r6, Object r7) {
            int r8 = SizeSegment.instance.eval(r5, r6, r7).intValue();
            int r0 = this.start;
            if (r0 >= 0) goto L6;
            r0 = r0 + r8;
        L6:
            int r1 = this.end;
            if (r1 >= 0) goto L10;
            r1 = r1 + r8;
        L10:
            int r2 = ((r1 - r0) / this.step) + 1;
            if (r2 != (-1)) goto L14;
            return null;
        L14:
            ArrayList r3 = new ArrayList(r2);
        L15:
            if (r0 > r1) goto L18;
            if (r0 >= r8) goto L18;
            r3.add(r5.getArrayItem(r7, r0));
            r0 = r0 + this.step;
        L18:
            return r3;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r1, DefaultJSONParser r2, Context r3) {
            throw new UnsupportedOperationException();
        }
    }

    static class RefOpSegement extends PropertyFilter {
        private final Operator op;
        private final Segment refSgement;

        public RefOpSegement(String r1, boolean r2, Segment r3, Operator r4) {
            super(r1, r2);
            this.refSgement = r3;
            this.op = r4;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r5, Object r6, Object r7, Object r8) {
            Object r9 = get(r5, r6, r8);
            if (r9 != null) goto L6;
            return false;
        L6:
            if ((r9 instanceof Number) == true) goto L8;
            return false;
        L8:
            Object r10 = this.refSgement.eval(r5, r6, r6);
            if ((r10 instanceof Integer) == false) goto L11;
        L16:
            long r11 = TypeUtils.longExtractValue((Number) r10);
            if ((r9 instanceof Integer) == false) goto L19;
        L48:
            long r2 = TypeUtils.longExtractValue((Number) r9);
            switch(AnonymousClass1.$SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[this.op.ordinal()]) {
                case 1: goto L72;
                case 2: goto L68;
                case 3: goto L64;
                case 4: goto L60;
                case 5: goto L56;
                case 6: goto L52;
                default: goto L76;
            };
        L76:
            throw new UnsupportedOperationException();
        L52:
            if (r2 >= r11) goto L83;
            return true;
        L83:
            return false;
        L56:
            if (r2 > r11) goto L84;
            return true;
        L84:
            return false;
        L60:
            if (r2 <= r11) goto L85;
            return true;
        L85:
            return false;
        L64:
            if (r2 < r11) goto L86;
            return true;
        L86:
            return false;
        L68:
            if (r2 == r11) goto L87;
            return true;
        L87:
            return false;
        L72:
            if (r2 != r11) goto L88;
            return true;
        L88:
            return false;
        L19:
            if ((r9 instanceof Long) == true) goto L48;
            if ((r9 instanceof Short) == true) goto L48;
            if ((r9 instanceof Byte) == true) goto L48;
            if ((r9 instanceof BigDecimal) == false) goto L76;
            int r12 = BigDecimal.valueOf(r11).compareTo((BigDecimal) r9);
            switch(AnonymousClass1.$SwitchMap$com$tradplus$ads$common$serialization$JSONPath$Operator[this.op.ordinal()]) {
                case 1: goto L45;
                case 2: goto L42;
                case 3: goto L39;
                case 4: goto L36;
                case 5: goto L33;
                case 6: goto L30;
                default: goto L29;
            };
        L29:
            return false;
        L30:
            if (r12 <= 0) goto L77;
            return true;
        L77:
            return false;
        L33:
            if (r12 < 0) goto L78;
            return true;
        L78:
            return false;
        L36:
            if (r12 >= 0) goto L79;
            return true;
        L79:
            return false;
        L39:
            if (r12 > 0) goto L80;
            return true;
        L80:
            return false;
        L42:
            if (r12 == 0) goto L81;
            return true;
        L81:
            return false;
        L45:
            if (r12 != 0) goto L82;
            return true;
        L82:
            return false;
        L11:
            if ((r10 instanceof Long) == true) goto L16;
            if ((r10 instanceof Short) == true) goto L16;
            if ((r10 instanceof Byte) == false) goto L76;
            goto L16
        }
    }

    static class RegMatchSegement extends PropertyFilter {
        private final Operator op;
        private final Pattern pattern;

        public RegMatchSegement(String r1, boolean r2, Pattern r3, Operator r4) {
            super(r1, r2);
            this.pattern = r3;
            this.op = r4;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r1, Object r2, Object r3, Object r4) {
            Object r5 = get(r1, r2, r4);
            if (r5 != null) goto L6;
            return false;
        L6:
            String r6 = r5.toString();
            return this.pattern.matcher(r6).matches();
        }
    }

    static class RlikeSegement extends PropertyFilter {
        private final boolean not;
        private final Pattern pattern;

        public RlikeSegement(String r1, boolean r2, String r3, boolean r4) {
            super(r1, r2);
            this.pattern = Pattern.compile(r3);
            this.not = r4;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r1, Object r2, Object r3, Object r4) {
            Object r5 = get(r1, r2, r4);
            if (r5 != null) goto L6;
            return false;
        L6:
            boolean r6 = this.pattern.matcher(r5.toString()).matches();
            if (this.not == true) goto L9;
            return r6;
        L9:
            return !r6;
        }
    }

    interface Segment {
        Object eval(JSONPath r1, Object r2, Object r3);

        void extract(JSONPath r1, DefaultJSONParser r2, Context r3);
    }

    static class SizeSegment implements Segment {
        public static final SizeSegment instance = null;

        static {
            instance = new SizeSegment();
        }

        SizeSegment() {
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Integer eval(JSONPath r1, Object r2, Object r3) {
            return Integer.valueOf(r1.evalSize(r3));
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public /* bridge */ /* synthetic */ Object eval(JSONPath r1, Object r2, Object r3) {
            return eval(r1, r2, r3);
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r1, DefaultJSONParser r2, Context r3) {
            r3.object = Integer.valueOf(r1.evalSize(r2.parse()));
        }
    }

    static class StringInSegement extends PropertyFilter {
        private final boolean not;
        private final String[] values;

        public StringInSegement(String r1, boolean r2, String[] r3, boolean r4) {
            super(r1, r2);
            this.values = r3;
            this.not = r4;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r2, Object r3, Object r4, Object r5) {
            Object r6 = get(r2, r3, r5);
            String[] r7 = this.values;
            int r8 = r7.length;
            int r9 = 0;
        L3:
            if (r9 >= r8) goto L14;
            String r0 = r7[r9];
            if (r0 == r6) goto L7;
            if (r0 == null) goto L12;
            if (r0.equals(r6) == true) goto L7;
        L12:
            r9 = r9 + 1;
        L7:
            return !this.not;
        L14:
            return this.not;
        }
    }

    static class StringOpSegement extends PropertyFilter {
        private final Operator op;
        private final String value;

        public StringOpSegement(String r1, boolean r2, String r3, Operator r4) {
            super(r1, r2);
            this.value = r3;
            this.op = r4;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r2, Object r3, Object r4, Object r5) {
            Object r6 = get(r2, r3, r5);
            Operator r7 = this.op;
            if (r7 != Operator.EQ) goto L7;
            return this.value.equals(r6);
        L7:
            if (r7 != Operator.NE) goto L11;
            return !this.value.equals(r6);
        L11:
            if (r6 != null) goto L13;
            return false;
        L13:
            int r8 = this.value.compareTo(r6.toString());
            Operator r9 = this.op;
            if (r9 != Operator.GE) goto L20;
            if (r8 <= 0) goto L38;
            return false;
        L38:
            return true;
        L20:
            if (r9 != Operator.GT) goto L26;
            if (r8 < 0) goto L39;
            return false;
        L39:
            return true;
        L26:
            if (r9 != Operator.LE) goto L32;
            if (r8 >= 0) goto L40;
            return false;
        L40:
            return true;
        L32:
            if (r9 != Operator.LT) goto L37;
            if (r8 > 0) goto L41;
            return false;
        L41:
            return true;
        L37:
            return false;
        }
    }

    static class TypeSegment implements Segment {
        public static final TypeSegment instance = null;

        static {
            instance = new TypeSegment();
        }

        TypeSegment() {
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public /* bridge */ /* synthetic */ Object eval(JSONPath r1, Object r2, Object r3) {
            return eval(r1, r2, r3);
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public String eval(JSONPath r1, Object r2, Object r3) {
            if (r3 != null) goto L6;
            return "null";
        L6:
            if ((r3 instanceof Collection) == false) goto L10;
            return "array";
        L10:
            if ((r3 instanceof Number) == false) goto L14;
            return "number";
        L14:
            if ((r3 instanceof Boolean) == false) goto L18;
            return "boolean";
        L18:
            if ((r3 instanceof String) == false) goto L20;
            return "string";
        L20:
            if ((r3 instanceof UUID) == false) goto L22;
            return "string";
        L22:
            if ((r3 instanceof Enum) == true) goto L29;
            return "object";
        L29:
            return "string";
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r1, DefaultJSONParser r2, Context r3) {
            throw new UnsupportedOperationException();
        }
    }

    static class ValueSegment extends PropertyFilter {
        private boolean eq;
        private final Object value;

        public ValueSegment(String r1, boolean r2, Object r3, boolean r4) {
            super(r1, r2);
            this.eq = true;
            if (r3 == null) goto L7;
            this.value = r3;
            this.eq = r4;
            return;
        L7:
            throw new IllegalArgumentException("value is null");
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Filter
        public boolean apply(JSONPath r1, Object r2, Object r3, Object r4) {
            boolean r5 = this.value.equals(get(r1, r2, r4));
            if (this.eq == false) goto L5;
            return r5;
        L5:
            return !r5;
        }
    }

    static class WildCardSegment implements Segment {
        public static final WildCardSegment instance = null;
        public static final WildCardSegment instance_deep = null;
        private boolean deep;

        static {
            instance = new WildCardSegment(false);
            instance_deep = new WildCardSegment(true);
        }

        private WildCardSegment(boolean r1) {
            this.deep = r1;
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public Object eval(JSONPath r1, Object r2, Object r3) {
            if (this.deep == false) goto L5;
            ArrayList r4 = new ArrayList();
            r1.deepGetPropertyValues(r3, r4);
            return r4;
        L5:
            return r1.getPropertyValues(r3);
        }

        @Override // com.tradplus.ads.common.serialization.JSONPath.Segment
        public void extract(JSONPath r2, DefaultJSONParser r3, Context r4) {
            if (r4.eval == false) goto L21;
            Object r5 = r3.parse();
            if (this.deep == false) goto L9;
            ArrayList r0 = new ArrayList();
            r2.deepGetPropertyValues(r5, r0);
            r4.object = r0;
            return;
        L9:
            if ((r5 instanceof JSONObject) == false) goto L17;
            Collection<Object> r6 = ((JSONObject) r5).values();
            JSONArray r7 = new JSONArray(r6.size());
            Iterator<Object> r8 = r6.iterator();
        L12:
            if (r8.hasNext() == false) goto L14;
            r7.add(r8.next());
            goto L12
        L14:
            r4.object = r7;
            return;
        L17:
            if ((r5 instanceof JSONArray) == false) goto L21;
            r4.object = r5;
            return;
        L21:
            throw new JSONException("TODO");
        }
    }

    static {
        pathCache = new ConcurrentHashMap(TJ.FLAG_FORCESSE3, 0.75f, 1);
    }

    public JSONPath(String r3) {
        this(r3, SerializeConfig.getGlobalInstance(), ParserConfig.getGlobalInstance());
    }

    public JSONPath(String r2, SerializeConfig r3, ParserConfig r4) {
        if (r2 == null) goto L9;
        if (r2.length() == 0) goto L9;
        this.path = r2;
        this.serializeConfig = r3;
        this.parserConfig = r4;
        return;
    L9:
        throw new JSONPathException("json-path can not be null or empty");
    }

    public static void arrayAdd(Object r0, String r1, Object... r2) {
        compile(r1).arrayAdd(r0, r2);
    }

    static int compare(Object r7, Object r8) {
        if (r7.getClass() == r8.getClass()) goto L5;
        Class<?> r4 = r7.getClass();
        Class<?> r5 = r8.getClass();
        if (r4 != BigDecimal.class) goto L17;
        if (r5 != Integer.class) goto L11;
        Object r0 = new BigDecimal(((Integer) r8).intValue());
    L10:
        r8 = r0;
        goto L5
    L11:
        if (r5 != Long.class) goto L13;
        r0 = new BigDecimal(((Long) r8).longValue());
        goto L10
    L13:
        if (r5 != Float.class) goto L15;
        r0 = new BigDecimal(((Float) r8).floatValue());
        goto L10
    L15:
        if (r5 != Double.class) goto L5;
        r0 = new BigDecimal(((Double) r8).doubleValue());
        goto L10
    L17:
        if (r4 != Long.class) goto L27;
        if (r5 != Integer.class) goto L21;
        r0 = new Long(((Integer) r8).intValue());
        goto L10
    L21:
        if (r5 != BigDecimal.class) goto L23;
        Object r1 = new BigDecimal(((Long) r7).longValue());
    L30:
        r7 = r1;
        goto L5
    L23:
        if (r5 != Float.class) goto L25;
        r1 = new Float(((Long) r7).longValue());
        goto L30
    L25:
        if (r5 != Double.class) goto L5;
        r1 = new Double(((Long) r7).longValue());
        goto L30
    L27:
        if (r4 != Integer.class) goto L38;
        if (r5 != Long.class) goto L32;
        r1 = new Long(((Integer) r7).intValue());
        goto L30
    L32:
        if (r5 != BigDecimal.class) goto L34;
        r1 = new BigDecimal(((Integer) r7).intValue());
        goto L30
    L34:
        if (r5 != Float.class) goto L36;
        r1 = new Float(((Integer) r7).intValue());
        goto L30
    L36:
        if (r5 != Double.class) goto L5;
        r1 = new Double(((Integer) r7).intValue());
        goto L30
    L38:
        if (r4 != Double.class) goto L45;
        if (r5 != Integer.class) goto L41;
        r0 = new Double(((Integer) r8).intValue());
        goto L10
    L41:
        if (r5 != Long.class) goto L43;
        r0 = new Double(((Long) r8).longValue());
        goto L10
    L43:
        if (r5 != Float.class) goto L5;
        r0 = new Double(((Float) r8).floatValue());
        goto L10
    L45:
        if (r4 != Float.class) goto L5;
        if (r5 != Integer.class) goto L48;
        r0 = new Float(((Integer) r8).intValue());
        goto L10
    L48:
        if (r5 != Long.class) goto L50;
        r0 = new Float(((Long) r8).longValue());
        goto L10
    L50:
        if (r5 != Double.class) goto L5;
        r1 = new Double(((Float) r7).floatValue());
    L5:
        return ((Comparable) r7).compareTo(r8);
    }

    public static JSONPath compile(String r3) {
        if (r3 == null) goto L10;
        JSONPath r0 = pathCache.get(r3);
        if (r0 != null) goto L11;
        JSONPath r1 = new JSONPath(r3);
        if (pathCache.size() >= 1024) goto L12;
        pathCache.putIfAbsent(r3, r1);
        return pathCache.get(r3);
    L12:
        return r1;
    L11:
        return r0;
    L10:
        throw new JSONPathException("jsonpath can not be null");
    }

    public static boolean contains(Object r0, String r1) {
        if (r0 != null) goto L6;
        return false;
    L6:
        return compile(r1).contains(r0);
    }

    public static boolean containsValue(Object r0, String r1, Object r2) {
        return compile(r1).containsValue(r0, r2);
    }

    static boolean eq(Object r3, Object r4) {
        if (r3 != r4) goto L6;
        return true;
    L6:
        if (r3 == null) goto L22;
        if (r4 == null) goto L22;
        if (r3.getClass() != r4.getClass()) goto L14;
        return r3.equals(r4);
    L14:
        if ((r3 instanceof Number) == false) goto L21;
        if ((r4 instanceof Number) == true) goto L18;
        return false;
    L18:
        return eqNotNull((Number) r3, (Number) r4);
    L21:
        return r3.equals(r4);
    L22:
        return false;
    }

    static boolean eqNotNull(Number r7, Number r8) {
        Class<?> r0 = r7.getClass();
        boolean r1 = isInt(r0);
        Class<?> r2 = r8.getClass();
        boolean r3 = isInt(r2);
        if ((r7 instanceof BigDecimal) == false) goto L9;
        BigDecimal r4 = (BigDecimal) r7;
        if (r3 == false) goto L9;
        return r4.equals(BigDecimal.valueOf(TypeUtils.longExtractValue(r8)));
    L9:
        if (r1 == false) goto L20;
        if (r3 == false) goto L17;
        if (r7.longValue() == r8.longValue()) goto L38;
        return false;
    L38:
        return true;
    L17:
        if ((r8 instanceof BigInteger) == false) goto L20;
        BigInteger r9 = (BigInteger) r7;
        return BigInteger.valueOf(r7.longValue()).equals(r9);
    L20:
        if (r3 == true) goto L22;
    L25:
        boolean r5 = isDouble(r0);
        boolean r6 = isDouble(r2);
        if (r5 == false) goto L28;
        if (r6 == false) goto L28;
    L33:
        if (r7.doubleValue() == r8.doubleValue()) goto L39;
        return false;
    L39:
        return true;
    L28:
        if (r5 == false) goto L30;
        if (r3 == true) goto L33;
    L30:
        if (r6 == false) goto L37;
        if (r1 == true) goto L33;
    L37:
        return false;
    L22:
        if ((r7 instanceof BigInteger) == false) goto L25;
        return ((BigInteger) r7).equals(BigInteger.valueOf(TypeUtils.longExtractValue(r8)));
    }

    public static Object eval(Object r0, String r1) {
        return compile(r1).eval(r0);
    }

    public static Object extract(String r3, String r4) {
        return extract(r3, r4, ParserConfig.global, JSON.DEFAULT_PARSER_FEATURE, new Feature[0]);
    }

    public static Object extract(String r0, String r1, ParserConfig r2, int r3, Feature... r4) {
        DefaultJSONParser r5 = new DefaultJSONParser(r0, r2, r3 | Feature.OrderedField.mask);
        Object r6 = compile(r1).extract(r5);
        r5.lexer.close();
        return r6;
    }

    protected static boolean isDouble(Class<?> r1) {
        if (r1 != Float.class) goto L5;
    L8:
        return true;
    L5:
        if (r1 == Double.class) goto L8;
        return false;
    }

    protected static boolean isInt(Class<?> r1) {
        if (r1 != Byte.class) goto L5;
    L12:
        return true;
    L5:
        if (r1 == Short.class) goto L12;
        if (r1 == Integer.class) goto L12;
        if (r1 == Long.class) goto L12;
        return false;
    }

    public static Set<?> keySet(Object r0, String r1) {
        JSONPath r2 = compile(r1);
        return r2.evalKeySet(r2.eval(r0));
    }

    public static Map<String, Object> paths(Object r1) {
        return paths(r1, SerializeConfig.globalInstance);
    }

    public static Map<String, Object> paths(Object r3, SerializeConfig r4) {
        IdentityHashMap r0 = new IdentityHashMap();
        HashMap r1 = new HashMap();
        paths(r0, r1, "/", r3, r4);
        return r1;
    }

    private static void paths(Map<Object, String> r5, Map<String, Object> r6, String r7, Object r8, SerializeConfig r9) {
        if (r8 != null) goto L4;
        return;
    L4:
        int r1 = 0;
        if (r5.put(r8, r7) == null) goto L25;
        Class<?> r0 = r8.getClass();
        if (r0 != String.class) goto L9;
    L22:
        boolean r2 = true;
    L23:
        if (r2 == true) goto L25;
        return;
    L9:
        if (r0 == Boolean.class) goto L22;
        if (r0 == Character.class) goto L22;
        if (r0 == UUID.class) goto L22;
        if (r0.isEnum() == true) goto L22;
        if ((r8 instanceof Number) == true) goto L22;
        if ((r8 instanceof Date) == true) goto L22;
        r2 = false;
    L25:
        r6.put(r7, r8);
        if ((r8 instanceof Map) == false) goto L39;
        Iterator r10 = ((Map) r8).entrySet().iterator();
    L29:
        if (r10.hasNext() == false) goto L37;
        Map.Entry r3 = (Map.Entry) r10.next();
        Object r4 = r3.getKey();
        if ((r4 instanceof String) == false) goto L29;
        if (r7.equals("/") == false) goto L35;
        StringBuilder r11 = new StringBuilder();
    L36:
        r11.append("/");
        r11.append(r4);
        paths(r5, r6, r11.toString(), r3.getValue(), r9);
        goto L29
    L35:
        r11 = new StringBuilder();
        r11.append(r7);
        goto L36
    L37:
        return;
    L39:
        if ((r8 instanceof Collection) == false) goto L49;
        Iterator r12 = ((Collection) r8).iterator();
    L42:
        if (r12.hasNext() == false) goto L48;
        Object r13 = r12.next();
        if (r7.equals("/") == false) goto L46;
        StringBuilder r14 = new StringBuilder();
    L47:
        r14.append("/");
        r14.append(r1);
        paths(r5, r6, r14.toString(), r13, r9);
        r1 = r1 + 1;
        goto L42
    L46:
        r14 = new StringBuilder();
        r14.append(r7);
        goto L47
    L48:
        return;
    L49:
        Class<?> r15 = r8.getClass();
        if (r15.isArray() == false) goto L60;
        int r16 = Array.getLength(r8);
    L52:
        if (r1 >= r16) goto L58;
        Object r17 = Array.get(r8, r1);
        if (r7.equals("/") == false) goto L56;
        StringBuilder r18 = new StringBuilder();
    L57:
        r18.append("/");
        r18.append(r1);
        paths(r5, r6, r18.toString(), r17, r9);
        r1 = r1 + 1;
        goto L52
    L56:
        r18 = new StringBuilder();
        r18.append(r7);
        goto L57
    L58:
        return;
    L60:
        if (ParserConfig.isPrimitive2(r15) == false) goto L62;
        return;
    L62:
        if (r15.isEnum() == true) goto L103;
        ObjectSerializer r19 = r9.getObjectWriter(r15);
        if ((r19 instanceof JavaBeanSerializer) == true) goto L84;
        return;
    L84:
        Iterator<Map.Entry<String, Object>> r20 = ((JavaBeanSerializer) r19).getFieldValuesMap(r8).entrySet().iterator();     // Catch: Exception -> L80
    L68:
        if (r20.hasNext() == false) goto L79;
        Map.Entry<String, Object> r21 = r20.next();     // Catch: Exception -> L80
        String r22 = r21.getKey();     // Catch: Exception -> L80
        if ((r22 instanceof String) == false) goto L68;
        if (r7.equals("/") == false) goto L76;
        StringBuilder r23 = new StringBuilder();     // Catch: Exception -> L80
        r23.append("/");     // Catch: Exception -> L80
    L75:
        r23.append(r22);     // Catch: Exception -> L80
        paths(r5, r6, r23.toString(), r21.getValue(), r9);     // Catch: Exception -> L80
        goto L68
    L76:
        r23 = new StringBuilder();     // Catch: Exception -> L80
        r23.append(r7);     // Catch: Exception -> L80
        r23.append("/");     // Catch: Exception -> L80
        goto L75
    L79:
        return;
    L80:
        e = move-exception;
        throw new JSONException("toJSON error", e);
    }

    public static Object read(String r0, String r1) {
        return compile(r1).eval(JSON.parse(r0));
    }

    public static boolean remove(Object r0, String r1) {
        return compile(r1).remove(r0);
    }

    public static Object reserveToArray(Object r4, String... r5) {
        JSONArray r0 = new JSONArray();
        if (r5 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r5.length == 0) goto L10;
        int r1 = r5.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L10;
        JSONPath r3 = compile(r5[r2]);
        r3.init();
        r0.add(r3.eval(r4));
        r2 = r2 + 1;
        goto L8
    }

    public static Object reserveToObject(Object r7, String... r8) {
        if (r8 != null) goto L4;
    L16:
        return r7;
    L4:
        if (r8.length == 0) goto L16;
        JSONObject r0 = new JSONObject(true);
        int r2 = r8.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L15;
        JSONPath r4 = compile(r8[r3]);
        r4.init();
        Segment[] r5 = r4.segments;
        if ((r5[r5.length - 1] instanceof PropertySegment) == false) goto L14;
        Object r6 = r4.eval(r7);
        if (r6 == null) goto L14;
        r4.set(r0, r6);
    L14:
        r3 = r3 + 1;
        goto L7
    L15:
        return r0;
    }

    public static boolean set(Object r0, String r1, Object r2) {
        return compile(r1).set(r0, r2);
    }

    public static int size(Object r0, String r1) {
        JSONPath r2 = compile(r1);
        return r2.evalSize(r2.eval(r0));
    }

    public void arrayAdd(Object r7, Object... r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.length == 0) goto L48;
        if (r7 != null) goto L8;
        return;
    L8:
        init();
        Object r0 = null;
        int r1 = 0;
        Object r3 = r7;
        int r2 = 0;
    L9:
        Segment[] r4 = this.segments;
        if (r2 >= r4.length) goto L15;
        if (r2 != (r4.length - 1)) goto L14;
        r0 = r3;
    L14:
        r3 = r4[r2].eval(this, r7, r3);
        r2 = r2 + 1;
        goto L9
    L15:
        if (r3 == null) goto L41;
        if ((r3 instanceof Collection) == false) goto L22;
        Collection r5 = (Collection) r3;
        int r9 = r8.length;
    L19:
        if (r1 >= r9) goto L21;
        r5.add(r8[r1]);
        r1 = r1 + 1;
        goto L19
    L21:
        return;
    L22:
        Class<?> r10 = r3.getClass();
        if (r10.isArray() == false) goto L39;
        int r6 = Array.getLength(r3);
        Object r11 = Array.newInstance(r10.getComponentType(), r8.length + r6);
        System.arraycopy(r3, 0, r11, 0, r6);
    L26:
        if (r1 >= r8.length) goto L28;
        Array.set(r11, r6 + r1, r8[r1]);
        r1 = r1 + 1;
        goto L26
    L28:
        Segment[] r12 = this.segments;
        Segment r13 = r12[r12.length - 1];
        if ((r13 instanceof PropertySegment) == false) goto L33;
        ((PropertySegment) r13).setValue(this, r0, r11);
        return;
    L33:
        if ((r13 instanceof ArrayAccessSegment) == false) goto L37;
        ((ArrayAccessSegment) r13).setValue(this, r0, r11);
        return;
    L37:
        throw new UnsupportedOperationException();
    L39:
        throw new JSONException("unsupported array put operation. " + r10);
    L41:
        throw new JSONPathException("value not found in path " + this.path);
    }

    public boolean contains(Object r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        init();
        Object r2 = r6;
        int r1 = 0;
    L6:
        Segment[] r3 = this.segments;
        if (r1 >= r3.length) goto L18;
        Object r4 = r3[r1].eval(this, r6, r2);
        if (r4 == null) goto L10;
        if (r4 != Collections.EMPTY_LIST) goto L17;
        if ((r2 instanceof List) == false) goto L17;
        return ((List) r2).contains(r4);
    L17:
        r1 = r1 + 1;
        r2 = r4;
        goto L6
    L10:
        return false;
    L18:
        return true;
    }

    public boolean containsValue(Object r4, Object r5) {
        Object r6 = eval(r4);
        if (r6 != r5) goto L6;
        return true;
    L6:
        if (r6 != null) goto L9;
        return false;
    L9:
        if ((r6 instanceof Iterable) == false) goto L18;
        Iterator r7 = ((Iterable) r6).iterator();
    L12:
        if (r7.hasNext() == false) goto L16;
        if (eq(r7.next(), r5) == false) goto L12;
        return true;
    L16:
        return false;
    L18:
        return eq(r6, r5);
    }

    protected void deepGetPropertyValues(Object r3, List<Object> r4) {
        Class<?> r0 = r3.getClass();
        JavaBeanSerializer r1 = getJavaBeanSerializer(r0);
        if (r1 == null) goto L10;
        Collection r5 = r1.getFieldValues(r3);     // Catch: Exception -> L6
    L16:
        if (r5 == null) goto L29;
        Iterator r6 = r5.iterator();
    L19:
        if (r6.hasNext() == false) goto L27;
        Object r2 = r6.next();
        if (r2 == null) goto L26;
        if (ParserConfig.isPrimitive2(r2.getClass()) == true) goto L26;
        deepGetPropertyValues(r2, r4);
    L26:
        r4.add(r2);
        goto L19
    L27:
        return;
    L29:
        throw new UnsupportedOperationException(r0.getName());
    L6:
        e = move-exception;
        throw new JSONPathException("jsonpath error, path " + this.path, e);
    L10:
        if ((r3 instanceof Map) == false) goto L13;
        r5 = ((Map) r3).values();
        goto L16
    L13:
        if ((r3 instanceof Collection) == false) goto L15;
        r5 = (Collection) r3;
        goto L16
    L15:
        r5 = null;
        goto L16
    }

    protected void deepScan(Object r4, String r5, List<Object> r6) {
        if (r4 != null) goto L6;
        return;
    L6:
        if ((r4 instanceof Map) == false) goto L23;
        Iterator r7 = ((Map) r4).entrySet().iterator();
    L9:
        if (r7.hasNext() == false) goto L21;
        Map.Entry r0 = (Map.Entry) r7.next();
        Object r1 = r0.getValue();
        if (r5.equals(r0.getKey()) == true) goto L13;
        if (r1 == null) goto L9;
        if (ParserConfig.isPrimitive2(r1.getClass()) == true) goto L9;
        deepScan(r1, r5, r6);
        goto L9
    L13:
        if ((r1 instanceof Collection) == true) goto L14;
        r6.add(r1);
        goto L9
    L14:
        r6.addAll((Collection) r1);
        goto L9
    L21:
        return;
    L23:
        if ((r4 instanceof Collection) == false) goto L32;
        Iterator r8 = ((Collection) r4).iterator();
    L26:
        if (r8.hasNext() == false) goto L31;
        Object r2 = r8.next();
        if (ParserConfig.isPrimitive2(r2.getClass()) == true) goto L26;
        deepScan(r2, r5, r6);
        goto L26
    L31:
        return;
    L32:
        JavaBeanSerializer r3 = getJavaBeanSerializer(r4.getClass());
        if (r3 == null) goto L54;
        FieldSerializer r9 = r3.getFieldSerializer(r5);     // Catch: Exception -> L50
        if (r9 != null) goto L61;
        Iterator<Object> r10 = r3.getFieldValues(r4).iterator();     // Catch: Exception -> L50
    L46:
        if (r10.hasNext() == false) goto L49;
        deepScan(r10.next(), r5, r6);     // Catch: Exception -> L50
        goto L46
    L49:
        return;
    L61:
        r6.add(r9.getPropertyValueDirect(r4));     // Catch: IllegalAccessException -> L38 InvocationTargetException -> L41 Exception -> L50
        return;
    L38:
        e = move-exception;
        throw new JSONException("getFieldValue error." + r5, e);     // Catch: Exception -> L50
    L41:
        e = move-exception;
        throw new JSONException("getFieldValue error." + r5, e);     // Catch: Exception -> L50
    L50:
        e = move-exception;
        throw new JSONPathException("jsonpath error, path " + this.path + ", segement " + r5, e);
    L54:
        if ((r4 instanceof List) == false) goto L59;
        List r11 = (List) r4;
        int r12 = 0;
    L57:
        if (r12 >= r11.size()) goto L83;
        deepScan(r11.get(r12), r5, r6);
        r12 = r12 + 1;
        goto L57
    L83:
        return;
    }

    protected void deepSet(Object r9, String r10, long r11, Object r13) {
        if (r9 != null) goto L5;
        return;
    L5:
        if ((r9 instanceof Map) == false) goto L15;
        Map r12 = (Map) r9;
        if (r12.containsKey(r10) == false) goto L10;
        r12.get(r10);
        r12.put(r10, r13);
        return;
    L10:
        Iterator r14 = r12.values().iterator();
    L12:
        if (r14.hasNext() == false) goto L14;
        deepSet(r14.next(), r10, r11, r13);
        goto L12
    L14:
        return;
    L15:
        Class<?> r0 = r9.getClass();
        JavaBeanDeserializer r1 = getJavaBeanDeserializer(r0);
        if (r1 == null) goto L31;
        FieldDeserializer r2 = r1.getFieldDeserializer(r10);     // Catch: Exception -> L27
        if (r2 == null) goto L21;
        r2.setValue(r9, r13);     // Catch: Exception -> L27
        return;
    L21:
        Iterator<Object> r15 = getJavaBeanSerializer(r0).getObjectFieldValues(r9).iterator();     // Catch: Exception -> L27
    L23:
        if (r15.hasNext() == false) goto L26;
        deepSet(r15.next(), r10, r11, r13);     // Catch: Exception -> L27
        goto L23
    L26:
        return;
    L27:
        e = move-exception;
        throw new JSONPathException("jsonpath error, path " + this.path + ", segement " + r10, e);
    L31:
        if ((r9 instanceof List) == false) goto L36;
        List r16 = (List) r9;
        int r3 = 0;
    L34:
        if (r3 >= r16.size()) goto L41;
        deepSet(r16.get(r3), r10, r11, r13);
        r3 = r3 + 1;
        goto L34
    L41:
        return;
    }

    public Object eval(Object r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        init();
        int r0 = 0;
        Object r1 = r5;
    L6:
        Segment[] r2 = this.segments;
        if (r0 >= r2.length) goto L9;
        r1 = r2[r0].eval(this, r5, r1);
        r0 = r0 + 1;
        goto L6
    L9:
        return r1;
    }

    Set<?> evalKeySet(Object r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof Map) == false) goto L10;
        return ((Map) r4).keySet();
    L10:
        if ((r4 instanceof Collection) == false) goto L12;
    L24:
        return null;
    L12:
        if ((r4 instanceof Object[]) == true) goto L24;
        if (r4.getClass().isArray() == true) goto L24;
        JavaBeanSerializer r1 = getJavaBeanSerializer(r4.getClass());
        if (r1 != null) goto L25;
        return null;
    L25:
        return r1.getFieldNames(r4);
    L21:
        e = move-exception;
        throw new JSONPathException("evalKeySet error : " + this.path, e);
    }

    int evalSize(Object r4) {
        if (r4 != null) goto L6;
        return -1;
    L6:
        if ((r4 instanceof Collection) == false) goto L10;
        return ((Collection) r4).size();
    L10:
        if ((r4 instanceof Object[]) == false) goto L14;
        return ((Object[]) r4).length;
    L14:
        if (r4.getClass().isArray() == false) goto L18;
        return Array.getLength(r4);
    L18:
        if ((r4 instanceof Map) == false) goto L26;
        int r0 = 0;
        Iterator r5 = ((Map) r4).values().iterator();
    L21:
        if (r5.hasNext() == false) goto L25;
        if (r5.next() == null) goto L21;
        r0 = r0 + 1;
        goto L21
    L25:
        return r0;
    L26:
        JavaBeanSerializer r1 = getJavaBeanSerializer(r4.getClass());
        if (r1 != null) goto L34;
        return -1;
    L34:
        return r1.getSize(r4);
    L31:
        e = move-exception;
        throw new JSONPathException("evalSize error : " + this.path, e);
    }

    public Object extract(DefaultJSONParser r10) {
        if (r10 != null) goto L5;
        return null;
    L5:
        init();
        if (this.hasRefSegment == true) goto L8;
        Segment[] r1 = this.segments;
        if (r1.length == 0) goto L12;
        Segment r2 = r1[r1.length - 1];
        if ((r2 instanceof TypeSegment) == true) goto L8;
        if ((r2 instanceof FloorSegment) == true) goto L8;
        Context r4 = null;
        int r3 = 0;
    L19:
        Segment[] r5 = this.segments;
        if (r3 >= r5.length) goto L63;
        Segment r6 = r5[r3];
        if (r3 != (r5.length - 1)) goto L24;
        boolean r7 = true;
    L25:
        if (r4 == null) goto L29;
        Object r8 = r4.object;
        if (r8 == null) goto L29;
        r4.object = r6.eval(this, null, r8);
    L61:
        r3 = r3 + 1;
    L29:
        if (r7 == true) goto L59;
        Segment r9 = r5[r3 + 1];
        if ((r6 instanceof PropertySegment) == false) goto L48;
        if (PropertySegment.access$100((PropertySegment) r6) == false) goto L48;
        if ((r9 instanceof ArrayAccessSegment) == true) goto L59;
        if ((r9 instanceof MultiIndexSegment) == true) goto L59;
        if ((r9 instanceof MultiPropertySegment) == true) goto L59;
        if ((r9 instanceof SizeSegment) == true) goto L59;
        if ((r9 instanceof PropertySegment) == true) goto L59;
        if ((r9 instanceof FilterSegment) == true) goto L59;
    L48:
        if ((r9 instanceof ArrayAccessSegment) == false) goto L53;
        if (ArrayAccessSegment.access$200((ArrayAccessSegment) r9) < 0) goto L59;
    L53:
        if ((r9 instanceof FilterSegment) == true) goto L59;
        if ((r6 instanceof WildCardSegment) == true) goto L59;
        boolean r11 = false;
    L60:
        Context r12 = new Context(r4, r11);
        r6.extract(this, r10, r12);
        r4 = r12;
    L59:
        r11 = true;
        goto L60
    L24:
        r7 = false;
        goto L25
    L63:
        return r4.object;
    L12:
        return r10.parse();
    L8:
        return eval(r10.parse());
    }

    protected Object getArrayItem(Object r4, int r5) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof List) == false) goto L20;
        List r6 = (List) r4;
        if (r5 < 0) goto L15;
        if (r5 < r6.size()) goto L12;
        return null;
    L12:
        return r6.get(r5);
    L15:
        if (Math.abs(r5) <= r6.size()) goto L17;
        return null;
    L17:
        return r6.get(r6.size() + r5);
    L20:
        if (r4.getClass().isArray() == false) goto L33;
        int r1 = Array.getLength(r4);
        if (r5 < 0) goto L28;
        if (r5 < r1) goto L25;
        return null;
    L25:
        return Array.get(r4, r5);
    L28:
        if (Math.abs(r5) <= r1) goto L30;
        return null;
    L30:
        return Array.get(r4, r1 + r5);
    L33:
        if ((r4 instanceof Map) == false) goto L39;
        Map r7 = (Map) r4;
        Object r0 = r7.get(Integer.valueOf(r5));
        if (r0 == null) goto L37;
        return r0;
    L37:
        return r7.get(Integer.toString(r5));
    L39:
        if ((r4 instanceof Collection) == false) goto L48;
        int r2 = 0;
        Iterator r8 = ((Collection) r4).iterator();
    L42:
        if (r8.hasNext() == false) goto L47;
        Object r3 = r8.next();
        if (r2 == r5) goto L45;
        r2 = r2 + 1;
        goto L42
    L45:
        return r3;
    L47:
        return null;
    L48:
        if (r5 != 0) goto L51;
        return r4;
    L51:
        throw new UnsupportedOperationException();
    }

    protected JavaBeanDeserializer getJavaBeanDeserializer(Class<?> r2) {
        ObjectDeserializer r3 = this.parserConfig.getDeserializer(r2);
        if ((r3 instanceof JavaBeanDeserializer) == true) goto L7;
        return null;
    L7:
        return (JavaBeanDeserializer) r3;
    }

    protected JavaBeanSerializer getJavaBeanSerializer(Class<?> r2) {
        ObjectSerializer r3 = this.serializeConfig.getObjectWriter(r2);
        if ((r3 instanceof JavaBeanSerializer) == true) goto L7;
        return null;
    L7:
        return (JavaBeanSerializer) r3;
    }

    public String getPath() {
        return this.path;
    }

    protected Object getPropertyValue(Object r8, String r9, long r10) {
        JSONArray r0 = null;
        if (r8 != null) goto L6;
        return null;
    L6:
        if ((r8 instanceof String) == true) goto L110;
    L10:
        Object r2 = r8;
        if ((r2 instanceof Map) == false) goto L20;
        Map r3 = (Map) r2;
        Object r11 = r3.get(r9);
        if (r11 == null) goto L15;
        return r11;
    L15:
        if (5614464919154503228L == r10) goto L19;
        if ((-1580386065683472715L) == r10) goto L19;
        return r11;
    L19:
        return Integer.valueOf(r3.size());
    L20:
        JavaBeanSerializer r1 = getJavaBeanSerializer(r2.getClass());
        if (r1 != null) goto L112;
        int r4 = 0;
        if ((r2 instanceof List) == false) goto L59;
        List r5 = (List) r2;
        if (5614464919154503228L != r10) goto L33;
    L55:
        int r12 = r5.size();
    L57:
        return Integer.valueOf(r12);
    L33:
        if ((-1580386065683472715L) == r10) goto L55;
    L36:
        if (r4 >= r5.size()) goto L52;
        Object r13 = r5.get(r4);
        if (r13 != r5) goto L41;
        if (r0 != null) goto L50;
        r0 = new JSONArray(r5.size());
    L50:
        r0.add(r13);
    L51:
        r4 = r4 + 1;
        goto L36
    L41:
        r13 = getPropertyValue(r13, r9, r10);
        if ((r13 instanceof Collection) == false) goto L47;
        Collection r14 = (Collection) r13;
        if (r0 != null) goto L46;
        r0 = new JSONArray(r5.size());
    L46:
        r0.addAll(r14);
        goto L51
    L47:
        if (r13 == null) goto L51;
        if (r0 != null) goto L50;
        r0 = new JSONArray(r5.size());
        goto L50
    L52:
        if (r0 == null) goto L54;
        return r0;
    L54:
        return Collections.emptyList();
    L59:
        if ((r2 instanceof Object[]) == false) goto L80;
        Object[] r6 = (Object[]) r2;
        if (5614464919154503228L != r10) goto L63;
    L78:
        r12 = r6.length;
        goto L57
    L63:
        if ((-1580386065683472715L) == r10) goto L78;
        JSONArray r15 = new JSONArray(r6.length);
    L67:
        if (r4 >= r6.length) goto L77;
        Object r7 = r6[r4];
        if (r7 == r6) goto L75;
        r7 = getPropertyValue(r7, r9, r10);
        if ((r7 instanceof Collection) == false) goto L74;
        r15.addAll((Collection) r7);
    L76:
        r4 = r4 + 1;
        goto L67
    L74:
        if (r7 == null) goto L76;
    L75:
        r15.add(r7);
        goto L76
    L77:
        return r15;
    L80:
        if ((r2 instanceof Enum) == false) goto L89;
        Enum r16 = (Enum) r2;
        if ((-4270347329889690746L) != r10) goto L86;
        return r16.name();
    L86:
        if ((-1014497654951707614L) != r10) goto L89;
        r12 = r16.ordinal();
    L89:
        if ((r2 instanceof Calendar) == false) goto L109;
        Calendar r17 = (Calendar) r2;
        if (8963398325558730460L != r10) goto L95;
        int r18 = 1;
    L93:
        r12 = r17.get(r18);
        goto L57
    L95:
        if ((-811277319855450459L) != r10) goto L98;
        r18 = 2;
        goto L93
    L98:
        if ((-3851359326990528739L) != r10) goto L101;
        r18 = 5;
        goto L93
    L101:
        if (4647432019745535567L != r10) goto L104;
        r18 = 11;
        goto L93
    L104:
        if (6607618197526598121L != r10) goto L107;
        r18 = 12;
        goto L93
    L107:
        if ((-6586085717218287427L) != r10) goto L109;
        r18 = 13;
    L109:
        return null;
    L112:
        return r1.getFieldValue(r2, r9, r10, false);
    L25:
        e = move-exception;
        throw new JSONPathException("jsonpath error, path " + this.path + ", segement " + r9, e);
    L110:
        r8 = JSON.parseObject((String) r8);     // Catch: Exception -> L9
        goto L10
    }

    protected Collection<Object> getPropertyValues(Object r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        JavaBeanSerializer r0 = getJavaBeanSerializer(r4.getClass());
        if (r0 == null) goto L13;
        return r0.getFieldValues(r4);
    L9:
        e = move-exception;
        throw new JSONPathException("jsonpath error, path " + this.path, e);
    L13:
        if ((r4 instanceof Map) == false) goto L17;
        return ((Map) r4).values();
    L17:
        if ((r4 instanceof Collection) == false) goto L21;
        return (Collection) r4;
    L21:
        throw new UnsupportedOperationException();
    }

    protected void init() {
        if (this.segments == null) goto L6;
        return;
    L6:
        if ("*".equals(this.path) == false) goto L8;
        this.segments = new Segment[]{WildCardSegment.instance};
        return;
    L8:
        JSONPathParser r0 = new JSONPathParser(this.path);
        this.segments = r0.explain();
        this.hasRefSegment = JSONPathParser.access$000(r0);
    }

    public boolean isRef() {
        init();     // Catch: JSONPathException -> L15
        int r1 = 0;
    L4:
        Segment[] r2 = this.segments;     // Catch: JSONPathException -> L15
        if (r1 >= r2.length) goto L13;
        Class<?> r3 = r2[r1].getClass();     // Catch: JSONPathException -> L15
        if (r3 == ArrayAccessSegment.class) goto L12;
        if (r3 == PropertySegment.class) goto L12;
        return false;
    L12:
        r1 = r1 + 1;
        goto L4
    L13:
        return true;
    L22:
        return false;
    }

    public Set<?> keySet(Object r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        init();
        int r0 = 0;
        Object r1 = r5;
    L6:
        Segment[] r2 = this.segments;
        if (r0 >= r2.length) goto L10;
        r1 = r2[r0].eval(this, r5, r1);
        r0 = r0 + 1;
        goto L6
    L10:
        return evalKeySet(r1);
    }

    public void patchAdd(Object r7, Object r8, boolean r9) {
        if (r7 != null) goto L4;
        return;
    L4:
        init();
        Object r2 = null;
        int r3 = 0;
        Object r0 = r7;
    L5:
        Segment[] r4 = this.segments;
        if (r3 >= r4.length) goto L15;
        Segment r5 = r4[r3];
        Object r6 = r5.eval(this, r7, r0);
        if (r6 != null) goto L14;
        if (r3 == (this.segments.length - 1)) goto L14;
        if ((r5 instanceof PropertySegment) == false) goto L14;
        r6 = new JSONObject();
        ((PropertySegment) r5).setValue(this, r0, r6);
    L14:
        r3 = r3 + 1;
        r2 = r0;
        r0 = r6;
        goto L5
    L15:
        if (r9 == false) goto L17;
    L20:
        if (r0 == null) goto L30;
        if (r9 == true) goto L30;
        Class<?> r10 = r0.getClass();
        if (r10.isArray() == false) goto L26;
        int r11 = Array.getLength(r0);
        Object r12 = Array.newInstance(r10.getComponentType(), r11 + 1);
        System.arraycopy(r0, 0, r12, 0, r11);
        Array.set(r12, r11, r8);
        r8 = r12;
        goto L30
    L26:
        if (Map.class.isAssignableFrom(r10) == true) goto L30;
        throw new JSONException("unsupported array put operation. " + r10);
    L30:
        Segment[] r13 = this.segments;
        Segment r14 = r13[r13.length - 1];
        if ((r14 instanceof PropertySegment) == false) goto L35;
        ((PropertySegment) r14).setValue(this, r2, r8);
        return;
    L35:
        if ((r14 instanceof ArrayAccessSegment) == false) goto L39;
        ((ArrayAccessSegment) r14).setValue(this, r2, r8);
        return;
    L39:
        throw new UnsupportedOperationException();
    L17:
        if ((r0 instanceof Collection) == false) goto L20;
        ((Collection) r0).add(r8);
    }

    public boolean remove(Object r12) {
        boolean r0 = false;
        if (r12 != null) goto L5;
        return false;
    L5:
        init();
        Object r1 = null;
        Segment[] r2 = this.segments;
        Segment r3 = r2[r2.length - 1];
        Object r5 = r12;
        int r4 = 0;
    L6:
        Segment[] r6 = this.segments;
        if (r4 >= r6.length) goto L46;
        if (r4 == (r6.length - 1)) goto L10;
        Segment r7 = r6[r4];
        if (r4 == (r6.length - 2)) goto L14;
    L42:
        r5 = r7.eval(this, r12, r5);
        if (r5 == null) goto L46;
        r4 = r4 + 1;
        goto L6
    L14:
        if ((r3 instanceof FilterSegment) == false) goto L42;
        if ((r7 instanceof PropertySegment) == false) goto L42;
        FilterSegment r8 = (FilterSegment) r3;
        if ((r5 instanceof List) == true) goto L19;
        if ((r5 instanceof Map) == false) goto L42;
        PropertySegment r9 = (PropertySegment) r7;
        Object r10 = r9.eval(this, r12, r5);
        if (r10 == null) goto L35;
        if ((r10 instanceof Map) == false) goto L42;
        if (FilterSegment.access$300(r8).apply(this, r12, r5, r10) == false) goto L42;
        r9.remove(this, r5);
        return true;
    L35:
        return false;
    L19:
        PropertySegment r11 = (PropertySegment) r7;
        Iterator r13 = ((List) r5).iterator();
    L21:
        if (r13.hasNext() == false) goto L30;
        Object r14 = r11.eval(this, r12, r13.next());
        if ((r14 instanceof Iterable) == true) goto L24;
        if ((r14 instanceof Map) == false) goto L21;
        if (FilterSegment.access$300(r8).apply(this, r12, r5, r14) == false) goto L21;
        r13.remove();
        goto L21
    L24:
        r8.remove(this, r12, r14);
        goto L21
    L30:
        return true;
    L10:
        r1 = r5;
    L46:
        if (r1 != null) goto L49;
        return false;
    L49:
        if ((r3 instanceof PropertySegment) == false) goto L68;
        PropertySegment r15 = (PropertySegment) r3;
        if ((r1 instanceof Collection) == false) goto L66;
        Segment[] r16 = this.segments;
        if (r16.length <= 1) goto L66;
        Segment r17 = r16[r16.length - 2];
        if ((r17 instanceof RangeSegment) == false) goto L57;
    L58:
        Iterator r18 = ((Collection) r1).iterator();
    L60:
        if (r18.hasNext() == false) goto L64;
        if (r15.remove(this, r18.next()) == false) goto L60;
        r0 = true;
        goto L60
    L64:
        return r0;
    L57:
        if ((r17 instanceof MultiIndexSegment) == true) goto L58;
    L66:
        return r15.remove(this, r1);
    L68:
        if ((r3 instanceof ArrayAccessSegment) == false) goto L72;
        return ((ArrayAccessSegment) r3).remove(this, r1);
    L72:
        if ((r3 instanceof FilterSegment) == false) goto L76;
        return ((FilterSegment) r3).remove(this, r12, r1);
    L76:
        throw new UnsupportedOperationException();
    }

    public boolean removeArrayItem(JSONPath r2, Object r3, int r4) {
        if ((r3 instanceof List) == false) goto L16;
        List r5 = (List) r3;
        int r0 = r5.size();
        if (r4 < 0) goto L9;
        if (r4 < r0) goto L8;
        return false;
    L8:
        r5.remove(r4);
        return true;
    L9:
        int r1 = r0 + r4;
        if (r1 >= 0) goto L12;
        return false;
    L12:
        r5.remove(r1);
        return true;
    L16:
        throw new JSONPathException("unsupported set operation." + r3.getClass());
    }

    protected boolean removePropertyValue(Object r6, String r7, boolean r8) {
        boolean r1 = true;
        if ((r6 instanceof Map) == false) goto L14;
        Map r9 = (Map) r6;
        if (r9.remove(r7) != null) goto L8;
        r1 = false;
    L8:
        if (r8 == false) goto L13;
        Iterator r10 = r9.values().iterator();
    L11:
        if (r10.hasNext() == false) goto L13;
        removePropertyValue(r10.next(), r7, r8);
    L13:
        return r1;
    L14:
        ObjectDeserializer r0 = this.parserConfig.getDeserializer(r6.getClass());
        if ((r0 instanceof JavaBeanDeserializer) == false) goto L17;
        JavaBeanDeserializer r2 = (JavaBeanDeserializer) r0;
    L18:
        if (r2 == null) goto L32;
        FieldDeserializer r3 = r2.getFieldDeserializer(r7);
        if (r3 == null) goto L22;
        r3.setValue(r6, null);
    L23:
        if (r8 == false) goto L31;
        Iterator<Object> r11 = getPropertyValues(r6).iterator();
    L26:
        if (r11.hasNext() == false) goto L31;
        Object r4 = r11.next();
        if (r4 == null) goto L26;
        removePropertyValue(r4, r7, r8);
    L31:
        return r1;
    L22:
        r1 = false;
        goto L23
    L32:
        if (r8 == false) goto L35;
        return false;
    L35:
        throw new UnsupportedOperationException();
    L17:
        r2 = null;
        goto L18
    }

    public boolean set(Object r2, Object r3) {
        return set(r2, r3, true);
    }

    public boolean set(Object r9, Object r10, boolean r11) {
        if (r9 != null) goto L5;
        return false;
    L5:
        init();
        Object r3 = r9;
        Object r2 = null;
        int r1 = 0;
    L6:
        Segment[] r4 = this.segments;
        if (r1 >= r4.length) goto L41;
        Segment r5 = r4[r1];
        Object r6 = r5.eval(this, r9, r3);
        if (r6 != null) goto L40;
        Segment[] r7 = this.segments;
        if (r1 >= (r7.length - 1)) goto L13;
        Segment r8 = r7[r1 + 1];
    L15:
        if ((r8 instanceof PropertySegment) == false) goto L29;
        if ((r5 instanceof PropertySegment) == false) goto L21;
        String r12 = PropertySegment.access$400((PropertySegment) r5);
        JavaBeanDeserializer r13 = getJavaBeanDeserializer(r3.getClass());
        if (r13 == null) goto L21;
        Class<?> r14 = r13.getFieldDeserializer(r12).fieldInfo.fieldClass;
        JavaBeanDeserializer r15 = getJavaBeanDeserializer(r14);
    L22:
        if (r15 != null) goto L24;
        r6 = new JSONObject();
    L32:
        if (r6 == null) goto L39;
        if ((r5 instanceof PropertySegment) == false) goto L37;
        ((PropertySegment) r5).setValue(this, r3, r6);
        goto L40
    L37:
        if ((r5 instanceof ArrayAccessSegment) == false) goto L39;
        ((ArrayAccessSegment) r5).setValue(this, r3, r6);
    L39:
        r2 = r3;
        goto L41
    L24:
        if (r15.beanInfo.defaultConstructor == null) goto L26;
        r6 = r15.createInstance(null, r14);
        goto L32
    L26:
        return false;
    L21:
        r14 = null;
        r15 = null;
        goto L22
    L29:
        if ((r8 instanceof ArrayAccessSegment) == false) goto L31;
        r6 = new JSONArray();
        goto L32
    L31:
        r6 = null;
        goto L32
    L13:
        r8 = null;
    L40:
        r1 = r1 + 1;
        r2 = r3;
        r3 = r6;
    L41:
        if (r2 != null) goto L43;
        return false;
    L43:
        Segment[] r16 = this.segments;
        Segment r17 = r16[r16.length - 1];
        if ((r17 instanceof PropertySegment) == false) goto L48;
        ((PropertySegment) r17).setValue(this, r2, r10);
        return true;
    L48:
        if ((r17 instanceof ArrayAccessSegment) == false) goto L52;
        return ((ArrayAccessSegment) r17).setValue(this, r2, r10);
    L52:
        throw new UnsupportedOperationException();
    }

    public boolean setArrayItem(JSONPath r3, Object r4, int r5, Object r6) {
        if ((r4 instanceof List) == false) goto L9;
        List r7 = (List) r4;
        if (r5 < 0) goto L7;
        r7.set(r5, r6);
    L8:
        return true;
    L7:
        r7.set(r7.size() + r5, r6);
        goto L8
    L9:
        Class<?> r8 = r4.getClass();
        if (r8.isArray() == false) goto L20;
        int r9 = Array.getLength(r4);
        if (r5 < 0) goto L16;
        if (r5 >= r9) goto L18;
        Array.set(r4, r5, r6);
    L18:
        return true;
    L16:
        if (Math.abs(r5) > r9) goto L18;
        Array.set(r4, r9 + r5, r6);
        goto L18
    L20:
        throw new JSONPathException("unsupported set operation." + r8);
    }

    protected boolean setPropertyValue(Object r9, String r10, long r11, Object r13) {
        if ((r9 instanceof Map) == false) goto L7;
        ((Map) r9).put(r10, r13);
        return true;
    L7:
        if ((r9 instanceof List) == false) goto L16;
        Iterator r12 = ((List) r9).iterator();
    L10:
        if (r12.hasNext() == false) goto L15;
        Object r3 = r12.next();
        if (r3 == null) goto L10;
        setPropertyValue(r3, r10, r11, r13);
        goto L10
    L15:
        return true;
    L16:
        ObjectDeserializer r14 = this.parserConfig.getDeserializer(r9.getClass());
        JavaBeanDeserializer r0 = null;
        if ((r14 instanceof JavaBeanDeserializer) == false) goto L19;
        r0 = (JavaBeanDeserializer) r14;
    L19:
        if (r0 == null) goto L31;
        FieldDeserializer r15 = r0.getFieldDeserializer(r11);
        if (r15 != null) goto L24;
        return false;
    L24:
        if (r13 == null) goto L28;
        Class<?> r16 = r13.getClass();
        FieldInfo r17 = r15.fieldInfo;
        if (r16 == r17.fieldClass) goto L28;
        r13 = TypeUtils.cast(r13, r17.fieldType, this.parserConfig);
    L28:
        r15.setValue(r9, r13);
        return true;
    L31:
        throw new UnsupportedOperationException();
    }

    public int size(Object r5) {
        if (r5 != null) goto L5;
        return -1;
    L5:
        init();
        int r0 = 0;
        Object r1 = r5;
    L6:
        Segment[] r2 = this.segments;
        if (r0 >= r2.length) goto L10;
        r1 = r2[r0].eval(this, r5, r1);
        r0 = r0 + 1;
        goto L6
    L10:
        return evalSize(r1);
    }

    @Override // com.tradplus.ads.common.serialization.JSONAware
    public String toJSONString() {
        return JSON.toJSONString(this.path);
    }
}
