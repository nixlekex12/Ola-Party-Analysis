package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class pc {

    @NotNull
    public final WeakReference<Activity> a;

    @NotNull
    public final qc b;

    @Nullable
    public va c;

    public pc(@NotNull WeakReference<Activity> r2, @NotNull qc r3) {
        Intrinsics.checkNotNullParameter(r2, "activityRef");
        Intrinsics.checkNotNullParameter(r3, "safeAreaListener");
        this.a = r2;
        this.b = r3;
    }

    public static final WindowInsets a(pc r2, View r3, WindowInsets r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$noName_0");
        Intrinsics.checkNotNullParameter(r4, "windowInsets");
        if (r2.b.g() == true) goto L6;
        return r4;
    L6:
        JSONObject r5 = bc.a(r4);     // Catch: Exception -> L12
        w3 r0 = w3.a;     // Catch: Exception -> L12
        Integer r1 = r0.g();     // Catch: Exception -> L12
        if (r1 != null) goto L9;
        int r6 = r0.a(r4);     // Catch: Exception -> L12
    L10:
        r2.b.setNavBarTypeByInsets(r6);     // Catch: Exception -> L12
        r2.a(r5, r6);     // Catch: Exception -> L12
        goto L11
    L9:
        r6 = r1.intValue();     // Catch: Exception -> L12
    L11:
        return r4;
    }

    @RequiresApi
    public final void a(View r2) {
        r2.setOnApplyWindowInsetsListener(new fj(this));
    }

    public final void a(JSONObject r6, int r7) {
        w3 r0 = w3.a;
        va r1 = wa.a(r0.h());
        JSONObject r2 = this.b.a(r7);
        if (r2 != null) goto L5;
        r2 = new JSONObject();
    L5:
        JSONObject r3 = r2.optJSONObject(String.valueOf(wa.a(r1)));
        if (r3 != null) goto L8;
    L7:
        r2.put(String.valueOf(wa.a(r1)), r6);
        Objects.toString(r2);
        this.b.a(r2, r7);
        r0.a(this.b.getAllSafeArea());
    L12:
        if (this.c == r1) goto L30;
        this.c = r1;
        Integer r8 = this.b.getNavBarType();
        if (r8 == null) goto L28;
        int r9 = r8.intValue();
        JSONObject r10 = this.b.a(r9);
        if (r10 != null) goto L19;
        JSONObject r11 = null;
    L20:
        if (r11 == null) goto L28;
        if (r11.optInt("top") == 0) goto L25;
    L27:
        this.b.setCloseAssetArea(r11);
        this.b.f();
        goto L28
    L25:
        if (r11.optInt("right") != 0) goto L27;
    L19:
        r11 = r10.optJSONObject(String.valueOf(Integer.valueOf(wa.a(r1))));
    L28:
        this.b.b(r1);
        return;
    L30:
        return;
    L8:
        r3.toString();
        Objects.toString(r6);
        if (m6.b.a(r3, r6) == true) goto L12;
        goto L7
    }
}
