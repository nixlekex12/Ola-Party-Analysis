package com.zing.zalo.zalosdk.auth.internal;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.oauth.model.LoginResponse;

/* JADX INFO: loaded from: classes10.dex */
public class c extends Fragment {
    protected a a;

    public interface a {
        void a();

        void a(LoginResponse r1);

        void a(String r1);

        void b(LoginResponse r1);
    }

    public c() {
    }

    protected void a() {
        a r0 = this.a;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    protected void a(LoginResponse r2) {
        a r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    protected void a(String r2) {
        a r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    protected void b(LoginResponse r2) {
        a r0 = this.a;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context r2) {
        super.onAttach(r2);
        this.a = (a) r2;     // Catch: ClassCastException -> L5
        return;
    L5:
        Log.e(r2.getClass().getSimpleName() + " must implement " + a.class.getSimpleName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.a = null;
    }
}
