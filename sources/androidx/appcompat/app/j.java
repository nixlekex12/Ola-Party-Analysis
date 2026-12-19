package androidx.appcompat.app;

import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Deque;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
class j {

    @NonNull
    private final Deque<WeakReference<XmlPullParser>> a;

    j() {
        this.a = new ArrayDeque();
    }

    private static boolean b(@Nullable XmlPullParser r3) {
        if (r3 == null) goto L14;
        if (r3.getEventType() == 3) goto L15;
        if (r3.getEventType() == 1) goto L16;
        return false;
    L16:
        return true;
    L15:
        return true;
    L17:
        return true;
    L14:
        return true;
    }

    @Nullable
    private static XmlPullParser c(@NonNull Deque<WeakReference<XmlPullParser>> r2) {
    L3:
        if (r2.isEmpty() == true) goto L8;
        XmlPullParser r0 = r2.peek().get();
        if (b(r0) == false) goto L7;
        r2.pop();
        goto L3
    L7:
        return r0;
    L8:
        return null;
    }

    private static boolean d(@NonNull XmlPullParser r1, @Nullable XmlPullParser r2) {
        if (r2 == null) goto L8;
        if (r1 == r2) goto L13;
        if (r2.getEventType() != 2) goto L14;
        return "include".equals(r2.getName());
    L14:
        return false;
    L15:
        return false;
    L13:
        return false;
    L8:
        return false;
    }

    boolean a(@NonNull AttributeSet r5) {
        if ((r5 instanceof XmlPullParser) == false) goto L9;
        XmlPullParser r6 = (XmlPullParser) r5;
        if (r6.getDepth() != 1) goto L11;
        XmlPullParser r0 = c(this.a);
        this.a.push(new WeakReference(r6));
        if (d(r6, r0) == false) goto L12;
        return true;
    L12:
        return false;
    L11:
        return false;
    L9:
        return false;
    }
}
