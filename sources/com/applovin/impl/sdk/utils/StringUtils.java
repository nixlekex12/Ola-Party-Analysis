package com.applovin.impl.sdk.utils;

import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class StringUtils {
    private static final char[] a = null;

    class a implements Comparator {
        a() {
        }

        public int a(String r1, String r2) {
            return r1.compareToIgnoreCase(r2);
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object r1, Object r2) {
            return a((String) r1, (String) r2);
        }
    }

    static {
        a = "0123456789abcdef".toCharArray();
    }

    public StringUtils() {
    }

    private static String a(String r3, Integer r4) {
        if (TextUtils.isEmpty(r3) == false) goto L14;
        return "";
    L14:
        MessageDigest r0 = MessageDigest.getInstance("SHA-1");     // Catch: Throwable -> L11
        r0.update(r3.getBytes("UTF-8"));     // Catch: Throwable -> L11
        String r1 = toHexString(r0.digest());     // Catch: Throwable -> L11
        if (r4.intValue() <= 0) goto L10;
        return r1.substring(0, Math.min(r4.intValue(), r1.length()));
    L10:
        return r1;
    L11:
        th = move-exception;
        throw new RuntimeException("SHA-1 for \"" + r3 + "\" failed.", th);
    }

    public static void addLinks(Spannable r4, Pattern r5, ClickableSpan r6, boolean r7) {
        Matcher r8 = r5.matcher(r4);
    L4:
        if (r8.find() == false) goto L8;
        int r0 = r8.start();
        int r1 = r8.end();
        r4.setSpan(r6, r0, r1, 33);
        if (r7 == false) goto L4;
        r4.setSpan(new StyleSpan(1), r0, r1, 256);
        goto L4
    }

    public static String appendQueryParameter(String r1, String r2, String r3) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return r1;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L10;
        Uri.Builder r4 = Uri.parse(r1).buildUpon();
        r4.appendQueryParameter(r2, r3);
        return r4.build().toString();
    L10:
        return r1;
    }

    public static String appendQueryParameters(String r1, Map<String, String> r2, boolean r3) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return r1;
    L5:
        if (r2 != null) goto L7;
        return r1;
    L7:
        if (r2.isEmpty() == true) goto L19;
        if (r3 == false) goto L11;
        TreeMap r4 = new TreeMap(new a());
        r4.putAll(r2);
        r2 = r4;
    L11:
        Uri.Builder r5 = Uri.parse(r1).buildUpon();
        Iterator<Map.Entry<String, String>> r6 = r2.entrySet().iterator();
    L13:
        if (r6.hasNext() == false) goto L16;
        Map.Entry<String, String> r7 = r6.next();
        r5.appendQueryParameter(r7.getKey(), r7.getValue());
        goto L13
    L16:
        return r5.build().toString();
    L19:
        return r1;
    }

    public static boolean containsAtLeastOneSubstring(String r1, List<String> r2) {
        Iterator<String> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r1.contains(r3.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public static boolean containsIgnoreCase(String r1, String r2) {
        if (isValidString(r1) == true) goto L5;
    L9:
        return false;
    L5:
        if (isValidString(r2) == false) goto L9;
        if (r1.toLowerCase().contains(r2.toLowerCase()) == false) goto L9;
        return true;
    }

    public static SpannedString createListItemDetailSpannedString(String r1, int r2) {
        return createSpannedString(r1, r2, 16);
    }

    public static SpannedString createListItemDetailSubSpannedString(String r2, int r3) {
        return createSpannedString(r2, r3, 12, 1);
    }

    public static SpannedString createSpannedString(String r1, int r2, int r3) {
        return createSpannedString(r1, r2, r3, 0);
    }

    public static SpannedString createSpannedString(String r3, int r4, int r5, int r6) {
        SpannableString r0 = new SpannableString(r3);
        r0.setSpan(new ForegroundColorSpan(r4), 0, r0.length(), 33);
        r0.setSpan(new AbsoluteSizeSpan(r5, true), 0, r0.length(), 33);
        r0.setSpan(new StyleSpan(r6), 0, r0.length(), 33);
        return new SpannedString(r0);
    }

    public static String emptyIfNull(String r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0;
    }

    public static String encodeUriString(String r1) {
        if (isValidString(r1) == true) goto L7;
        return "";
    L7:
        return Uri.encode(r1);
    }

    public static Boolean endsWith(String r1, List<String> r2) {
        Iterator<String> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        if (r1.endsWith(r3.next()) == false) goto L4;
        return Boolean.TRUE;
    L10:
        return Boolean.FALSE;
    }

    public static String getHost(String r0) {
        return Uri.parse(r0).getHost();
    }

    public static String getHostAndPath(String r2) {
        Uri r3 = Uri.parse(r2);
        return r3.getHost() + r3.getPath();
    }

    public static List<String> getRegexMatches(Matcher r3, int r4) {
        r3.reset();
        ArrayList r0 = new ArrayList();
    L4:
        if (r3.find() == false) goto L8;
        String r1 = r3.group(r4);
        if (isValidString(r1) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    public static boolean isAlphaNumeric(String r1) {
        if (isValidString(r1) == true) goto L5;
        return false;
    L5:
        return r1.matches("^[a-zA-Z0-9]*$");
    }

    public static boolean isNumeric(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return false;
    L5:
        char r0 = r5.charAt(0);
        if (r0 != '-') goto L8;
    L11:
        int r1 = 1;
    L12:
        int r2 = r5.length();
        if (r1 != 1) goto L16;
        if (r2 != 1) goto L16;
        return false;
    L16:
        if (r1 >= r2) goto L21;
        if (Character.isDigit(r5.charAt(r1)) == false) goto L19;
        r1 = r1 + 1;
        goto L16
    L19:
        return false;
    L21:
        return true;
    L8:
        if (r0 == '+') goto L11;
        r1 = 0;
        goto L12
    }

    public static boolean isValidString(String r0) {
        return !TextUtils.isEmpty(r0);
    }

    public static String join(CharSequence r2, List<?> r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        if (r3.isEmpty() == true) goto L15;
        StringBuilder r0 = new StringBuilder();
        Iterator<?> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        r0.append(r4.next());
        r0.append(r2);
        goto L8
    L10:
        r0.delete((r0.length() - 1) - r2.length(), r0.length());
        return r0.toString();
    L15:
        return "";
    }

    public static Matcher match(String r0, String r1) {
        return Pattern.compile(r1).matcher(r0);
    }

    public static int parseInt(String r1) {
        return parseInt(r1, 0);
    }

    public static int parseInt(String r1, int r2) {
        if (isNumeric(r1) == true) goto L5;
        return r2;
    L5:
        return Integer.parseInt(r1);
    }

    public static long parseLong(String r1, long r2) {
        if (isNumeric(r1) == true) goto L5;
        return r2;
    L5:
        return Long.parseLong(r1);
    }

    public static String prefixToIndex(int r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return r2;
    L6:
        if (r1 <= r2.length()) goto L9;
        r1 = r2.length();
    L9:
        return r2.substring(0, r1);
    }

    public static String replace(String r2, String r3, String r4) {
        if (r4 == null) goto L18;
        if (r2 != null) goto L5;
        return r2;
    L5:
        if (r2.length() < 1) goto L22;
        if (r3 != null) goto L9;
        return r2;
    L9:
        if (r3.length() < 1) goto L23;
        StringBuilder r0 = new StringBuilder(r2);
        int r5 = r0.indexOf(r3);
    L13:
        if (r5 == (-1)) goto L16;
        r0.replace(r5, r3.length() + r5, r4);
        r5 = r0.indexOf(r3, r5 + r4.length());
        goto L13
    L16:
        return r0.toString();
    L23:
        return r2;
    L22:
        return r2;
    L18:
        throw new IllegalArgumentException("No replacement target specified");
    }

    public static String replace(String r2, Map<String, String> r3) {
        if (r2 == null) goto L9;
        if (r3 == null) goto L9;
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        Map.Entry<String, String> r0 = r4.next();
        r2 = r2.replace(r0.getKey(), r0.getValue());
    L9:
        return r2;
    }

    public static boolean startsWithAtLeastOnePrefix(String r1, List<String> r2) {
        Iterator<String> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r1.startsWith(r3.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public static String toDigitsOnlyVersionString(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        return "";
    L6:
        String[] r7 = r6.split("\\.");
        ArrayList r0 = new ArrayList(r7.length);
        int r1 = r7.length;
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L16;
        String r4 = r7[r3];
        if (isValidString(r4) == false) goto L14;
        String[] r5 = r4.split("[^0-9]+");
        if (r5.length <= 0) goto L14;
        r0.add(r5[0]);
    L14:
        r3 = r3 + 1;
        goto L7
    L16:
        return TextUtils.join(".", r0);
    }

    public static String toFullSHA1Hash(String r1) {
        return a(r1, -1);
    }

    public static String toHexString(byte[] r6) {
        if (r6 == null) goto L10;
        char[] r0 = new char[r6.length * 2];
        int r1 = 0;
    L5:
        if (r1 >= r6.length) goto L8;
        int r2 = r1 * 2;
        char[] r3 = a;
        byte r4 = r6[r1];
        r0[r2] = r3[(r4 & 240) >>> 4];
        r0[r2 + 1] = r3[r4 & 15];
        r1 = r1 + 1;
        goto L5
    L8:
        return new String(r0);
    L10:
        throw new IllegalArgumentException("No data specified");
    }

    public static String toHumanReadableString(String r8) {
        if (isValidString(r8) == true) goto L6;
        return "";
    L6:
        StringBuilder r0 = new StringBuilder(r8.length());
        String[] r9 = r8.split("_");
        int r1 = r9.length;
        int r3 = 0;
    L8:
        if (r3 >= r1) goto L19;
        String r5 = r9[r3];
        if (isValidString(r5) == false) goto L17;
        if (r5.equals("id") == false) goto L15;
        String r4 = r5.toUpperCase(Locale.ENGLISH);
    L16:
        r0.append(r4);
        r0.append(" ");
        goto L17
    L15:
        String r6 = r5.substring(0, 1);
        Locale r7 = Locale.ENGLISH;
        r0.append(r6.toUpperCase(r7));
        r4 = r5.substring(1).toLowerCase(r7);
    L17:
        r3 = r3 + 1;
        goto L8
    L19:
        return r0.deleteCharAt(r0.length() - 1).toString();
    }

    public static String toShortSHA1Hash(String r1) {
        return a(r1, 16);
    }
}
