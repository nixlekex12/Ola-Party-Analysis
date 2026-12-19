package com.iab.omid.library.bytedance2.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.bytedance2.walking.async.d;
import com.iab.omid.library.bytedance2.walking.async.e;
import com.iab.omid.library.bytedance2.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b implements com.iab.omid.library.bytedance2.walking.async.b.InterfaceC0542b {
    private JSONObject a;
    private final com.iab.omid.library.bytedance2.walking.async.c b;

    public b(com.iab.omid.library.bytedance2.walking.async.c r1) {
        this.b = r1;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b.InterfaceC0542b
    @VisibleForTesting
    public JSONObject a() {
        return this.a;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b.InterfaceC0542b
    @VisibleForTesting
    public void a(JSONObject r1) {
        this.a = r1;
    }

    public void a(JSONObject r9, HashSet<String> r10, long r11) {
        this.b.b(new e(this, r10, r9, r11));
    }

    public void b() {
        this.b.b(new d(this));
    }

    public void b(JSONObject r9, HashSet<String> r10, long r11) {
        this.b.b(new f(this, r10, r9, r11));
    }
}
