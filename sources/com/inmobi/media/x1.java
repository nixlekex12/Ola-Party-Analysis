package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x1 extends WebView {

    @NotNull
    public final kotlin.j a;

    public static final class a extends Lambda implements Function0<x6> {
        public final /* synthetic */ x1 a;

        public a(x1 r1) {
            this.a = r1;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public x6 invoke() {
            return this.a.h();
        }
    }

    public x1(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = kotlin.k.b(new a(this));
    }

    @NotNull
    public final x6 getLandingPageHandler() {
        return (x6) this.a.getValue();
    }

    @NotNull
    public abstract x6 h();
}
