package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import com.live.party.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintAttribute {
    String a;
    private AttributeType b;
    private int c;
    private float d;
    private String e;
    boolean f;
    private int g;

    public static final enum AttributeType extends Enum<AttributeType> {
        private static final /* synthetic */ AttributeType[] $VALUES = null;
        public static final AttributeType BOOLEAN_TYPE = null;
        public static final AttributeType COLOR_DRAWABLE_TYPE = null;
        public static final AttributeType COLOR_TYPE = null;
        public static final AttributeType DIMENSION_TYPE = null;
        public static final AttributeType FLOAT_TYPE = null;
        public static final AttributeType INT_TYPE = null;
        public static final AttributeType STRING_TYPE = null;

        static {
            AttributeType r0 = new AttributeType("INT_TYPE", 0);
            INT_TYPE = r0;
            AttributeType r1 = new AttributeType("FLOAT_TYPE", 1);
            FLOAT_TYPE = r1;
            AttributeType r3 = new AttributeType("COLOR_TYPE", 2);
            COLOR_TYPE = r3;
            AttributeType r5 = new AttributeType("COLOR_DRAWABLE_TYPE", 3);
            COLOR_DRAWABLE_TYPE = r5;
            AttributeType r7 = new AttributeType("STRING_TYPE", 4);
            STRING_TYPE = r7;
            AttributeType r9 = new AttributeType("BOOLEAN_TYPE", 5);
            BOOLEAN_TYPE = r9;
            AttributeType r11 = new AttributeType("DIMENSION_TYPE", 6);
            DIMENSION_TYPE = r11;
            $VALUES = new AttributeType[]{r0, r1, r3, r5, r7, r9, r11};
        }

        private AttributeType(String r1, int r2) {
            super(r1, r2);
        }

        public static AttributeType valueOf(String r1) {
            return (AttributeType) Enum.valueOf(AttributeType.class, r1);
        }

        public static AttributeType[] values() {
            return (AttributeType[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AttributeType.values().length];
            a = r0;
            r0[AttributeType.COLOR_TYPE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            a[AttributeType.COLOR_DRAWABLE_TYPE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            a[AttributeType.INT_TYPE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            a[AttributeType.FLOAT_TYPE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            a[AttributeType.STRING_TYPE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            a[AttributeType.BOOLEAN_TYPE.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            a[AttributeType.DIMENSION_TYPE.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public ConstraintAttribute(ConstraintAttribute r2, Object r3) {
        this.a = r2.a;
        this.b = r2.b;
        j(r3);
    }

    public ConstraintAttribute(String r1, AttributeType r2, Object r3) {
        this.a = r1;
        this.b = r2;
        j(r3);
    }

    private static int a(int r1) {
        int r2 = (r1 & (~(r1 >> 31))) - 255;
        return (r2 & (r2 >> 31)) + 255;
    }

    public static HashMap<String, ConstraintAttribute> b(HashMap<String, ConstraintAttribute> r8, View r9) {
        HashMap<String, ConstraintAttribute> r0 = new HashMap();
        Class<?> r1 = r9.getClass();
        Iterator<String> r2 = r8.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L18;
        String r3 = r2.next();
        ConstraintAttribute r4 = r8.get(r3);
        if (r3.equals("BackgroundColor") == false) goto L10;
        ConstraintAttribute r6 = new ConstraintAttribute(r4, Integer.valueOf(((ColorDrawable) r9.getBackground()).getColor()));     // Catch: InvocationTargetException -> L12 Throwable -> L14 NoSuchMethodException -> L16
    L9:
        r0.put(r3, r6);     // Catch: InvocationTargetException -> L12 Throwable -> L14 NoSuchMethodException -> L16
        goto L4
    L10:
        r6 = new ConstraintAttribute(r4, r1.getMethod("getMap" + r3, new Class[0]).invoke(r9, new Object[0]));     // Catch: InvocationTargetException -> L12 Throwable -> L14 NoSuchMethodException -> L16
    L14:
        e = move-exception;
        e.printStackTrace();
        goto L4
    L18:
        return r0;
    }

    public static void g(Context r11, XmlPullParser r12, HashMap<String, ConstraintAttribute> r13) {
        TypedArray r14 = r11.obtainStyledAttributes(Xml.asAttributeSet(r12), new int[]{R.attr.attributeName, R.attr.customBoolean, R.attr.customColorDrawableValue, R.attr.customColorValue, R.attr.customDimension, R.attr.customFloatValue, R.attr.customIntegerValue, R.attr.customPixelDimension, R.attr.customStringValue});
        int r0 = r14.getIndexCount();
        String r1 = null;
        Object r3 = null;
        AttributeType r4 = null;
        int r5 = 0;
    L3:
        if (r5 >= r0) goto L39;
        int r6 = r14.getIndex(r5);
        if (r6 != 0) goto L11;
        r1 = r14.getString(r6);
        if (r1 == null) goto L38;
        if (r1.length() <= 0) goto L38;
        r1 = Character.toUpperCase(r1.charAt(0)) + r1.substring(1);
    L38:
        r5 = r5 + 1;
        goto L3
    L11:
        if (r6 != 1) goto L14;
        r3 = Boolean.valueOf(r14.getBoolean(r6, false));
        r4 = AttributeType.BOOLEAN_TYPE;
        goto L38
    L14:
        if (r6 != 3) goto L20;
        AttributeType r7 = AttributeType.COLOR_TYPE;
    L16:
        int r8 = r14.getColor(r6, 0);
    L17:
        Object r9 = Integer.valueOf(r8);
    L18:
        Object r10 = r9;
        r4 = r7;
        r3 = r10;
        goto L38
    L20:
        if (r6 != 2) goto L23;
        r7 = AttributeType.COLOR_DRAWABLE_TYPE;
        goto L16
    L23:
        if (r6 != 7) goto L27;
        r7 = AttributeType.DIMENSION_TYPE;
        float r15 = TypedValue.applyDimension(1, r14.getDimension(r6, 0.0f), r11.getResources().getDisplayMetrics());
    L25:
        r9 = Float.valueOf(r15);
        goto L18
    L27:
        if (r6 != 4) goto L30;
        r7 = AttributeType.DIMENSION_TYPE;
        r15 = r14.getDimension(r6, 0.0f);
        goto L25
    L30:
        if (r6 != 5) goto L33;
        r7 = AttributeType.FLOAT_TYPE;
        r15 = r14.getFloat(r6, Float.NaN);
        goto L25
    L33:
        if (r6 != 6) goto L36;
        r7 = AttributeType.INT_TYPE;
        r8 = r14.getInteger(r6, -1);
        goto L17
    L36:
        if (r6 != 8) goto L38;
        r7 = AttributeType.STRING_TYPE;
        r9 = r14.getString(r6);
        goto L18
    L39:
        if (r1 == null) goto L42;
        if (r3 == null) goto L42;
        r13.put(r1, new ConstraintAttribute(r1, r4, r3));
    L42:
        r14.recycle();
    }

    public static void h(View r12, HashMap<String, ConstraintAttribute> r13) {
        Class<?> r3 = r12.getClass();
        Iterator<String> r4 = r13.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L24;
        String r5 = r4.next();
        ConstraintAttribute r6 = r13.get(r5);
        String r7 = "set" + r5;
    L7:
        switch(a.a[r6.b.ordinal()]) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            default: goto L4;
        };     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
    L9:
        r3.getMethod(r7, new Class[]{Float.TYPE}).invoke(r12, new Object[]{Float.valueOf(r6.d)});     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
        goto L4
    L10:
        r3.getMethod(r7, new Class[]{Boolean.TYPE}).invoke(r12, new Object[]{Boolean.valueOf(r6.f)});     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
        goto L4
    L11:
        r3.getMethod(r7, new Class[]{CharSequence.class}).invoke(r12, new Object[]{r6.e});     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
        goto L4
    L12:
        r3.getMethod(r7, new Class[]{Float.TYPE}).invoke(r12, new Object[]{Float.valueOf(r6.d)});     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
        goto L4
    L13:
        r3.getMethod(r7, new Class[]{Integer.TYPE}).invoke(r12, new Object[]{Integer.valueOf(r6.c)});     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
        goto L4
    L14:
        Method r8 = r3.getMethod(r7, new Class[]{Drawable.class});     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
        ColorDrawable r11 = new ColorDrawable();     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
        r11.setColor(r6.g);     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
        r8.invoke(r12, new Object[]{r11});     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
        goto L4
    L15:
        r3.getMethod(r7, new Class[]{Integer.TYPE}).invoke(r12, new Object[]{Integer.valueOf(r6.g)});     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19 NoSuchMethodException -> L22
    L19:
        e = e;
        StringBuilder r9 = new StringBuilder();
    L21:
        r9.append(" Custom Attribute \"");
        r9.append(r5);
        r9.append("\" not found on ");
        r9.append(r3.getName());
        Log.e("TransitionLayout", r9.toString());
        e.printStackTrace();
    L22:
        e = move-exception;
        Log.e("TransitionLayout", e.getMessage());
        Log.e("TransitionLayout", " Custom Attribute \"" + r5 + "\" not found on " + r3.getName());
        StringBuilder r10 = new StringBuilder();
        r10.append(r3.getName());
        r10.append(" must have a method ");
        r10.append(r7);
        Log.e("TransitionLayout", r10.toString());
    L17:
        e = e;
        r9 = new StringBuilder();
        goto L21
    }

    public AttributeType c() {
        return this.b;
    }

    public float d() {
        switch(a.a[this.b.ordinal()]) {
            case 1: goto L20;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L16;
            case 5: goto L14;
            case 6: goto L9;
            case 7: goto L7;
            default: goto L4;
        };
    L4:
        return Float.NaN;
    L7:
        return this.d;
    L9:
        if (this.f == false) goto L11;
        return 1.0f;
    L11:
        return 0.0f;
    L14:
        throw new RuntimeException("Cannot interpolate String");
    L16:
        return this.d;
    L18:
        return this.c;
    L20:
        throw new RuntimeException("Color does not have a single color to interpolate");
    }

    public void e(float[] r11) {
        switch(a.a[this.b.ordinal()]) {
            case 1: goto L15;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L7;
            case 7: goto L5;
            default: goto L21;
        };
    L5:
        r11[0] = this.d;
        return;
    L13:
        r11[0] = this.d;
        return;
    L14:
        r11[0] = this.c;
        return;
    L15:
        int r0 = this.g;
        int r2 = (r0 >> 24) & 255;
        float r3 = (float) Math.pow(((r0 >> 16) & 255) / 255.0f, 2.2d);
        float r4 = (float) Math.pow(((r0 >> 8) & 255) / 255.0f, 2.2d);
        float r1 = (float) Math.pow((r0 & 255) / 255.0f, 2.2d);
        r11[0] = r3;
        r11[1] = r4;
        r11[2] = r1;
        r11[3] = r2 / 255.0f;
        return;
    L21:
        return;
    L7:
        if (this.f == false) goto L9;
        float r5 = 1.0f;
    L10:
        r11[0] = r5;
        return;
    L9:
        r5 = 0.0f;
        goto L10
    L12:
        throw new RuntimeException("Color does not have a single color to interpolate");
    }

    public int f() {
        int r0 = a.a[this.b.ordinal()];
        if (r0 != 1) goto L5;
        return 4;
    L5:
        if (r0 == 2) goto L9;
        return 1;
    L9:
        return 4;
    }

    public void i(View r18, float[] r19) {
        Class<?> r0 = r18.getClass();
        String r6 = "set" + this.a;
        boolean r13 = true;
        switch(a.a[this.b.ordinal()]) {
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L7;
            case 7: goto L6;
            default: goto L29;
        };     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
    L6:
        r0.getMethod(r6, new Class[]{Float.TYPE}).invoke(r18, new Object[]{Float.valueOf(r19[0])});     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        return;
    L7:
        Method r1 = r0.getMethod(r6, new Class[]{Boolean.TYPE});     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        Object[] r7 = new Object[1];     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        if (r19[0] > 0.5f) goto L11;
        r13 = false;
    L11:
        r7[0] = Boolean.valueOf(r13);     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        r1.invoke(r18, r7);     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        return;
    L14:
        r0.getMethod(r6, new Class[]{Float.TYPE}).invoke(r18, new Object[]{Float.valueOf(r19[0])});     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        return;
    L15:
        r0.getMethod(r6, new Class[]{Integer.TYPE}).invoke(r18, new Object[]{Integer.valueOf((int) r19[0])});     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        return;
    L16:
        Method r2 = r0.getMethod(r6, new Class[]{Drawable.class});     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        int r8 = (((a((int) (((float) Math.pow(r19[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (r19[3] * 255.0f)) << 24)) | (a((int) (((float) Math.pow(r19[1], 0.45454545454545453d)) * 255.0f)) << 8)) | a((int) (((float) Math.pow(r19[2], 0.45454545454545453d)) * 255.0f));     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        ColorDrawable r9 = new ColorDrawable();     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        r9.setColor(r8);     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        r2.invoke(r18, new Object[]{r9});     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        return;
    L17:
        r0.getMethod(r6, new Class[]{Integer.TYPE}).invoke(r18, new Object[]{Integer.valueOf((((a((int) (((float) Math.pow(r19[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (r19[3] * 255.0f)) << 24)) | (a((int) (((float) Math.pow(r19[1], 0.45454545454545453d)) * 255.0f)) << 8)) | a((int) (((float) Math.pow(r19[2], 0.45454545454545453d)) * 255.0f)))});     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
        return;
    L29:
        return;
    L13:
        throw new RuntimeException("unable to interpolate strings " + this.a);     // Catch: InvocationTargetException -> L19 IllegalAccessException -> L21 NoSuchMethodException -> L23
    L21:
        e = e;
        StringBuilder r10 = new StringBuilder();
        String r11 = "cannot access method ";
    L25:
        r10.append(r11);
        r10.append(r6);
        r10.append("on View \"");
        r10.append(androidx.constraintlayout.motion.widget.a.c(r18));
        r10.append("\"");
        Log.e("TransitionLayout", r10.toString());
    L26:
        e.printStackTrace();
        return;
    L23:
        e = e;
        r10 = new StringBuilder();
        r11 = "no method ";
    L19:
        e = e;
        goto L26
    }

    public void j(Object r3) {
        switch(a.a[this.b.ordinal()]) {
            case 1: goto L9;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            case 7: goto L7;
            default: goto L15;
        };
    L5:
        this.f = ((Boolean) r3).booleanValue();
        return;
    L6:
        this.e = (String) r3;
        return;
    L7:
        this.d = ((Float) r3).floatValue();
        return;
    L8:
        this.c = ((Integer) r3).intValue();
        return;
    L9:
        this.g = ((Integer) r3).intValue();
        return;
    }
}
