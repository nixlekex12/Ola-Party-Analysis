package com.yy.socialplatformbase;

import com.yy.socialplatformbase.data.f;

/* JADX INFO: loaded from: classes10.dex */
public class d extends f {
    public String d;
    public String e;
    public String f;

    public d(String r1, String r2, String r3, String r4, String r5, String r6) {
        super(r1, r2, r3);
        this.f = r6;
        this.d = r4;
        this.e = r5;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.f;
    }

    public String f() {
        return this.d;
    }

    @Override // com.yy.socialplatformbase.data.f
    public String toString() {
        return "UserDetainInfo{mGender='" + this.d + "', mBirthday='" + this.e + "', mEmail='" + this.f + "'} " + super.toString();
    }
}
