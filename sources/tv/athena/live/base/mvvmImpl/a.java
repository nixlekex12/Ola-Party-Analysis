package tv.athena.live.base.mvvmImpl;

import android.util.Log;
import tv.athena.live.base.arch.b;
import tv.athena.live.base.arch.c;
import tv.athena.live.base.arch.d;
import tv.athena.live.base.manager.g;

/* JADX INFO: loaded from: classes12.dex */
public abstract class a<API extends b, V extends c, VM extends d> implements tv.athena.live.base.arch.a {
    protected tv.athena.live.base.manager.d a;
    protected g b;
    protected V c;
    protected VM d;
    private API e;

    public a() {
    }

    @Override // tv.athena.live.base.arch.a
    public void b(tv.athena.live.base.manager.d r2, androidx.collection.a r3) {
        this.a = r2;
        this.b = r2.c();
        this.e = (API) g();
        this.c = (V) h();
        VM r4 = (VM) i();
        this.d = r4;
        V r0 = this.c;
        if (r0 == null) goto L6;
        r0.b(r4);
        this.c.a(r3);
        return;
    }

    public tv.athena.live.base.manager.d c() {
        return this.a;
    }

    public g d() {
        return this.b;
    }

    public V e() {
        return this.c;
    }

    public VM f() {
        return this.d;
    }

    protected abstract API g();

    @Override // tv.athena.live.base.arch.a
    public API getApi() {
        return this.e;
    }

    protected abstract V h();

    protected abstract VM i();

    @Override // tv.athena.live.base.arch.e
    public void onCreate() {
        Log.i("MvvmComponent", getClass().getName() + " onCreate");
    }

    @Override // tv.athena.live.base.arch.e
    public void onDestroy() {
        Log.i("MvvmComponent", getClass().getName() + " onDestroy");
    }

    @Override // tv.athena.live.base.arch.e
    public void onPause() {
        Log.i("MvvmComponent", getClass().getName() + " onPause");
    }

    @Override // tv.athena.live.base.arch.e
    public void onResume() {
        Log.i("MvvmComponent", getClass().getName() + " onResume");
    }

    @Override // tv.athena.live.base.arch.e
    public void onStart() {
        Log.i("MvvmComponent", getClass().getName() + " onStart");
    }

    @Override // tv.athena.live.base.arch.e
    public void onStop() {
        Log.i("MvvmComponent", getClass().getName() + " onStop");
    }
}
