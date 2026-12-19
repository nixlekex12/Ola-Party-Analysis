package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class h {
    static HashMap<String, Constructor<? extends c>> b;
    private HashMap<Integer, ArrayList<c>> a;

    static {
        HashMap<String, Constructor<? extends c>> r0 = new HashMap();
        b = r0;
        r0.put("KeyAttribute", d.class.getConstructor(new Class[0]));     // Catch: NoSuchMethodException -> L5
        b.put("KeyPosition", i.class.getConstructor(new Class[0]));     // Catch: NoSuchMethodException -> L5
        b.put("KeyCycle", f.class.getConstructor(new Class[0]));     // Catch: NoSuchMethodException -> L5
        b.put("KeyTimeCycle", k.class.getConstructor(new Class[0]));     // Catch: NoSuchMethodException -> L5
        b.put("KeyTrigger", l.class.getConstructor(new Class[0]));     // Catch: NoSuchMethodException -> L5
        return;
    L5:
        e = move-exception;
        Log.e("KeyFrames", "unable to load", e);
    }

    public h(Context r6, XmlPullParser r7) {
        this.a = new HashMap();
        c r0 = null;
        int r1 = r7.getEventType();     // Catch: IOException -> L33 XmlPullParserException -> L36
    L5:
        if (r1 == 1) goto L54;
        if (r1 != 2) goto L9;
        String r2 = r7.getName();     // Catch: IOException -> L33 XmlPullParserException -> L36
        if (b.containsKey(r2) == false) goto L26;
        c r3 = b.get(r2).newInstance(new Object[0]);     // Catch: Exception -> L21
        r3.c(r6, Xml.asAttributeSet(r7));     // Catch: Exception -> L19
        b(r3);     // Catch: Exception -> L19
    L24:
        r0 = r3;
    L31:
        r1 = r7.next();     // Catch: IOException -> L33 XmlPullParserException -> L36
    L19:
        Exception e = e;
    L23:
        Log.e("KeyFrames", "unable to create ", e);     // Catch: IOException -> L33 XmlPullParserException -> L36
    L21:
        e = move-exception;
        r3 = r0;
        e = e;
        goto L23
    L26:
        if (r2.equalsIgnoreCase("CustomAttribute") == false) goto L31;
        if (r0 == null) goto L31;
        HashMap<String, ConstraintAttribute> r4 = r0.e;     // Catch: IOException -> L33 XmlPullParserException -> L36
        if (r4 == null) goto L31;
        ConstraintAttribute.g(r6, r7, r4);     // Catch: IOException -> L33 XmlPullParserException -> L36
        goto L31
    L9:
        if (r1 != 3) goto L31;
        if ("KeyFrameSet".equals(r7.getName()) == false) goto L31;
        return;
    L54:
        return;
    L33:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private void b(c r4) {
        if (this.a.containsKey(Integer.valueOf(r4.b)) == true) goto L5;
        this.a.put(Integer.valueOf(r4.b), new ArrayList());
    L5:
        this.a.get(Integer.valueOf(r4.b)).add(r4);
    }

    public void a(n r4) {
        ArrayList<c> r0 = this.a.get(Integer.valueOf(r4.b));
        if (r0 == null) goto L5;
        r4.b(r0);
    L5:
        ArrayList<c> r1 = this.a.get(-1);
        if (r1 == null) goto L13;
        Iterator<c> r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L19;
        c r3 = r2.next();
        if (r3.d(((ConstraintLayout.LayoutParams) r4.a.getLayoutParams()).V) == false) goto L9;
        r4.a(r3);
        goto L9
    L19:
        return;
    }
}
