package com.yy.hiyo.module.homepage.main.data;

import android.content.SharedPreferences;
import com.yy.base.utils.i1;
import com.yy.base.utils.w;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements w {

    @NotNull
    public static final a b = null;
    private final /* synthetic */ i1 a;

    static {
        b = new a();
    }

    private a() {
        this.a = i1.b.a("home_setting");
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        this.a.apply();
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        return this.a.clear();
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return this.a.commit();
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

    @Override // com.yy.base.utils.w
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
    public SharedPreferences.Editor putBoolean(String r2, boolean r3) {
        return this.a.putBoolean(r2, r3);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String r2, float r3) {
        return this.a.putFloat(r2, r3);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String r2, int r3) {
        return this.a.putInt(r2, r3);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String r2, long r3) {
        return this.a.putLong(r2, r3);
    }

    @Override // com.yy.base.utils.w, android.content.SharedPreferences.Editor
    @NotNull
    public SharedPreferences.Editor putString(@Nullable String r2, @Nullable String r3) {
        return this.a.putString(r2, r3);
    }

    @Override // android.content.SharedPreferences.Editor
    @NotNull
    public SharedPreferences.Editor putStringSet(@Nullable String r2, @Nullable Set<String> r3) {
        return this.a.putStringSet(r2, r3);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener r2) {
        this.a.registerOnSharedPreferenceChangeListener(r2);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String r2) {
        return this.a.remove(r2);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener r2) {
        this.a.unregisterOnSharedPreferenceChangeListener(r2);
    }
}
