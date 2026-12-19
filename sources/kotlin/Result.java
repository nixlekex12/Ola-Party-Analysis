package kotlin;

import java.io.Serializable;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@JvmInline
public final class Result<T> implements Serializable {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private final Object value;

    public static final class Failure implements Serializable {

        @JvmField
        @NotNull
        public final Throwable exception;

        public Failure(@NotNull Throwable r2) {
            Intrinsics.checkNotNullParameter(r2, "exception");
            this.exception = r2;
        }

        public boolean equals(@Nullable Object r2) {
            if ((r2 instanceof Failure) == true) goto L5;
        L7:
            return false;
        L5:
            if (Intrinsics.c(this.exception, ((Failure) r2).exception) == false) goto L7;
            return true;
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(" + this.exception + ')';
        }
    }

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

    @PublishedApi
    private /* synthetic */ Result(Object r1) {
        this.value = r1;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Result m825boximpl(Object r1) {
        return new Result(r1);
    }

    @PublishedApi
    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> Object m826constructorimpl(@Nullable Object r0) {
        return r0;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m827equalsimpl(Object r2, Object r3) {
        if ((r3 instanceof Result) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r2, ((Result) r3).m835unboximpl()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m828equalsimpl0(Object r0, Object r1) {
        return Intrinsics.c(r0, r1);
    }

    @Nullable
    /* JADX INFO: renamed from: exceptionOrNull-impl, reason: not valid java name */
    public static final Throwable m829exceptionOrNullimpl(Object r1) {
        if ((r1 instanceof Failure) == true) goto L7;
        return null;
    L7:
        return ((Failure) r1).exception;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InlineOnly
    /* JADX INFO: renamed from: getOrNull-impl, reason: not valid java name */
    private static final T m830getOrNullimpl(Object r1) {
        if (m832isFailureimpl(r1) == false) goto L6;
        return null;
    L6:
        return r1;
    }

    @PublishedApi
    public static /* synthetic */ void getValue$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m831hashCodeimpl(Object r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.hashCode();
    }

    /* JADX INFO: renamed from: isFailure-impl, reason: not valid java name */
    public static final boolean m832isFailureimpl(Object r0) {
        return r0 instanceof Failure;
    }

    /* JADX INFO: renamed from: isSuccess-impl, reason: not valid java name */
    public static final boolean m833isSuccessimpl(Object r0) {
        return !(r0 instanceof Failure);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m834toStringimpl(Object r2) {
        if ((r2 instanceof Failure) == false) goto L6;
        return ((Failure) r2).toString();
    L6:
        return "Success(" + r2 + ')';
    }

    public boolean equals(Object r2) {
        return m827equalsimpl(this.value, r2);
    }

    public int hashCode() {
        return m831hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m834toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m835unboximpl() {
        return this.value;
    }
}
