package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.Charset;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {
    static final PorterDuff.Mode k = null;

    @RestrictTo
    public int a;
    Object b;

    @Nullable
    @RestrictTo
    public byte[] c;

    @Nullable
    @RestrictTo
    public Parcelable d;

    @RestrictTo
    public int e;

    @RestrictTo
    public int f;

    @Nullable
    @RestrictTo
    public ColorStateList g;
    PorterDuff.Mode h;

    @Nullable
    @RestrictTo
    public String i;

    @Nullable
    @RestrictTo
    public String j;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IconType {
    }

    @RequiresApi
    static class a {
        static IconCompat a(@NonNull Object r2) {
            androidx.core.util.h.g(r2);
            int r0 = d(r2);
            if (r0 == 2) goto L15;
            if (r0 == 4) goto L13;
            if (r0 == 6) goto L11;
            IconCompat r1 = new IconCompat(-1);
            r1.b = r2;
            return r1;
        L11:
            return IconCompat.e(e(r2));
        L13:
            return IconCompat.h(e(r2));
        L15:
            return IconCompat.k(null, c(r2), b(r2));
        }

        @DrawableRes
        @IdRes
        static int b(@NonNull Object r6) {
            if (Build.VERSION.SDK_INT < 28) goto L18;
            return c.a(r6);
        L18:
            return ((Integer) r6.getClass().getMethod("getResId", new Class[0]).invoke(r6, new Object[0])).intValue();
        L15:
            e = move-exception;
            Log.e("IconCompat", "Unable to get icon resource", e);
            return 0;
        L9:
            e = move-exception;
            Log.e("IconCompat", "Unable to get icon resource", e);
            return 0;
        L12:
            e = move-exception;
            Log.e("IconCompat", "Unable to get icon resource", e);
            return 0;
        }

        @Nullable
        static String c(@NonNull Object r7) {
            if (Build.VERSION.SDK_INT < 28) goto L18;
            return c.b(r7);
        L18:
            return (String) r7.getClass().getMethod("getResPackage", new Class[0]).invoke(r7, new Object[0]);
        L15:
            e = move-exception;
            Log.e("IconCompat", "Unable to get icon package", e);
            return null;
        L9:
            e = move-exception;
            Log.e("IconCompat", "Unable to get icon package", e);
            return null;
        L12:
            e = move-exception;
            Log.e("IconCompat", "Unable to get icon package", e);
            return null;
        }

        static int d(@NonNull Object r7) {
            if (Build.VERSION.SDK_INT < 28) goto L17;
            return c.c(r7);
        L17:
            return ((Integer) r7.getClass().getMethod("getType", new Class[0]).invoke(r7, new Object[0])).intValue();
        L15:
            e = e;
            StringBuilder r4 = new StringBuilder();
        L11:
            r4.append("Unable to get icon type ");
            r4.append(r7);
            Log.e("IconCompat", r4.toString(), e);
            return -1;
        L9:
            e = e;
            r4 = new StringBuilder();
        L13:
            e = e;
            r4 = new StringBuilder();
            goto L11
        }

        @Nullable
        @DoNotInline
        static Uri e(@NonNull Object r7) {
            if (Build.VERSION.SDK_INT < 28) goto L18;
            return c.d(r7);
        L18:
            return (Uri) r7.getClass().getMethod("getUri", new Class[0]).invoke(r7, new Object[0]);
        L15:
            e = move-exception;
            Log.e("IconCompat", "Unable to get icon uri", e);
            return null;
        L9:
            e = move-exception;
            Log.e("IconCompat", "Unable to get icon uri", e);
            return null;
        L12:
            e = move-exception;
            Log.e("IconCompat", "Unable to get icon uri", e);
            return null;
        }

        @DoNotInline
        static Drawable f(Icon r0, Context r1) {
            return androidx.core.graphics.drawable.d.a(r0, r1);
        }

        @DoNotInline
        static Icon g(IconCompat r4, Context r5) {
            switch(r4.a) {
                case -1: goto L37;
                case 0: goto L5;
                case 1: goto L28;
                case 2: goto L27;
                case 3: goto L26;
                case 4: goto L25;
                case 5: goto L21;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            int r0 = Build.VERSION.SDK_INT;
            if (r0 < 30) goto L9;
            Icon r6 = d.a(r4.q());
        L29:
            ColorStateList r1 = r4.g;
            if (r1 == null) goto L32;
            i.a(r6, r1);
        L32:
            PorterDuff.Mode r7 = r4.h;
            if (r7 == IconCompat.k) goto L35;
            j.a(r6, r7);
        L35:
            return r6;
        L9:
            if (r5 == null) goto L19;
            InputStream r8 = r4.r(r5);
            if (r8 == null) goto L17;
            Bitmap r9 = BitmapFactory.decodeStream(r8);
            if (r0 >= 26) goto L23;
            r6 = e.a(IconCompat.d(r9, false));
        L23:
            r6 = b.b(r9);
            goto L29
        L17:
            throw new IllegalStateException("Cannot load adaptive icon from uri: " + r4.q());
        L19:
            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + r4.q());
        L25:
            r6 = h.a((String) r4.b);
            goto L29
        L26:
            r6 = g.a((byte[]) r4.b, r4.e, r4.f);
            goto L29
        L27:
            r6 = f.a(r4.n(), r4.e);
            goto L29
        L28:
            r6 = e.a((Bitmap) r4.b);
            goto L29
        L5:
            throw new IllegalArgumentException("Unknown type");
        L21:
            if (Build.VERSION.SDK_INT < 26) goto L24;
            r9 = (Bitmap) r4.b;
            goto L23
        L24:
            r6 = e.a(IconCompat.d((Bitmap) r4.b, false));
            goto L29
        L37:
            return (Icon) r4.b;
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static Drawable a(Drawable r1, Drawable r2) {
            return new AdaptiveIconDrawable(r1, r2);
        }

        @DoNotInline
        static Icon b(Bitmap r0) {
            return k.a(r0);
        }
    }

    @RequiresApi
    static class c {
        @DoNotInline
        static int a(Object r0) {
            return l.a((Icon) r0);
        }

        @DoNotInline
        static String b(Object r0) {
            return o.a((Icon) r0);
        }

        @DoNotInline
        static int c(Object r0) {
            return n.a((Icon) r0);
        }

        @DoNotInline
        static Uri d(Object r0) {
            return m.a((Icon) r0);
        }
    }

    @RequiresApi
    static class d {
        @DoNotInline
        static Icon a(Uri r0) {
            return p.a(r0);
        }
    }

    static {
        k = PorterDuff.Mode.SRC_IN;
    }

    @RestrictTo
    public IconCompat() {
        this.a = -1;
        this.h = k;
    }

    IconCompat(int r2) {
        this.h = k;
        this.a = r2;
    }

    @Nullable
    @RequiresApi
    @RestrictTo
    public static IconCompat c(@NonNull Icon r0) {
        return a.a(r0);
    }

    @VisibleForTesting
    static Bitmap d(Bitmap r9, boolean r10) {
        int r0 = (int) (Math.min(r9.getWidth(), r9.getHeight()) * 0.6666667f);
        Bitmap r1 = Bitmap.createBitmap(r0, r0, Bitmap.Config.ARGB_8888);
        Canvas r2 = new Canvas(r1);
        Paint r3 = new Paint(3);
        float r4 = r0;
        float r5 = 0.5f * r4;
        float r6 = 0.9166667f * r5;
        if (r10 == false) goto L5;
        float r11 = 0.010416667f * r4;
        r3.setColor(0);
        r3.setShadowLayer(r11, 0.0f, r4 * 0.020833334f, 1023410176);
        r2.drawCircle(r5, r5, r6, r3);
        r3.setShadowLayer(r11, 0.0f, 0.0f, 503316480);
        r2.drawCircle(r5, r5, r6, r3);
        r3.clearShadowLayer();
    L5:
        r3.setColor(-16777216);
        Shader.TileMode r7 = Shader.TileMode.CLAMP;
        BitmapShader r12 = new BitmapShader(r9, r7, r7);
        Matrix r8 = new Matrix();
        r8.setTranslate((-(r9.getWidth() - r0)) / 2.0f, (-(r9.getHeight() - r0)) / 2.0f);
        r12.setLocalMatrix(r8);
        r3.setShader(r12);
        r2.drawCircle(r5, r5, r6, r3);
        r2.setBitmap(null);
        return r1;
    }

    @NonNull
    public static IconCompat e(@NonNull Uri r0) {
        androidx.core.util.c.c(r0);
        return f(r0.toString());
    }

    @NonNull
    public static IconCompat f(@NonNull String r2) {
        androidx.core.util.c.c(r2);
        IconCompat r0 = new IconCompat(6);
        r0.b = r2;
        return r0;
    }

    @NonNull
    public static IconCompat g(@NonNull Bitmap r2) {
        androidx.core.util.c.c(r2);
        IconCompat r0 = new IconCompat(1);
        r0.b = r2;
        return r0;
    }

    @NonNull
    public static IconCompat h(@NonNull Uri r0) {
        androidx.core.util.c.c(r0);
        return i(r0.toString());
    }

    @NonNull
    public static IconCompat i(@NonNull String r2) {
        androidx.core.util.c.c(r2);
        IconCompat r0 = new IconCompat(4);
        r0.b = r2;
        return r0;
    }

    @NonNull
    public static IconCompat j(@NonNull Context r1, @DrawableRes int r2) {
        androidx.core.util.c.c(r1);
        return k(r1.getResources(), r1.getPackageName(), r2);
    }

    @NonNull
    @RestrictTo
    public static IconCompat k(@Nullable Resources r2, @NonNull String r3, @DrawableRes int r4) {
        androidx.core.util.c.c(r3);
        if (r4 == 0) goto L14;
        IconCompat r0 = new IconCompat(2);
        r0.e = r4;
        if (r2 != null) goto L15;
        r0.b = r3;
    L11:
        r0.j = r3;
        return r0;
    L15:
        r0.b = r2.getResourceName(r4);     // Catch: Resources.NotFoundException -> L8
    L9:
        throw new IllegalArgumentException("Icon resource cannot be found");
    L14:
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    static Resources o(Context r3, String r4) {
        if ("android".equals(r4) == true) goto L5;
        PackageManager r5 = r3.getPackageManager();
        ApplicationInfo r0 = r5.getApplicationInfo(r4, Segment.SIZE);     // Catch: PackageManager.NameNotFoundException -> L12
        if (r0 == null) goto L11;
        return r5.getResourcesForApplication(r0);
    L11:
        return null;
    L12:
        e = move-exception;
        Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", new Object[]{r4}), e);
        return null;
    L5:
        return Resources.getSystem();
    }

    private Drawable t(Context r6) {
        switch(this.a) {
            case 1: goto L30;
            case 2: goto L21;
            case 3: goto L20;
            case 4: goto L15;
            case 5: goto L14;
            case 6: goto L5;
            default: goto L31;
        };
    L5:
        InputStream r0 = r(r6);
        if (r0 == null) goto L31;
        if (Build.VERSION.SDK_INT < 26) goto L12;
        return b.a(null, new BitmapDrawable(r6.getResources(), BitmapFactory.decodeStream(r0)));
    L12:
        return new BitmapDrawable(r6.getResources(), d(BitmapFactory.decodeStream(r0), false));
    L15:
        InputStream r1 = r(r6);
        if (r1 == null) goto L31;
        return new BitmapDrawable(r6.getResources(), BitmapFactory.decodeStream(r1));
    L21:
        String r2 = n();
        if (TextUtils.isEmpty(r2) == false) goto L32;
        r2 = r6.getPackageName();
    L32:
        return androidx.core.content.res.g.e(o(r6, r2), this.e, r6.getTheme());
    L27:
        e = move-exception;
        Log.e("IconCompat", String.format("Unable to load resource 0x%08x from pkg=%s", new Object[]{Integer.valueOf(this.e), this.b}), e);
    L31:
        return null;
    L14:
        return new BitmapDrawable(r6.getResources(), d((Bitmap) this.b, false));
    L20:
        return new BitmapDrawable(r6.getResources(), BitmapFactory.decodeByteArray((byte[]) this.b, this.e, this.f));
    L30:
        return new BitmapDrawable(r6.getResources(), (Bitmap) this.b);
    }

    private static String y(int r0) {
        switch(r0) {
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L9;
            case 5: goto L7;
            case 6: goto L5;
            default: goto L3;
        };
    L3:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L5:
        return "URI_MASKABLE";
    L7:
        return "BITMAP_MASKABLE";
    L9:
        return "URI";
    L11:
        return "DATA";
    L13:
        return "RESOURCE";
    L15:
        return "BITMAP";
    }

    @RestrictTo
    public void a(@NonNull Intent r5, @Nullable Drawable r6, @NonNull Context r7) {
        b(r7);
        int r0 = this.a;
        if (r0 != 1) goto L5;
        Bitmap r8 = (Bitmap) this.b;
        if (r6 == null) goto L30;
        r8 = r8.copy(r8.getConfig(), true);
    L30:
        if (r6 == null) goto L32;
        int r1 = r8.getWidth();
        int r2 = r8.getHeight();
        r6.setBounds(r1 / 2, r2 / 2, r1, r2);
        r6.draw(new Canvas(r8));
    L32:
        r5.putExtra("android.intent.extra.shortcut.ICON", r8);
        return;
    L5:
        if (r0 != 2) goto L7;
        Context r9 = r7.createPackageContext(n(), 0);     // Catch: PackageManager.NameNotFoundException -> L24
        if (r6 != null) goto L15;
        r5.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(r9, this.e));     // Catch: PackageManager.NameNotFoundException -> L24
        return;
    L15:
        Drawable r3 = ContextCompat.getDrawable(r9, this.e);     // Catch: PackageManager.NameNotFoundException -> L24
        if (r3.getIntrinsicWidth() > 0) goto L18;
    L21:
        int r10 = ((ActivityManager) r9.getSystemService("activity")).getLauncherLargeIconSize();     // Catch: PackageManager.NameNotFoundException -> L24
        r8 = Bitmap.createBitmap(r10, r10, Bitmap.Config.ARGB_8888);     // Catch: PackageManager.NameNotFoundException -> L24
    L22:
        r3.setBounds(0, 0, r8.getWidth(), r8.getHeight());     // Catch: PackageManager.NameNotFoundException -> L24
        r3.draw(new Canvas(r8));     // Catch: PackageManager.NameNotFoundException -> L24
        goto L30
    L18:
        if (r3.getIntrinsicHeight() <= 0) goto L21;
        r8 = Bitmap.createBitmap(r3.getIntrinsicWidth(), r3.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);     // Catch: PackageManager.NameNotFoundException -> L24
    L24:
        e = move-exception;
        throw new IllegalArgumentException("Can't find package " + this.b, e);
    L7:
        if (r0 != 5) goto L10;
        r8 = d((Bitmap) this.b, true);
        goto L30
    L10:
        throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
    }

    @RestrictTo
    public void b(@NonNull Context r9) {
        if (this.a != 2) goto L17;
        Object r0 = this.b;
        if (r0 == null) goto L18;
        String r1 = (String) r0;
        if (r1.contains(":") == true) goto L9;
        return;
    L9:
        String r3 = r1.split(":", -1)[1];
        String r6 = r3.split("/", -1)[0];
        String r4 = r3.split("/", -1)[1];
        String r2 = r1.split(":", -1)[0];
        if ("0_resource_name_obfuscated".equals(r4) == false) goto L13;
        Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
        return;
    L13:
        String r5 = n();
        int r10 = o(r9, r5).getIdentifier(r4, r6, r2);
        if (this.e == r10) goto L19;
        Log.i("IconCompat", "Id has changed for " + r5 + " " + r1);
        this.e = r10;
        return;
    L19:
        return;
    L18:
        return;
    }

    @Nullable
    @RestrictTo
    public Bitmap l() {
        int r0 = this.a;
        if (r0 != (-1)) goto L13;
        if (Build.VERSION.SDK_INT < 23) goto L13;
        Object r1 = this.b;
        if ((r1 instanceof Bitmap) == true) goto L9;
        return null;
    L9:
        return (Bitmap) r1;
    L13:
        if (r0 != 1) goto L17;
        return (Bitmap) this.b;
    L17:
        if (r0 != 5) goto L21;
        return d((Bitmap) this.b, true);
    L21:
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    @DrawableRes
    public int m() {
        int r0 = this.a;
        if (r0 != (-1)) goto L9;
        if (Build.VERSION.SDK_INT < 23) goto L9;
        return a.b(this.b);
    L9:
        if (r0 != 2) goto L13;
        return this.e;
    L13:
        throw new IllegalStateException("called getResId() on " + this);
    }

    @NonNull
    public String n() {
        int r0 = this.a;
        if (r0 != (-1)) goto L9;
        if (Build.VERSION.SDK_INT < 23) goto L9;
        return a.c(this.b);
    L9:
        if (r0 != 2) goto L20;
        String r1 = this.j;
        if (r1 == null) goto L18;
        if (TextUtils.isEmpty(r1) == true) goto L18;
        return this.j;
    L18:
        return ((String) this.b).split(":", -1)[0];
    L20:
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int p() {
        int r0 = this.a;
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        if (Build.VERSION.SDK_INT >= 23) goto L7;
        return r0;
    L7:
        return a.d(this.b);
    }

    @NonNull
    public Uri q() {
        int r0 = this.a;
        if (r0 != (-1)) goto L9;
        if (Build.VERSION.SDK_INT < 23) goto L9;
        return a.e(this.b);
    L9:
        if (r0 == 4) goto L16;
        if (r0 == 6) goto L16;
        throw new IllegalStateException("called getUri() on " + this);
    L16:
        return Uri.parse((String) this.b);
    }

    @Nullable
    @RestrictTo
    public InputStream r(@NonNull Context r5) {
        Uri r0 = q();
        String r1 = r0.getScheme();
        if (RemoteMessageConst.Notification.CONTENT.equals(r1) == false) goto L5;
    L17:
        return r5.getContentResolver().openInputStream(r0);
    L13:
        e = e;
        StringBuilder r2 = new StringBuilder();
        String r3 = "Unable to load image from URI: ";
    L15:
        r2.append(r3);
        r2.append(r0);
        Log.w("IconCompat", r2.toString(), e);
        return null;
    L5:
        if ("file".equals(r1) == true) goto L17;
        return new FileInputStream(new File((String) this.b));
    L9:
        e = e;
        r2 = new StringBuilder();
        r3 = "Unable to load image from path: ";
        goto L15
    }

    @Nullable
    public Drawable s(@NonNull Context r3) {
        b(r3);
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        Drawable r4 = t(r3);
        if (r4 != null) goto L9;
    L13:
        return r4;
    L9:
        if (this.g == null) goto L11;
    L12:
        r4.mutate();
        androidx.core.graphics.drawable.a.o(r4, this.g);
        androidx.core.graphics.drawable.a.p(r4, this.h);
        goto L13
    L11:
        if (this.h == k) goto L13;
    L5:
        return a.f(x(r3), r3);
    }

    @NonNull
    public String toString() {
        if (this.a == (-1)) goto L5;
        StringBuilder r0 = new StringBuilder("Icon(typ=");
        r0.append(y(this.a));
        switch(this.a) {
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L14;
            case 6: goto L9;
            default: goto L17;
        };
    L9:
        r0.append(" uri=");
        r0.append(this.b);
        goto L17
    L10:
        r0.append(" len=");
        r0.append(this.e);
        if (this.f == 0) goto L17;
        r0.append(" off=");
        int r1 = this.f;
    L15:
        r0.append(r1);
        goto L17
    L13:
        r0.append(" pkg=");
        r0.append(this.j);
        r0.append(" id=");
        r0.append(String.format("0x%08x", new Object[]{Integer.valueOf(m())}));
        goto L17
    L14:
        r0.append(" size=");
        r0.append(((Bitmap) this.b).getWidth());
        r0.append("x");
        r1 = ((Bitmap) this.b).getHeight();
    L17:
        if (this.g == null) goto L20;
        r0.append(" tint=");
        r0.append(this.g);
    L20:
        if (this.h == k) goto L22;
        r0.append(" mode=");
        r0.append(this.h);
    L22:
        r0.append(")");
        return r0.toString();
    L5:
        return String.valueOf(this.b);
    }

    public void u() {
        this.h = PorterDuff.Mode.valueOf(this.i);
        switch(this.a) {
            case -1: goto L15;
            case 0: goto L26;
            case 1: goto L11;
            case 2: goto L6;
            case 3: goto L5;
            case 4: goto L6;
            case 5: goto L11;
            case 6: goto L6;
            default: goto L26;
        };
    L5:
        this.b = this.c;
        return;
    L6:
        String r0 = new String(this.c, Charset.forName("UTF-16"));
        this.b = r0;
        if (this.a == 2) goto L9;
        return;
    L9:
        if (this.j != null) goto L22;
        this.j = r0.split(":", -1)[0];
        return;
    L22:
        return;
    L11:
        Parcelable r1 = this.d;
        if (r1 != null) goto L17;
        byte[] r2 = this.c;
        this.b = r2;
        this.a = 3;
        this.e = 0;
        this.f = r2.length;
        return;
    L17:
        this.b = r1;
        return;
    L15:
        r1 = this.d;
        if (r1 != null) goto L17;
        throw new IllegalArgumentException("Invalid icon");
    }

    public void v(boolean r4) {
        this.i = this.h.name();
        switch(this.a) {
            case -1: goto L10;
            case 0: goto L19;
            case 1: goto L8;
            case 2: goto L7;
            case 3: goto L6;
            case 4: goto L5;
            case 5: goto L8;
            case 6: goto L5;
            default: goto L19;
        };
    L5:
        this.c = this.b.toString().getBytes(Charset.forName("UTF-16"));
        return;
    L6:
        this.c = (byte[]) this.b;
        return;
    L7:
        this.c = ((String) this.b).getBytes(Charset.forName("UTF-16"));
        return;
    L8:
        if (r4 == false) goto L11;
        Bitmap r5 = (Bitmap) this.b;
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        r5.compress(Bitmap.CompressFormat.PNG, 90, r0);
        this.c = r0.toByteArray();
        return;
    L11:
        this.d = (Parcelable) this.b;
        return;
    L10:
        if (r4 == false) goto L11;
        throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
    }

    @NonNull
    @RequiresApi
    @Deprecated
    public Icon w() {
        return x(null);
    }

    @NonNull
    @RequiresApi
    public Icon x(@Nullable Context r3) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return a.g(this, r3);
    L7:
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }
}
