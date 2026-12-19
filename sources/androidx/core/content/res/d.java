package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class d {
    private final Shader a;
    private final ColorStateList b;
    private int c;

    private d(Shader r1, ColorStateList r2, @ColorInt int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    private static d a(@NonNull Resources r4, @ColorRes int r5, @Nullable Resources.Theme r6) throws IOException, XmlPullParserException {
        XmlResourceParser r7 = r4.getXml(r5);
        AttributeSet r0 = Xml.asAttributeSet(r7);
    L3:
        int r1 = r7.next();
        if (r1 == 2) goto L8;
        if (r1 != 1) goto L3;
    L8:
        if (r1 != 2) goto L20;
        String r2 = r7.getName();
        r2.hashCode();
        if (r2.equals("gradient") == true) goto L18;
        if (r2.equals("selector") == false) goto L16;
        return c(c.b(r4, r7, r0, r6));
    L16:
        throw new XmlPullParserException(r7.getPositionDescription() + ": unsupported complex color tag " + r2);
    L18:
        return d(e.b(r4, r7, r0, r6));
    L20:
        throw new XmlPullParserException("No start tag found");
    }

    static d b(@ColorInt int r2) {
        return new d(null, null, r2);
    }

    static d c(@NonNull ColorStateList r3) {
        return new d(null, r3, r3.getDefaultColor());
    }

    static d d(@NonNull Shader r3) {
        return new d(r3, null, 0);
    }

    @Nullable
    public static d g(@NonNull Resources r0, @ColorRes int r1, @Nullable Resources.Theme r2) {
        return a(r0, r1, r2);
    L4:
        e = move-exception;
        Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
        return null;
    }

    @ColorInt
    public int e() {
        return this.c;
    }

    @Nullable
    public Shader f() {
        return this.a;
    }

    public boolean h() {
        if (this.a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean i() {
        if (this.a != null) goto L9;
        ColorStateList r0 = this.b;
        if (r0 == null) goto L9;
        if (r0.isStateful() == false) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean j(int[] r3) {
        if (i() == false) goto L7;
        ColorStateList r0 = this.b;
        int r4 = r0.getColorForState(r3, r0.getDefaultColor());
        if (r4 == this.c) goto L7;
        this.c = r4;
        return true;
    L7:
        return false;
    }

    public void k(@ColorInt int r1) {
        this.c = r1;
    }

    public boolean l() {
        if (h() == false) goto L5;
    L8:
        return true;
    L5:
        if (this.c != 0) goto L8;
        return false;
    }
}
