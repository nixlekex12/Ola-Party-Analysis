package com.yy.hiyo.camera.base.ablum_select.mulitablumselect;

import android.app.Activity;
import android.os.Bundle;
import android.os.Message;
import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.permission.helper.e;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private Set<MimeType> a;
    private int b;
    private int c;
    private Activity d;
    private int e;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private AlbumConfig k;

    class a implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ c a;
        final /* synthetic */ b b;

        a(b r1, c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r3) {
            ToastUtils.q(b.d(this.b), x0.k(R.string.toast_no_camera_permission), 0);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r4) {
            b r5 = this.b;
            b.h(r5, b.g(r5)).a(new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.impl.a()).g(b.f(this.b)).c(b.e(this.b)).b(b.b(this.b)).d(true).f(b.a(this.b)).e(true);
            Message r6 = Message.obtain();
            r6.what = com.yy.hiyo.camera.base.ablum_select.a.a;
            r6.obj = this.a;
            Bundle r0 = new Bundle();
            r0.putBoolean("disable_channel_mini", b.i(this.b));
            r0.putInt("Media_Mode", b.j(this.b));
            r0.putInt("Show_Type", b.k(this.b));
            r0.putInt(RemoteMessageConst.FROM, b.l(this.b));
            r0.putSerializable("config", b.c(this.b));
            r6.setData(r0);
            v.r().v(r6);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b$b, reason: collision with other inner class name */
    public interface InterfaceC1194b extends c {
        com.yy.yylite.commonbase.hiido.a ga();
    }

    public interface c {
        void g0(List<String> r1);
    }

    private b(Activity r2) {
        this.a = MimeType.ofImage();
        this.b = 4;
        this.c = 1;
        this.e = Integer.MAX_VALUE;
        this.f = false;
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.d = r2;
    }

    static /* synthetic */ boolean a(b r0) {
        return r0.j;
    }

    static /* synthetic */ int b(b r0) {
        return r0.e;
    }

    static /* synthetic */ AlbumConfig c(b r0) {
        return r0.k;
    }

    static /* synthetic */ Activity d(b r0) {
        return r0.d;
    }

    static /* synthetic */ int e(b r0) {
        return r0.c;
    }

    static /* synthetic */ int f(b r0) {
        return r0.b;
    }

    static /* synthetic */ Set g(b r0) {
        return r0.a;
    }

    static /* synthetic */ SelectionCreator h(b r0, Set r1) {
        return r0.n(r1);
    }

    static /* synthetic */ boolean i(b r0) {
        return r0.f;
    }

    static /* synthetic */ int j(b r0) {
        return r0.h;
    }

    static /* synthetic */ int k(b r0) {
        return r0.g;
    }

    static /* synthetic */ int l(b r0) {
        return r0.i;
    }

    private SelectionCreator n(Set<MimeType> r2) {
        return o(r2, true);
    }

    private SelectionCreator o(Set<MimeType> r2, boolean r3) {
        return new SelectionCreator(this, r2, r3);
    }

    public static b s(Activity r1) {
        return new b(r1);
    }

    public void m(c r3) {
        e.L(this.d, null, new a(this, r3));
    }

    public b p(AlbumConfig r1) {
        this.k = r1;
        return this;
    }

    public b q(boolean r1) {
        this.f = r1;
        return this;
    }

    public b r(int r1) {
        this.i = r1;
        return this;
    }

    public b t(int r3) {
        if (r3 >= 1) goto L5;
    L7:
        this.c = 1;
    L8:
        return this;
    L5:
        if (r3 > 9) goto L7;
        this.c = r3;
        goto L8
    }

    public b u(Set<MimeType> r1) {
        if (r1 == null) goto L4;
        this.a = r1;
    L4:
        return this;
    }

    public b v(int r1) {
        if (r1 <= 0) goto L4;
        this.e = r1;
    L4:
        return this;
    }

    public b w(int r1) {
        this.h = r1;
        return this;
    }

    public b x(int r1) {
        this.g = r1;
        return this;
    }

    public b y(boolean r1) {
        this.j = r1;
        return this;
    }

    public b z(int r2) {
        if (r2 >= 1) goto L5;
    L7:
        return this;
    L5:
        if (r2 > 5) goto L7;
        this.b = r2;
        goto L7
    }
}
