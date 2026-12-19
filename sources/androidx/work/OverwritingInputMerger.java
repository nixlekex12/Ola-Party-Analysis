package androidx.work;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends h {
    public OverwritingInputMerger() {
    }

    @Override // androidx.work.h
    @NonNull
    public d b(@NonNull List<d> r4) {
        d.a r0 = new d.a();
        HashMap r1 = new HashMap();
        Iterator<d> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r1.putAll(r5.next().h());
        goto L4
    L6:
        r0.d(r1);
        return r0.a();
    }
}
