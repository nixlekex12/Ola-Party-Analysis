package tv.athena.live.base.manager;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.m;
import java.util.Iterator;
import java.util.List;
import tv.athena.live.api.ILivePlatformService;
import tv.athena.live.api.ILogDelegate;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public class ActivityComponentManager extends g implements m {
    private FragmentActivity f;
    private boolean g;

    public ActivityComponentManager() {
    }

    private boolean f() {
        FragmentActivity r0 = this.f;
        if (r0 != null) goto L5;
        return false;
    L5:
        if ((r0 instanceof FragmentActivity) == true) goto L7;
        return false;
    L7:
        if (r0.isFinishing() == false) goto L9;
    L10:
        return true;
    L9:
        if (this.f.isDestroyed() == true) goto L10;
        return false;
    }

    public void e(FragmentActivity r3, Bundle r4, Long r5, Long r6, List<String> r7) {
        ILogDelegate r8 = ((ILivePlatformService) tv.athena.core.axis.a.a.a(ILivePlatformService.class)).getLivePlatformConfig().getLogDelegate();
        if (r8 == null) goto L5;
        r8.i("ActivityComponentManage", "ActivityComponentManager initComponent activity " + r3 + " ; sid " + r5 + " ; myUid " + r6);
    L5:
        this.f = r3;
        this.b.f(r3);
        this.a.n(r6.longValue());
        this.a.p(r5.longValue());
        this.b.h(this);
        this.b.g(this.a);
        c r9 = new c();
        Iterator<String> r10 = r7.iterator();
    L7:
        if (r10.hasNext() == false) goto L9;
        r9.a(r10.next());
        goto L7
    L9:
        d(r9.c());
        tv.athena.live.basesdk.thunderblotwrapper.e.h.a(this);
        c();
        r3.getLifecycle().a(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        Iterator<Class<? extends tv.athena.live.base.arch.a>> r0 = this.c.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Class<? extends tv.athena.live.base.arch.a> r1 = r0.next();
        tv.athena.live.base.arch.a r2 = this.c.get(r1);
        if (r2 == null) goto L4;
        r2.onCreate();
        goto L4
    L8:
        this.g = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        if (this.g == false) goto L5;
        return;
    L5:
        Iterator<Class<? extends tv.athena.live.base.arch.a>> r0 = this.c.keySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        Class<? extends tv.athena.live.base.arch.a> r1 = r0.next();
        tv.athena.live.base.arch.a r2 = this.c.get(r1);
        if (r2 == null) goto L7;
        r2.onDestroy();
        goto L7
    L11:
        this.g = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        Iterator<Class<? extends tv.athena.live.base.arch.a>> r0 = this.c.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        Class<? extends tv.athena.live.base.arch.a> r1 = r0.next();
        tv.athena.live.base.arch.a r2 = this.c.get(r1);
        if (r2 == null) goto L4;
        r2.onPause();
        goto L4
    L9:
        if (f() == false) goto L17;
        onDestroy();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        Iterator<Class<? extends tv.athena.live.base.arch.a>> r0 = this.c.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Class<? extends tv.athena.live.base.arch.a> r1 = r0.next();
        tv.athena.live.base.arch.a r2 = this.c.get(r1);
        if (r2 == null) goto L4;
        r2.onResume();
        goto L4
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        Iterator<Class<? extends tv.athena.live.base.arch.a>> r0 = this.c.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Class<? extends tv.athena.live.base.arch.a> r1 = r0.next();
        tv.athena.live.base.arch.a r2 = this.c.get(r1);
        if (r2 == null) goto L4;
        r2.onStart();
        goto L4
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        Iterator<Class<? extends tv.athena.live.base.arch.a>> r0 = this.c.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Class<? extends tv.athena.live.base.arch.a> r1 = r0.next();
        tv.athena.live.base.arch.a r2 = this.c.get(r1);
        if (r2 == null) goto L4;
        r2.onStop();
        goto L4
    }
}
