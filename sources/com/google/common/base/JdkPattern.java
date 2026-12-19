package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class JdkPattern extends e implements Serializable {
    private static final long serialVersionUID = 0;
    private final Pattern pattern;

    private static final class a extends d {
        final Matcher a;

        a(Matcher r1) {
            this.a = (Matcher) o.p(r1);
        }

        @Override // com.google.common.base.d
        public boolean a() {
            return this.a.find();
        }
    }

    JdkPattern(Pattern r1) {
        this.pattern = (Pattern) o.p(r1);
    }

    @Override // com.google.common.base.e
    public int flags() {
        return this.pattern.flags();
    }

    @Override // com.google.common.base.e
    public d matcher(CharSequence r3) {
        return new a(this.pattern.matcher(r3));
    }

    @Override // com.google.common.base.e
    public String pattern() {
        return this.pattern.pattern();
    }

    @Override // com.google.common.base.e
    public String toString() {
        return this.pattern.toString();
    }
}
