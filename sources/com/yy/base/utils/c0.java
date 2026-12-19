package com.yy.base.utils;

import android.content.SharedPreferences;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class c0 extends e1 {
    private boolean w;
    private boolean x;
    private String y;
    private int z;

    public static final class a implements SharedPreferences.Editor {
        private SharedPreferences.Editor a;
        private String b;
        private int c;

        public a(SharedPreferences.Editor r1, String r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.a.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.a.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            if (Looper.myLooper() != Looper.getMainLooper()) goto L7;
            this.a.apply();
            return true;
        L7:
            return this.a.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String r2, boolean r3) {
            this.a.putBoolean(r2, r3);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String r2, float r3) {
            this.a.putFloat(r2, r3);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String r2, int r3) {
            this.a.putInt(r2, r3);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String r2, long r3) {
            this.a.putLong(r2, r3);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String r2, @Nullable String r3) {
            this.a.putString(r2, r3);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String r2, @Nullable Set<String> r3) {
            this.a.putStringSet(r2, r3);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String r2) {
            this.a.remove(r2);
            return this;
        }
    }

    public c0(File r3, int r4) {
        super(r3, r4);
        String r0 = "";
        if (r3 == null) goto L5;
        String r5 = r3.getName();
    L6:
        if (r5 == null) goto L10;
        r0 = r5;
    L10:
        if (r0.startsWith("Crash") == false) goto L12;
    L25:
        this.w = true;
    L26:
        this.y = r0;
        this.z = r4;
        return;
    L12:
        if (r0.startsWith("ANRDB") == true) goto L25;
        if (r0.equals("locale_language_config") == true) goto L25;
        if (r0.startsWith("ExperimentationConfiguration") == false) goto L21;
    L19:
        this.x = true;
        goto L26
    L21:
        if (r0.contains("com.facebook") == true) goto L19;
        if (r0.contains("reportConfig") == false) goto L26;
    L5:
        r5 = "";
        goto L6
    }

    @Override // com.yy.base.utils.e1, android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        SharedPreferences.Editor r0 = super.edit();
        if (r0 != null) goto L6;
        return r0;
    L6:
        if (this.w == false) goto L9;
        return r0;
    L9:
        if (this.x == true) goto L11;
        return r0;
    L11:
        return new a(r0, this.y, this.z);
    }
}
