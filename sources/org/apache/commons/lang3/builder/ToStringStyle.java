package org.apache.commons.lang3.builder;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.commons.lang3.ClassUtils;
import org.apache.commons.lang3.ObjectUtils;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ToStringStyle implements Serializable {
    public static final ToStringStyle DEFAULT_STYLE = null;
    public static final ToStringStyle MULTI_LINE_STYLE = null;
    public static final ToStringStyle NO_FIELD_NAMES_STYLE = null;
    private static final ThreadLocal<WeakHashMap<Object, Object>> REGISTRY = null;
    public static final ToStringStyle SHORT_PREFIX_STYLE = null;
    public static final ToStringStyle SIMPLE_STYLE = null;
    private static final long serialVersionUID = -2587890625525655916L;
    private boolean arrayContentDetail;
    private String arrayEnd;
    private String arraySeparator;
    private String arrayStart;
    private String contentEnd;
    private String contentStart;
    private boolean defaultFullDetail;
    private String fieldNameValueSeparator;
    private String fieldSeparator;
    private boolean fieldSeparatorAtEnd;
    private boolean fieldSeparatorAtStart;
    private String nullText;
    private String sizeEndText;
    private String sizeStartText;
    private String summaryObjectEndText;
    private String summaryObjectStartText;
    private boolean useClassName;
    private boolean useFieldNames;
    private boolean useIdentityHashCode;
    private boolean useShortClassName;

    private static final class DefaultToStringStyle extends ToStringStyle {
        private static final long serialVersionUID = 1;

        DefaultToStringStyle() {
        }

        private Object readResolve() {
            return ToStringStyle.DEFAULT_STYLE;
        }
    }

    private static final class MultiLineToStringStyle extends ToStringStyle {
        private static final long serialVersionUID = 1;

        MultiLineToStringStyle() {
            setContentStart("[");
            StringBuilder r0 = new StringBuilder();
            String r1 = org.apache.commons.lang3.d.G;
            r0.append(r1);
            r0.append("  ");
            setFieldSeparator(r0.toString());
            setFieldSeparatorAtStart(true);
            setContentEnd(r1 + "]");
        }

        private Object readResolve() {
            return ToStringStyle.MULTI_LINE_STYLE;
        }
    }

    private static final class NoFieldNameToStringStyle extends ToStringStyle {
        private static final long serialVersionUID = 1;

        NoFieldNameToStringStyle() {
            setUseFieldNames(false);
        }

        private Object readResolve() {
            return ToStringStyle.NO_FIELD_NAMES_STYLE;
        }
    }

    private static final class ShortPrefixToStringStyle extends ToStringStyle {
        private static final long serialVersionUID = 1;

        ShortPrefixToStringStyle() {
            setUseShortClassName(true);
            setUseIdentityHashCode(false);
        }

        private Object readResolve() {
            return ToStringStyle.SHORT_PREFIX_STYLE;
        }
    }

    private static final class SimpleToStringStyle extends ToStringStyle {
        private static final long serialVersionUID = 1;

        SimpleToStringStyle() {
            setUseClassName(false);
            setUseIdentityHashCode(false);
            setUseFieldNames(false);
            setContentStart("");
            setContentEnd("");
        }

        private Object readResolve() {
            return ToStringStyle.SIMPLE_STYLE;
        }
    }

    static {
        DEFAULT_STYLE = new DefaultToStringStyle();
        MULTI_LINE_STYLE = new MultiLineToStringStyle();
        NO_FIELD_NAMES_STYLE = new NoFieldNameToStringStyle();
        SHORT_PREFIX_STYLE = new ShortPrefixToStringStyle();
        SIMPLE_STYLE = new SimpleToStringStyle();
        REGISTRY = new ThreadLocal();
    }

    protected ToStringStyle() {
        this.useFieldNames = true;
        this.useClassName = true;
        this.useIdentityHashCode = true;
        this.contentStart = "[";
        this.contentEnd = "]";
        this.fieldNameValueSeparator = ContainerUtils.KEY_VALUE_DELIMITER;
        this.fieldSeparator = ",";
        this.arrayStart = "{";
        this.arraySeparator = ",";
        this.arrayContentDetail = true;
        this.arrayEnd = "}";
        this.defaultFullDetail = true;
        this.nullText = "<null>";
        this.sizeStartText = "<size=";
        this.sizeEndText = ">";
        this.summaryObjectStartText = "<";
        this.summaryObjectEndText = ">";
    }

    static Map<Object, Object> getRegistry() {
        return REGISTRY.get();
    }

    static boolean isRegistered(Object r1) {
        Map<Object, Object> r0 = getRegistry();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.containsKey(r1) == false) goto L7;
        return true;
    }

    static void register(Object r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (getRegistry() != null) goto L6;
        REGISTRY.set(new WeakHashMap());
    L6:
        getRegistry().put(r2, null);
    }

    static void unregister(Object r1) {
        if (r1 == null) goto L9;
        Map<Object, Object> r0 = getRegistry();
        if (r0 == null) goto L10;
        r0.remove(r1);
        if (r0.isEmpty() == false) goto L11;
        REGISTRY.remove();
        return;
    L11:
        return;
    L10:
        return;
    }

    public void append(StringBuffer r1, String r2, byte r3) {
        appendFieldStart(r1, r2);
        appendDetail(r1, r2, r3);
        appendFieldEnd(r1, r2);
    }

    public void append(StringBuffer r1, String r2, char r3) {
        appendFieldStart(r1, r2);
        appendDetail(r1, r2, r3);
        appendFieldEnd(r1, r2);
    }

    public void append(StringBuffer r1, String r2, double r3) {
        appendFieldStart(r1, r2);
        appendDetail(r1, r2, r3);
        appendFieldEnd(r1, r2);
    }

    public void append(StringBuffer r1, String r2, float r3) {
        appendFieldStart(r1, r2);
        appendDetail(r1, r2, r3);
        appendFieldEnd(r1, r2);
    }

    public void append(StringBuffer r1, String r2, int r3) {
        appendFieldStart(r1, r2);
        appendDetail(r1, r2, r3);
        appendFieldEnd(r1, r2);
    }

    public void append(StringBuffer r1, String r2, long r3) {
        appendFieldStart(r1, r2);
        appendDetail(r1, r2, r3);
        appendFieldEnd(r1, r2);
    }

    public void append(StringBuffer r1, String r2, Object r3, Boolean r4) {
        appendFieldStart(r1, r2);
        if (r3 != null) goto L5;
        appendNullText(r1, r2);
    L6:
        appendFieldEnd(r1, r2);
        return;
    L5:
        appendInternal(r1, r2, r3, isFullDetail(r4));
        goto L6
    }

    public void append(StringBuffer r1, String r2, short r3) {
        appendFieldStart(r1, r2);
        appendDetail(r1, r2, r3);
        appendFieldEnd(r1, r2);
    }

    public void append(StringBuffer r1, String r2, boolean r3) {
        appendFieldStart(r1, r2);
        appendDetail(r1, r2, r3);
        appendFieldEnd(r1, r2);
    }

    public void append(StringBuffer r1, String r2, byte[] r3, Boolean r4) {
        appendFieldStart(r1, r2);
        if (r3 != null) goto L6;
        appendNullText(r1, r2);
    L9:
        appendFieldEnd(r1, r2);
        return;
    L6:
        if (isFullDetail(r4) == false) goto L8;
        appendDetail(r1, r2, r3);
        goto L9
    L8:
        appendSummary(r1, r2, r3);
        goto L9
    }

    public void append(StringBuffer r1, String r2, char[] r3, Boolean r4) {
        appendFieldStart(r1, r2);
        if (r3 != null) goto L6;
        appendNullText(r1, r2);
    L9:
        appendFieldEnd(r1, r2);
        return;
    L6:
        if (isFullDetail(r4) == false) goto L8;
        appendDetail(r1, r2, r3);
        goto L9
    L8:
        appendSummary(r1, r2, r3);
        goto L9
    }

    public void append(StringBuffer r1, String r2, double[] r3, Boolean r4) {
        appendFieldStart(r1, r2);
        if (r3 != null) goto L6;
        appendNullText(r1, r2);
    L9:
        appendFieldEnd(r1, r2);
        return;
    L6:
        if (isFullDetail(r4) == false) goto L8;
        appendDetail(r1, r2, r3);
        goto L9
    L8:
        appendSummary(r1, r2, r3);
        goto L9
    }

    public void append(StringBuffer r1, String r2, float[] r3, Boolean r4) {
        appendFieldStart(r1, r2);
        if (r3 != null) goto L6;
        appendNullText(r1, r2);
    L9:
        appendFieldEnd(r1, r2);
        return;
    L6:
        if (isFullDetail(r4) == false) goto L8;
        appendDetail(r1, r2, r3);
        goto L9
    L8:
        appendSummary(r1, r2, r3);
        goto L9
    }

    public void append(StringBuffer r1, String r2, int[] r3, Boolean r4) {
        appendFieldStart(r1, r2);
        if (r3 != null) goto L6;
        appendNullText(r1, r2);
    L9:
        appendFieldEnd(r1, r2);
        return;
    L6:
        if (isFullDetail(r4) == false) goto L8;
        appendDetail(r1, r2, r3);
        goto L9
    L8:
        appendSummary(r1, r2, r3);
        goto L9
    }

    public void append(StringBuffer r1, String r2, long[] r3, Boolean r4) {
        appendFieldStart(r1, r2);
        if (r3 != null) goto L6;
        appendNullText(r1, r2);
    L9:
        appendFieldEnd(r1, r2);
        return;
    L6:
        if (isFullDetail(r4) == false) goto L8;
        appendDetail(r1, r2, r3);
        goto L9
    L8:
        appendSummary(r1, r2, r3);
        goto L9
    }

    public void append(StringBuffer r1, String r2, Object[] r3, Boolean r4) {
        appendFieldStart(r1, r2);
        if (r3 != null) goto L6;
        appendNullText(r1, r2);
    L9:
        appendFieldEnd(r1, r2);
        return;
    L6:
        if (isFullDetail(r4) == false) goto L8;
        appendDetail(r1, r2, r3);
        goto L9
    L8:
        appendSummary(r1, r2, r3);
        goto L9
    }

    public void append(StringBuffer r1, String r2, short[] r3, Boolean r4) {
        appendFieldStart(r1, r2);
        if (r3 != null) goto L6;
        appendNullText(r1, r2);
    L9:
        appendFieldEnd(r1, r2);
        return;
    L6:
        if (isFullDetail(r4) == false) goto L8;
        appendDetail(r1, r2, r3);
        goto L9
    L8:
        appendSummary(r1, r2, r3);
        goto L9
    }

    public void append(StringBuffer r1, String r2, boolean[] r3, Boolean r4) {
        appendFieldStart(r1, r2);
        if (r3 != null) goto L6;
        appendNullText(r1, r2);
    L9:
        appendFieldEnd(r1, r2);
        return;
    L6:
        if (isFullDetail(r4) == false) goto L8;
        appendDetail(r1, r2, r3);
        goto L9
    L8:
        appendSummary(r1, r2, r3);
        goto L9
    }

    protected void appendClassName(StringBuffer r2, Object r3) {
        if (this.useClassName == false) goto L11;
        if (r3 == null) goto L12;
        register(r3);
        boolean r0 = this.useShortClassName;
        Class<?> r4 = r3.getClass();
        if (r0 == false) goto L8;
        String r5 = getShortClassName(r4);
    L9:
        r2.append(r5);
        return;
    L8:
        r5 = r4.getName();
        goto L9
    L12:
        return;
    }

    protected void appendContentEnd(StringBuffer r2) {
        r2.append(this.contentEnd);
    }

    protected void appendContentStart(StringBuffer r2) {
        r2.append(this.contentStart);
    }

    protected void appendCyclicObject(StringBuffer r1, String r2, Object r3) {
        ObjectUtils.e(r1, r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, byte r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, char r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, double r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, float r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, int r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, long r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, Object r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, Collection<?> r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, Map<?, ?> r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, short r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r1, String r2, boolean r3) {
        r1.append(r3);
    }

    protected void appendDetail(StringBuffer r3, String r4, byte[] r5) {
        r3.append(this.arrayStart);
        int r0 = 0;
    L4:
        if (r0 >= r5.length) goto L8;
        if (r0 <= 0) goto L7;
        r3.append(this.arraySeparator);
    L7:
        appendDetail(r3, r4, r5[r0]);
        r0 = r0 + 1;
        goto L4
    L8:
        r3.append(this.arrayEnd);
    }

    protected void appendDetail(StringBuffer r3, String r4, char[] r5) {
        r3.append(this.arrayStart);
        int r0 = 0;
    L4:
        if (r0 >= r5.length) goto L8;
        if (r0 <= 0) goto L7;
        r3.append(this.arraySeparator);
    L7:
        appendDetail(r3, r4, r5[r0]);
        r0 = r0 + 1;
        goto L4
    L8:
        r3.append(this.arrayEnd);
    }

    protected void appendDetail(StringBuffer r4, String r5, double[] r6) {
        r4.append(this.arrayStart);
        int r0 = 0;
    L4:
        if (r0 >= r6.length) goto L8;
        if (r0 <= 0) goto L7;
        r4.append(this.arraySeparator);
    L7:
        appendDetail(r4, r5, r6[r0]);
        r0 = r0 + 1;
        goto L4
    L8:
        r4.append(this.arrayEnd);
    }

    protected void appendDetail(StringBuffer r3, String r4, float[] r5) {
        r3.append(this.arrayStart);
        int r0 = 0;
    L4:
        if (r0 >= r5.length) goto L8;
        if (r0 <= 0) goto L7;
        r3.append(this.arraySeparator);
    L7:
        appendDetail(r3, r4, r5[r0]);
        r0 = r0 + 1;
        goto L4
    L8:
        r3.append(this.arrayEnd);
    }

    protected void appendDetail(StringBuffer r3, String r4, int[] r5) {
        r3.append(this.arrayStart);
        int r0 = 0;
    L4:
        if (r0 >= r5.length) goto L8;
        if (r0 <= 0) goto L7;
        r3.append(this.arraySeparator);
    L7:
        appendDetail(r3, r4, r5[r0]);
        r0 = r0 + 1;
        goto L4
    L8:
        r3.append(this.arrayEnd);
    }

    protected void appendDetail(StringBuffer r4, String r5, long[] r6) {
        r4.append(this.arrayStart);
        int r0 = 0;
    L4:
        if (r0 >= r6.length) goto L8;
        if (r0 <= 0) goto L7;
        r4.append(this.arraySeparator);
    L7:
        appendDetail(r4, r5, r6[r0]);
        r0 = r0 + 1;
        goto L4
    L8:
        r4.append(this.arrayEnd);
    }

    protected void appendDetail(StringBuffer r4, String r5, Object[] r6) {
        r4.append(this.arrayStart);
        int r0 = 0;
    L4:
        if (r0 >= r6.length) goto L12;
        Object r1 = r6[r0];
        if (r0 <= 0) goto L8;
        r4.append(this.arraySeparator);
    L8:
        if (r1 != null) goto L10;
        appendNullText(r4, r5);
    L11:
        r0 = r0 + 1;
        goto L4
    L10:
        appendInternal(r4, r5, r1, this.arrayContentDetail);
        goto L11
    L12:
        r4.append(this.arrayEnd);
    }

    protected void appendDetail(StringBuffer r3, String r4, short[] r5) {
        r3.append(this.arrayStart);
        int r0 = 0;
    L4:
        if (r0 >= r5.length) goto L8;
        if (r0 <= 0) goto L7;
        r3.append(this.arraySeparator);
    L7:
        appendDetail(r3, r4, r5[r0]);
        r0 = r0 + 1;
        goto L4
    L8:
        r3.append(this.arrayEnd);
    }

    protected void appendDetail(StringBuffer r3, String r4, boolean[] r5) {
        r3.append(this.arrayStart);
        int r0 = 0;
    L4:
        if (r0 >= r5.length) goto L8;
        if (r0 <= 0) goto L7;
        r3.append(this.arraySeparator);
    L7:
        appendDetail(r3, r4, r5[r0]);
        r0 = r0 + 1;
        goto L4
    L8:
        r3.append(this.arrayEnd);
    }

    public void appendEnd(StringBuffer r2, Object r3) {
        if (this.fieldSeparatorAtEnd == true) goto L5;
        removeLastFieldSeparator(r2);
    L5:
        appendContentEnd(r2);
        unregister(r3);
    }

    protected void appendFieldEnd(StringBuffer r1, String r2) {
        appendFieldSeparator(r1);
    }

    protected void appendFieldSeparator(StringBuffer r2) {
        r2.append(this.fieldSeparator);
    }

    protected void appendFieldStart(StringBuffer r2, String r3) {
        if (this.useFieldNames == false) goto L7;
        if (r3 == null) goto L8;
        r2.append(r3);
        r2.append(this.fieldNameValueSeparator);
        return;
    L8:
        return;
    }

    protected void appendIdentityHashCode(StringBuffer r2, Object r3) {
        if (isUseIdentityHashCode() == false) goto L7;
        if (r3 == null) goto L8;
        register(r3);
        r2.append('@');
        r2.append(Integer.toHexString(System.identityHashCode(r3)));
        return;
    L8:
        return;
    }

    protected void appendInternal(StringBuffer r2, String r3, Object r4, boolean r5) {
        if (isRegistered(r4) == true) goto L5;
    L12:
        register(r4);
    L74:
        th = move-exception;
        unregister(r4);
        throw th;
    L14:
        if ((r4 instanceof Collection) == false) goto L20;
        if (r5 == false) goto L17;
        appendDetail(r2, r3, (Collection) r4);     // Catch: Throwable -> L74
    L72:
        unregister(r4);
        return;
    L17:
        int r6 = ((Collection) r4).size();     // Catch: Throwable -> L74
    L18:
        appendSummarySize(r2, r3, r6);     // Catch: Throwable -> L74
        goto L72
    L20:
        if ((r4 instanceof Map) == false) goto L25;
        if (r5 == false) goto L23;
        appendDetail(r2, r3, (Map) r4);     // Catch: Throwable -> L74
        goto L72
    L23:
        r6 = ((Map) r4).size();     // Catch: Throwable -> L74
        goto L18
    L25:
        if ((r4 instanceof long[]) == false) goto L30;
        if (r5 == false) goto L28;
        appendDetail(r2, r3, (long[]) r4);     // Catch: Throwable -> L74
        goto L72
    L28:
        appendSummary(r2, r3, (long[]) r4);     // Catch: Throwable -> L74
        goto L72
    L30:
        if ((r4 instanceof int[]) == false) goto L35;
        if (r5 == false) goto L33;
        appendDetail(r2, r3, (int[]) r4);     // Catch: Throwable -> L74
        goto L72
    L33:
        appendSummary(r2, r3, (int[]) r4);     // Catch: Throwable -> L74
        goto L72
    L35:
        if ((r4 instanceof short[]) == false) goto L40;
        if (r5 == false) goto L38;
        appendDetail(r2, r3, (short[]) r4);     // Catch: Throwable -> L74
        goto L72
    L38:
        appendSummary(r2, r3, (short[]) r4);     // Catch: Throwable -> L74
        goto L72
    L40:
        if ((r4 instanceof byte[]) == false) goto L45;
        if (r5 == false) goto L43;
        appendDetail(r2, r3, (byte[]) r4);     // Catch: Throwable -> L74
        goto L72
    L43:
        appendSummary(r2, r3, (byte[]) r4);     // Catch: Throwable -> L74
        goto L72
    L45:
        if ((r4 instanceof char[]) == false) goto L50;
        if (r5 == false) goto L48;
        appendDetail(r2, r3, (char[]) r4);     // Catch: Throwable -> L74
        goto L72
    L48:
        appendSummary(r2, r3, (char[]) r4);     // Catch: Throwable -> L74
        goto L72
    L50:
        if ((r4 instanceof double[]) == false) goto L55;
        if (r5 == false) goto L53;
        appendDetail(r2, r3, (double[]) r4);     // Catch: Throwable -> L74
        goto L72
    L53:
        appendSummary(r2, r3, (double[]) r4);     // Catch: Throwable -> L74
        goto L72
    L55:
        if ((r4 instanceof float[]) == false) goto L60;
        if (r5 == false) goto L58;
        appendDetail(r2, r3, (float[]) r4);     // Catch: Throwable -> L74
        goto L72
    L58:
        appendSummary(r2, r3, (float[]) r4);     // Catch: Throwable -> L74
        goto L72
    L60:
        if ((r4 instanceof boolean[]) == false) goto L65;
        if (r5 == false) goto L63;
        appendDetail(r2, r3, (boolean[]) r4);     // Catch: Throwable -> L74
        goto L72
    L63:
        appendSummary(r2, r3, (boolean[]) r4);     // Catch: Throwable -> L74
        goto L72
    L65:
        if (r4.getClass().isArray() == false) goto L69;
        if (r5 == false) goto L68;
        appendDetail(r2, r3, (Object[]) r4);     // Catch: Throwable -> L74
        goto L72
    L68:
        appendSummary(r2, r3, (Object[]) r4);     // Catch: Throwable -> L74
        goto L72
    L69:
        if (r5 == false) goto L71;
        appendDetail(r2, r3, r4);     // Catch: Throwable -> L74
        goto L72
    L71:
        appendSummary(r2, r3, r4);     // Catch: Throwable -> L74
        goto L72
    L5:
        if ((r4 instanceof Number) == true) goto L12;
        if ((r4 instanceof Boolean) == true) goto L12;
        if ((r4 instanceof Character) == true) goto L12;
        appendCyclicObject(r2, r3, r4);
    }

    protected void appendNullText(StringBuffer r1, String r2) {
        r1.append(this.nullText);
    }

    public void appendStart(StringBuffer r1, Object r2) {
        if (r2 == null) goto L7;
        appendClassName(r1, r2);
        appendIdentityHashCode(r1, r2);
        appendContentStart(r1);
        if (this.fieldSeparatorAtStart == false) goto L8;
        appendFieldSeparator(r1);
        return;
    L8:
        return;
    }

    protected void appendSummary(StringBuffer r1, String r2, Object r3) {
        r1.append(this.summaryObjectStartText);
        r1.append(getShortClassName(r3.getClass()));
        r1.append(this.summaryObjectEndText);
    }

    protected void appendSummary(StringBuffer r1, String r2, byte[] r3) {
        appendSummarySize(r1, r2, r3.length);
    }

    protected void appendSummary(StringBuffer r1, String r2, char[] r3) {
        appendSummarySize(r1, r2, r3.length);
    }

    protected void appendSummary(StringBuffer r1, String r2, double[] r3) {
        appendSummarySize(r1, r2, r3.length);
    }

    protected void appendSummary(StringBuffer r1, String r2, float[] r3) {
        appendSummarySize(r1, r2, r3.length);
    }

    protected void appendSummary(StringBuffer r1, String r2, int[] r3) {
        appendSummarySize(r1, r2, r3.length);
    }

    protected void appendSummary(StringBuffer r1, String r2, long[] r3) {
        appendSummarySize(r1, r2, r3.length);
    }

    protected void appendSummary(StringBuffer r1, String r2, Object[] r3) {
        appendSummarySize(r1, r2, r3.length);
    }

    protected void appendSummary(StringBuffer r1, String r2, short[] r3) {
        appendSummarySize(r1, r2, r3.length);
    }

    protected void appendSummary(StringBuffer r1, String r2, boolean[] r3) {
        appendSummarySize(r1, r2, r3.length);
    }

    protected void appendSummarySize(StringBuffer r1, String r2, int r3) {
        r1.append(this.sizeStartText);
        r1.append(r3);
        r1.append(this.sizeEndText);
    }

    public void appendSuper(StringBuffer r1, String r2) {
        appendToString(r1, r2);
    }

    public void appendToString(StringBuffer r3, String r4) {
        if (r4 == null) goto L12;
        int r0 = r4.indexOf(this.contentStart) + this.contentStart.length();
        int r1 = r4.lastIndexOf(this.contentEnd);
        if (r0 == r1) goto L13;
        if (r0 < 0) goto L14;
        if (r1 < 0) goto L15;
        String r5 = r4.substring(r0, r1);
        if (this.fieldSeparatorAtStart == false) goto L10;
        removeLastFieldSeparator(r3);
    L10:
        r3.append(r5);
        appendFieldSeparator(r3);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    protected String getArrayEnd() {
        return this.arrayEnd;
    }

    protected String getArraySeparator() {
        return this.arraySeparator;
    }

    protected String getArrayStart() {
        return this.arrayStart;
    }

    protected String getContentEnd() {
        return this.contentEnd;
    }

    protected String getContentStart() {
        return this.contentStart;
    }

    protected String getFieldNameValueSeparator() {
        return this.fieldNameValueSeparator;
    }

    protected String getFieldSeparator() {
        return this.fieldSeparator;
    }

    protected String getNullText() {
        return this.nullText;
    }

    protected String getShortClassName(Class<?> r1) {
        return ClassUtils.c(r1);
    }

    protected String getSizeEndText() {
        return this.sizeEndText;
    }

    protected String getSizeStartText() {
        return this.sizeStartText;
    }

    protected String getSummaryObjectEndText() {
        return this.summaryObjectEndText;
    }

    protected String getSummaryObjectStartText() {
        return this.summaryObjectStartText;
    }

    protected boolean isArrayContentDetail() {
        return this.arrayContentDetail;
    }

    protected boolean isDefaultFullDetail() {
        return this.defaultFullDetail;
    }

    protected boolean isFieldSeparatorAtEnd() {
        return this.fieldSeparatorAtEnd;
    }

    protected boolean isFieldSeparatorAtStart() {
        return this.fieldSeparatorAtStart;
    }

    protected boolean isFullDetail(Boolean r1) {
        if (r1 != null) goto L6;
        return this.defaultFullDetail;
    L6:
        return r1.booleanValue();
    }

    protected boolean isUseClassName() {
        return this.useClassName;
    }

    protected boolean isUseFieldNames() {
        return this.useFieldNames;
    }

    protected boolean isUseIdentityHashCode() {
        return this.useIdentityHashCode;
    }

    protected boolean isUseShortClassName() {
        return this.useShortClassName;
    }

    protected void reflectionAppendArrayDetail(StringBuffer r5, String r6, Object r7) {
        r5.append(this.arrayStart);
        int r0 = Array.getLength(r7);
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        Object r2 = Array.get(r7, r1);
        if (r1 <= 0) goto L7;
        r5.append(this.arraySeparator);
    L7:
        if (r2 != null) goto L9;
        appendNullText(r5, r6);
    L10:
        r1 = r1 + 1;
        goto L3
    L9:
        appendInternal(r5, r6, r2, this.arrayContentDetail);
        goto L10
    L11:
        r5.append(this.arrayEnd);
    }

    protected void removeLastFieldSeparator(StringBuffer r8) {
        int r0 = r8.length();
        int r1 = this.fieldSeparator.length();
        if (r0 <= 0) goto L18;
        if (r1 <= 0) goto L19;
        if (r0 < r1) goto L20;
        boolean r2 = false;
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L12;
        if (r8.charAt((r0 - 1) - r3) != this.fieldSeparator.charAt((r1 - 1) - r3)) goto L13;
        r3 = r3 + 1;
    L13:
        if (r2 == false) goto L21;
        r8.setLength(r0 - r1);
        return;
    L21:
        return;
    L12:
        r2 = true;
        goto L13
    L20:
        return;
    L19:
        return;
    }

    protected void setArrayContentDetail(boolean r1) {
        this.arrayContentDetail = r1;
    }

    protected void setArrayEnd(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.arrayEnd = r1;
    }

    protected void setArraySeparator(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.arraySeparator = r1;
    }

    protected void setArrayStart(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.arrayStart = r1;
    }

    protected void setContentEnd(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.contentEnd = r1;
    }

    protected void setContentStart(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.contentStart = r1;
    }

    protected void setDefaultFullDetail(boolean r1) {
        this.defaultFullDetail = r1;
    }

    protected void setFieldNameValueSeparator(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.fieldNameValueSeparator = r1;
    }

    protected void setFieldSeparator(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.fieldSeparator = r1;
    }

    protected void setFieldSeparatorAtEnd(boolean r1) {
        this.fieldSeparatorAtEnd = r1;
    }

    protected void setFieldSeparatorAtStart(boolean r1) {
        this.fieldSeparatorAtStart = r1;
    }

    protected void setNullText(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.nullText = r1;
    }

    protected void setSizeEndText(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.sizeEndText = r1;
    }

    protected void setSizeStartText(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.sizeStartText = r1;
    }

    protected void setSummaryObjectEndText(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.summaryObjectEndText = r1;
    }

    protected void setSummaryObjectStartText(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.summaryObjectStartText = r1;
    }

    protected void setUseClassName(boolean r1) {
        this.useClassName = r1;
    }

    protected void setUseFieldNames(boolean r1) {
        this.useFieldNames = r1;
    }

    protected void setUseIdentityHashCode(boolean r1) {
        this.useIdentityHashCode = r1;
    }

    protected void setUseShortClassName(boolean r1) {
        this.useShortClassName = r1;
    }
}
