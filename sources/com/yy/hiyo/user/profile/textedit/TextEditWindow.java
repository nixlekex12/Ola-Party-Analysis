package com.yy.hiyo.user.profile.textedit;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;

/* JADX INFO: loaded from: classes9.dex */
public class TextEditWindow extends DefaultWindow implements com.yy.appbase.room.b {
    private int a;
    private Context b;
    private com.yy.hiyo.user.profile.textedit.a c;
    private SimpleTitleBar d;
    private YYEditText f;
    private YYTextView g;
    private YYFrameLayout h;
    InputFilter i;

    class a implements InputFilter {
        final /* synthetic */ TextEditWindow a;

        a(TextEditWindow r1) {
            this.a = r1;
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence r1, int r2, int r3, Spanned r4, int r5, int r6) {
            if (r1.toString().contentEquals("\n") == false) goto L7;
            return "";
        L7:
            if (r1.toString().startsWith(" ") == false) goto L11;
            if (r5 == 0) goto L10;
            return null;
        L10:
            return TextEditWindow.uc(this.a, r1.toString());
        L11:
            return null;
        }
    }

    class b implements TextWatcher {
        final /* synthetic */ TextEditWindow a;

        b(TextEditWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r2) {
            if (r2.length() > 0) goto L7;
            YYEditText r3 = TextEditWindow.xc(this.a);
            int r0 = R.drawable.bg_hago_edit;
        L5:
            r3.setBackgroundResource(r0);
            return;
        L7:
            if (r2.length() >= TextEditWindow.Ac(this.a)) goto L9;
            r3 = TextEditWindow.xc(this.a);
            r0 = R.drawable.bg_profile_edit;
            goto L5
        L9:
            r3 = TextEditWindow.xc(this.a);
            r0 = R.drawable.bg_profile_edit_invalid;
            goto L5
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
            TextEditWindow.wc(this.a);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ TextEditWindow a;

        c(TextEditWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            TextEditWindow.Bc(this.a).onBack();
        }
    }

    class d implements Runnable {
        final /* synthetic */ TextEditWindow a;

        d(TextEditWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextEditWindow.xc(this.a).requestFocus();
            ((InputMethodManager) TextEditWindow.xc(this.a).getContext().getSystemService("input_method")).showSoftInput(TextEditWindow.xc(this.a), 0);
            TextEditWindow.xc(this.a).setSelection(TextEditWindow.xc(this.a).getText().toString().length());
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ TextEditWindow a;

        e(TextEditWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (TextEditWindow.xc(this.a) == null) goto L5;
            ((InputMethodManager) TextEditWindow.Cc(this.a).getSystemService("input_method")).hideSoftInputFromWindow(TextEditWindow.xc(this.a).getWindowToken(), 0);
        L5:
            TextEditWindow.Bc(this.a).N1();
        }
    }

    public TextEditWindow(Context r2, com.yy.hiyo.user.profile.textedit.a r3) {
        super(r2, r3, "ProfileTextEdit");
        this.i = new a(this);
        this.b = r2;
        this.c = r3;
        Ec();
    }

    static /* synthetic */ int Ac(TextEditWindow r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.user.profile.textedit.a Bc(TextEditWindow r0) {
        return r0.c;
    }

    static /* synthetic */ Context Cc(TextEditWindow r0) {
        return r0.b;
    }

    private void Ec() {
        View r0 = LayoutInflater.from(this.b).inflate(R.layout.window_profile_text_edit, null);
        this.d = (SimpleTitleBar) r0.findViewById(R.id.stb_title);
        this.f = (YYEditText) r0.findViewById(R.id.et_content);
        this.g = (YYTextView) r0.findViewById(R.id.tv_limit);
        this.h = (YYFrameLayout) r0.findViewById(R.id.fl_extra);
        getBaseLayer().addView(r0);
        this.f.addTextChangedListener(new b(this));
        this.d.C3(R.drawable.icon_nav_back, new c(this));
    }

    private String Fc(String r4) {
        if (r4.startsWith(" ") == true) goto L5;
        return r4;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= r4.length()) goto L13;
        if (r4.charAt(r0) != ' ') goto L11;
        r0 = r0 + 1;
        goto L7
    L11:
        return r4.substring(r0);
    L13:
        return "";
    }

    private void Kc() {
        String r0 = this.f.getText().toString();
        this.g.setText(r0.length() + "/" + this.a);
        if (r.e(r0) == false) goto L5;
        int r1 = 0;
    L7:
        if (r1 < this.a) goto L10;
        YYTextView r2 = this.g;
        int r3 = R.color.color_ff4a6d;
    L9:
        r2.setTextColor(x0.b(r3));
        return;
    L10:
        if (r1 <= 0) goto L12;
        r2 = this.g;
        r3 = R.color.edit_bottom_active;
        goto L9
    L12:
        r2 = this.g;
        r3 = R.color.color_bbbbbb;
        goto L9
    L5:
        r1 = r0.length();
        goto L7
    }

    static /* synthetic */ String uc(TextEditWindow r0, String r1) {
        return r0.Fc(r1);
    }

    static /* synthetic */ void wc(TextEditWindow r0) {
        r0.Kc();
    }

    static /* synthetic */ YYEditText xc(TextEditWindow r0) {
        return r0.f;
    }

    public void Ic(boolean r5, int r6) {
        if (r5 == false) goto L5;
        this.f.setFilters(new InputFilter[]{new com.yy.appbase.inputfilter.a()});
        return;
    L5:
        InputFilter.LengthFilter r7 = new InputFilter.LengthFilter(r6);
        this.f.setFilters(new InputFilter[]{this.i, r7});
    }

    public void Jc(int r2, String r3) {
        this.a = r2;
        this.d.setLeftTitle(r3);
        this.d.D3(R.drawable.selector_edit_profile_ok, new e(this));
    }

    public String getContentText() {
        return this.f.getText().toString();
    }

    public FrameLayout getExtraContainer() {
        return this.h;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public void setContentHintText(String r2) {
        this.f.setHint(r2);
    }

    public void setContentText(String r3) {
        this.f.setText(r3);
        Kc();
        u.X(new d(this), 500);
    }
}
