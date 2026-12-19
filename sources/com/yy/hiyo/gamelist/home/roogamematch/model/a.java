package com.yy.hiyo.gamelist.home.roogamematch.model;

import android.content.SharedPreferences;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements SharedPreferences {

    @NotNull
    private final SharedPreferences a;

    @NotNull
    private final String b;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.roogamematch.model.a$a, reason: collision with other inner class name */
    private final class SharedPreferencesEditorC1921a implements SharedPreferences.Editor {

        @NotNull
        private final SharedPreferences.Editor a;
        final /* synthetic */ a b;

        public SharedPreferencesEditorC1921a(@NotNull a r2, SharedPreferences.Editor r3) {
            Intrinsics.checkNotNullParameter(r3, "editor");
            this.b = r2;
            this.a = r3;
        }

        @NotNull
        public SharedPreferencesEditorC1921a a(@Nullable String r3, boolean r4) {
            a r0 = this.b;
            this.a.putBoolean(a.a(r0, r3), r4);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.a.apply();
        }

        @NotNull
        public SharedPreferencesEditorC1921a b(@Nullable String r3, float r4) {
            a r0 = this.b;
            this.a.putFloat(a.a(r0, r3), r4);
            return this;
        }

        @NotNull
        public SharedPreferencesEditorC1921a c(@Nullable String r3, int r4) {
            a r0 = this.b;
            this.a.putInt(a.a(r0, r3), r4);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            return this.a.clear();
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.a.commit();
        }

        @NotNull
        public SharedPreferencesEditorC1921a d(@Nullable String r3, long r4) {
            a r0 = this.b;
            this.a.putLong(a.a(r0, r3), r4);
            return this;
        }

        @NotNull
        public SharedPreferencesEditorC1921a e(@Nullable String r3, @Nullable String r4) {
            a r0 = this.b;
            this.a.putString(a.a(r0, r3), r4);
            return this;
        }

        @NotNull
        public SharedPreferencesEditorC1921a f(@Nullable String r3, @Nullable Set<String> r4) {
            a r0 = this.b;
            this.a.putStringSet(a.a(r0, r3), r4);
            return this;
        }

        @NotNull
        public SharedPreferencesEditorC1921a g(@Nullable String r3) {
            a r0 = this.b;
            this.a.remove(a.a(r0, r3));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public /* bridge */ /* synthetic */ SharedPreferences.Editor putBoolean(String r1, boolean r2) {
            return a(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* bridge */ /* synthetic */ SharedPreferences.Editor putFloat(String r1, float r2) {
            return b(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* bridge */ /* synthetic */ SharedPreferences.Editor putInt(String r1, int r2) {
            return c(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* bridge */ /* synthetic */ SharedPreferences.Editor putLong(String r1, long r2) {
            return d(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* bridge */ /* synthetic */ SharedPreferences.Editor putString(String r1, String r2) {
            return e(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* bridge */ /* synthetic */ SharedPreferences.Editor putStringSet(String r1, Set r2) {
            return f(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* bridge */ /* synthetic */ SharedPreferences.Editor remove(String r1) {
            return g(r1);
        }
    }

    public a(long r2, @NotNull SharedPreferences r4) {
        Intrinsics.checkNotNullParameter(r4, "proxy");
        this.a = r4;
        this.b = String.valueOf(r2);
    }

    public static final /* synthetic */ String a(a r0, String r1) {
        return r0.b(r1);
    }

    private final String b(String r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.b);
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r0.append(r3);
        return r0.toString();
    }

    @Override // android.content.SharedPreferences
    public boolean contains(@Nullable String r2) {
        return this.a.contains(b(r2));
    }

    @Override // android.content.SharedPreferences
    @NotNull
    public SharedPreferences.Editor edit() {
        SharedPreferences.Editor r1 = this.a.edit();
        Intrinsics.checkNotNullExpressionValue(r1, "proxy.edit()");
        return new SharedPreferencesEditorC1921a(this, r1);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.a.getAll();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(@Nullable String r2, boolean r3) {
        return this.a.getBoolean(b(r2), r3);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(@Nullable String r2, float r3) {
        return this.a.getFloat(b(r2), r3);
    }

    @Override // android.content.SharedPreferences
    public int getInt(@Nullable String r2, int r3) {
        return this.a.getInt(b(r2), r3);
    }

    @Override // android.content.SharedPreferences
    public long getLong(@Nullable String r2, long r3) {
        return this.a.getLong(b(r2), r3);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(@Nullable String r2, @Nullable String r3) {
        return this.a.getString(b(r2), r3);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(@Nullable String r2, @Nullable Set<String> r3) {
        return this.a.getStringSet(b(r2), r3);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener r2) {
        this.a.registerOnSharedPreferenceChangeListener(r2);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener r2) {
        this.a.unregisterOnSharedPreferenceChangeListener(r2);
    }
}
