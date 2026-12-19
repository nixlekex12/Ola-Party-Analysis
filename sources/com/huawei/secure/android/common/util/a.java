package com.huawei.secure.android.common.util;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private String a;
    private Character b;
    private Character c;
    private int d;
    private int e;

    public a(String r2) {
        this.d = 0;
        this.e = 0;
        this.a = r2;
    }

    public static boolean b(Character r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        char r3 = r2.charValue();
        if (r3 < '0') goto L10;
        if (r3 > '9') goto L10;
    L17:
        return true;
    L10:
        if (r3 < 'a') goto L14;
        if (r3 <= 'f') goto L17;
    L14:
        if (r3 >= 'A') goto L16;
        return false;
    L16:
        if (r3 <= 'F') goto L17;
        return false;
    }

    public static boolean c(Character r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        char r3 = r2.charValue();
        if (r3 >= '0') goto L8;
        return false;
    L8:
        if (r3 > '7') goto L12;
        return true;
    L12:
        return false;
    }

    public void a(Character r1) {
        this.b = r1;
    }

    public boolean a() {
        if (this.b == null) goto L5;
        return true;
    L5:
        String r0 = this.a;
        if (r0 != null) goto L9;
        return false;
    L9:
        if (r0.length() != 0) goto L12;
        return false;
    L12:
        if (this.d < this.a.length()) goto L14;
        return false;
    L14:
        return true;
    }

    public boolean a(char r5) {
        Character r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        String r1 = this.a;
        if (r1 != null) goto L11;
        return false;
    L11:
        if (r1.length() != 0) goto L14;
        return false;
    L14:
        if (this.d < this.a.length()) goto L17;
        return false;
    L17:
        if (this.a.charAt(this.d) == r5) goto L21;
        return false;
    L21:
        return true;
    L5:
        if (r0.charValue() != r5) goto L7;
        return true;
    }

    public int b() {
        return this.d;
    }

    public void c() {
        this.c = this.b;
        this.e = this.d;
    }

    public Character d() {
        Character r0 = this.b;
        if (r0 == null) goto L6;
        this.b = null;
        return r0;
    L6:
        String r1 = this.a;
        if (r1 != null) goto L10;
        return null;
    L10:
        if (r1.length() != 0) goto L13;
        return null;
    L13:
        if (this.d < this.a.length()) goto L15;
        return null;
    L15:
        String r2 = this.a;
        int r3 = this.d;
        this.d = r3 + 1;
        return Character.valueOf(r2.charAt(r3));
    }

    public Character e() {
        Character r0 = d();
        if (r0 != null) goto L6;
        return null;
    L6:
        if (b(r0) == false) goto L8;
        return r0;
    L8:
        return null;
    }

    public Character f() {
        Character r0 = d();
        if (r0 != null) goto L6;
        return null;
    L6:
        if (c(r0) == false) goto L8;
        return r0;
    L8:
        return null;
    }

    public Character g() {
        Character r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = this.a;
        if (r1 != null) goto L9;
        return null;
    L9:
        if (r1.length() != 0) goto L12;
        return null;
    L12:
        if (this.d < this.a.length()) goto L15;
        return null;
    L15:
        return Character.valueOf(this.a.charAt(this.d));
    }

    protected String h() {
        String r0 = this.a.substring(this.d);
        if (this.b != null) goto L5;
        return r0;
    L5:
        return this.b + r0;
    }

    public void i() {
        this.b = this.c;
        this.d = this.e;
    }
}
