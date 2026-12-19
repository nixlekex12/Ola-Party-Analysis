package androidx.databinding.adapters;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethods;
import androidx.databinding.h;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods
@RestrictTo
public class d {

    class a implements TextWatcher {
        final /* synthetic */ c a;
        final /* synthetic */ InterfaceC0055d b;
        final /* synthetic */ h c;
        final /* synthetic */ b d;

        a(c r1, InterfaceC0055d r2, h r3, b r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r2) {
            b r0 = this.d;
            if (r0 == null) goto L6;
            r0.afterTextChanged(r2);
            return;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r2, int r3, int r4, int r5) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.beforeTextChanged(r2, r3, r4, r5);
            return;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r2, int r3, int r4, int r5) {
            InterfaceC0055d r0 = this.b;
            if (r0 == null) goto L5;
            r0.onTextChanged(r2, r3, r4, r5);
        L5:
            h r6 = this.c;
            if (r6 == null) goto L9;
            r6.a();
            return;
        }
    }

    public interface b {
        void afterTextChanged(Editable r1);
    }

    public interface c {
        void beforeTextChanged(CharSequence r1, int r2, int r3, int r4);
    }

    /* JADX INFO: renamed from: androidx.databinding.adapters.d$d, reason: collision with other inner class name */
    public interface InterfaceC0055d {
        void onTextChanged(CharSequence r1, int r2, int r3, int r4);
    }

    private static boolean a(CharSequence r6, CharSequence r7) {
        if (r6 != null) goto L5;
        boolean r2 = true;
    L6:
        if (r7 != null) goto L8;
        boolean r3 = true;
    L9:
        if (r2 == r3) goto L11;
        return true;
    L11:
        if (r6 != null) goto L13;
        return false;
    L13:
        int r4 = r6.length();
        if (r4 == r7.length()) goto L16;
        return true;
    L16:
        int r5 = 0;
    L17:
        if (r5 >= r4) goto L22;
        if (r6.charAt(r5) != r7.charAt(r5)) goto L20;
        r5 = r5 + 1;
        goto L17
    L20:
        return true;
    L22:
        return false;
    L8:
        r3 = false;
        goto L9
    L5:
        r2 = false;
        goto L6
    }

    @BindingAdapter
    public static void b(TextView r4, Drawable r5) {
        c(r5);
        Drawable[] r0 = r4.getCompoundDrawablesRelative();
        r4.setCompoundDrawablesRelative(r5, r0[1], r0[2], r0[3]);
    }

    private static void c(Drawable r3) {
        if (r3 == null) goto L5;
        r3.setBounds(0, 0, r3.getIntrinsicWidth(), r3.getIntrinsicHeight());
        return;
    }

    @BindingAdapter
    public static void d(TextView r2, CharSequence r3) {
        CharSequence r0 = r2.getText();
        if (r3 == r0) goto L18;
        if (r3 != null) goto L9;
        if (r0.length() != 0) goto L9;
        return;
    L9:
        if ((r3 instanceof Spanned) == false) goto L14;
        if (r3.equals(r0) == false) goto L16;
        return;
    L16:
        r2.setText(r3);
        return;
    L14:
        if (a(r3, r0) == true) goto L16;
        return;
    }

    @BindingAdapter
    public static void e(TextView r1, c r2, InterfaceC0055d r3, b r4, h r5) {
        if (r2 != null) goto L7;
        if (r4 != null) goto L7;
        if (r3 != null) goto L7;
        if (r5 != null) goto L7;
        a r6 = null;
    L8:
        TextWatcher r7 = (TextWatcher) androidx.databinding.adapters.c.a(r1, r6, R.id.textWatcher);
        if (r7 == null) goto L11;
        r1.removeTextChangedListener(r7);
    L11:
        if (r6 == null) goto L14;
        r1.addTextChangedListener(r6);
        return;
    L14:
        return;
    L7:
        r6 = new a(r2, r3, r5, r4);
        goto L8
    }
}
