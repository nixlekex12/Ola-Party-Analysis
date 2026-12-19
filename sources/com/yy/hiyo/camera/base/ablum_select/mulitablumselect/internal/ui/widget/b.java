package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CursorAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ListPopupWindow;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Album;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view.SelectViewMain;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    private CursorAdapter a;
    private TextView b;
    private ListPopupWindow c;
    private AdapterView.OnItemSelectedListener d;
    private SelectViewMain.b e;

    class a implements View.OnClickListener {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            b.b(this.a).show();
            b.c(this.a).a();
        }
    }

    public b(@NonNull Context r4) {
        ListPopupWindow r0 = new ListPopupWindow(r4, null, R.attr.listPopupWindowStyle);
        this.c = r0;
        r0.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#ffffff")));
        this.c.I(true);
        this.c.D(r4.getResources().getDisplayMetrics().widthPixels);
        this.c.j(0);
        int r5 = r4.getResources().getDisplayMetrics().heightPixels - w0.d(72.0f);
        this.c.G(Math.max(r5, 0));
        this.c.K(new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.a(this));
    }

    public static /* synthetic */ void a(b r0, AdapterView r1, View r2, int r3, long r4) {
        r0.d(r1, r2, r3, r4);
    }

    static /* synthetic */ ListPopupWindow b(b r0) {
        return r0.c;
    }

    static /* synthetic */ SelectViewMain.b c(b r0) {
        return r0.e;
    }

    private /* synthetic */ void d(AdapterView r8, View r9, int r10, long r11) {
        if (e(r8.getContext(), r10) == false) goto L8;
        AdapterView.OnItemSelectedListener r1 = this.d;
        if (r1 == null) goto L9;
        r1.onItemSelected(r8, r9, r10, r11);
        return;
    L9:
        return;
    }

    private boolean e(Context r5, int r6) {
        this.c.dismiss();
        Cursor r1 = this.a.getCursor();     // Catch: Exception -> L5
    L7:
        if (r1 != null) goto L9;
        return false;
    L9:
        r1.moveToPosition(r6);
        String r7 = Album.valueOf(r1).getDisplayName(r5);
        if (this.b.getVisibility() != 0) goto L13;
    L11:
        this.b.setText(r7);
        return true;
    L13:
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.d.a() == false) goto L15;
        this.b.setAlpha(0.0f);
        this.b.setVisibility(0);
        this.b.setText(r7);
        this.b.animate().alpha(1.0f).setDuration(r5.getResources().getInteger(android.R.integer.config_longAnimTime)).start();
        return true;
    L15:
        this.b.setVisibility(0);
    L5:
        e = move-exception;
        m.d("AlbumsSpinner", "onItemSelected，" + e.toString(), new Object[0]);
        r1 = null;
        goto L7
    }

    public void f(CursorAdapter r2) {
        this.c.m(r2);
        this.a = r2;
    }

    public void g(AdapterView.OnItemSelectedListener r1) {
        this.d = r1;
    }

    public void h(SelectViewMain.b r1) {
        this.e = r1;
    }

    public void i(View r2) {
        this.c.B(r2);
    }

    public void j(TextView r3) {
        this.b = r3;
        r3.setCompoundDrawablesWithIntrinsicBounds(null, null, r3.getResources().getDrawable(R.drawable.ic_arrow_drop_down_white_24dp), null);
        this.b.getCompoundDrawables()[2].setColorFilter(Color.parseColor("#0b0505"), PorterDuff.Mode.SRC_IN);
        this.b.setVisibility(8);
        this.b.setOnClickListener(new a(this));
        TextView r4 = this.b;
        r4.setOnTouchListener(this.c.p(r4));
    }

    public void k(Context r2, int r3) {
        this.c.O(r3);
        e(r2, r3);
    }
}
