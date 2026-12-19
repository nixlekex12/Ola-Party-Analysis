package com.joyy.hiyo.setting.security.password;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface h {

    public static final class a implements h {

        @NotNull
        private final String a;

        public a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "type");
            this.a = r2;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof a) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.a, ((a) r4).a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return "QuestionInputTypeDate(type=" + this.a + ')';
        }
    }

    public static final class b implements h {

        @NotNull
        private final String a;

        public b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "type");
            this.a = r2;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof b) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.a, ((b) r4).a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return "QuestionInputTypeText(type=" + this.a + ')';
        }
    }
}
