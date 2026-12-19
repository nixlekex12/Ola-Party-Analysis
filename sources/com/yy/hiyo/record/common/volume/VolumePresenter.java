package com.yy.hiyo.record.common.volume;

import androidx.lifecycle.t;
import com.yy.base.logger.m;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class VolumePresenter extends BasePresenter<h> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final t<Integer> a;

    @NotNull
    private final t<Integer> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public VolumePresenter() {
        this.a = new t();
        this.b = new t();
    }

    @NotNull
    public final t<Integer> Xe() {
        return this.b;
    }

    @NotNull
    public final t<Integer> Ye() {
        return this.a;
    }

    public final void Ze(int r4, int r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append(' ');
        r0.append(r4);
        r0.append(' ');
        r0.append(r5);
        m.l("VolumePresenter", r0.toString(), new Object[0]);
        this.a.q(Integer.valueOf(r4));
        this.b.q(Integer.valueOf(r5));
    }

    public final void af(int r2) {
        this.b.q(Integer.valueOf(r2));
    }

    public final void bf(int r2) {
        this.a.q(Integer.valueOf(r2));
    }
}
