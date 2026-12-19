package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public interface Predicate<T> {

    /* JADX INFO: renamed from: org.twebrtc.Predicate$-CC, reason: invalid class name */
    public final /* synthetic */ class CC<T> {
        public static Predicate a(final Predicate r1, final Predicate r2) {
            return new AnonymousClass2(r1, r2);
        }

        public static Predicate b(final Predicate r1) {
            return new AnonymousClass3(r1);
        }

        public static Predicate c(final Predicate r1, final Predicate r2) {
            return new AnonymousClass1(r1, r2);
        }
    }

    Predicate<T> and(Predicate<? super T> r1);

    Predicate<T> negate();

    Predicate<T> or(Predicate<? super T> r1);

    boolean test(T r1);
}
