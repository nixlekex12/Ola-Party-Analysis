package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.annotation.ArrayRes;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.live.party.R;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class FontResourcesParserCompat {

    @Retention(RetentionPolicy.SOURCE)
    public @interface FetchStrategy {
    }

    @RequiresApi
    static class a {
        @DoNotInline
        static int a(TypedArray r0, int r1) {
            return r0.getType(r1);
        }
    }

    public interface b {
    }

    public static final class c implements b {

        @NonNull
        private final d[] a;

        public c(@NonNull d[] r1) {
            this.a = r1;
        }

        @NonNull
        public d[] a() {
            return this.a;
        }
    }

    public static final class d {

        @NonNull
        private final String a;
        private final int b;
        private final boolean c;
        private final String d;
        private final int e;
        private final int f;

        public d(@NonNull String r1, int r2, boolean r3, @Nullable String r4, int r5, int r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @NonNull
        public String a() {
            return this.a;
        }

        public int b() {
            return this.f;
        }

        public int c() {
            return this.e;
        }

        @Nullable
        public String d() {
            return this.d;
        }

        public int e() {
            return this.b;
        }

        public boolean f() {
            return this.c;
        }
    }

    public static final class e implements b {

        @NonNull
        private final androidx.core.provider.e a;
        private final int b;
        private final int c;

        @Nullable
        private final String d;

        @RestrictTo
        public e(@NonNull androidx.core.provider.e r1, int r2, int r3, @Nullable String r4) {
            this.a = r1;
            this.c = r2;
            this.b = r3;
            this.d = r4;
        }

        public int a() {
            return this.c;
        }

        @NonNull
        public androidx.core.provider.e b() {
            return this.a;
        }

        @Nullable
        @RestrictTo
        public String c() {
            return this.d;
        }

        public int d() {
            return this.b;
        }
    }

    private static int a(TypedArray r0, int r1) {
        return a.a(r0, r1);
    }

    @Nullable
    public static b b(@NonNull XmlPullParser r3, @NonNull Resources r4) throws XmlPullParserException, IOException {
    L2:
        int r0 = r3.next();
        if (r0 == 2) goto L7;
        if (r0 != 1) goto L2;
    L7:
        if (r0 != 2) goto L11;
        return d(r3, r4);
    L11:
        throw new XmlPullParserException("No start tag found");
    }

    @NonNull
    public static List<List<byte[]>> c(@NonNull Resources r5, @ArrayRes int r6) {
        if (r6 == 0) goto L4;
        TypedArray r0 = r5.obtainTypedArray(r6);
    L23:
        th = move-exception;
        r0.recycle();
        throw th;
    L7:
        if (r0.length() != 0) goto L11;
        List<List<byte[]>> r7 = Collections.emptyList();     // Catch: Throwable -> L23
        r0.recycle();
        return r7;
    L11:
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L23
        if (a(r0, 0) != 1) goto L20;
        int r8 = 0;
    L15:
        if (r8 >= r0.length()) goto L21;
        int r3 = r0.getResourceId(r8, 0);     // Catch: Throwable -> L23
        if (r3 == 0) goto L19;
        r1.add(h(r5.getStringArray(r3)));     // Catch: Throwable -> L23
    L19:
        r8 = r8 + 1;     // Catch: Throwable -> L23
    L21:
        r0.recycle();
        return r1;
    L20:
        r1.add(h(r5.getStringArray(r6)));     // Catch: Throwable -> L23
        goto L21
    L4:
        return Collections.emptyList();
    }

    @Nullable
    private static b d(XmlPullParser r3, Resources r4) throws XmlPullParserException, IOException {
        r3.require(2, null, "font-family");
        if (r3.getName().equals("font-family") == true) goto L5;
        g(r3);
        return null;
    L5:
        return e(r3, r4);
    }

    @Nullable
    private static b e(XmlPullParser r11, Resources r12) throws XmlPullParserException, IOException {
        TypedArray r0 = r12.obtainAttributes(Xml.asAttributeSet(r11), new int[]{R.attr.fontProviderAuthority, R.attr.fontProviderCerts, R.attr.fontProviderFetchStrategy, R.attr.fontProviderFetchTimeout, R.attr.fontProviderPackage, R.attr.fontProviderQuery, R.attr.fontProviderSystemFontFamily});
        String r2 = r0.getString(0);
        String r3 = r0.getString(4);
        String r4 = r0.getString(5);
        int r6 = r0.getResourceId(1, 0);
        int r5 = r0.getInteger(2, 1);
        int r9 = r0.getInteger(3, 500);
        String r10 = r0.getString(6);
        r0.recycle();
        if (r2 == null) goto L11;
        if (r3 == null) goto L11;
        if (r4 == null) goto L11;
    L7:
        if (r11.next() == 3) goto L10;
        g(r11);
        goto L7
    L10:
        return new e(new androidx.core.provider.e(r2, r3, r4, c(r12, r6)), r5, r9, r10);
    L11:
        ArrayList r1 = new ArrayList();
    L13:
        if (r11.next() == 3) goto L22;
        if (r11.getEventType() != 2) goto L13;
        if (r11.getName().equals("font") == true) goto L19;
        g(r11);
        goto L13
    L19:
        r1.add(f(r11, r12));
        goto L13
    L22:
        if (r1.isEmpty() == false) goto L26;
        return null;
    L26:
        return new c((d[]) r1.toArray(new d[0]));
    }

    private static d f(XmlPullParser r10, Resources r11) throws XmlPullParserException, IOException {
        TypedArray r12 = r11.obtainAttributes(Xml.asAttributeSet(r10), new int[]{android.R.attr.font, android.R.attr.fontWeight, android.R.attr.fontStyle, android.R.attr.ttcIndex, android.R.attr.fontVariationSettings, R.attr.font, R.attr.fontStyle, R.attr.fontVariationSettings, R.attr.fontWeight, R.attr.ttcIndex});
        int r0 = 8;
        if (r12.hasValue(8) == true) goto L6;
        r0 = 1;
    L6:
        int r5 = r12.getInt(r0, 400);
        int r1 = 6;
        if (r12.hasValue(6) == true) goto L11;
        r1 = 2;
    L11:
        if (1 != r12.getInt(r1, 0)) goto L13;
        boolean r6 = true;
    L14:
        int r2 = 9;
        if (r12.hasValue(9) == true) goto L18;
        r2 = 3;
    L18:
        int r3 = 7;
        if (r12.hasValue(7) == true) goto L22;
        r3 = 4;
    L22:
        String r7 = r12.getString(r3);
        int r8 = r12.getInt(r2, 0);
        int r4 = 5;
        if (r12.hasValue(5) == true) goto L26;
        r4 = 0;
    L26:
        int r9 = r12.getResourceId(r4, 0);
        String r13 = r12.getString(r4);
        r12.recycle();
    L28:
        if (r10.next() == 3) goto L31;
        g(r10);
        goto L28
    L31:
        return new d(r13, r5, r6, r7, r8, r9);
    L13:
        r6 = false;
        goto L14
    }

    private static void g(XmlPullParser r3) throws XmlPullParserException, IOException {
        int r0 = 1;
    L3:
        if (r0 <= 0) goto L11;
        int r1 = r3.next();
        if (r1 != 2) goto L7;
        r0 = r0 + 1;
        goto L3
    L7:
        if (r1 != 3) goto L3;
        r0 = r0 - 1;
        goto L3
    }

    private static List<byte[]> h(String[] r5) {
        ArrayList r0 = new ArrayList();
        int r1 = r5.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r0.add(Base64.decode(r5[r3], 0));
        r3 = r3 + 1;
        goto L3
    L5:
        return r0;
    }
}
