package com.yy.base.utils;

import android.content.SharedPreferences;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class i1 implements SharedPreferences, w {

    @NotNull
    public static final a b = null;

    @NotNull
    private final SharedPreferences a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final i1 a(@NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, "name");
            com.yy.base.a.b("SharedPreferencesUtils", "SimpleSettingFlags name: " + r8, new Object[0]);
            return new i1(g1.g(g1.a, null, r8, 0, 5, null));
        }
    }

    static {
        b = new a(null);
    }

    public i1(@NotNull SharedPreferences r2) {
        Intrinsics.checkNotNullParameter(r2, "impl");
        this.a = r2;
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        edit().apply();
    }

    @Override // android.content.SharedPreferences.Editor
    @NotNull
    public SharedPreferences.Editor clear() {
        SharedPreferences.Editor r0 = edit().clear();
        apply();
        Intrinsics.checkNotNullExpressionValue(r0, "edit().clear().also { apply() }");
        return r0;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return edit().commit();
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String r2) {
        return this.a.contains(r2);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this.a.edit();
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.a.getAll();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String r2, boolean r3) {
        return this.a.getBoolean(r2, r3);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String r2, float r3) {
        return this.a.getFloat(r2, r3);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String r2, int r3) {
        return this.a.getInt(r2, r3);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String r2, long r3) {
        return this.a.getLong(r2, r3);
    }

    @Override // android.content.SharedPreferences, com.yy.base.utils.w
    @Nullable
    public String getString(@Nullable String r2, @Nullable String r3) {
        return this.a.getString(r2, r3);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(@Nullable String r2, @Nullable Set<String> r3) {
        return this.a.getStringSet(r2, r3);
    }

    @Override // android.content.SharedPreferences.Editor
    @NotNull
    public SharedPreferences.Editor putBoolean(@Nullable String r3, boolean r4) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L13;
        SharedPreferences.Editor r5 = edit();
        Intrinsics.checkNotNullExpressionValue(r5, "edit()");
        return r5;
    L13:
        if (getBoolean(r3, !r4) != r4) goto L16;
        SharedPreferences.Editor r6 = edit();
        Intrinsics.checkNotNullExpressionValue(r6, "edit()");
        return r6;
    L16:
        SharedPreferences.Editor r7 = edit().putBoolean(r3, r4);
        apply();
        Intrinsics.checkNotNullExpressionValue(r7, "edit().putBoolean(key, value).also { apply() }");
        return r7;
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    @Override // android.content.SharedPreferences.Editor
    @NotNull
    public SharedPreferences.Editor putFloat(@Nullable String r5, float r6) {
        boolean r0 = false;
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == false) goto L14;
        SharedPreferences.Editor r7 = edit();
        Intrinsics.checkNotNullExpressionValue(r7, "edit()");
        return r7;
    L14:
        if (getFloat(r5, r6 - 1) != r6) goto L16;
        r0 = true;
    L16:
        if (r0 == false) goto L19;
        SharedPreferences.Editor r8 = edit();
        Intrinsics.checkNotNullExpressionValue(r8, "edit()");
        return r8;
    L19:
        SharedPreferences.Editor r9 = edit().putFloat(r5, r6);
        apply();
        Intrinsics.checkNotNullExpressionValue(r9, "edit().putFloat(key, value).also { apply() }");
        return r9;
    L5:
        if (r5.length() == 0) goto L8;
        r2 = false;
        goto L10
    }

    @Override // android.content.SharedPreferences.Editor
    @NotNull
    public SharedPreferences.Editor putInt(@Nullable String r3, int r4) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L13;
        SharedPreferences.Editor r5 = edit();
        Intrinsics.checkNotNullExpressionValue(r5, "edit()");
        return r5;
    L13:
        if (getInt(r3, r4 - 1) != r4) goto L16;
        SharedPreferences.Editor r6 = edit();
        Intrinsics.checkNotNullExpressionValue(r6, "edit()");
        return r6;
    L16:
        SharedPreferences.Editor r7 = edit().putInt(r3, r4);
        apply();
        Intrinsics.checkNotNullExpressionValue(r7, "edit().putInt(key, value).also { apply() }");
        return r7;
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    @Override // android.content.SharedPreferences.Editor
    @NotNull
    public SharedPreferences.Editor putLong(@Nullable String r5, long r6) {
        if (r5 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L13;
        SharedPreferences.Editor r7 = edit();
        Intrinsics.checkNotNullExpressionValue(r7, "edit()");
        return r7;
    L13:
        if (getLong(r5, r6 - 1) != r6) goto L16;
        SharedPreferences.Editor r8 = edit();
        Intrinsics.checkNotNullExpressionValue(r8, "edit()");
        return r8;
    L16:
        SharedPreferences.Editor r9 = edit().putLong(r5, r6);
        r9.apply();
        Intrinsics.checkNotNullExpressionValue(r9, "edit().putLong(key, value).apply { apply() }");
        return r9;
    L4:
        if (r5.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    @Override // com.yy.base.utils.w, android.content.SharedPreferences.Editor
    @NotNull
    public SharedPreferences.Editor putString(@Nullable String r3, @Nullable String r4) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L12;
        SharedPreferences.Editor r5 = edit();
        Intrinsics.checkNotNullExpressionValue(r5, "edit()");
        return r5;
    L12:
        if (r4 != null) goto L14;
        String r1 = "";
    L16:
        if (Intrinsics.c(getString(r3, r1), r4) == false) goto L19;
        SharedPreferences.Editor r6 = edit();
        Intrinsics.checkNotNullExpressionValue(r6, "edit()");
        return r6;
    L19:
        SharedPreferences.Editor r7 = edit().putString(r3, r4);
        apply();
        Intrinsics.checkNotNullExpressionValue(r7, "edit().putString(key, value).also { apply() }");
        return r7;
    L14:
        r1 = null;
        goto L16
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    @Override // android.content.SharedPreferences.Editor
    @NotNull
    public SharedPreferences.Editor putStringSet(@Nullable String r6, @Nullable Set<String> r7) {
        boolean r0 = false;
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == false) goto L13;
        SharedPreferences.Editor r8 = edit();
        Intrinsics.checkNotNullExpressionValue(r8, "edit()");
        return r8;
    L13:
        Set<String> r3 = getStringSet(r6, null);
        if (r3 != null) goto L16;
        if (r7 != null) goto L16;
    L30:
        SharedPreferences.Editor r9 = edit();
        Intrinsics.checkNotNullExpressionValue(r9, "edit()");
        return r9;
    L16:
        if (r3 != null) goto L18;
    L21:
        boolean r4 = true;
    L22:
        if (r4 == false) goto L32;
        if (r7 != null) goto L25;
    L28:
        boolean r5 = true;
    L29:
        if (r5 == false) goto L32;
    L25:
        if (r7.isEmpty() == true) goto L28;
        r5 = false;
    L32:
        if (r3 != null) goto L34;
    L36:
        if (r0 == false) goto L39;
        SharedPreferences.Editor r10 = edit();
        Intrinsics.checkNotNullExpressionValue(r10, "edit()");
        return r10;
    L39:
        SharedPreferences.Editor r11 = edit().putStringSet(r6, r7);
        apply();
        Intrinsics.checkNotNullExpressionValue(r11, "edit().putStringSet(key, values).also { apply() }");
        return r11;
    L34:
        if (r3.equals(r7) != true) goto L36;
        r0 = true;
        goto L36
    L18:
        if (r3.isEmpty() == true) goto L21;
        r4 = false;
        goto L22
    L5:
        if (r6.length() == 0) goto L8;
        r2 = false;
        goto L10
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener r2) {
        this.a.registerOnSharedPreferenceChangeListener(r2);
    }

    @Override // android.content.SharedPreferences.Editor
    @NotNull
    public SharedPreferences.Editor remove(@Nullable String r3) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L13;
        SharedPreferences.Editor r4 = edit();
        Intrinsics.checkNotNullExpressionValue(r4, "edit()");
        return r4;
    L13:
        if (contains(r3) == true) goto L16;
        SharedPreferences.Editor r5 = edit();
        Intrinsics.checkNotNullExpressionValue(r5, "edit()");
        return r5;
    L16:
        SharedPreferences.Editor r6 = edit().remove(r3);
        apply();
        Intrinsics.checkNotNullExpressionValue(r6, "edit().remove(key).also …        apply()\n        }");
        return r6;
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener r2) {
        this.a.unregisterOnSharedPreferenceChangeListener(r2);
    }
}
