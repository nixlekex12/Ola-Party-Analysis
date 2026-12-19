package org.apache.commons.lang3.exception;

import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes10.dex */
public interface a {
    a addContextValue(String r1, Object r2);

    List<Pair<String, Object>> getContextEntries();

    Set<String> getContextLabels();

    List<Object> getContextValues(String r1);

    Object getFirstContextValue(String r1);

    String getFormattedExceptionMessage(String r1);

    a setContextValue(String r1, Object r2);
}
