package com.facebook;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class FacebookOperationCanceledException extends FacebookException {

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

    public FacebookOperationCanceledException() {
    }

    public FacebookOperationCanceledException(@Nullable String r1) {
        super(r1);
    }

    public FacebookOperationCanceledException(@Nullable String r1, @Nullable Throwable r2) {
        super(r1, r2);
    }

    public FacebookOperationCanceledException(@Nullable Throwable r1) {
        super(r1);
    }
}
