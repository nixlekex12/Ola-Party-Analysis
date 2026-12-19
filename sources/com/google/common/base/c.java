package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class c {

    @GwtIncompatible
    public static final Charset a = null;
    public static final Charset b = null;
    public static final Charset c = null;

    @GwtIncompatible
    public static final Charset d = null;

    @GwtIncompatible
    public static final Charset e = null;

    @GwtIncompatible
    public static final Charset f = null;

    static {
        a = Charset.forName("US-ASCII");
        b = Charset.forName("ISO-8859-1");
        c = Charset.forName("UTF-8");
        d = Charset.forName("UTF-16BE");
        e = Charset.forName("UTF-16LE");
        f = Charset.forName("UTF-16");
    }
}
