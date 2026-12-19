package androidx.activity.result.contract;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a<String[], Map<String, Boolean>> {
    public b() {
    }

    @NonNull
    static Intent e(@NonNull String[] r2) {
        return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", r2);
    }

    @Override // androidx.activity.result.contract.a
    @NonNull
    public /* bridge */ /* synthetic */ Intent a(@NonNull Context r1, @NonNull String[] r2) {
        return d(r1, r2);
    }

    @Override // androidx.activity.result.contract.a
    @Nullable
    public /* bridge */ /* synthetic */ a.C0020a<Map<String, Boolean>> b(@NonNull Context r1, @Nullable String[] r2) {
        return f(r1, r2);
    }

    @Override // androidx.activity.result.contract.a
    @NonNull
    public /* bridge */ /* synthetic */ Map<String, Boolean> c(int r1, @Nullable Intent r2) {
        return g(r1, r2);
    }

    @NonNull
    public Intent d(@NonNull Context r1, @NonNull String[] r2) {
        return e(r2);
    }

    @Nullable
    public a.C0020a<Map<String, Boolean>> f(@NonNull Context r10, @Nullable String[] r11) {
        if (r11 == null) goto L22;
        if (r11.length == 0) goto L22;
        androidx.collection.a r0 = new androidx.collection.a();
        int r1 = r11.length;
        int r4 = 0;
        boolean r5 = true;
    L7:
        if (r4 >= r1) goto L16;
        String r6 = r11[r4];
        if (ContextCompat.checkSelfPermission(r10, r6) != 0) goto L11;
        boolean r7 = true;
    L12:
        r0.put(r6, Boolean.valueOf(r7));
        if (r7 == true) goto L15;
        r5 = false;
    L15:
        r4 = r4 + 1;
        goto L7
    L11:
        r7 = false;
        goto L12
    L16:
        if (r5 == true) goto L18;
        return null;
    L18:
        return new a.C0020a(r0);
    L22:
        return new a.C0020a(Collections.emptyMap());
    }

    @NonNull
    public Map<String, Boolean> g(int r7, @Nullable Intent r8) {
        if (r7 != (-1)) goto L5;
        if (r8 == null) goto L8;
        String[] r9 = r8.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] r10 = r8.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (r10 == null) goto L22;
        if (r9 == null) goto L22;
        HashMap r0 = new HashMap();
        int r1 = r9.length;
        int r3 = 0;
    L14:
        if (r3 >= r1) goto L20;
        String r4 = r9[r3];
        if (r10[r3] != 0) goto L18;
        boolean r5 = true;
    L19:
        r0.put(r4, Boolean.valueOf(r5));
        r3 = r3 + 1;
        goto L14
    L18:
        r5 = false;
        goto L19
    L20:
        return r0;
    L22:
        return Collections.emptyMap();
    L8:
        return Collections.emptyMap();
    L5:
        return Collections.emptyMap();
    }
}
