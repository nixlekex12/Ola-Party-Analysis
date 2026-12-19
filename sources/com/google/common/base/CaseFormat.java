package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract enum CaseFormat extends Enum<CaseFormat> {
    private static final /* synthetic */ CaseFormat[] $VALUES = null;
    public static final CaseFormat LOWER_CAMEL = null;
    public static final CaseFormat LOWER_HYPHEN = null;
    public static final CaseFormat LOWER_UNDERSCORE = null;
    public static final CaseFormat UPPER_CAMEL = null;
    public static final CaseFormat UPPER_UNDERSCORE = null;
    private final b wordBoundary;
    private final String wordSeparator;

    private static final class StringConverter extends Converter<String, String> implements Serializable {
        private static final long serialVersionUID = 0;
        private final CaseFormat sourceFormat;
        private final CaseFormat targetFormat;

        StringConverter(CaseFormat r1, CaseFormat r2) {
            this.sourceFormat = (CaseFormat) o.p(r1);
            this.targetFormat = (CaseFormat) o.p(r2);
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ String doBackward(String r1) {
            return doBackward2(r1);
        }

        /* JADX INFO: renamed from: doBackward, reason: avoid collision after fix types in other method */
        protected String doBackward2(String r3) {
            return this.targetFormat.to(this.sourceFormat, r3);
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ String doForward(String r1) {
            return doForward2(r1);
        }

        /* JADX INFO: renamed from: doForward, reason: avoid collision after fix types in other method */
        protected String doForward2(String r3) {
            return this.sourceFormat.to(this.targetFormat, r3);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.g
        public boolean equals(@CheckForNull Object r4) {
            if ((r4 instanceof StringConverter) == false) goto L10;
            StringConverter r5 = (StringConverter) r4;
            if (this.sourceFormat.equals(r5.sourceFormat) == true) goto L7;
            return false;
        L7:
            if (this.targetFormat.equals(r5.targetFormat) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            return this.sourceFormat.hashCode() ^ this.targetFormat.hashCode();
        }

        public String toString() {
            String r0 = String.valueOf(this.sourceFormat);
            String r1 = String.valueOf(this.targetFormat);
            StringBuilder r3 = new StringBuilder((r0.length() + 14) + r1.length());
            r3.append(r0);
            r3.append(".converterTo(");
            r3.append(r1);
            r3.append(")");
            return r3.toString();
        }
    }

    private static /* synthetic */ CaseFormat[] $values() {
        return new CaseFormat[]{LOWER_HYPHEN, LOWER_UNDERSCORE, LOWER_CAMEL, UPPER_CAMEL, UPPER_UNDERSCORE};
    }

    static {
        final b r1 = b.f('-');
        final String r2 = "LOWER_HYPHEN";
        final int r3 = 0;
        final String r4 = "-";
        LOWER_HYPHEN = new AnonymousClass1(r2, r3, r1, r4);
        final b r5 = b.f('_');
        final String r6 = "LOWER_UNDERSCORE";
        final int r7 = 1;
        final String r8 = "_";
        LOWER_UNDERSCORE = new AnonymousClass2(r6, r7, r5, r8);
        final b r9 = b.d('A', 'Z');
        final String r10 = "LOWER_CAMEL";
        final int r11 = 2;
        final String r12 = "";
        LOWER_CAMEL = new AnonymousClass3(r10, r11, r9, r12);
        final b r13 = b.d('A', 'Z');
        final String r14 = "UPPER_CAMEL";
        final int r15 = 3;
        UPPER_CAMEL = new AnonymousClass4(r14, r15, r13, r12);
        final b r16 = b.f('_');
        final String r17 = "UPPER_UNDERSCORE";
        final int r18 = 4;
        UPPER_UNDERSCORE = new AnonymousClass5(r17, r18, r16, r8);
        $VALUES = $values();
    }

    private CaseFormat(String r1, int r2, b r3, String r4) {
        super(r1, r2);
        this.wordBoundary = r3;
        this.wordSeparator = r4;
    }

    /* synthetic */ CaseFormat(String r1, int r2, b r3, String r4, AnonymousClass1 r5) {
        this(r1, r2, r3, r4);
    }

    static /* synthetic */ String access$100(String r0) {
        return firstCharOnlyToUpper(r0);
    }

    private static String firstCharOnlyToUpper(String r3) {
        if (r3.isEmpty() == true) goto L7;
        char r0 = a.d(r3.charAt(0));
        String r4 = a.c(r3.substring(1));
        StringBuilder r1 = new StringBuilder(String.valueOf(r4).length() + 1);
        r1.append(r0);
        r1.append(r4);
        return r1.toString();
    L7:
        return r3;
    }

    public static CaseFormat valueOf(String r1) {
        return (CaseFormat) Enum.valueOf(CaseFormat.class, r1);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[]) $VALUES.clone();
    }

    String convert(CaseFormat r7, String r8) {
        StringBuilder r1 = null;
        int r2 = 0;
        int r3 = -1;
    L3:
        r3 = this.wordBoundary.e(r8, r3 + 1);
        if (r3 == (-1)) goto L9;
        if (r2 != 0) goto L7;
        r1 = new StringBuilder(r8.length() + (r7.wordSeparator.length() * 4));
        String r4 = r7.normalizeFirstWord(r8.substring(r2, r3));
    L8:
        r1.append(r4);
        r1.append(r7.wordSeparator);
        r2 = this.wordSeparator.length() + r3;
        goto L3
    L7:
        Objects.requireNonNull(r1);
        r4 = r7.normalizeWord(r8.substring(r2, r3));
        goto L8
    L9:
        if (r2 == 0) goto L16;
        Objects.requireNonNull(r1);
        r1.append(r7.normalizeWord(r8.substring(r2)));
        return r1.toString();
    L16:
        return r7.normalizeFirstWord(r8);
    }

    public Converter<String, String> converterTo(CaseFormat r2) {
        return new StringConverter(this, r2);
    }

    String normalizeFirstWord(String r1) {
        return normalizeWord(r1);
    }

    abstract String normalizeWord(String r1);

    public final String to(CaseFormat r1, String r2) {
        o.p(r1);
        o.p(r2);
        if (r1 != this) goto L6;
        return r2;
    L6:
        return convert(r1, r2);
    }
}
