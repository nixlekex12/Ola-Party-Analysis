package com.iab.omid.library.tradplus.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.tradplus.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private static final Pattern b = null;
    private final List<e> a;

    static {
        b = Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    public f() {
        this.a = new ArrayList();
    }

    private void a(View r2) {
        if (r2 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("FriendlyObstruction is null");
    }

    private void a(String r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() > 50) goto L11;
        if (b.matcher(r3).matches() == false) goto L9;
        return;
    L9:
        throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
    L11:
        throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
    }

    private e b(View r4) {
        Iterator<e> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        e r1 = r0.next();
        if (r1.c().get() != r4) goto L4;
        return r1;
    L8:
        return null;
    }

    public List<e> a() {
        return this.a;
    }

    public void a(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        a(r3);
        a(r5);
        if (b(r3) != null) goto L6;
        this.a.add(new e(r3, r4, r5));
        return;
    }

    public void b() {
        this.a.clear();
    }

    public void c(View r2) {
        a(r2);
        e r3 = b(r2);
        if (r3 == null) goto L6;
        this.a.remove(r3);
        return;
    }
}
