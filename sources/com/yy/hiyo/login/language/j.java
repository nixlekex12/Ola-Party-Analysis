package com.yy.hiyo.login.language;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes8.dex */
class j extends YYRelativeLayout {
    private b a;
    private YYTextView b;
    private YYFrameLayout c;
    private YYTextView d;
    private YYTextView f;

    static /* synthetic */ class a {
    }

    public static final class b {
        private FragmentActivity a;
        private boolean b;
        private boolean c;
        private View d;
        private String e;
        private String f;
        private boolean g;
        private Runnable h;
        private Runnable i;
        private com.yy.hiyo.login.language.a j;

        private b(FragmentActivity r1) {
            this.a = r1;
        }

        /* synthetic */ b(FragmentActivity r1, a r2) {
            this(r1);
        }

        static /* synthetic */ String a(b r0) {
            return r0.e;
        }

        static /* synthetic */ View b(b r0) {
            return r0.d;
        }

        static /* synthetic */ com.yy.hiyo.login.language.a c(b r0) {
            return r0.j;
        }

        static /* synthetic */ Runnable d(b r0) {
            return r0.h;
        }

        static /* synthetic */ boolean e(b r0) {
            return r0.b;
        }

        static /* synthetic */ String f(b r0) {
            return r0.f;
        }

        static /* synthetic */ boolean g(b r0) {
            return r0.c;
        }

        static /* synthetic */ b h(b r0, com.yy.hiyo.login.language.a r1) {
            return r0.l(r1);
        }

        static /* synthetic */ Runnable i(b r0) {
            return r0.i;
        }

        private b l(com.yy.hiyo.login.language.a r1) {
            this.j = r1;
            return this;
        }

        public j j() {
            j r0 = new j(this.a, null);
            j.U(r0, this);
            return r0;
        }

        public b k(View r1) {
            this.d = r1;
            return this;
        }

        public b m(boolean r1) {
            this.g = r1;
            return this;
        }

        public b n(boolean r1) {
            this.c = r1;
            return this;
        }

        public b o(boolean r1) {
            this.b = r1;
            return this;
        }

        public b p(@StringRes int r1) {
            return q(x0.k(r1));
        }

        public b q(String r1) {
            this.f = r1;
            return this;
        }

        public b r(Runnable r2) {
            o(true);
            this.h = r2;
            return this;
        }

        public b s(@StringRes int r1) {
            return t(x0.k(r1));
        }

        public b t(String r1) {
            this.e = r1;
            return this;
        }
    }

    private j(Context r1) {
        super(r1);
    }

    /* synthetic */ j(Context r1, a r2) {
        this(r1);
    }

    public static /* synthetic */ void S(j r0, View r1) {
        r0.W(r1);
    }

    public static /* synthetic */ void T(j r0, View r1) {
        r0.X(r1);
    }

    static /* synthetic */ void U(j r0, b r1) {
        r0.Z(r1);
    }

    private /* synthetic */ void W(View r1) {
        if (b.d(this.a) == null) goto L5;
        b.d(this.a).run();
    L5:
        b.c(this.a).dismiss();
    }

    private /* synthetic */ void X(View r1) {
        if (b.i(this.a) == null) goto L5;
        b.i(this.a).run();
    L5:
        b.c(this.a).dismiss();
    }

    public static b Y(@Nonnull FragmentActivity r2, com.yy.hiyo.login.language.a r3) {
        return b.h(new b(r2, null), r3).o(true).n(true);
    }

    private void Z(b r1) {
        this.a = r1;
        V(null);
    }

    private void initView() {
        this.b = (YYTextView) findViewById(R.id.title);
        this.c = (YYFrameLayout) findViewById(R.id.container);
        this.d = (YYTextView) findViewById(R.id.btn_ok);
        this.f = (YYTextView) findViewById(R.id.btn_cancel);
        this.b.setText(b.a(this.a));
        if (b.b(this.a) == null) goto L6;
        this.c.addView(b.b(this.a));
    L6:
        if (b.e(this.a) == false) goto L9;
        this.d.setVisibility(0);
        this.d.setText(b.f(this.a));
        this.d.setOnClickListener(new h(this));
    L9:
        if (b.g(this.a) == false) goto L12;
        this.f.setVisibility(0);
        this.f.setOnClickListener(new i(this));
        return;
    }

    public void V(@Nullable AttributeSet r2) {
        View.inflate(getContext(), R.layout.hago_common_dialog_view, this);
        initView();
    }
}
