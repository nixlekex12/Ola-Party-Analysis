package com.yy.hiyo.channel.plugins.teamup.screenlive.land;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o {
    public static final void a(@NotNull AppCompatActivity r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 == false) goto L7;
        ActionBar r3 = r1.getSupportActionBar();
        if (r3 == null) goto L7;
        r3.l();
    L7:
        r1.getWindow().getDecorView().setSystemUiVisibility(3847);
    }

    public static final void b(@NotNull AppCompatActivity r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 == false) goto L7;
        ActionBar r3 = r1.getSupportActionBar();
        if (r3 == null) goto L7;
        r3.y();
    L7:
        r1.getWindow().getDecorView().setSystemUiVisibility(1792);
    }
}
