package com.google.android.gms.internal.common;

import com.google.errorprone.annotations.DoNotCall;
import java.util.ListIterator;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: classes3.dex */
@NullMarked
public abstract class zzak extends zzaj implements ListIterator {
    protected zzak() {
    }

    @Override // java.util.ListIterator
    @DoNotCall
    @Deprecated
    public final void add(Object r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @DoNotCall
    @Deprecated
    public final void set(Object r1) {
        throw new UnsupportedOperationException();
    }
}
