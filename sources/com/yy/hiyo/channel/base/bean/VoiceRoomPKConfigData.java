package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class VoiceRoomPKConfigData {

    @NotNull
    private final Map<Integer, String[]> weapons;

    @NotNull
    private final Map<Integer, String[]> weaponsSwingV2;

    @NotNull
    private final Map<Integer, String> weaponsUpgrade;

    @NotNull
    private final Map<Integer, String[]> weaponsV2;

    public VoiceRoomPKConfigData(@NotNull Map<Integer, String[]> r2, @NotNull Map<Integer, String[]> r3, @NotNull Map<Integer, String[]> r4, @NotNull Map<Integer, String> r5) {
        Intrinsics.checkNotNullParameter(r2, "weapons");
        Intrinsics.checkNotNullParameter(r3, "weaponsV2");
        Intrinsics.checkNotNullParameter(r4, "weaponsSwingV2");
        Intrinsics.checkNotNullParameter(r5, "weaponsUpgrade");
        this.weapons = r2;
        this.weaponsV2 = r3;
        this.weaponsSwingV2 = r4;
        this.weaponsUpgrade = r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoiceRoomPKConfigData copy$default(VoiceRoomPKConfigData r0, Map r1, Map r2, Map r3, Map r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.weapons;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.weaponsV2;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.weaponsSwingV2;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.weaponsUpgrade;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final Map<Integer, String[]> component1() {
        return this.weapons;
    }

    @NotNull
    public final Map<Integer, String[]> component2() {
        return this.weaponsV2;
    }

    @NotNull
    public final Map<Integer, String[]> component3() {
        return this.weaponsSwingV2;
    }

    @NotNull
    public final Map<Integer, String> component4() {
        return this.weaponsUpgrade;
    }

    @NotNull
    public final VoiceRoomPKConfigData copy(@NotNull Map<Integer, String[]> r2, @NotNull Map<Integer, String[]> r3, @NotNull Map<Integer, String[]> r4, @NotNull Map<Integer, String> r5) {
        Intrinsics.checkNotNullParameter(r2, "weapons");
        Intrinsics.checkNotNullParameter(r3, "weaponsV2");
        Intrinsics.checkNotNullParameter(r4, "weaponsSwingV2");
        Intrinsics.checkNotNullParameter(r5, "weaponsUpgrade");
        return new VoiceRoomPKConfigData(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof VoiceRoomPKConfigData) == true) goto L8;
        return false;
    L8:
        VoiceRoomPKConfigData r6 = (VoiceRoomPKConfigData) r5;
        if (Intrinsics.c(this.weapons, r6.weapons) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.weaponsV2, r6.weaponsV2) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.weaponsSwingV2, r6.weaponsSwingV2) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.weaponsUpgrade, r6.weaponsUpgrade) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final Map<Integer, String[]> getWeapons() {
        return this.weapons;
    }

    @NotNull
    public final Map<Integer, String[]> getWeaponsSwingV2() {
        return this.weaponsSwingV2;
    }

    @NotNull
    public final Map<Integer, String> getWeaponsUpgrade() {
        return this.weaponsUpgrade;
    }

    @NotNull
    public final Map<Integer, String[]> getWeaponsV2() {
        return this.weaponsV2;
    }

    public int hashCode() {
        return (((((this.weapons.hashCode() * 31) + this.weaponsV2.hashCode()) * 31) + this.weaponsSwingV2.hashCode()) * 31) + this.weaponsUpgrade.hashCode();
    }

    @NotNull
    public String toString() {
        return "VoiceRoomPKConfigData(weapons=" + this.weapons + ", weaponsV2=" + this.weaponsV2 + ", weaponsSwingV2=" + this.weaponsSwingV2 + ", weaponsUpgrade=" + this.weaponsUpgrade + ')';
    }
}
