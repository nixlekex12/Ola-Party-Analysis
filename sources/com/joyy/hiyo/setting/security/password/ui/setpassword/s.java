package com.joyy.hiyo.setting.security.password.ui.setpassword;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s {
    private final boolean a;

    public static final class a extends s {

        @NotNull
        public static final a b = null;

        static {
            b = new a();
        }

        private a() {
            super(false, null);
        }
    }

    public static final class b extends s {
        private final boolean b;

        public b(boolean r2) {
            super(r2, null);
            this.b = r2;
        }

        @Override // com.joyy.hiyo.setting.security.password.ui.setpassword.s
        public boolean a() {
            return this.b;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof b) == true) goto L9;
            return false;
        L9:
            if (this.b == ((b) r4).b) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            boolean r0 = this.b;
            if (r0 == false) goto L6;
            return 1;
        L6:
            return r0 ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "MODIFY_QUESTION(canChangeQuestion=" + this.b + ')';
        }
    }

    public static final class c extends s {
        private final boolean b;

        public c(boolean r2) {
            super(r2, null);
            this.b = r2;
        }

        @Override // com.joyy.hiyo.setting.security.password.ui.setpassword.s
        public boolean a() {
            return this.b;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof c) == true) goto L9;
            return false;
        L9:
            if (this.b == ((c) r4).b) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            boolean r0 = this.b;
            if (r0 == false) goto L6;
            return 1;
        L6:
            return r0 ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "SET_PASSWORD(canChangeQuestion=" + this.b + ')';
        }
    }

    private s(boolean r1) {
        this.a = r1;
    }

    public /* synthetic */ s(boolean r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public boolean a() {
        return this.a;
    }
}
