package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class CharSet implements Serializable {
    public static final CharSet ASCII_ALPHA = null;
    public static final CharSet ASCII_ALPHA_LOWER = null;
    public static final CharSet ASCII_ALPHA_UPPER = null;
    public static final CharSet ASCII_NUMERIC = null;
    protected static final Map<String, CharSet> COMMON = null;
    public static final CharSet EMPTY = null;
    private static final long serialVersionUID = 5947847346149275958L;
    private final Set<CharRange> set;

    static {
        CharSet r0 = new CharSet(new String[]{null});
        EMPTY = r0;
        CharSet r2 = new CharSet(new String[]{"a-zA-Z"});
        ASCII_ALPHA = r2;
        CharSet r4 = new CharSet(new String[]{"a-z"});
        ASCII_ALPHA_LOWER = r4;
        CharSet r6 = new CharSet(new String[]{"A-Z"});
        ASCII_ALPHA_UPPER = r6;
        CharSet r8 = new CharSet(new String[]{"0-9"});
        ASCII_NUMERIC = r8;
        Map<String, CharSet> r10 = Collections.synchronizedMap(new HashMap());
        COMMON = r10;
        r10.put(null, r0);
        r10.put("", r0);
        r10.put("a-zA-Z", r2);
        r10.put("A-Za-z", r2);
        r10.put("a-z", r4);
        r10.put("A-Z", r6);
        r10.put("0-9", r8);
    }

    protected CharSet(String... r4) {
        this.set = Collections.synchronizedSet(new HashSet());
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        add(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public static CharSet getInstance(String... r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        if (r2.length != 1) goto L11;
        CharSet r0 = COMMON.get(r2[0]);
        if (r0 == null) goto L11;
        return r0;
    L11:
        return new CharSet(r2);
    }

    protected void add(String r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        int r0 = r7.length();
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L24;
        int r2 = r0 - r1;
        if (r2 < 4) goto L14;
        if (r7.charAt(r1) != '^') goto L14;
        if (r7.charAt(r1 + 2) != '-') goto L14;
        this.set.add(CharRange.isNotIn(r7.charAt(r1 + 1), r7.charAt(r1 + 3)));
        r1 = r1 + 4;
    L14:
        if (r2 < 3) goto L19;
        if (r7.charAt(r1 + 1) != '-') goto L19;
        this.set.add(CharRange.isIn(r7.charAt(r1), r7.charAt(r1 + 2)));
        r1 = r1 + 3;
    L19:
        if (r2 < 2) goto L23;
        if (r7.charAt(r1) != '^') goto L23;
        this.set.add(CharRange.isNot(r7.charAt(r1 + 1)));
        r1 = r1 + 2;
    L23:
        this.set.add(CharRange.is(r7.charAt(r1)));
        r1 = r1 + 1;
        goto L5
    }

    public boolean contains(char r3) {
        Iterator<CharRange> r0 = this.set.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().contains(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof CharSet) == true) goto L10;
        return false;
    L10:
        return this.set.equals(((CharSet) r2).set);
    }

    CharRange[] getCharRanges() {
        Set<CharRange> r0 = this.set;
        return (CharRange[]) r0.toArray(new CharRange[r0.size()]);
    }

    public int hashCode() {
        return this.set.hashCode() + 89;
    }

    public String toString() {
        return this.set.toString();
    }
}
