package com.facebook;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class FacebookSdkNotInitializedException extends FacebookException {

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

    public FacebookSdkNotInitializedException() {
    }

    public FacebookSdkNotInitializedException(@Nullable String r1) {
        super(r1);
    }

    public FacebookSdkNotInitializedException(@Nullable String r1, @Nullable Throwable r2) {
        super(r1, r2);
    }

    public FacebookSdkNotInitializedException(@Nullable Throwable r1) {
        super(r1);
    }
}
