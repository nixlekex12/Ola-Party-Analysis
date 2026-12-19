package org.apache.commons.io;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public final class IOCase implements Serializable {
    public static final IOCase INSENSITIVE = null;
    public static final IOCase SENSITIVE = null;
    public static final IOCase SYSTEM = null;
    private static final long serialVersionUID = -6343169151696340687L;
    private final String name;
    private final transient boolean sensitive;

    static {
        SENSITIVE = new IOCase("Sensitive", true);
        INSENSITIVE = new IOCase("Insensitive", false);
        SYSTEM = new IOCase("System", !a.a());
    }

    private IOCase(String r1, boolean r2) {
        this.name = r1;
        this.sensitive = r2;
    }

    public static IOCase forName(String r3) {
        IOCase r0 = SENSITIVE;
        if (r0.name.equals(r3) == false) goto L5;
        return r0;
    L5:
        IOCase r1 = INSENSITIVE;
        if (r1.name.equals(r3) == false) goto L8;
        return r1;
    L8:
        IOCase r2 = SYSTEM;
        if (r2.name.equals(r3) == false) goto L11;
        return r2;
    L11:
        StringBuffer r4 = new StringBuffer();
        r4.append("Invalid IOCase name: ");
        r4.append(r3);
        throw new IllegalArgumentException(r4.toString());
    }

    private Object readResolve() {
        return forName(this.name);
    }

    public boolean checkEndsWith(String r7, String r8) {
        int r5 = r8.length();
        return r7.regionMatches(!this.sensitive, r7.length() - r5, r8, 0, r5);
    }

    public boolean checkEquals(String r2, String r3) {
        if (r2 == null) goto L10;
        if (r3 == null) goto L10;
        if (this.sensitive == false) goto L8;
        return r2.equals(r3);
    L8:
        return r2.equalsIgnoreCase(r3);
    L10:
        throw new NullPointerException("The strings must not be null");
    }

    public boolean checkRegionMatches(String r8, int r9, String r10) {
        return r8.regionMatches(!this.sensitive, r9, r10, 0, r10.length());
    }

    public boolean checkStartsWith(String r8, String r9) {
        return r8.regionMatches(!this.sensitive, 0, r9, 0, r9.length());
    }

    String convertCase(String r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        if (this.sensitive == false) goto L9;
        return r2;
    L9:
        return r2.toLowerCase();
    }

    public String getName() {
        return this.name;
    }

    public boolean isCaseSensitive() {
        return this.sensitive;
    }

    public String toString() {
        return this.name;
    }
}
