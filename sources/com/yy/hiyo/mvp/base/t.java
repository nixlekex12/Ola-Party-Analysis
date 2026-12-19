package com.yy.hiyo.mvp.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.h0;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class t extends f0 {
    private final ConcurrentHashMap<String, e> c;
    private final ArrayList<b> d;

    @NonNull
    private final h e;

    @NonNull
    private final h0 f;

    @Nullable
    private Map<Class<? extends d0>, Class<? extends d0>> g;
    private Function1<d0, Unit> h;

    static class a implements f0.b {
        a() {
        }

        @Override // androidx.lifecycle.f0.b
        @NonNull
        public <T extends d0> T create(@NonNull Class<T> r5) {
            boolean r0 = com.yy.base.g.a;     // Catch: Exception -> L7
            Constructor<T> r1 = r5.getDeclaredConstructor(new Class[0]);     // Catch: Exception -> L7
            if (r1.isAccessible() == true) goto L5;
            r1.setAccessible(true);     // Catch: Exception -> L7
        L5:
            return r1.newInstance(new Object[0]);
        L7:
            e = move-exception;
            throw new RuntimeException("PresenterProvider 创建 presenter异常，class " + r5, e);
        }
    }

    public interface b {
        void a(e r1);
    }

    public t(@NotNull h r2, @NonNull h0 r3, @Nullable f0.b r4) {
        if (r4 != null) goto L4;
        r4 = new a();
    L4:
        super(r3, r4);
        this.c = new ConcurrentHashMap();
        this.d = new ArrayList(2);
        this.e = r2;
        this.f = r3;
        com.yy.base.logger.m.l("PresenterProvider", "new %s", new Object[]{this});
    }

    private static <T extends d0> void e(h r3, @NonNull String r4, Class<T> r5) {
        if (r3.isDestroy() == false) goto L6;
        com.yy.base.logger.m.e("PresenterProvider", new IllegalStateException(p1.o("get presenter, context is destroy, context %s,  name: %s, class: %s", new Object[]{r3, r4, r5})));
        return;
    }

    private static <T extends d0> void f(@NonNull String r3, Class<T> r4, T r5) {
        if ((r5 instanceof BasePresenter) == true) goto L5;
        return;
    L5:
        if (((BasePresenter) r5).isInited() == false) goto L8;
        return;
    L8:
        throw new IllegalStateException(String.format("PresenterProvider, presenter 还没初始化, key %s, class %s, instance %s", new Object[]{r3, r4, r5}));
    }

    private <T extends d0> Class<T> h(@NonNull Class<T> r5) {
        Map<Class<? extends d0>, Class<? extends d0>> r0 = this.g;
        if (r0 == null) goto L5;
        Class<? extends d0> r1 = r0.get(r5);
    L6:
        if (r1 != null) goto L8;
        return r5;
    L8:
        if (r5.isAssignableFrom(r1) == false) goto L11;
        return (Class<T>) r1;
    L11:
        throw new IllegalArgumentException(String.format("getTargetClass, clazz: %s, is not AssignableFrom, interceptClass: %s", new Object[]{r5, r1}));
    L5:
        r1 = null;
        goto L6
    }

    private boolean i() {
        return d1.g("enableclearpresenter", true);
    }

    private void m(d0 r2) {
        Function1<d0, Unit> r0 = this.h;
        if (r0 == null) goto L6;
        r0.invoke(r2);
        return;
    }

    @Override // androidx.lifecycle.f0
    @NonNull
    public <T extends d0> T b(@NonNull String r5, @NonNull Class<T> r6) {
        Class<T> r0 = h(r6);
        if (Objects.equals(r0.getCanonicalName(), r6.getCanonicalName()) == false) goto L5;
        BasePresenter r7 = (T) super.b(r5, r0);
        if (this.c.containsValue(r7) == false) goto L9;
    L17:
        f(r5, r0, r7);
        return r7;
    L9:
        if ((r7 instanceof e) == false) goto L17;
        e(this.e, r5, r0);
        BasePresenter r2 = r7;
        this.c.put(r5, r2);
        if ((r7 instanceof BasePresenter) == false) goto L13;
        m(r7);
        r7.onInit(this.e);
    L13:
        Iterator<b> r1 = this.d.iterator();
    L15:
        if (r1.hasNext() == false) goto L17;
        r1.next().a(r2);
        goto L15
    L5:
        return (T) super.a(r0);
    }

    public void c(@Nullable b r2) {
        this.d.add(r2);
    }

    public void d(Map<Class<? extends d0>, Class<? extends d0>> r2) {
        if (this.g != null) goto L5;
        this.g = new HashMap();
    L5:
        this.g.putAll(r2);
    }

    public List<e> g() {
        return Collections.unmodifiableList(new ArrayList(this.c.values()));
    }

    public void j() {
        if (com.yy.base.env.l.E() == false) goto L5;
        com.yy.base.logger.m.l("PresenterProvider", "onDestroy %s, list %s", new Object[]{this, this.c.values()});
    L5:
        Iterator<e> r0 = this.c.values().iterator();
    L7:
        if (r0.hasNext() == false) goto L22;
        e r5 = r0.next();
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("PresenterProvider", "onDestroy presenter %s", new Object[]{r5, e});
        if (com.yy.base.g.f == true) goto L21;
        if (com.yy.base.utils.g.e() == false) goto L7;
    L21:
        throw e;
    L10:
        if ((r5 instanceof BasePresenter) == false) goto L7;
        if (((BasePresenter) r5).isDestroyed() == true) goto L7;
        ((BasePresenter) r5).onDestroy();     // Catch: Exception -> L15
        goto L7
    }

    public void k() {
        if (i() == false) goto L6;
        com.yy.base.logger.m.l("PresenterProvider", "onFinalExit %s,presenter size %d", new Object[]{this, Integer.valueOf(this.c.size())});
        this.f.a();
        this.c.clear();
        return;
    }

    public void l(Function1<d0, Unit> r1) {
        this.h = r1;
    }

    public void n(@NonNull Map<Class<? extends d0>, Class<? extends d0>> r5) {
        if (this.g != null) goto L5;
    L9:
        this.g = r5;
        return;
    L5:
        if (com.yy.base.g.f == false) goto L9;
        throw new IllegalArgumentException(String.format("不可以重复设置 IPresenterClassInterceptor: current %s, new: %s", new Object[]{this.g, r5}));
    }
}
