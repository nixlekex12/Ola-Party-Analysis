package com.yy.appbase.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FastInputView extends HorizontalScrollView {
    YYLinearLayout a;
    e b;

    class a implements View.OnClickListener {
        final /* synthetic */ FastInputView a;

        a(FastInputView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            FastInputView r0 = this.a;
            if (r0.b == null) goto L6;
            r0.setVisibility(8);
            this.a.b.b(((TextView) r3).getText().toString());
            return;
        }
    }

    public FastInputView(Context r1, AttributeSet r2) {
        super(r1, r2);
        a(r1);
    }

    private void a(Context r2) {
        View.inflate(r2, R.layout.im_fast_input_view, this);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        this.a = (YYLinearLayout) findViewById(R.id.fast_input_container);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void b(List<String> r7, int r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.isEmpty() == true) goto L21;
        this.a.removeAllViews();
        int r1 = 0;
    L7:
        if (r1 >= r7.size()) goto L13;
        String r2 = r7.get(r1);
        YYTextView r3 = new YYTextView(getContext());
        r3.setBackgroundResource(r8);
        r3.setTextSize(12.0f);
        r3.setGravity(17);
        r3.setPadding(w0.d(12.0f), 0, w0.d(12.0f), 0);
        r3.setTextColor(-10066330);
        r3.setText(r2);
        this.a.addView(r3);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, w0.d(22.0f));
        if (r1 != 0) goto L11;
        int r5 = 0;
    L12:
        r4.leftMargin = r5;
        com.yy.weight.e.e(r4);
        r3.setLayoutParams(r4);
        r3.setOnClickListener(new a(this));
        r1 = r1 + 1;
        goto L7
    L11:
        r5 = w0.d(5.0f);
        goto L12
    L13:
        e r9 = this.b;
        if (r9 == null) goto L22;
        r9.a();
        return;
    L22:
        return;
    }

    public void setFastInputCallBack(e r1) {
        this.b = r1;
    }

    public void setText(List<String> r2) {
        b(r2, R.drawable.bg_gray_corner_11dp);
    }
}
