package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.channel.cbase.publicscreen.msg.RecommendSongMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;

/* JADX INFO: loaded from: classes5.dex */
public class h5 extends d<RecommendSongMsg> {
    private View r;
    private YYThemeTextView s;

    public h5(@NonNull View r2) {
        super(r2, false);
        this.r = r2.findViewById(R.id.tv_c_sing);
        this.s = (YYThemeTextView) r2.findViewById(R.id.tv_c_text);
        this.r.setOnClickListener(new g5(this));
    }

    public static /* synthetic */ void e0(h5 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        if (this.d == null) goto L6;
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.p;
        r3.obj = E();
        this.d.b(r3);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        f0((RecommendSongMsg) r1, r2);
    }

    public void f0(RecommendSongMsg r4, int r5) {
        super.A(r4, r5);
        int r6 = this.s.getContext().getResources().getDimensionPixelSize(R.dimen.dp_30);
        SpannableString r0 = new SpannableString(r4.getContent());
        r0.setSpan(new LeadingMarginSpan.Standard(r6, 0), 0, r0.length(), 18);
        this.s.setText(r0);
    }
}
