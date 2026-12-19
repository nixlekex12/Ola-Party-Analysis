package org.chromium.base;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.base.annotations.UsedByReflection;

/* JADX INFO: loaded from: classes10.dex */
public class PiiElider {
    private static final Pattern a = null;
    private static final Pattern b = null;
    private static final Pattern c = null;
    private static final Pattern d = null;
    private static final Pattern e = null;
    private static final Pattern f = null;
    private static final String[] g = null;
    private static final String[] h = null;

    static {
        Pattern r0 = Pattern.compile("((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9]))");
        a = r0;
        Pattern r1 = Pattern.compile("(([a-zA-Z0-9 -\ud7ff豈-﷏ﷰ-\uffef]([a-zA-Z0-9 -\ud7ff豈-﷏ﷰ-\uffef\\-]{0,61}[a-zA-Z0-9 -\ud7ff豈-﷏ﷰ-\uffef]){0,1}\\.)+[a-zA-Z -\ud7ff豈-﷏ﷰ-\uffef]{2,63}|" + r0 + ")");
        b = r1;
        c = Pattern.compile("\\sat\\sorg\\.chromium\\.[^ ]+.");
        d = Pattern.compile("(?:\\b|^)((?:(http|https|Http|Https|rtsp|Rtsp):\\/\\/(?:(?:[a-zA-Z0-9\\$\\-\\_\\.\\+\\!\\*\\'\\(\\)\\,\\;\\?\\&\\=]|(?:\\%[a-fA-F0-9]{2})){1,64}(?:\\:(?:[a-zA-Z0-9\\$\\-\\_\\.\\+\\!\\*\\'\\(\\)\\,\\;\\?\\&\\=]|(?:\\%[a-fA-F0-9]{2})){1,25})?\\@)?)?(?:" + r1 + ")(?:\\:\\d{1,5})?)(\\/(?:(?:[a-zA-Z0-9 -\ud7ff豈-﷏ﷰ-\uffef\\;\\/\\?\\:\\@\\&\\=\\#\\~\\-\\.\\+\\!\\*\\'\\(\\)\\,\\_])|(?:\\%[a-fA-F0-9]{2}))*)?(?:\\b|$)");
        e = Pattern.compile("([0-9a-fA-F]{2}[-:]+){5}[0-9a-fA-F]{2}");
        f = Pattern.compile("\\[\\w*:CONSOLE.*\\].*");
        g = new String[]{"org.chromium.", "com.google."};
        h = new String[]{"android.accessibilityservice", "android.accounts", "android.animation", "android.annotation", "android.app", "android.appwidget", "android.bluetooth", "android.content", "android.database", "android.databinding", "android.drm", "android.gesture", "android.graphics", "android.hardware", "android.inputmethodservice", "android.location", "android.media", "android.mtp", "android.net", "android.nfc", "android.opengl", "android.os", "android.preference", "android.print", "android.printservice", "android.provider", "android.renderscript", "android.sax", "android.security", "android.service", "android.speech", "android.support", "android.system", "android.telecom", "android.telephony", "android.test", "android.text", "android.transition", "android.util", "android.view", "android.webkit", "android.widget", "com.android.", "dalvik.", "java.", "javax.", "org.apache.", "org.json.", "org.w3c.dom.", "org.xml.", "org.xmlpull."};
    }

    public PiiElider() {
    }

    public static String a(String r5) {
        if (c.matcher(r5).find() == false) goto L5;
        return r5;
    L5:
        StringBuilder r0 = new StringBuilder(r5);
        Matcher r6 = d.matcher(r0);
        int r1 = 0;
    L7:
        if (r6.find(r1) == false) goto L17;
        int r2 = r6.start();
        int r3 = r6.end();
        String r4 = r0.substring(r2, r3);
        if (c(r4) == true) goto L15;
        if (e(r4) == true) goto L15;
        if (d(r4) == true) goto L15;
        r0.replace(r2, r3, "HTTP://WEBADDRESS.ELIDED");
        r1 = r2 + 24;
        r6 = d.matcher(r0);
    L15:
        r1 = r3;
        goto L7
    L17:
        return r0.toString();
    }

    private static boolean b(String r2) {
        Class.forName(r2, false, c.d().getClassLoader());     // Catch: Throwable -> L6
        return true;
    L6:
        return false;
    }

    private static boolean c(String r5) {
        String[] r0 = g;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r5.startsWith(r0[r3]) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private static boolean d(String r3) {
        if (b(r3) == false) goto L6;
        return true;
    L6:
        int r0 = r3.lastIndexOf(".");
        if (r0 != (-1)) goto L10;
        return false;
    L10:
        return b(r3.substring(0, r0));
    }

    private static boolean e(String r5) {
        String[] r0 = h;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r5.startsWith(r0[r3]) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @UsedByReflection
    public static String sanitizeStacktrace(String r3) {
        String[] r4 = r3.split("\\n");
        r4[0] = a(r4[0]);
        int r0 = 1;
    L4:
        if (r0 >= r4.length) goto L10;
        if (r4[r0].startsWith("Caused by:") == false) goto L8;
        r4[r0] = a(r4[r0]);
    L8:
        r0 = r0 + 1;
        goto L4
    L10:
        return TextUtils.join("\n", r4);
    }
}
