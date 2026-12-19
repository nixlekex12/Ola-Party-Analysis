package com.facebook;

import com.facebook.internal.FeatureManager;
import java.util.Arrays;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class FacebookException extends RuntimeException {

    @NotNull
    public static final a Companion = null;
    public static final long serialVersionUID = 1;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public FacebookException() {
    }

    public FacebookException(@Nullable final String r3) {
        super(r3);
        Random r0 = new Random();
        if (r3 != null) goto L5;
        return;
    L5:
        if (w.H() == true) goto L7;
        return;
    L7:
        if (r0.nextInt(100) <= 50) goto L12;
        FeatureManager r1 = FeatureManager.a;
        FeatureManager.a(FeatureManager.Feature.ErrorReport, new m(r3));
        return;
    }

    public FacebookException(@Nullable String r1, @Nullable Throwable r2) {
        super(r1, r2);
    }

    public FacebookException(@Nullable String r2, @NotNull Object... r3) {
        Intrinsics.checkNotNullParameter(r3, "args");
        if (r2 != null) goto L5;
        String r4 = null;
    L6:
        this(r4);
        return;
    L5:
        Object[] r5 = Arrays.copyOf(r3, r3.length);
        r4 = String.format(r2, Arrays.copyOf(r5, r5.length));
        Intrinsics.checkNotNullExpressionValue(r4, "java.lang.String.format(this, *args)");
        goto L6
    }

    public FacebookException(@Nullable Throwable r1) {
        super(r1);
    }

    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    private static final void m13_init_$lambda0(String r0, boolean r1) {
        if (r1 == false) goto L8;
        com.facebook.internal.instrument.errorreport.e.g(r0);     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    public static /* synthetic */ void a(String r0, boolean r1) {
        m13_init_$lambda0(r0, r1);
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        String r0 = getMessage();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }
}
