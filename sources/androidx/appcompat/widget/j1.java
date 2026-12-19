package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.RestrictTo;
import androidx.core.view.e3;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface j1 {
    boolean a();

    boolean b();

    boolean c();

    void collapseActionView();

    boolean d();

    void e(Menu r1, androidx.appcompat.view.menu.l.a r2);

    void f();

    boolean g();

    Context getContext();

    CharSequence getTitle();

    boolean h();

    void i(int r1);

    int j();

    void k();

    void l(boolean r1);

    void m();

    int n();

    void o();

    void p(Drawable r1);

    Menu q();

    e3 r(int r1, long r2);

    ViewGroup s();

    void setBackgroundDrawable(Drawable r1);

    void setIcon(int r1);

    void setIcon(Drawable r1);

    void setTitle(CharSequence r1);

    void setVisibility(int r1);

    void setWindowCallback(Window.Callback r1);

    void setWindowTitle(CharSequence r1);

    void t(boolean r1);

    void u(a2 r1);

    void v(int r1);

    void w(androidx.appcompat.view.menu.l.a r1, androidx.appcompat.view.menu.f.a r2);
}
