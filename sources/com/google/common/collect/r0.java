package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.lang.Comparable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@GwtIncompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public interface r0<K extends Comparable, V> {
    Map<Range<K>, V> asMapOfRanges();
}
