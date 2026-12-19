package com.facebook.appevents.internal;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.w;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class n {

    @NotNull
    public static final a c = null;

    @Nullable
    private final String a;
    private final boolean b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final void a() {
            SharedPreferences.Editor r0 = PreferenceManager.getDefaultSharedPreferences(w.l()).edit();
            r0.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
            r0.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
            r0.apply();
        }

        @JvmStatic
        @Nullable
        public final n b() {
            SharedPreferences r0 = PreferenceManager.getDefaultSharedPreferences(w.l());
            DefaultConstructorMarker r3 = null;
            if (r0.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage") == true) goto L6;
            return null;
        L6:
            return new n(r0.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), r0.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false), r3);
        }
    }

    static {
        c = new a(null);
    }

    private n(String r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ n(String r1, boolean r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public final void a() {
        SharedPreferences.Editor r0 = PreferenceManager.getDefaultSharedPreferences(w.l()).edit();
        r0.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", this.a);
        r0.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", this.b);
        r0.apply();
    }

    @NotNull
    public String toString() {
        if (this.b == false) goto L5;
        String r0 = "Applink";
    L7:
        if (this.a != null) goto L9;
        return r0;
    L9:
        return r0 + '(' + this.a + ')';
    L5:
        r0 = "Unclassified";
        goto L7
    }
}
