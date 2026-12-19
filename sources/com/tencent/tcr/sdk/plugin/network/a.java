package com.tencent.tcr.sdk.plugin.network;

import androidx.annotation.NonNull;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.e;
import com.android.volley.h;
import com.android.volley.i;
import com.android.volley.toolbox.n;
import com.tencent.component.utils.d;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class a extends n {

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.plugin.network.a$a, reason: collision with other inner class name */
    public class C0627a implements i.a {
        public final /* synthetic */ RequestQueue a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;
        public final /* synthetic */ i.b d;
        public final /* synthetic */ i.a e;

        public C0627a(RequestQueue r1, int r2, String r3, i.b r4, i.a r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.android.volley.i.a
        public void onErrorResponse(@NonNull VolleyError r7) {
            if (a.a(this.a, this.b, r7.networkResponse, this.c, this.d, this.e) == true) goto L6;
            this.e.onErrorResponse(r7);
            return;
        }
    }

    public a(@NonNull RequestQueue r8, int r9, String r10, i.b<String> r11, @NonNull i.a r12) {
        super(r9, r10, r11, new C0627a(r8, r9, r10, r11, r12));
        setShouldCache(false);
    }

    public static boolean a(RequestQueue r10, int r11, h r12, String r13, i.b r14, i.a r15) {
        if (r12 != null) goto L6;
    L15:
        return false;
    L6:
        if (r12.a != 302) goto L15;
        List<e> r16 = r12.d;
        if (r16 == null) goto L15;
        Iterator<e> r17 = r16.iterator();
    L11:
        if (r17.hasNext() == false) goto L15;
        e r2 = r17.next();
        if (r2.a().equals("Location") == false) goto L11;
        String r7 = r2.b();
        d.a("RedirectStringRequest", String.format(Locale.ENGLISH, "redirect to:%s old url:%s ", new Object[]{r7, r13}));
        r10.a(new a(r10, r11, r7, r14, r15));
        return true;
    }
}
