package com.yy.game.gamemodule.teamgame.teammatch.ui.widget;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class BarrageInputView extends YYLinearLayout implements View.OnClickListener {
    private ImageView a;
    private EditText b;
    private b c;
    private int[] d;
    private Random f;

    class a implements TextWatcher {
        final /* synthetic */ BarrageInputView a;

        a(BarrageInputView r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r2) {
            if (r2 != null) goto L4;
        L7:
            ImageView r3 = BarrageInputView.r(this.a);
            boolean r0 = false;
        L8:
            r3.setEnabled(r0);
            return;
        L4:
            if (TextUtils.isEmpty(r2.toString()) == true) goto L7;
            r3 = BarrageInputView.r(this.a);
            r0 = true;
            goto L8
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public interface b {
        void a(String r1, int r2);
    }

    public BarrageInputView(Context r2) {
        this(r2, null);
    }

    public BarrageInputView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BarrageInputView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = x0.g(R.array.barrage_bg_colors);
        this.f = new Random();
        s(r1);
        setBackgroundColor(-1);
    }

    static /* synthetic */ ImageView r(BarrageInputView r0) {
        return r0.a;
    }

    private void s(Context r5) {
        setOrientation(0);
        LayoutInflater.from(r5).inflate(R.layout.view_barrage_input, this, true);
        this.a = (ImageView) findViewById(R.id.iv_send);
        this.b = (EditText) findViewById(R.id.et_barrage);
        this.a.setEnabled(false);
        this.b.addTextChangedListener(new a(this));
        InputFilter r6 = p1.i();
        this.b.setFilters(new InputFilter[]{r6, new InputFilter.LengthFilter(50)});
        this.a.setOnClickListener(this);
    }

    public EditText getEditText() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.iv_send) goto L13;
        int r4 = -16126;
        int[] r0 = this.d;
        if (r0 != null) goto L7;
    L9:
        b r1 = this.c;
        if (r1 == null) goto L14;
        r1.a(this.b.getText().toString(), r4);
        this.b.getText().clear();
        return;
    L14:
        return;
    L7:
        if (r0.length <= 0) goto L9;
        int r5 = this.f.nextInt(r0.length);
        r4 = this.d[r5];
        goto L9
    }

    public void setUiCallback(b r1) {
        this.c = r1;
    }
}
