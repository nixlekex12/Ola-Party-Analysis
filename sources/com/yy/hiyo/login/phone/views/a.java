package com.yy.hiyo.login.phone.views;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class a extends PasswordTransformationMethod {
    private boolean a;

    /* JADX INFO: renamed from: com.yy.hiyo.login.phone.views.a$a, reason: collision with other inner class name */
    private final class C2060a implements CharSequence {

        @NotNull
        private final CharSequence a;
        final /* synthetic */ a b;

        public C2060a(@NotNull a r2, CharSequence r3) {
            Intrinsics.checkNotNullParameter(r3, "source");
            this.b = r2;
            this.a = r3;
        }

        public char a(int r2) {
            if (this.b.a() == true) goto L7;
            return 8727;
        L7:
            return this.a.charAt(r2);
        }

        public int b() {
            return this.a.length();
        }

        @Override // java.lang.CharSequence
        public final /* bridge */ char charAt(int r1) {
            return a(r1);
        }

        @Override // java.lang.CharSequence
        public final /* bridge */ int length() {
            return b();
        }

        @Override // java.lang.CharSequence
        @NotNull
        public CharSequence subSequence(int r2, int r3) {
            return this.a.subSequence(r2, r3);
        }
    }

    public a(boolean r1) {
        this.a = r1;
    }

    public final boolean a() {
        return this.a;
    }

    public final void b(boolean r1) {
        this.a = r1;
    }

    @Override // android.text.method.PasswordTransformationMethod, android.text.method.TransformationMethod
    @NotNull
    public CharSequence getTransformation(@NotNull CharSequence r1, @Nullable View r2) {
        Intrinsics.checkNotNullParameter(r1, "source");
        return new C2060a(this, r1);
    }
}
