package com.yy.hiyo.camera.base.ablum.helpers;

import android.graphics.Color;
import android.os.Build;
import android.os.Looper;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private static final int a = 0;

    @NotNull
    private static final ArrayList<String> b = null;

    @NotNull
    private static final Regex c = null;

    @NotNull
    private static final ArrayList<String> d = null;

    static {
        a = Color.parseColor("#33000000");
        b = r.g(new String[]{".Red", ".Pink", ".Purple", ".Deep_purple", ".Indigo", ".Blue", ".Light_blue", ".Cyan", ".Teal", ".Green", ".Light_green", ".Lime", ".Yellow", ".Amber", ".Orange", ".Deep_orange", ".Brown", ".Blue_grey", ".Grey_black"});
        c = new Regex("\\p{InCombiningDiacriticalMarks}+");
        d = r.g(new String[]{"draw", "gallery", "filemanager", "contacts", "notes", "calendar"});
    }

    public static /* synthetic */ void a(Function0 r0) {
        c(r0);
    }

    public static final void b(@NotNull final Function0<Unit> r1) {
        Intrinsics.checkNotNullParameter(r1, "callback");
        if (k() == false) goto L5;
        u.q(new a(r1));
        return;
    L5:
        r1.invoke();
    }

    private static final void c(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.invoke();
    }

    @NotNull
    public static final String[] d() {
        return new String[]{".mp3", ".wav", ".wma", ".ogg", ".m4a", ".opus", ".flac", ".aac"};
    }

    public static final int e(@NotNull LinkedHashMap<String, Integer> r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "resolutions");
        Intrinsics.checkNotNullParameter(r4, "path");
        if (r3.size() != 1) goto L8;
        if (r3.containsKey("") == false) goto L8;
        Integer r5 = r3.get("");
        Intrinsics.e(r5);
        String r6 = "{\n        resolutions[\"\"]!!\n    }";
    L10:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        return r5.intValue();
    L8:
        if (r3.containsKey(r4) == false) goto L12;
        r5 = r3.get(r4);
        Intrinsics.e(r5);
        r6 = "{\n        resolutions[path]!!\n    }";
        goto L10
    L12:
        return 1;
    }

    @NotNull
    public static final String[] f() {
        return new String[]{".jpg", ".png", ".jpeg", ".bmp", ".webp", ".heic", ".heif"};
    }

    @NotNull
    public static final String[] g() {
        return new String[]{".dng", ".orf", ".nef", ".arw", ".rw2", ".cr2", ".cr3"};
    }

    @NotNull
    public static final String[] h() {
        return new String[]{".mp4", ".mkv", ".webm", ".avi", ".3gp", ".mov", ".m4v", ".3gpp"};
    }

    public static final boolean i() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean j() {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean k() {
        return Intrinsics.c(Looper.myLooper(), Looper.getMainLooper());
    }

    public static final boolean l() {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean m() {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        return true;
    L5:
        return false;
    }
}
