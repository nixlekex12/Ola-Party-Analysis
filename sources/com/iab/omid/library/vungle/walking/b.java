package com.iab.omid.library.vungle.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.vungle.walking.async.d;
import com.iab.omid.library.vungle.walking.async.e;
import com.iab.omid.library.vungle.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b implements com.iab.omid.library.vungle.walking.async.b.InterfaceC0554b {
    private JSONObject a;
    private final com.iab.omid.library.vungle.walking.async.c b;

    public b(com.iab.omid.library.vungle.walking.async.c r1) {
        this.b = r1;
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.InterfaceC0554b
    @VisibleForTesting
    public JSONObject a() {
        return this.a;
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.InterfaceC0554b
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
