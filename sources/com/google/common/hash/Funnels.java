package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.common.base.o;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@ElementTypesAreNonnullByDefault
public final class Funnels {

    private static final enum ByteArrayFunnel extends Enum<ByteArrayFunnel> implements Funnel<byte[]> {
        private static final /* synthetic */ ByteArrayFunnel[] $VALUES = null;
        public static final ByteArrayFunnel INSTANCE = null;

        private static /* synthetic */ ByteArrayFunnel[] $values() {
            return new ByteArrayFunnel[]{INSTANCE};
        }

        static {
            INSTANCE = new ByteArrayFunnel("INSTANCE", 0);
            $VALUES = $values();
        }

        private ByteArrayFunnel(String r1, int r2) {
            super(r1, r2);
        }

        public static ByteArrayFunnel valueOf(String r1) {
            return (ByteArrayFunnel) Enum.valueOf(ByteArrayFunnel.class, r1);
        }

        public static ByteArrayFunnel[] values() {
            return (ByteArrayFunnel[]) $VALUES.clone();
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void funnel(byte[] r1, k r2) {
            funnel2(r1, r2);
        }

        /* JADX INFO: renamed from: funnel, reason: avoid collision after fix types in other method */
        public void funnel2(byte[] r1, k r2) {
            r2.a(r1);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.byteArrayFunnel()";
        }
    }

    private static final enum IntegerFunnel extends Enum<IntegerFunnel> implements Funnel<Integer> {
        private static final /* synthetic */ IntegerFunnel[] $VALUES = null;
        public static final IntegerFunnel INSTANCE = null;

        private static /* synthetic */ IntegerFunnel[] $values() {
            return new IntegerFunnel[]{INSTANCE};
        }

        static {
            INSTANCE = new IntegerFunnel("INSTANCE", 0);
            $VALUES = $values();
        }

        private IntegerFunnel(String r1, int r2) {
            super(r1, r2);
        }

        public static IntegerFunnel valueOf(String r1) {
            return (IntegerFunnel) Enum.valueOf(IntegerFunnel.class, r1);
        }

        public static IntegerFunnel[] values() {
            return (IntegerFunnel[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: funnel, reason: avoid collision after fix types in other method */
        public void funnel2(Integer r1, k r2) {
            r2.b(r1.intValue());
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void funnel(Integer r1, k r2) {
            funnel2(r1, r2);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.integerFunnel()";
        }
    }

    private static final enum LongFunnel extends Enum<LongFunnel> implements Funnel<Long> {
        private static final /* synthetic */ LongFunnel[] $VALUES = null;
        public static final LongFunnel INSTANCE = null;

        private static /* synthetic */ LongFunnel[] $values() {
            return new LongFunnel[]{INSTANCE};
        }

        static {
            INSTANCE = new LongFunnel("INSTANCE", 0);
            $VALUES = $values();
        }

        private LongFunnel(String r1, int r2) {
            super(r1, r2);
        }

        public static LongFunnel valueOf(String r1) {
            return (LongFunnel) Enum.valueOf(LongFunnel.class, r1);
        }

        public static LongFunnel[] values() {
            return (LongFunnel[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: funnel, reason: avoid collision after fix types in other method */
        public void funnel2(Long r3, k r4) {
            r4.c(r3.longValue());
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void funnel(Long r1, k r2) {
            funnel2(r1, r2);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.longFunnel()";
        }
    }

    private static class SequentialFunnel<E> implements Funnel<Iterable<? extends E>>, Serializable {
        private final Funnel<E> elementFunnel;

        SequentialFunnel(Funnel<E> r1) {
            this.elementFunnel = (Funnel) o.p(r1);
        }

        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof SequentialFunnel) == true) goto L5;
            return false;
        L5:
            return this.elementFunnel.equals(((SequentialFunnel) r2).elementFunnel);
        }

        public void funnel(Iterable<? extends E> r3, k r4) {
            Iterator<? extends E> r5 = r3.iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            E r0 = r5.next();
            this.elementFunnel.funnel(r0, r4);
            goto L4
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void funnel(Object r1, k r2) {
            funnel((Iterable) r1, r2);
        }

        public int hashCode() {
            return SequentialFunnel.class.hashCode() ^ this.elementFunnel.hashCode();
        }

        public String toString() {
            String r0 = String.valueOf(this.elementFunnel);
            StringBuilder r2 = new StringBuilder(r0.length() + 26);
            r2.append("Funnels.sequentialFunnel(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }
    }

    private static class StringCharsetFunnel implements Funnel<CharSequence>, Serializable {
        private final Charset charset;

        private static class SerializedForm implements Serializable {
            private static final long serialVersionUID = 0;
            private final String charsetCanonicalName;

            SerializedForm(Charset r1) {
                this.charsetCanonicalName = r1.name();
            }

            private Object readResolve() {
                return Funnels.a(Charset.forName(this.charsetCanonicalName));
            }
        }

        StringCharsetFunnel(Charset r1) {
            this.charset = (Charset) o.p(r1);
        }

        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof StringCharsetFunnel) == true) goto L5;
            return false;
        L5:
            return this.charset.equals(((StringCharsetFunnel) r2).charset);
        }

        /* JADX INFO: renamed from: funnel, reason: avoid collision after fix types in other method */
        public void funnel2(CharSequence r2, k r3) {
            r3.e(r2, this.charset);
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void funnel(CharSequence r1, k r2) {
            funnel2(r1, r2);
        }

        public int hashCode() {
            return StringCharsetFunnel.class.hashCode() ^ this.charset.hashCode();
        }

        public String toString() {
            String r0 = this.charset.name();
            StringBuilder r2 = new StringBuilder(String.valueOf(r0).length() + 22);
            r2.append("Funnels.stringFunnel(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }

        Object writeReplace() {
            return new SerializedForm(this.charset);
        }
    }

    private static final enum UnencodedCharsFunnel extends Enum<UnencodedCharsFunnel> implements Funnel<CharSequence> {
        private static final /* synthetic */ UnencodedCharsFunnel[] $VALUES = null;
        public static final UnencodedCharsFunnel INSTANCE = null;

        private static /* synthetic */ UnencodedCharsFunnel[] $values() {
            return new UnencodedCharsFunnel[]{INSTANCE};
        }

        static {
            INSTANCE = new UnencodedCharsFunnel("INSTANCE", 0);
            $VALUES = $values();
        }

        private UnencodedCharsFunnel(String r1, int r2) {
            super(r1, r2);
        }

        public static UnencodedCharsFunnel valueOf(String r1) {
            return (UnencodedCharsFunnel) Enum.valueOf(UnencodedCharsFunnel.class, r1);
        }

        public static UnencodedCharsFunnel[] values() {
            return (UnencodedCharsFunnel[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: funnel, reason: avoid collision after fix types in other method */
        public void funnel2(CharSequence r1, k r2) {
            r2.d(r1);
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void funnel(CharSequence r1, k r2) {
            funnel2(r1, r2);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.unencodedCharsFunnel()";
        }
    }

    public static Funnel<CharSequence> a(Charset r1) {
        return new StringCharsetFunnel(r1);
    }
}
