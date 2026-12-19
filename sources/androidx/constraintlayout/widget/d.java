package androidx.constraintlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class d {
    int a;
    int b;
    int c;
    private SparseArray<a> d;
    private SparseArray<androidx.constraintlayout.widget.b> e;

    static class a {
        int a;
        ArrayList<b> b;
        int c;
        boolean d;

        public a(Context r7, XmlPullParser r8) {
            this.b = new ArrayList();
            this.c = -1;
            int r0 = 0;
            this.d = false;
            TypedArray r9 = r7.obtainStyledAttributes(Xml.asAttributeSet(r8), new int[]{R.attr.id, com.live.party.R.attr.constraints});
            int r1 = r9.getIndexCount();
        L3:
            if (r0 >= r1) goto L13;
            int r2 = r9.getIndex(r0);
            if (r2 != 0) goto L8;
            this.a = r9.getResourceId(r2, this.a);
        L12:
            r0 = r0 + 1;
            goto L3
        L8:
            if (r2 != 1) goto L12;
            this.c = r9.getResourceId(r2, this.c);
            String r3 = r7.getResources().getResourceTypeName(this.c);
            r7.getResources().getResourceName(this.c);
            if ("layout".equals(r3) == false) goto L12;
            this.d = true;
            goto L12
        L13:
            r9.recycle();
        }

        void a(b r2) {
            this.b.add(r2);
        }

        public int b(float r3, float r4) {
            int r0 = 0;
        L4:
            if (r0 >= this.b.size()) goto L9;
            if (this.b.get(r0).a(r3, r4) == true) goto L7;
            r0 = r0 + 1;
            goto L4
        L7:
            return r0;
        L9:
            return -1;
        }
    }

    static class b {
        float a;
        float b;
        float c;
        float d;
        int e;
        boolean f;

        public b(Context r7, XmlPullParser r8) {
            this.a = Float.NaN;
            this.b = Float.NaN;
            this.c = Float.NaN;
            this.d = Float.NaN;
            this.e = -1;
            TypedArray r9 = r7.obtainStyledAttributes(Xml.asAttributeSet(r8), new int[]{com.live.party.R.attr.constraints, com.live.party.R.attr.region_heightLessThan, com.live.party.R.attr.region_heightMoreThan, com.live.party.R.attr.region_widthLessThan, com.live.party.R.attr.region_widthMoreThan});
            int r0 = r9.getIndexCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L21;
            int r2 = r9.getIndex(r1);
            if (r2 != 0) goto L9;
            this.e = r9.getResourceId(r2, this.e);
            String r3 = r7.getResources().getResourceTypeName(this.e);
            r7.getResources().getResourceName(this.e);
            if ("layout".equals(r3) == false) goto L20;
            this.f = true;
        L20:
            r1 = r1 + 1;
            goto L3
        L9:
            if (r2 != 1) goto L12;
            this.d = r9.getDimension(r2, this.d);
            goto L20
        L12:
            if (r2 != 2) goto L15;
            this.b = r9.getDimension(r2, this.b);
            goto L20
        L15:
            if (r2 != 3) goto L18;
            this.c = r9.getDimension(r2, this.c);
            goto L20
        L18:
            if (r2 != 4) goto L20;
            this.a = r9.getDimension(r2, this.a);
            goto L20
        L21:
            r9.recycle();
        }

        boolean a(float r3, float r4) {
            if (Float.isNaN(this.a) == true) goto L8;
            if (r3 >= this.a) goto L8;
            return false;
        L8:
            if (Float.isNaN(this.b) == true) goto L13;
            if (r4 >= this.b) goto L13;
            return false;
        L13:
            if (Float.isNaN(this.c) == true) goto L18;
            if (r3 <= this.c) goto L18;
            return false;
        L18:
            if (Float.isNaN(this.d) == false) goto L20;
            return true;
        L20:
            if (r4 <= this.d) goto L24;
            return false;
        L24:
            return true;
        }
    }

    public d(Context r2, XmlPullParser r3) {
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.d = new SparseArray();
        this.e = new SparseArray();
        b(r2, r3);
    }

    private void b(Context r10, XmlPullParser r11) {
        TypedArray r0 = r10.obtainStyledAttributes(Xml.asAttributeSet(r11), new int[]{com.live.party.R.attr.defaultState});
        int r2 = r0.getIndexCount();
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        int r5 = r0.getIndex(r3);
        if (r5 != 0) goto L7;
        this.a = r0.getResourceId(r5, this.a);
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        r0.recycle();
        a r1 = null;
        int r4 = r11.getEventType();     // Catch: IOException -> L44 XmlPullParserException -> L47
    L10:
        if (r4 == 1) goto L63;
        if (r4 != 0) goto L13;
        r11.getName();     // Catch: IOException -> L44 XmlPullParserException -> L47
    L42:
        r4 = r11.next();     // Catch: IOException -> L44 XmlPullParserException -> L47
        goto L10
    L13:
        if (r4 == 2) goto L19;
        if (r4 != 3) goto L42;
        if ("StateSet".equals(r11.getName()) == false) goto L42;
        return;
        goto L62
    L19:
        String r6 = r11.getName();     // Catch: IOException -> L44 XmlPullParserException -> L47
        byte r7 = -1;
        switch(r6.hashCode()) {
            case 80204913: goto L32;
            case 1301459538: goto L29;
            case 1382829617: goto L26;
            case 1901439077: goto L23;
            default: goto L34;
        };     // Catch: IOException -> L44 XmlPullParserException -> L47
    L34:
        if (r7 == 2) goto L40;
        if (r7 != 3) goto L42;
        b r8 = new b(r10, r11);     // Catch: IOException -> L44 XmlPullParserException -> L47
        if (r1 == null) goto L42;
        r1.a(r8);     // Catch: IOException -> L44 XmlPullParserException -> L47
        goto L42
    L40:
        r1 = new a(r10, r11);     // Catch: IOException -> L44 XmlPullParserException -> L47
        this.d.put(r1.a, r1);     // Catch: IOException -> L44 XmlPullParserException -> L47
        goto L42
    L23:
        if (r6.equals("Variant") == false) goto L34;
        r7 = 3;
        goto L34
    L26:
        if (r6.equals("StateSet") == false) goto L34;
        r7 = 1;
        goto L34
    L29:
        if (r6.equals("LayoutDescription") == false) goto L34;
        r7 = 0;
        goto L34
    L32:
        if (r6.equals("State") == false) goto L34;
        r7 = 2;
        goto L34
    L63:
        return;
    L44:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public int a(int r5, int r6, float r7, float r8) {
        a r0 = this.d.get(r6);
        if (r0 != null) goto L6;
        return r6;
    L6:
        if (r7 == (-1.0f)) goto L25;
        if (r8 == (-1.0f)) goto L25;
        b r9 = null;
        Iterator<b> r1 = r0.b.iterator();
    L12:
        if (r1.hasNext() == false) goto L19;
        b r2 = r1.next();
        if (r2.a(r7, r8) == false) goto L12;
        if (r5 == r2.e) goto L17;
        r9 = r2;
        goto L12
    L17:
        return r5;
    L19:
        if (r9 == null) goto L23;
        return r9.e;
    L23:
        return r0.c;
    L25:
        if (r0.c != r5) goto L27;
        return r5;
    L27:
        Iterator<b> r10 = r0.b.iterator();
    L29:
        if (r10.hasNext() == false) goto L34;
        if (r5 != r10.next().e) goto L29;
        return r5;
    L34:
        return r0.c;
    }

    public int c(int r2, int r3, int r4) {
        return d(-1, r2, r3, r4);
    }

    public int d(int r3, int r4, float r5, float r6) {
        if (r3 != r4) goto L22;
        if (r4 != (-1)) goto L6;
        a r7 = this.d.valueAt(0);
    L7:
        a r8 = r7;
        if (r8 != null) goto L11;
        return -1;
    L11:
        if (this.c != (-1)) goto L13;
    L15:
        int r9 = r8.b(r5, r6);
        if (r3 != r9) goto L18;
        return r3;
    L18:
        if (r9 != (-1)) goto L21;
        return r8.c;
    L21:
        return r8.b.get(r9).e;
    L13:
        if (r8.b.get(r3).a(r5, r6) == false) goto L15;
        return r3;
    L6:
        r7 = this.d.get(this.b);
        goto L7
    L22:
        a r10 = this.d.get(r4);
        if (r10 != null) goto L25;
        return -1;
    L25:
        int r11 = r10.b(r5, r6);
        if (r11 != (-1)) goto L29;
        return r10.c;
    L29:
        return r10.b.get(r11).e;
    }
}
