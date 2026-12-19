package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.ArrayRes;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class b extends g {
    final AlertController a;

    public static class a {
        private final AlertController.f P;
        private final int mTheme;

        public a(@NonNull Context r2) {
            this(r2, b.c(r2, 0));
        }

        public a(@NonNull Context r4, @StyleRes int r5) {
            this.P = new AlertController.f(new ContextThemeWrapper(r4, b.c(r4, r5)));
            this.mTheme = r5;
        }

        @NonNull
        public b create() {
            b r0 = new b(this.P.a, this.mTheme);
            this.P.a(r0.a);
            r0.setCancelable(this.P.r);
            if (this.P.r == false) goto L5;
            r0.setCanceledOnTouchOutside(true);
        L5:
            r0.setOnCancelListener(this.P.s);
            r0.setOnDismissListener(this.P.t);
            DialogInterface.OnKeyListener r1 = this.P.u;
            if (r1 == null) goto L8;
            r0.setOnKeyListener(r1);
        L8:
            return r0;
        }

        @NonNull
        public Context getContext() {
            return this.P.a;
        }

        public a setAdapter(ListAdapter r2, DialogInterface.OnClickListener r3) {
            AlertController.f r0 = this.P;
            r0.w = r2;
            r0.x = r3;
            return this;
        }

        public a setCancelable(boolean r2) {
            this.P.r = r2;
            return this;
        }

        public a setCursor(Cursor r2, DialogInterface.OnClickListener r3, String r4) {
            AlertController.f r0 = this.P;
            r0.K = r2;
            r0.L = r4;
            r0.x = r3;
            return this;
        }

        public a setCustomTitle(@Nullable View r2) {
            this.P.g = r2;
            return this;
        }

        public a setIcon(@DrawableRes int r2) {
            this.P.c = r2;
            return this;
        }

        public a setIcon(@Nullable Drawable r2) {
            this.P.d = r2;
            return this;
        }

        public a setIconAttribute(@AttrRes int r4) {
            TypedValue r0 = new TypedValue();
            this.P.a.getTheme().resolveAttribute(r4, r0, true);
            AlertController.f r5 = this.P;
            r5.c = r0.resourceId;
            return this;
        }

        @Deprecated
        public a setInverseBackgroundForced(boolean r2) {
            this.P.N = r2;
            return this;
        }

        public a setItems(@ArrayRes int r3, DialogInterface.OnClickListener r4) {
            AlertController.f r0 = this.P;
            r0.v = r0.a.getResources().getTextArray(r3);
            this.P.x = r4;
            return this;
        }

        public a setItems(CharSequence[] r2, DialogInterface.OnClickListener r3) {
            AlertController.f r0 = this.P;
            r0.v = r2;
            r0.x = r3;
            return this;
        }

        public a setMessage(@StringRes int r3) {
            AlertController.f r0 = this.P;
            r0.h = r0.a.getText(r3);
            return this;
        }

        public a setMessage(@Nullable CharSequence r2) {
            this.P.h = r2;
            return this;
        }

        public a setMultiChoiceItems(@ArrayRes int r3, boolean[] r4, DialogInterface.OnMultiChoiceClickListener r5) {
            AlertController.f r0 = this.P;
            r0.v = r0.a.getResources().getTextArray(r3);
            AlertController.f r6 = this.P;
            r6.f802J = r5;
            r6.F = r4;
            r6.G = true;
            return this;
        }

        public a setMultiChoiceItems(Cursor r2, String r3, String r4, DialogInterface.OnMultiChoiceClickListener r5) {
            AlertController.f r0 = this.P;
            r0.K = r2;
            r0.f802J = r5;
            r0.M = r3;
            r0.L = r4;
            r0.G = true;
            return this;
        }

        public a setMultiChoiceItems(CharSequence[] r2, boolean[] r3, DialogInterface.OnMultiChoiceClickListener r4) {
            AlertController.f r0 = this.P;
            r0.v = r2;
            r0.f802J = r4;
            r0.F = r3;
            r0.G = true;
            return this;
        }

        public a setNegativeButton(@StringRes int r3, DialogInterface.OnClickListener r4) {
            AlertController.f r0 = this.P;
            r0.l = r0.a.getText(r3);
            this.P.n = r4;
            return this;
        }

        public a setNegativeButton(CharSequence r2, DialogInterface.OnClickListener r3) {
            AlertController.f r0 = this.P;
            r0.l = r2;
            r0.n = r3;
            return this;
        }

        public a setNegativeButtonIcon(Drawable r2) {
            this.P.m = r2;
            return this;
        }

        public a setNeutralButton(@StringRes int r3, DialogInterface.OnClickListener r4) {
            AlertController.f r0 = this.P;
            r0.o = r0.a.getText(r3);
            this.P.q = r4;
            return this;
        }

        public a setNeutralButton(CharSequence r2, DialogInterface.OnClickListener r3) {
            AlertController.f r0 = this.P;
            r0.o = r2;
            r0.q = r3;
            return this;
        }

        public a setNeutralButtonIcon(Drawable r2) {
            this.P.p = r2;
            return this;
        }

        public a setOnCancelListener(DialogInterface.OnCancelListener r2) {
            this.P.s = r2;
            return this;
        }

        public a setOnDismissListener(DialogInterface.OnDismissListener r2) {
            this.P.t = r2;
            return this;
        }

        public a setOnItemSelectedListener(AdapterView.OnItemSelectedListener r2) {
            this.P.O = r2;
            return this;
        }

        public a setOnKeyListener(DialogInterface.OnKeyListener r2) {
            this.P.u = r2;
            return this;
        }

        public a setPositiveButton(@StringRes int r3, DialogInterface.OnClickListener r4) {
            AlertController.f r0 = this.P;
            r0.i = r0.a.getText(r3);
            this.P.k = r4;
            return this;
        }

        public a setPositiveButton(CharSequence r2, DialogInterface.OnClickListener r3) {
            AlertController.f r0 = this.P;
            r0.i = r2;
            r0.k = r3;
            return this;
        }

        public a setPositiveButtonIcon(Drawable r2) {
            this.P.j = r2;
            return this;
        }

        @RestrictTo
        public a setRecycleOnMeasureEnabled(boolean r2) {
            this.P.Q = r2;
            return this;
        }

        public a setSingleChoiceItems(@ArrayRes int r3, int r4, DialogInterface.OnClickListener r5) {
            AlertController.f r0 = this.P;
            r0.v = r0.a.getResources().getTextArray(r3);
            AlertController.f r6 = this.P;
            r6.x = r5;
            r6.I = r4;
            r6.H = true;
            return this;
        }

        public a setSingleChoiceItems(Cursor r2, int r3, String r4, DialogInterface.OnClickListener r5) {
            AlertController.f r0 = this.P;
            r0.K = r2;
            r0.x = r5;
            r0.I = r3;
            r0.L = r4;
            r0.H = true;
            return this;
        }

        public a setSingleChoiceItems(ListAdapter r2, int r3, DialogInterface.OnClickListener r4) {
            AlertController.f r0 = this.P;
            r0.w = r2;
            r0.x = r4;
            r0.I = r3;
            r0.H = true;
            return this;
        }

        public a setSingleChoiceItems(CharSequence[] r2, int r3, DialogInterface.OnClickListener r4) {
            AlertController.f r0 = this.P;
            r0.v = r2;
            r0.x = r4;
            r0.I = r3;
            r0.H = true;
            return this;
        }

        public a setTitle(@StringRes int r3) {
            AlertController.f r0 = this.P;
            r0.f = r0.a.getText(r3);
            return this;
        }

        public a setTitle(@Nullable CharSequence r2) {
            this.P.f = r2;
            return this;
        }

        public a setView(int r3) {
            AlertController.f r0 = this.P;
            r0.z = null;
            r0.y = r3;
            r0.E = false;
            return this;
        }

        public a setView(View r2) {
            AlertController.f r0 = this.P;
            r0.z = r2;
            r0.y = 0;
            r0.E = false;
            return this;
        }

        @RestrictTo
        @Deprecated
        public a setView(View r2, int r3, int r4, int r5, int r6) {
            AlertController.f r0 = this.P;
            r0.z = r2;
            r0.y = 0;
            r0.E = true;
            r0.A = r3;
            r0.B = r4;
            r0.C = r5;
            r0.D = r6;
            return this;
        }

        public b show() {
            b r0 = create();
            r0.show();
            return r0;
        }
    }

    protected b(@NonNull Context r2, @StyleRes int r3) {
        super(r2, c(r2, r3));
        this.a = new AlertController(getContext(), this, getWindow());
    }

    static int c(@NonNull Context r2, @StyleRes int r3) {
        if (((r3 >>> 24) & 255) < 1) goto L5;
        return r3;
    L5:
        TypedValue r4 = new TypedValue();
        r2.getTheme().resolveAttribute(R.attr.alertDialogTheme, r4, true);
        return r4.resourceId;
    }

    public Button a(int r2) {
        return this.a.c(r2);
    }

    public ListView b() {
        return this.a.e();
    }

    public void d(View r2) {
        this.a.m(r2);
    }

    public void e(View r2) {
        this.a.t(r2);
    }

    @Override // androidx.appcompat.app.g, android.app.Dialog
    protected void onCreate(Bundle r1) {
        super.onCreate(r1);
        this.a.f();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, KeyEvent r3) {
        if (this.a.h(r2, r3) == false) goto L7;
        return true;
    L7:
        return super.onKeyDown(r2, r3);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r2, KeyEvent r3) {
        if (this.a.i(r2, r3) == false) goto L7;
        return true;
    L7:
        return super.onKeyUp(r2, r3);
    }

    @Override // androidx.appcompat.app.g, android.app.Dialog
    public void setTitle(CharSequence r2) {
        super.setTitle(r2);
        this.a.r(r2);
    }
}
