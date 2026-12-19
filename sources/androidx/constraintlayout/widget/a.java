package androidx.constraintlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private final ConstraintLayout a;
    androidx.constraintlayout.widget.b b;
    int c;
    int d;
    private SparseArray<C0032a> e;
    private SparseArray<androidx.constraintlayout.widget.b> f;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    static class C0032a {
        int a;
        ArrayList<b> b;
        int c;
        androidx.constraintlayout.widget.b d;

        public C0032a(Context r6, XmlPullParser r7) {
            this.b = new ArrayList();
            this.c = -1;
            TypedArray r8 = r6.obtainStyledAttributes(Xml.asAttributeSet(r7), new int[]{R.attr.id, com.live.party.R.attr.constraints});
            int r0 = r8.getIndexCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L13;
            int r2 = r8.getIndex(r1);
            if (r2 != 0) goto L8;
            this.a = r8.getResourceId(r2, this.a);
        L12:
            r1 = r1 + 1;
            goto L3
        L8:
            if (r2 != 1) goto L12;
            this.c = r8.getResourceId(r2, this.c);
            String r3 = r6.getResources().getResourceTypeName(this.c);
            r6.getResources().getResourceName(this.c);
            if ("layout".equals(r3) == false) goto L12;
            androidx.constraintlayout.widget.b r4 = new androidx.constraintlayout.widget.b();
            this.d = r4;
            r4.k(r6, this.c);
            goto L12
        L13:
            r8.recycle();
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
        androidx.constraintlayout.widget.b f;

        public b(Context r6, XmlPullParser r7) {
            this.a = Float.NaN;
            this.b = Float.NaN;
            this.c = Float.NaN;
            this.d = Float.NaN;
            this.e = -1;
            TypedArray r8 = r6.obtainStyledAttributes(Xml.asAttributeSet(r7), new int[]{com.live.party.R.attr.constraints, com.live.party.R.attr.region_heightLessThan, com.live.party.R.attr.region_heightMoreThan, com.live.party.R.attr.region_widthLessThan, com.live.party.R.attr.region_widthMoreThan});
            int r0 = r8.getIndexCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L22;
            int r2 = r8.getIndex(r1);
            if (r2 != 0) goto L10;
            this.e = r8.getResourceId(r2, this.e);
            String r3 = r6.getResources().getResourceTypeName(this.e);
            r6.getResources().getResourceName(this.e);
            if ("layout".equals(r3) == false) goto L21;
            androidx.constraintlayout.widget.b r4 = new androidx.constraintlayout.widget.b();
            this.f = r4;
            r4.k(r6, this.e);
        L21:
            r1 = r1 + 1;
            goto L3
        L10:
            if (r2 != 1) goto L13;
            this.d = r8.getDimension(r2, this.d);
            goto L21
        L13:
            if (r2 != 2) goto L16;
            this.b = r8.getDimension(r2, this.b);
            goto L21
        L16:
            if (r2 != 3) goto L19;
            this.c = r8.getDimension(r2, this.c);
            goto L21
        L19:
            if (r2 != 4) goto L21;
            this.a = r8.getDimension(r2, this.a);
            goto L21
        L22:
            r8.recycle();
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

    a(Context r2, ConstraintLayout r3, int r4) {
        this.c = -1;
        this.d = -1;
        this.e = new SparseArray();
        this.f = new SparseArray();
        this.a = r3;
        a(r2, r4);
    }

    private void a(Context r9, int r10) {
        XmlResourceParser r11 = r9.getResources().getXml(r10);
        C0032a r0 = null;
        int r1 = r11.getEventType();     // Catch: IOException -> L41 XmlPullParserException -> L44
    L4:
        byte r2 = 1;
        if (r1 == 1) goto L57;
        if (r1 != 0) goto L8;
        r11.getName();     // Catch: IOException -> L41 XmlPullParserException -> L44
    L39:
        r1 = r11.next();     // Catch: IOException -> L41 XmlPullParserException -> L44
        goto L56
    L8:
        if (r1 != 2) goto L39;
        String r3 = r11.getName();     // Catch: IOException -> L41 XmlPullParserException -> L44
        switch(r3.hashCode()) {
            case -1349929691: goto L26;
            case 80204913: goto L23;
            case 1382829617: goto L20;
            case 1657696882: goto L17;
            case 1901439077: goto L14;
            default: goto L28;
        };     // Catch: IOException -> L41 XmlPullParserException -> L44
    L28:
        r2 = -1;
    L29:
        if (r2 == 2) goto L37;
        if (r2 == 3) goto L34;
        if (r2 != 4) goto L39;
        b(r9, r11);     // Catch: IOException -> L41 XmlPullParserException -> L44
        goto L39
    L34:
        b r4 = new b(r9, r11);     // Catch: IOException -> L41 XmlPullParserException -> L44
        if (r0 == null) goto L39;
        r0.a(r4);     // Catch: IOException -> L41 XmlPullParserException -> L44
        goto L39
    L37:
        r0 = new C0032a(r9, r11);     // Catch: IOException -> L41 XmlPullParserException -> L44
        this.e.put(r0.a, r0);     // Catch: IOException -> L41 XmlPullParserException -> L44
        goto L39
    L14:
        if (r3.equals("Variant") == false) goto L28;
        r2 = 3;
        goto L29
    L17:
        if (r3.equals("layoutDescription") == false) goto L28;
        r2 = 0;
        goto L29
    L20:
        if (r3.equals("StateSet") == false) goto L28;
    L23:
        if (r3.equals("State") == false) goto L28;
        r2 = 2;
        goto L29
    L26:
        if (r3.equals("ConstraintSet") == false) goto L28;
        r2 = 4;
        goto L29
    L57:
        return;
    L41:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private void b(Context r9, XmlPullParser r10) {
        androidx.constraintlayout.widget.b r0 = new androidx.constraintlayout.widget.b();
        int r1 = r10.getAttributeCount();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L20;
        if ("id".equals(r10.getAttributeName(r2)) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        String r3 = r10.getAttributeValue(r2);
        if (r3.contains("/") == false) goto L9;
        String r4 = r3.substring(r3.indexOf(47) + 1);
        int r5 = r9.getResources().getIdentifier(r4, "id", r9.getPackageName());
    L10:
        if (r5 == (-1)) goto L12;
    L15:
        r0.D(r9, r10);
        this.f.put(r5, r0);
        return;
    L12:
        if (r3.length() <= 1) goto L14;
        r5 = Integer.parseInt(r3.substring(1));
        goto L15
    L14:
        Log.e("ConstraintLayoutStates", "error in parsing id");
        goto L15
    L9:
        r5 = -1;
        goto L10
    }

    public void c(c r1) {
    }

    public void d(int r4, float r5, float r6) {
        int r0 = this.c;
        if (r0 != r4) goto L24;
        if (r4 != (-1)) goto L6;
        C0032a r7 = this.e.valueAt(0);
    L7:
        C0032a r8 = r7;
        int r1 = this.d;
        if (r1 != (-1)) goto L10;
    L12:
        int r9 = r8.b(r5, r6);
        if (this.d != r9) goto L15;
        return;
    L15:
        if (r9 != (-1)) goto L17;
        androidx.constraintlayout.widget.b r10 = this.b;
    L18:
        if (r9 == (-1)) goto L21;
        int r11 = r8.b.get(r9).e;
    L21:
        if (r10 != null) goto L23;
        return;
    L23:
        this.d = r9;
        r10.d(this.a);
        return;
    L17:
        r10 = r8.b.get(r9).f;
        goto L18
    L10:
        if (r8.b.get(r1).a(r5, r6) == false) goto L12;
        return;
    L6:
        r7 = this.e.get(r0);
        goto L7
    L24:
        this.c = r4;
        C0032a r12 = this.e.get(r4);
        r9 = r12.b(r5, r6);
        if (r9 != (-1)) goto L27;
        r10 = r12.d;
    L28:
        if (r9 == (-1)) goto L31;
        int r13 = r12.b.get(r9).e;
    L31:
        if (r10 != null) goto L23;
        return;
    L27:
        r10 = r12.b.get(r9).f;
        goto L28
    }
}
