package com.inmobi.media;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class xa {

    @NotNull
    public static final a e = null;
    public boolean a;

    @NotNull
    public String b;

    @NotNull
    public String c;

    @Nullable
    public String d;

    public static final class a {
        public a() {
        }
    }

    static {
        e = new a();
    }

    public xa() {
        this.a = true;
        this.b = "none";
        this.c = "right";
    }

    @NotNull
    public String toString() {
        return "OrientationProperties(allowOrientationChange=" + this.a + ", forceOrientation='" + this.b + "', direction='" + this.c + "', creativeSuppliedProperties=" + this.d + ')';
    }
}
