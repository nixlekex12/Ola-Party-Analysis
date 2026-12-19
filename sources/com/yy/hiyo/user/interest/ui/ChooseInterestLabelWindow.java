package com.yy.hiyo.user.interest.ui;

import android.view.View;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChooseInterestLabelWindow extends DefaultWindow implements View.OnClickListener {

    @Nullable
    private final f a;

    @NotNull
    private Set<String> b;

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r6) {
        if (r6 == null) goto L4;
        Integer r7 = Integer.valueOf(r6.getId());
    L6:
        if (r7 == null) goto L16;
        if (r7.intValue() != R.id.tv_skip) goto L16;
        f r8 = this.a;
        if (r8 == null) goto L13;
        r8.B2(true);
    L13:
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("60089462").p("function_id", "label_page_jump_button_click");
    L14:
        i.O(r9);
        return;
    L16:
        if (r7 == null) goto L24;
        if (r7.intValue() != R.id.iv_close) goto L24;
        f r10 = this.a;
        if (r10 == null) goto L41;
        r10.B2(true);
        return;
    L41:
        return;
    L24:
        if (r7 != null) goto L27;
        return;
    L27:
        if (r7.intValue() == R.id.tv_btn_sure) goto L29;
        return;
    L29:
        if (r.t(this.b) >= 2) goto L31;
        ToastUtils.m(getContext(), R.string.toast_choose_interest_label_limit, 0);
        return;
    L31:
        f r11 = this.a;
        if (r11 == null) goto L34;
        r11.m0(kotlin.collections.r.U0(this.b));
    L34:
        StringBuffer r12 = new StringBuffer();
        Iterator<T> r0 = this.b.iterator();
    L36:
        if (r0.hasNext() == false) goto L38;
        r12.append((String) r0.next());
        r12.append(",");
        goto L36
    L38:
        r9 = com.yy.yylite.commonbase.hiido.a.o().d("60089462").p("function_id", "label_page_complete_button_click").p("label_id", r12.toString());
        goto L14
    L4:
        r7 = null;
        goto L6
    }
}
