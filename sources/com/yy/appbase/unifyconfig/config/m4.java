package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class m4 {

    @SerializedName("game_play_count")
    private int a;

    @SerializedName("game_play_time")
    private int b;

    @SerializedName("collect_tutorial_threshold")
    private int c;

    @SerializedName("collect_menu_guide_threshold")
    private int d;

    public m4() {
        this(0, 0, 0, 0, 15, null);
    }

    public m4(int r1, int r2, int r3, int r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public /* synthetic */ m4(int r1, int r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = 2;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = 5;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = 1;
    L12:
        if ((r5 & 8) == 0) goto L14;
        r4 = 3;
    L14:
        this(r1, r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof m4) == true) goto L8;
        return false;
    L8:
        m4 r6 = (m4) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    @NotNull
    public String toString() {
        return "GameListGuideSettingData(gamePlayCount=" + this.a + ", gamePlayTime=" + this.b + ", collectTutorialThreshold=" + this.c + ", collectMenuGuidedThreshold=" + this.d + ')';
    }
}
