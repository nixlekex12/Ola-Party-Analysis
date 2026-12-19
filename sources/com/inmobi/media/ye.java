package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ye {

    @NotNull
    public final i a;

    @Nullable
    public a b;

    @Nullable
    public WeakReference<View> c;

    @NotNull
    public final AdConfig d;

    public static abstract class a {
        public boolean a;

        public a() {
        }

        @Nullable
        public abstract View a(@Nullable View r1, @NotNull ViewGroup r2, boolean r3, @Nullable ub r4);

        public void a() {
            if (this.a == false) goto L5;
            return;
        L5:
            this.a = true;
        }
    }

    public ye(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        this.a = r2;
        this.d = r2.getAdConfig();
    }

    @Nullable
    public abstract View a(@Nullable View r1, @NotNull ViewGroup r2, boolean r3);

    public void a() {
        WeakReference<View> r0 = this.c;
        if (r0 == null) goto L7;
        r0.clear();
        return;
    }

    public abstract void a(byte r1);

    public abstract void a(@NotNull Context r1, byte r2);

    public abstract void a(@NotNull View r1);

    public abstract void a(@NotNull View r1, @NotNull FriendlyObstructionPurpose r2);

    public abstract void a(@Nullable Map<View, ? extends FriendlyObstructionPurpose> r1);

    @Nullable
    public View b() {
        WeakReference<View> r0 = this.c;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    public void b(@Nullable View r2) {
        this.c = new WeakReference(r2);
    }

    @Nullable
    public a c() {
        return this.b;
    }

    @Nullable
    public View d() {
        return null;
    }

    public abstract void e();
}
