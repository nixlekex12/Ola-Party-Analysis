package com.yy.base.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.widget.TextView;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
public class FontUtils {
    private static Hashtable<FontType, Typeface> a;

    public static final enum FontType extends Enum<FontType> {
        private static final /* synthetic */ FontType[] $VALUES = null;
        public static final FontType CaptainAmerica = null;
        public static final FontType DINMittelschriftAlternate = null;
        public static final FontType HagoNumber = null;
        public static final FontType HagoTitle = null;
        public static final FontType ROBOTO_BOLD = null;
        public static final FontType ROBOTO_MEDIUM = null;
        public static final FontType ROBOTO_REGULAR = null;
        public static final FontType RefrigeratorDeluxeHeavy = null;
        public static final FontType WenYueXinQingNianTi = null;

        static {
            FontType r0 = new FontType("DINMittelschriftAlternate", 0);
            DINMittelschriftAlternate = r0;
            FontType r1 = new FontType("RefrigeratorDeluxeHeavy", 1);
            RefrigeratorDeluxeHeavy = r1;
            FontType r3 = new FontType("WenYueXinQingNianTi", 2);
            WenYueXinQingNianTi = r3;
            FontType r5 = new FontType("CaptainAmerica", 3);
            CaptainAmerica = r5;
            FontType r7 = new FontType("HagoNumber", 4);
            HagoNumber = r7;
            FontType r9 = new FontType("HagoTitle", 5);
            HagoTitle = r9;
            FontType r11 = new FontType("ROBOTO_REGULAR", 6);
            ROBOTO_REGULAR = r11;
            FontType r13 = new FontType("ROBOTO_MEDIUM", 7);
            ROBOTO_MEDIUM = r13;
            FontType r15 = new FontType("ROBOTO_BOLD", 8);
            ROBOTO_BOLD = r15;
            $VALUES = new FontType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        }

        private FontType(String r1, int r2) {
            super(r1, r2);
        }

        public static FontType valueOf(String r1) {
            return (FontType) Enum.valueOf(FontType.class, r1);
        }

        public static FontType[] values() {
            return (FontType[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FontType.values().length];
            a = r0;
            r0[FontType.DINMittelschriftAlternate.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L24:
            a[FontType.RefrigeratorDeluxeHeavy.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L28:
            a[FontType.WenYueXinQingNianTi.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L38:
            a[FontType.CaptainAmerica.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L26:
            a[FontType.HagoNumber.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L30:
            a[FontType.HagoTitle.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L32:
            a[FontType.ROBOTO_REGULAR.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L34:
            a[FontType.ROBOTO_MEDIUM.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L22:
            a[FontType.ROBOTO_BOLD.ordinal()] = 9;     // Catch: NoSuchFieldError -> L21
            return;
        }
    }

    static {
        a = new Hashtable();
    }

    public static Typeface a(Context r6, FontType r7) {
        Typeface r1 = a.get(r7);
        if (r1 == null) goto L41;
        return r1;
    L41:
        boolean r3 = c();     // Catch: Throwable -> L37
        switch(a.a[r7.ordinal()]) {
            case 1: goto L28;
            case 2: goto L25;
            case 3: goto L22;
            case 4: goto L19;
            case 5: goto L16;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            default: goto L31;
        };     // Catch: Throwable -> L37
    L8:
        r1 = Typeface.create("sans-serif", 1);     // Catch: Throwable -> L37
        goto L31
    L9:
        r1 = Typeface.create("sans-serif-medium", 0);     // Catch: Throwable -> L37
        goto L31
    L10:
        r1 = Typeface.SANS_SERIF;     // Catch: Throwable -> L37
        goto L31
    L11:
        if (r3 == false) goto L14;
    L12:
        Typeface r8 = Typeface.DEFAULT_BOLD;     // Catch: Throwable -> L37
    L13:
        r1 = r8;
        goto L31
    L14:
        AssetManager r9 = r6.getAssets();     // Catch: Throwable -> L37
        String r2 = "fonts/HagoTitle.ttf";
    L15:
        r8 = Typeface.createFromAsset(r9, r2);     // Catch: Throwable -> L37
        goto L13
    L16:
        if (r3 == true) goto L12;
        r9 = r6.getAssets();     // Catch: Throwable -> L37
        r2 = "fonts/HagoNumber.ttf";
        goto L15
    L19:
        if (r3 == false) goto L21;
    L20:
        r8 = Typeface.DEFAULT;     // Catch: Throwable -> L37
        goto L13
    L21:
        r9 = r6.getAssets();     // Catch: Throwable -> L37
        r2 = "fonts/CAPTAIN_AMERICA.ttf";
        goto L15
    L22:
        if (r3 == true) goto L20;
        r9 = r6.getAssets();     // Catch: Throwable -> L37
        r2 = "fonts/WenYue-XinQingNianTi-NC-W8_2.ttf";
        goto L15
    L25:
        if (r3 == true) goto L20;
        r9 = r6.getAssets();     // Catch: Throwable -> L37
        r2 = "fonts/Refrigerator_Deluxe_Heavy.ttf";
        goto L15
    L28:
        if (r3 == true) goto L20;
        r9 = r6.getAssets();     // Catch: Throwable -> L37
        r2 = "fonts/DINMittelschrift-Alternate.ttf";
    L31:
        if (r1 == null) goto L33;
        a.put(r7, r1);     // Catch: Throwable -> L37
    L34:
        if (r1 != null) goto L43;
        return Typeface.DEFAULT;
    L43:
        return r1;
    L33:
        com.yy.base.a.l("FontUtils", "[getTypeFace] can not get font from asset,fonttype=" + r7, new Object[0]);     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        com.yy.base.a.c("FontUtils", "[getTypeFace] exception=" + th + ",fonttype=" + r7, new Object[0]);
        return null;
    }

    public static Typeface b(FontType r1) {
        return a(com.yy.base.b.a(), r1);
    }

    private static boolean c() {
        if (e0.d() == false) goto L5;
    L8:
        return true;
    L5:
        if (e0.k() == true) goto L8;
        return false;
    }

    public static void d(TextView r0, Typeface r1) {
        r0.setTypeface(r1);
    }
}
